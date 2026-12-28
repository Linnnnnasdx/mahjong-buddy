import { ComponentFixture, TestBed } from '@angular/core/testing';

import { JoinedTablesPageComponent } from './joined-tables-page.component';

describe('JoinedTablesPageComponent', () => {
  let component: JoinedTablesPageComponent;
  let fixture: ComponentFixture<JoinedTablesPageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [JoinedTablesPageComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(JoinedTablesPageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
