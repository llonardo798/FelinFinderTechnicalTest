package com.xpertgroup.cat.domain.port.in;

import com.xpertgroup.cat.domain.model.Breed;
import java.util.List;
import java.util.Optional;

public interface GetBreedsUseCase {
    List<Breed> getAllBreeds(int limit, int page);
    List<Breed> getAllBreeds(); // Nuevo método sin paginación
    Optional<Breed> getBreedById(String id);
}
