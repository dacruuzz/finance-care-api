package br.com.financecare.infra.shared.pagination;

import java.util.List;

public record PageDTO<T>(
        int page,
        int pageSize,
        int totalPages,
        Long totalElements,
        List<T> content
) { }
