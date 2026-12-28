import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MyTablesPageComponent } from './my-tables-page.component';

describe('MyTablesPageComponent', () => {
  let component: MyTablesPageComponent;
  let fixture: ComponentFixture<MyTablesPageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MyTablesPageComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(MyTablesPageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
