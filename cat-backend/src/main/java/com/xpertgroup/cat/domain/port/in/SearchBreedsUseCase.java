package com.xpertgroup.cat.domain.port.in;

import com.xpertgroup.cat.domain.model.Breed;
import java.util.List;

public interface SearchBreedsUseCase {
    List<Breed> search(String query);
}
