import { Component, Input, OnInit, OnChanges, SimpleChanges, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { CatService } from '../../services/cat.service';

@Component({
  selector: 'app-cat-gallery',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './cat-gallery.component.html',
  styleUrl: './cat-gallery.component.css'
})
export class CatGalleryComponent implements OnInit, OnChanges, OnDestroy {
  @Input() breedId: string | null = null;
  
  breed: any = null;
  images: any[] = [];
  loading: boolean = false;
  currentIndex: number = 0;
  intervalId: any;

  constructor(
    private route: ActivatedRoute,
    private catService: CatService
  ) {}

  ngOnInit(): void {
    if (!this.breedId) {
      this.breedId = this.route.snapshot.paramMap.get('id');
    }
    this.loadData();
    this.startAutoPlay();
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['breedId'] && !changes['breedId'].firstChange) {
      this.loadData();
      this.resetAutoPlay();
    }
  }

  ngOnDestroy(): void {
    this.stopAutoPlay();
  }

  loadData(): void {
    if (this.breedId) {
      this.loading = true;
      this.breed = null;
      this.images = [];
      this.currentIndex = 0;

      this.catService.getBreedById(this.breedId).subscribe({
        next: (data) => {
          this.breed = data;
        },
        error: (err) => console.error(err)
      });

      this.catService.getImagesByBreedId(this.breedId).subscribe({
        next: (data) => {
          this.images = data;
          this.loading = false;
        },
        error: (err) => {
          console.error(err);
          this.loading = false;
        }
      });
    }
  }

  nextImage(): void {
    if (this.images.length > 0) {
      this.currentIndex = (this.currentIndex + 1) % this.images.length;
    }
  }

  prevImage(): void {
    if (this.images.length > 0) {
      this.currentIndex = (this.currentIndex - 1 + this.images.length) % this.images.length;
    }
  }

  startAutoPlay(): void {
    this.stopAutoPlay();
    this.intervalId = setInterval(() => {
      this.nextImage();
    }, 1700);
  }

  stopAutoPlay(): void {
    if (this.intervalId) {
      clearInterval(this.intervalId);
    }
  }

  resetAutoPlay(): void {
    this.stopAutoPlay();
    this.startAutoPlay();
  }

  manualNext(): void {
    this.nextImage();
    this.resetAutoPlay();
  }

  manualPrev(): void {
    this.prevImage();
    this.resetAutoPlay();
  }
}
