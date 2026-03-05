package co.istad.polin.account_service.application.dto.freezeAccount;

public record FreezeAccountRequest(
        String reason,
        String requestBy
) {
}
