package co.istad.polin.common.domain.valueobject.dto;

import lombok.Builder;

@Builder
public record PageResponse(
        Object data,
        Integer pageNumber,
        Integer pageSize,
        Integer totalPage,
        Integer totalRecord,
        Long totalElement
) {
}
