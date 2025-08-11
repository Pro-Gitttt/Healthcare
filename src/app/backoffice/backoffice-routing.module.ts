import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { DashboardComponent } from './dashboard/dashboard.component';
import { MainBackofficeComponent } from './main-backoffice/main-backoffice.component';


import { UserComponent } from './user/user.component';

const routes: Routes = [
  {
    path: '',
    component: MainBackofficeComponent,
    children: [
      { path: '', component: DashboardComponent },
      { path: 'user', component: UserComponent },
         


    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class BackofficeRoutingModule { }
