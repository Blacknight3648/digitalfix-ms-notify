package df.digitalfix.ms.notify.controller;

import df.digitalfix.ms.notify.dto.EmailNotificationDTO;
import df.digitalfix.ms.notify.service.EmailService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Canal público para el envío de comprobantes y detalles de visita desde el portal de clientes.
 */
@Slf4j
@RestController
@Tag(name = "Notificaciones públicas", description = "Envío SMTP de órdenes de compra y detalle de visita")
@RequestMapping("/api/v1/public/notificaciones")
@RequiredArgsConstructor
public class PublicNotificacionController {

    private final EmailService emailService;

    @PostMapping("/email")
    public ResponseEntity<Map<String, String>> enviarComprobante(@Valid @RequestBody EmailNotificationDTO dto) {
        log.info("[PUBLIC-EMAIL] Orden #: {} | Destinatario: {}", dto.getWorkOrderId(), dto.getEmailTo());
        emailService.sendHtmlEmail(dto);
        return ResponseEntity.ok(Map.of(
                "status", "ENVIADO",
                "emailTo", dto.getEmailTo()
        ));
    }
}

