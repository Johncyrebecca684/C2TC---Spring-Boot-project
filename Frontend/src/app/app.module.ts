import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { AppComponent } from './app.component';
import { AdminListComponent } from './admin/admin-list.component';
import { AdminDetailComponent } from './admin/admin-detail.component';
import { AppRoutingModule } from './app-routing.module';

@NgModule({
  declarations: [
    AdminListComponent,
    AdminDetailComponent
  ],
  imports: [
    BrowserModule,
    FormsModule,
    HttpClientModule,
    AppRoutingModule
  ],
  providers: []
})
export class AppModule {}