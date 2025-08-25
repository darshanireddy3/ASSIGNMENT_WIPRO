import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { Navbar } from './components/navbar/navbar';
import { MovieListComponent } from './components/movie-list/movie-list';
import { MovieDetailsComponent } from './components/movie-details/movie-details';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@NgModule({
   declarations: [
    Navbar, 
    App   // ✅ only non-standalone root component
  ],
  imports: [
    BrowserModule,
    RouterModule,
    CommonModule,
    AppRoutingModule,
    MovieListComponent,    // ✅ import standalone component
    MovieDetailsComponent  // ✅ import standalone component
  ],
  providers: [
    provideBrowserGlobalErrorListeners()
  ],
  bootstrap: [App]
})
export class AppModule { }
