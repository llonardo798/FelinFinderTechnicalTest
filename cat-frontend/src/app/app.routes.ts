import { Routes } from '@angular/router';
import { LoginComponent } from './modules/auth/components/login/login.component';
import { RegisterComponent } from './modules/auth/components/register/register.component';
import { BreedListComponent } from './modules/breeds/components/breed-list/breed-list.component';
import { BreedSearchComponent } from './modules/breeds/components/breed-search/breed-search.component';
import { CatGalleryComponent } from './modules/breeds/components/cat-gallery/cat-gallery.component';
import { LayoutComponent } from './modules/shared/components/layout/layout.component';
import { authGuard } from './modules/shared/guards/auth.guard';

import { UserDetailComponent } from './modules/auth/components/user-detail/user-detail.component';

export const routes: Routes = [
  { path: 'auth/login', component: LoginComponent },
  { path: 'auth/register', component: RegisterComponent },
  {
    path: '',
    component: LayoutComponent,
    canActivate: [authGuard],
    children: [
      { path: 'breeds', component: BreedListComponent },
      { path: 'breeds/search', component: BreedSearchComponent },
      { path: 'breeds/:id', component: CatGalleryComponent },
      { path: 'profile', component: UserDetailComponent },
      { path: '', redirectTo: '/breeds', pathMatch: 'full' }
    ]
  },
  { path: '**', redirectTo: '/breeds' }
];
