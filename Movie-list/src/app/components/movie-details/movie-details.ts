// import { Component } from '@angular/core';

// @Component({
//   selector: 'app-movie-details',
//   standalone: false,
//   templateUrl: './movie-details.html',
//   styleUrl: './movie-details.css'
// })
// export class MovieDetails {

// }


import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { MovieService, Movie } from '../../services/movie';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-movie-details',
  standalone:true,
  imports:[CommonModule],
  templateUrl: './movie-details.html',
  styleUrl: './movie-details.css'
})
export class MovieDetailsComponent implements OnInit {
  movie?: Movie;

  constructor(private route: ActivatedRoute, private movieService: MovieService) {}

  ngOnInit() {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.movie = this.movieService.getMovieById(id);
  }
}
