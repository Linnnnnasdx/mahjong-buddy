import { ComponentFixture, TestBed } from '@angular/core/testing';

import { NoResponsePageComponent } from './no-response-page.component';

describe('NoResponsePageComponent', () => {
  let component: NoResponsePageComponent;
  let fixture: ComponentFixture<NoResponsePageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [NoResponsePageComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(NoResponsePageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
