import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CatService } from '../../services/cat.service';
import { CatGalleryComponent } from '../cat-gallery/cat-gallery.component';

@Component({
  selector: 'app-breed-list',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule, CatGalleryComponent],
  templateUrl: './breed-list.component.html',
  styleUrl: './breed-list.component.css'
})
export class BreedListComponent implements OnInit {
  breeds: any[] = [];
  selectedBreedId: string = '';
  loading: boolean = true;
  error: string = '';

  constructor(private catService: CatService) {}

  ngOnInit(): void {
    this.catService.getAllBreeds().subscribe({
      next: (data) => {
        this.breeds = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'No se pudieron cargar las razas.';
        this.loading = false;
        console.error(err);
      }
    });
  }

  onBreedSelect() {
    // La galería se actualizará automáticamente mediante el Input [breedId]
  }
}
