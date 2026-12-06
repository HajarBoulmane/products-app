import { Component, NgZone, OnDestroy, OnInit } from '@angular/core';
import { API } from '../../config';

@Component({
  selector: 'app-analytics',
  templateUrl: './analytics.component.html',
  styleUrl: './analytics.component.css'
})
export class AnalyticsComponent implements OnInit, OnDestroy {
  count = 0;
  total = 0;
  private source?: EventSource;

  constructor(private zone: NgZone) { }

  ngOnInit(): void {
    this.source = new EventSource(`${API}/analytics`);
    this.source.onmessage = (event) => {
      this.zone.run(() => {
        const data = JSON.parse(event.data);
        this.count = data.count;
        this.total = data.total;
      });
    };
  }

  ngOnDestroy(): void {
    this.source?.close();
  }
}
