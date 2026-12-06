import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { API } from '../../config';
import { KeycloakService } from 'keycloak-angular';

@Component({
  selector: 'app-orders',
  templateUrl: './orders.component.html',
  styleUrl: './orders.component.css'
})
export class OrdersComponent implements OnInit {
  orders: any[] = [];
  customers: any[] = [];
  products: any[] = [];
  statuses = ['CREE', 'ACTIVEE', 'ABANDONNEE', 'EN_PREPARATION', 'EXPEDIEE', 'LIVREE'];
  newOrder: any = { customerId: '', deliveryDate: '', deliveryAddress: '', lines: [] };

  constructor(private http: HttpClient, private keycloak: KeycloakService) { }

  get isAdmin(): boolean {
    return this.keycloak.isUserInRole('ADMIN');
  }

  ngOnInit(): void {
    this.loadOrders();
    this.http.get<any[]>(`${API}/queries/customers/all`).subscribe((d: any) => this.customers = d);
    this.http.get<any[]>(`${API}/queries/products/all`).subscribe((d: any) => this.products = d);
    this.addLine();
  }

  loadOrders() {
    this.http.get<any[]>(`${API}/queries/orders/all`).subscribe({
      next: (data: any) => this.orders = data,
      error: (err: any) => console.log(err)
    });
  }

  addLine() {
    this.newOrder.lines.push({ productId: '', quantity: 1, discount: 0 });
  }

  removeLine(index: number) {
    this.newOrder.lines.splice(index, 1);
  }

  saveOrder() {
    const body = {
      customerId: this.newOrder.customerId,
      deliveryDate: this.newOrder.deliveryDate,
      deliveryAddress: this.newOrder.deliveryAddress,
      lines: this.newOrder.lines.map((l: any) => ({
        productId: l.productId,
        quantity: l.quantity,
        discount: l.discount,
        unitPrice: this.products.find(p => p.id === l.productId)?.price ?? 0
      }))
    };
    this.http.post(`${API}/commands/orders/create`, body, { responseType: 'text' }).subscribe({
      next: () => {
        this.newOrder = { customerId: '', deliveryDate: '', deliveryAddress: '', lines: [] };
        this.addLine();
        setTimeout(() => this.loadOrders(), 500);
      },
      error: (err: any) => console.log(err)
    });
  }

  changeStatus(order: any, status: string) {
    this.http.put(`${API}/commands/orders/updateStatus/${order.id}`, { status: status }, { responseType: 'text' }).subscribe({
      next: () => setTimeout(() => this.loadOrders(), 500),
      error: (err: any) => console.log(err)
    });
  }

  customerName(id: string) {
    return this.customers.find(c => c.id === id)?.name ?? id;
  }
}
