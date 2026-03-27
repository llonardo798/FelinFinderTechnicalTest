package com.xpertgroup.cat.application.usecase;

import com.xpertgroup.cat.domain.model.CatImage;
import com.xpertgroup.cat.domain.port.in.GetImagesByBreedUseCase;
import com.xpertgroup.cat.domain.port.out.CatRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetImagesByBreedUseCaseImpl implements GetImagesByBreedUseCase {

    private final CatRepositoryPort catRepositoryPort;

    @Override
    public List<CatImage> getImagesByBreedId(String breedId) {
        return catRepositoryPort.findImagesByBreedId(breedId);
    }
}
