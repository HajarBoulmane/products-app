package ma.enset.analyticsservice.web;

import lombok.AllArgsConstructor;
import ma.enset.analyticsservice.entities.OrderStats;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.Windowed;
import org.apache.kafka.streams.state.KeyValueIterator;
import org.apache.kafka.streams.state.QueryableStoreTypes;
import org.apache.kafka.streams.state.ReadOnlyWindowStore;
import org.springframework.cloud.stream.binder.kafka.streams.InteractiveQueryService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.time.Instant;

@RestController
@AllArgsConstructor
public class AnalyticsRestController {
    private InteractiveQueryService interactiveQueryService;

    @GetMapping(value = "/analytics", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<OrderStats> analytics() {
        return Flux.interval(Duration.ofSeconds(1))
                .map(seq -> {
                    OrderStats result = new OrderStats();
                    try {
                        ReadOnlyWindowStore<String, OrderStats> store =
                                interactiveQueryService.getQueryableStore("orders-store", QueryableStoreTypes.windowStore());
                        Instant now = Instant.now();
                        Instant from = now.minusMillis(5000);
                        try (KeyValueIterator<Windowed<String>, OrderStats> iterator = store.fetchAll(from, now)) {
                            while (iterator.hasNext()) {
                                KeyValue<Windowed<String>, OrderStats> next = iterator.next();
                                result = next.value; // dernière fenêtre
                            }
                        }
                    } catch (Exception e) {
                        // le state store n'est pas encore prêt
                    }
                    return result;
                });
    }
}
