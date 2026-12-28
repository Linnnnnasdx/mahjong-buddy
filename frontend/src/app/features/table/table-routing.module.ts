import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { PendingPageComponent } from '../join-request/pending-page/pending-page.component';
import { DetailPageComponent } from './detail-page/detail-page.component';
import { JoinedTablesPageComponent } from './joined-tables-page/joined-tables-page.component';
import { ListPageComponent } from './list-page/list-page.component';
import { MyTablesPageComponent } from './my-tables-page/my-tables-page.component';

const routes: Routes = [
  { path: '', component: ListPageComponent }, // /tables
  { path: 'mine', component: MyTablesPageComponent }, // /tables/mine
  { path: 'joined', component: JoinedTablesPageComponent }, // /tables/joined
  { path: ':id/requests', component: PendingPageComponent },  // /tables/{id}/requests
  { path: ':id', component: DetailPageComponent }, // /tables/{id},
];
@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule],
})
export class TableRoutingModule {}
