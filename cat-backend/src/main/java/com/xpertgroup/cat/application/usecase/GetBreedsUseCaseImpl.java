package com.xpertgroup.cat.application.usecase;

import com.xpertgroup.cat.domain.model.Breed;
import com.xpertgroup.cat.domain.port.in.GetBreedsUseCase;
import com.xpertgroup.cat.domain.port.out.CatRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetBreedsUseCaseImpl implements GetBreedsUseCase {

    private final CatRepositoryPort catRepositoryPort;

    @Override
    public List<Breed> getAllBreeds(int limit, int page) {
        return catRepositoryPort.findAllBreeds(limit, page);
    }

    @Override
    public List<Breed> getAllBreeds() {
        return catRepositoryPort.findAllBreeds();
    }

    @Override
    public Optional<Breed> getBreedById(String id) {
        return catRepositoryPort.findBreedById(id);
    }
}
