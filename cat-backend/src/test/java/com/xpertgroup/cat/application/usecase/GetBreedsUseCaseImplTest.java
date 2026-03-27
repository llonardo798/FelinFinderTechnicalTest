package com.xpertgroup.cat.application.usecase;

import com.xpertgroup.cat.domain.model.Breed;
import com.xpertgroup.cat.domain.port.out.CatRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GetBreedsUseCaseImplTest {

    @Mock
    private CatRepositoryPort catRepositoryPort;

    @InjectMocks
    private GetBreedsUseCaseImpl getBreedsUseCase;

    private Breed breed;

    @BeforeEach
    void setUp() {
        breed = Breed.builder()
                .id("abys")
                .name("Abyssinian")
                .build();
    }

    @Test
    void getAllBreeds_ShouldReturnList() {
        when(catRepositoryPort.findAllBreeds()).thenReturn(Arrays.asList(breed));

        List<Breed> result = getBreedsUseCase.getAllBreeds();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Abyssinian", result.get(0).getName());
        verify(catRepositoryPort, times(1)).findAllBreeds();
    }

    @Test
    void getBreedById_ShouldReturnBreed() {
        when(catRepositoryPort.findBreedById("abys")).thenReturn(Optional.of(breed));

        Optional<Breed> result = getBreedsUseCase.getBreedById("abys");

        assertTrue(result.isPresent());
        assertEquals("Abyssinian", result.get().getName());
        verify(catRepositoryPort, times(1)).findBreedById("abys");
    }
}
