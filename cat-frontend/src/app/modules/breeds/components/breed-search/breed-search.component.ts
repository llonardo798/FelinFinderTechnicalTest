import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { debounceTime, distinctUntilChanged, switchMap, of } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { CatService } from '../../services/cat.service';

@Component({
  selector: 'app-breed-search',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './breed-search.component.html',
  styleUrl: './breed-search.component.css'
})
export class BreedSearchComponent implements OnInit {
  searchControl = new FormControl('');
  breeds: any[] = [];
  
  // Paginación
  currentPage: number = 0;
  pageSize: number = 10;
  pageSizeOptions: number[] = [10, 20, 30, 50, 100];
  isSearching: boolean = false;

  loading: boolean = false;
  error: string = '';

  constructor(private catService: CatService) {}

  ngOnInit(): void {
    this.loadBreeds();

    this.searchControl.valueChanges.pipe(
      debounceTime(300),
      distinctUntilChanged(),
      switchMap(query => {
        if (query && query.length >= 2) {
          this.isSearching = true;
          this.loading = true;
          this.error = '';
          return this.catService.searchBreeds(query).pipe(
            catchError(err => {
              this.error = 'Error al buscar razas.';
              console.error(err);
              return of([]);
            })
          );
        } else {
          this.isSearching = false;
          this.currentPage = 0;
          return this.catService.getBreeds(this.pageSize, this.currentPage);
        }
      })
    ).subscribe({
      next: (data) => {
        this.breeds = data;
        this.loading = false;
      }
    });
  }

  loadBreeds(): void {
    this.loading = true;
    this.catService.getBreeds(this.pageSize, this.currentPage).subscribe({
      next: (data) => {
        this.breeds = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Error al cargar las razas.';
        this.loading = false;
        console.error(err);
      }
    });
  }

  onPageChange(next: boolean): void {
    if (next) {
      this.currentPage++;
    } else if (this.currentPage > 0) {
      this.currentPage--;
    }
    this.loadBreeds();
  }

  onLimitChange(event: Event): void {
    const select = event.target as HTMLSelectElement;
    this.pageSize = Number(select.value);
    this.currentPage = 0; // Reiniciar a la primera página al cambiar el límite
    this.loadBreeds();
  }
}
