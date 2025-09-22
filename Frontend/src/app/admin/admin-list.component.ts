import { Component, OnInit } from '@angular/core';
import { AdminService } from './admin.service';
import { Admin } from './admin.model';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-admin-list',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './admin-list.component.html'
})
export class AdminListComponent implements OnInit {
  admins: Admin[] = [];

  constructor(private adminService: AdminService) {}

  ngOnInit() {
    this.adminService.getAdmins().subscribe(data => this.admins = data);
  }
}