// // import { Component } from '@angular/core';

// // @Component({
// //   selector: 'app-movie-list',
// //   standalone: false,
// //   templateUrl: './movie-list.html',
// //   styleUrl: './movie-list.css'
// // })
// // export class MovieList {

// // }


// import { Component, OnInit } from '@angular/core';
// import { MovieService, Movie } from '../../services/movie';
// import { Router } from '@angular/router';

// @Component({
//   selector: 'app-movie-list',
//   templateUrl: './movie-list.html'
// })
// export class MovieListComponent implements OnInit {
//   movies: Movie[] = [];

//   constructor(private movieService: MovieService, private router: Router) {}

//   ngOnInit() {
//     this.movies = this.movieService.getMovies();
//   }

//   viewDetails(id: number) {
//     this.router.navigate(['/movies', id]);
//   }
// }
// // 


import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';   // ✅ add this
import { MovieService, Movie } from '../../services/movie';

@Component({
  selector: 'app-movie-list',
  standalone: true,
  imports: [CommonModule],   // ✅ needed for *ngFor
  templateUrl: './movie-list.html',
  styleUrl: './movie-list.css'

})
export class MovieListComponent implements OnInit {
  movies: Movie[] = [];

  constructor(private movieService: MovieService, private router: Router) {}

  ngOnInit() {
    this.movies = this.movieService.getMovies();
  }

  viewDetails(id: number) {
    this.router.navigate(['/movies', id]);
  }
}
