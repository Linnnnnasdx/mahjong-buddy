import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-no-response-page',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './no-response-page.component.html',
  styleUrl: './no-response-page.component.css'
})
export class NoResponsePageComponent {
  constructor(private router: Router) {}
  // F5
  retry() {
    this.router.navigateByUrl('/');
  }
}
