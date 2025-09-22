import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { AdminService } from './admin.service';
import { Admin } from './admin.model';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-admin-detail',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './admin-detail.component.html'
})
export class AdminDetailComponent implements OnInit {
  admin: Admin = {} as Admin;
  isLoading = true;

  constructor(
    private route: ActivatedRoute,
    private adminService: AdminService,
    public router: Router // <-- make public for template access
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.adminService.getAdmin(id).subscribe(data => {
      this.admin = data;
      this.isLoading = false;
    });
  }

  save(): void {
    this.adminService.updateAdmin(this.admin).subscribe(() => {
      alert('Admin updated!');
      this.router.navigate(['/admins']);
    });
  }
}