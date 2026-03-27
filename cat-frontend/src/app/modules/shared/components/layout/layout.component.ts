import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { AuthService } from '../../../auth/services/auth.service';

@Component({
  selector: 'app-layout',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './layout.component.html'
})
export class LayoutComponent {
  constructor(public authService: AuthService, private router: Router) {}

  // get user() {
  //   return this.authService.getUserInfo();
  // }

  logout() {
    this.authService.logout();
    this.router.navigate(['/auth/login']);
  }
}
