import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { ErrorMappingService } from '../../../shared/services/error-mapping.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './register.component.html',
  styleUrl: './register.component.css'
})
export class RegisterComponent {
  registerForm: FormGroup;
  error: string = '';
  success: string = '';

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private errorMapping: ErrorMappingService,
    private router: Router
  ) {
    this.registerForm = this.fb.group({
      firstName: ['', [Validators.required, Validators.minLength(2)]],
      lastName: ['', [Validators.required, Validators.minLength(2)]],
      username: ['', [Validators.required, Validators.minLength(3)]],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]],
      age: [null, [Validators.required, Validators.min(0), Validators.max(120)]]
    });
  }

  onSubmit(): void {
    if (this.registerForm.valid) {
      this.error = '';
      this.success = '';
      this.authService.register(this.registerForm.value).subscribe({
        next: (response) => {
          this.success = '¡Usuario creado con éxito! Redirigiendo al inicio de sesión...';
          setTimeout(() => this.router.navigate(['/auth/login']), 2500);
        },
        error: (err) => {
          if (err.status === 0) {
            this.error = 'No se pudo conectar con el servidor. Por favor, intente de nuevo más tarde.';
          } else {
            const code = err.error?.code || 'UNEXPECTED_ERROR';
            this.error = this.errorMapping.getMessage(code);
          }
          console.error(err);
        }
      });
    }
  }
}
