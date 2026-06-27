package co.istad.nich.elearning.exception;

public record FiledErrorResponse(
        String filed,
        String reason
) {
}
