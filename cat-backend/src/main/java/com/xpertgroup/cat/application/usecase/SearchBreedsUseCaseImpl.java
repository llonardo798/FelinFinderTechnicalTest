package com.xpertgroup.cat.application.usecase;

import com.xpertgroup.cat.domain.model.Breed;
import com.xpertgroup.cat.domain.port.in.SearchBreedsUseCase;
import com.xpertgroup.cat.domain.port.out.CatRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchBreedsUseCaseImpl implements SearchBreedsUseCase {

    private final CatRepositoryPort catRepositoryPort;

    @Override
    public List<Breed> search(String query) {
        return catRepositoryPort.searchBreeds(query);
    }
}
