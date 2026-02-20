package miyamoto.sms_message.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import miyamoto.sms_message.business.dto.SMSMessageRequestDTO;
import miyamoto.sms_message.business.dto.SMSMessageResponseDTO;
import miyamoto.sms_message.business.service.SMSMessageService;
import miyamoto.sms_message.infrastructure.enums.MessageStatusEnum;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comunicacao")
@RequiredArgsConstructor
@Tag(name = "SMS Message", description = "Endpoints para gerenciamento e envio de mensagens SMS")
public class SMSMessageController {

    private final SMSMessageService smsMessageService;

    //POST
    @PostMapping("/sms")
    @Operation(summary = "Salva e envia uma nova mensagem", description = "Persiste a mensagem no banco e inicia o fluxo de envio.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Mensagem criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de requisição inválidos")
    })
    public ResponseEntity<SMSMessageResponseDTO> criarMensagem(@RequestBody @Valid SMSMessageRequestDTO request) {
        SMSMessageResponseDTO response = smsMessageService.salvarMensagem(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    //GET
    @GetMapping("/relatorio")
    @Operation(summary = "Busca relatório das últimas 24h", description = "Filtra mensagens pelo status nas últimas 24 horas.")
    public ResponseEntity<List<SMSMessageResponseDTO>> buscarRelatorio(
            @Parameter(description = "Status da mensagem (PENDENTE, ENVIADO, FALHA)")
            @RequestParam MessageStatusEnum status) {

        List<SMSMessageResponseDTO> mensagens = smsMessageService.buscarRelatorioUltimas24Horas(status);

        if (mensagens.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(mensagens);
    }

    //PATCH
    @PatchMapping("/{id}/status")
    @Operation(summary = "Atualiza o status de uma mensagem", description = "Atualiza apenas o status de um SMS existente pelo ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Mensagem não encontrada")
    })
    public ResponseEntity<SMSMessageResponseDTO> atualizarStatus(
            @PathVariable Long id,
            @RequestParam MessageStatusEnum novoStatus) {

        SMSMessageResponseDTO response = smsMessageService.atualizarStatus(id, novoStatus);
        return ResponseEntity.ok(response);
    }
}
