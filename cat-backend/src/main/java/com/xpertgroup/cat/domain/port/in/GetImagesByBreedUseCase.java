package com.xpertgroup.cat.domain.port.in;

import com.xpertgroup.cat.domain.model.CatImage;
import java.util.List;

public interface GetImagesByBreedUseCase {
    List<CatImage> getImagesByBreedId(String breedId);
}
