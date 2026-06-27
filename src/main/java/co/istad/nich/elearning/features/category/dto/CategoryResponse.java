package co.istad.nich.elearning.features.category.dto;

public record CategoryResponse(
        Integer id,
        String name,
        Boolean isDeleted
) {
}
