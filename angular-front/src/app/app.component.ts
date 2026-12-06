import { Component, OnInit } from '@angular/core';
import { KeycloakService } from 'keycloak-angular';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  username: string = '';
  roles: string[] = [];
  loggedIn: boolean = false;

  constructor(private keycloak: KeycloakService) { }

  async ngOnInit() {
    this.loggedIn = await this.keycloak.isLoggedIn();
    if (this.loggedIn) {
      const profile = await this.keycloak.loadUserProfile();
      this.username = profile.username ?? '';
      this.roles = this.keycloak.getUserRoles();
    }
  }

  login() {
    this.keycloak.login({ redirectUri: window.location.origin });
  }

  logout() {
    this.keycloak.logout(window.location.origin);
  }
}
