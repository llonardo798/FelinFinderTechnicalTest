package com.xpertgroup.cat.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CatImage {
    private String id;
    private String url;
    private Integer width;
    private Integer height;
}
