import { Component } from '@angular/core';
import { ButtonComponent } from '../../shared/components/button/button';

@Component({
  selector: 'app-login-page',
  standalone: true,
  imports: [ButtonComponent],
  templateUrl: './login-page.html',
  styleUrls: ['./login-page.css']
})
export class LoginPageComponent {
  onLogin() {
    console.log('Login clicked');
  }

  onSignup() {
    console.log('Sign up clicked');
  }
}
