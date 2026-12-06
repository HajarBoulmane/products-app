import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { API } from '../../config';
import { KeycloakService } from 'keycloak-angular';

@Component({
  selector: 'app-customers',
  templateUrl: './customers.component.html',
  styleUrl: './customers.component.css'
})
export class CustomersComponent implements OnInit {
  customers: any[] = [];
  newCustomer: any = { name: '', address: '', email: '', phone: '' };

  constructor(private http: HttpClient, private keycloak: KeycloakService) { }

  get isAdmin(): boolean {
    return this.keycloak.isUserInRole('ADMIN');
  }

  ngOnInit(): void {
    this.loadCustomers();
  }

  loadCustomers() {
    this.http.get<any[]>(`${API}/queries/customers/all`).subscribe({
      next: (data: any) => this.customers = data,
      error: (err: any) => console.log(err)
    });
  }

  saveCustomer() {
    this.http.post(`${API}/commands/customers/create`, this.newCustomer, { responseType: 'text' }).subscribe({
      next: () => {
        this.newCustomer = { name: '', address: '', email: '', phone: '' };
        setTimeout(() => this.loadCustomers(), 500);
      },
      error: (err: any) => console.log(err)
    });
  }
}
