package ma.enset.analyticsservice.services;

import ma.enset.analyticsservice.entities.OrderEvent;
import ma.enset.analyticsservice.entities.OrderStats;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.common.utils.Bytes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.Grouped;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.apache.kafka.streams.state.WindowStore;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.support.serializer.JsonSerde;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.function.Function;

@Service
public class OrderAnalyticsService {

    @Bean
    public Function<KStream<String, OrderEvent>, KStream<String, OrderStats>> orderAnalytics() {
        return input -> input
                .map((k, v) -> new KeyValue<>("orders", v))
                .groupByKey(Grouped.with(Serdes.String(), new JsonSerde<>(OrderEvent.class)))
                .windowedBy(TimeWindows.ofSizeWithNoGrace(Duration.ofSeconds(5)))
                .aggregate(
                        OrderStats::new,
                        (key, order, stats) -> {
                            stats.setCount(stats.getCount() + 1);
                            stats.setTotal(stats.getTotal() + order.getTotalAmount());
                            return stats;
                        },
                        Materialized.<String, OrderStats, WindowStore<Bytes, byte[]>>as("orders-store")
                                .withKeySerde(Serdes.String())
                                .withValueSerde(new JsonSerde<>(OrderStats.class))
                )
                .toStream()
                .map((window, stats) -> new KeyValue<>(window.key(), stats));
    }
}
