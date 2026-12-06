import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { API } from '../../config';
import { KeycloakService } from 'keycloak-angular';

@Component({
  selector: 'app-products',
  templateUrl: './products.component.html',
  styleUrl: './products.component.css'
})
export class ProductsComponent implements OnInit {
  products: any[] = [];
  categories: any[] = [];
  states = ['DISPONIBLE', 'RUPTURE', 'PRODUCTION', 'ABANDON'];
  newCategory: any = { name: '', description: '' };
  newProduct: any = { name: '', price: 0, quantity: 0, state: 'DISPONIBLE', categoryId: '' };

  constructor(private http: HttpClient, private keycloak: KeycloakService) { }

  get isAdmin(): boolean {
    return this.keycloak.isUserInRole('ADMIN');
  }

  ngOnInit(): void {
    this.loadCategories();
    this.loadProducts();
  }

  loadCategories() {
    this.http.get<any[]>(`${API}/queries/categories/all`).subscribe({
      next: (data: any) => this.categories = data,
      error: (err: any) => console.log(err)
    });
  }

  loadProducts() {
    this.http.get<any[]>(`${API}/queries/products/all`).subscribe({
      next: (data: any) => this.products = data,
      error: (err: any) => console.log(err)
    });
  }

  saveCategory() {
    this.http.post(`${API}/commands/categories/create`, this.newCategory, { responseType: 'text' }).subscribe({
      next: () => {
        this.newCategory = { name: '', description: '' };
        setTimeout(() => this.loadCategories(), 500);
      },
      error: (err: any) => console.log(err)
    });
  }

  saveProduct() {
    this.http.post(`${API}/commands/products/create`, this.newProduct, { responseType: 'text' }).subscribe({
      next: () => {
        this.newProduct = { name: '', price: 0, quantity: 0, state: 'DISPONIBLE', categoryId: '' };
        setTimeout(() => this.loadProducts(), 500);
      },
      error: (err: any) => console.log(err)
    });
  }
}
