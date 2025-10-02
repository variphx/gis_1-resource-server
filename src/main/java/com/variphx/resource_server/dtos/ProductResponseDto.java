package com.variphx.resource_server.dtos;

import java.util.Date;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Builder
@ToString
@Getter
@AllArgsConstructor
public class ProductResponseDto {
    private final Long id;
    private final String name;
    private final Date createdAt;
    private final Map<String, Double> prices;
}