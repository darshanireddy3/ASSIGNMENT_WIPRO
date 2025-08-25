import { Component } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatToolbarModule } from '@angular/material/toolbar';

interface Song {
  name: string;
  artist: string;
  album: string;
  duration: string;
  rating: number;
}

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    NgFor,
    NgIf,
    FormsModule,
    MatCardModule,
    MatButtonModule,
    MatIconModule,
    MatInputModule,
    MatSelectModule,
    MatFormFieldModule,
    MatToolbarModule
  ],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {
  songs = [
  { 
    name: 'Inkem Inkem Inkem Kaavaale', 
    artist: 'Sid Sriram', 
    album: 'Geetha Govindam', 
    duration: '3:40', 
    rating: 5 
  },
  { 
    name: 'Samajavaragamana', 
    artist: 'Sid Sriram', 
    album: 'Ala Vaikunthapurramuloo', 
    duration: '3:53', 
    rating: 5 
  },
  { 
    name: 'Nee Kannu Neeli Samudram', 
    artist: 'Javed Ali, Shreya Ghoshal', 
    album: 'Uppena', 
    duration: '4:20', 
    rating: 4 
  },
  { 
    name: 'Adiga Adiga', 
    artist: 'Sid Sriram', 
    album: 'Ninnu Kori', 
    duration: '4:10', 
    rating: 5 
  }
];


  filterBy: string = '';
  filterValue: string = '';

  get filteredSongs() {
  if (!this.filterBy || !this.filterValue) return this.songs;

  return this.songs.filter(song => {
    const field = song[this.filterBy as keyof Song];

    // Only filter if it's a string (artist/album)
    if (typeof field === 'string') {
      return field.toLowerCase().includes(this.filterValue.toLowerCase());
    }
    return false;
  });
}

}
