import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class ErrorMappingService {
  private errorMessages: { [key: string]: string } = {
    'USER_ALREADY_EXISTS': 'El nombre de usuario o el correo electrónico ya se encuentran registrados.',
    'USER_CREATION_FAILED': 'No es posible crear el usuario ahora.',
    'VALIDATION_FAILED': 'Los datos ingresados no son válidos.',
    'UNEXPECTED_ERROR': 'Ocurrió un error inesperado. Intente de nuevo más tarde.',
    'GENERIC_LOGIN_ERROR': 'Error al iniciar sesión. Por favor, verifique sus credenciales.'
  };

  getMessage(code: string): string {
    return this.errorMessages[code] || this.errorMessages['UNEXPECTED_ERROR'];
  }
}
