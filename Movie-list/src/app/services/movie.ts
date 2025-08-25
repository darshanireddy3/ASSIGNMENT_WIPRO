import { Injectable } from '@angular/core';

export interface Movie {
  id: number;
  title: string;
  year: number;
  genre: string;
  rating: number;
  poster: string;
  description: string;
}

@Injectable({
  providedIn: 'root'
})
export class MovieService {

movies: Movie[] = [
    {
      id: 1,
      title: 'Most Eligible Bachelor', poster: 'https://static.digit.in/OTT/v2/images/most-eligible-bachelor-486857.jpg', genre: 'Rom-com', rating: 5, description: 'A Telugu romantic comedy about a young NRI who believes he is the perfect husband material, only to meet a strong-willed, independent comedian who challenges his views on marriage',
      year: 2021
    },
    {
      id: 2,
      title: 'Business Man', poster: 'https://wallpapercave.com/wp/wp8318156.jpg', genre: 'Action', rating: 5, description: 'An ambitious man, Mahesh Babu, arrives in Mumbai with the goal of ruling the city, transforming into a gangster to become a powerful and ruthless businessman with hidden intentions',
      year: 2012
    },
    {
      id: 3,
      title: 'Hi nanna', poster: 'https://tse1.mm.bing.net/th/id/OIP.LZcduFKkNHKc5CtS9TaO0AHaE7?pid=Api&P=0&h=180', genre: 'Romance', rating: 4, description:'Hi Nanna is a Telugu film centered on a single father (Nani) who navigates the challenges of raising his sick daughter, Mahi, while also dealing with his own past, all set against a backdrop of enduring love and fate ',
      year: 2023
    },
    {
      id: 4,
      title: 'Tu jhooti mai makkar', poster: 'https://tse1.mm.bing.net/th/id/OIP.2Gjo_MCZPGIXQ43I9nta_wHaE8?pid=Api&P=0&h=180', genre: 'Rom-com', rating: 4, description: 'Two individuals who fall in love but are initially engaged in a sophisticated "breakup" business until their real emotions surface.',
      year: 2023
    },
  ];

  constructor() { }

  getMovies() {
    return this.movies;
  }

  getMovieById(id: number) {
    return this.movies.find(m => m.id === id);
  }
}
