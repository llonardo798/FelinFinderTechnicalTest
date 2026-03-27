package com.xpertgroup.cat.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Breed {
    private String id;
    private String name;
    private String description;
    private String origin;
    private String temperament;
    private String lifeSpan;
    private String wikipediaUrl;
}
