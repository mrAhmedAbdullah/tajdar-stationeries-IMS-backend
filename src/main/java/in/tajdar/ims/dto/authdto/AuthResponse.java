package in.tajdar.ims.dto.authdto;
public record AuthResponse(
        String token,
        String username,
        String role
) {}

