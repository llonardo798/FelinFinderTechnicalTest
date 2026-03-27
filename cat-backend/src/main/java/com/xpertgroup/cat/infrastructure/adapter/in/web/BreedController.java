package com.xpertgroup.cat.infrastructure.adapter.in.web;

import com.xpertgroup.cat.domain.model.Breed;
import com.xpertgroup.cat.domain.model.CatImage;
import com.xpertgroup.cat.domain.port.in.GetBreedsUseCase;
import com.xpertgroup.cat.domain.port.in.GetImagesByBreedUseCase;
import com.xpertgroup.cat.domain.port.in.SearchBreedsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/breeds")
@RequiredArgsConstructor
public class BreedController {

    private final GetBreedsUseCase getBreedsUseCase;
    private final SearchBreedsUseCase searchBreedsUseCase;
    private final GetImagesByBreedUseCase getImagesByBreedUseCase;

    @GetMapping()
    public ResponseEntity<List<Breed>> getAllBreeds(
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(getBreedsUseCase.getAllBreeds(limit, page));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Breed>> getAllBreedsWithoutPagination() {
        return ResponseEntity.ok(getBreedsUseCase.getAllBreeds());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Breed> getBreedById(@PathVariable String id) {
        return getBreedsUseCase.getBreedById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Breed>> searchBreeds(@RequestParam String query) {
        return ResponseEntity.ok(searchBreedsUseCase.search(query));
    }

    @GetMapping("/imagesbybreedid")
    public ResponseEntity<List<CatImage>> getImagesByBreedId(@RequestParam("breed_id") String breedId) {
        return ResponseEntity.ok(getImagesByBreedUseCase.getImagesByBreedId(breedId));
    }
}
