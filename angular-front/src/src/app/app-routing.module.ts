import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { CustomersComponent } from './ui/customers/customers.component';
import { ProductsComponent } from './ui/products/products.component';
import { OrdersComponent } from './ui/orders/orders.component';
import { AnalyticsComponent } from './ui/analytics/analytics.component';
import { AuthGuard } from './guards/auth.guard';

const routes: Routes = [
  { path: 'customers', component: CustomersComponent, canActivate: [AuthGuard], data: { roles: ['USER', 'ADMIN'] } },
  { path: 'products', component: ProductsComponent, canActivate: [AuthGuard], data: { roles: ['USER', 'ADMIN'] } },
  { path: 'orders', component: OrdersComponent, canActivate: [AuthGuard], data: { roles: ['USER', 'ADMIN'] } },
  { path: 'analytics', component: AnalyticsComponent, canActivate: [AuthGuard], data: { roles: ['USER', 'ADMIN'] } },
  { path: '', redirectTo: '/customers', pathMatch: 'full' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
