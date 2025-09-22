import { Routes } from '@angular/router';
import { AdminListComponent } from './admin/admin-list.component';
import { AdminDetailComponent } from './admin/admin-detail.component';

export const routes: Routes = [
  { path: 'admins', component: AdminListComponent },
  { path: 'admins/:id', component: AdminDetailComponent },
  { path: '', redirectTo: '/admins', pathMatch: 'full' }
];