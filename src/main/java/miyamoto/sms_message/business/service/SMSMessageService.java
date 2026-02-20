package miyamoto.sms_message.business.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import miyamoto.sms_message.business.dto.SMSMessageRequestDTO;
import miyamoto.sms_message.business.dto.SMSMessageResponseDTO;
import miyamoto.sms_message.business.mapper.SMSMapper;

import miyamoto.sms_message.infrastructure.entity.SMSMessageEntity;
import miyamoto.sms_message.infrastructure.enums.MessageStatusEnum;
import miyamoto.sms_message.infrastructure.repository.SMSMessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class SMSMessageService {

    private final SMSMessageRepository smsMessageRepository;
    private final SMSMapper smsMapper;


     //Salva uma nova mensagem SMS no PostgreSQL.
     //@RequestBody smsDTO Objeto validado vindo do Controller
     // @return SmsMessage salva com ID gerado pelo banco

    public SMSMessageResponseDTO salvarMensagem(SMSMessageRequestDTO smsDTO) {
        // Regra de Negócio: Se a data não for enviada, assume o "agora"
        if (smsDTO.getCreatedAt() == null) {
            smsDTO.setCreatedAt(LocalDateTime.now());
        }

        // Aqui você poderia inserir a chamada para o SDK de SMS real Twilio
        // Se o envio falhar, você dispararia uma exceção aqui e o banco faria Rollback
        // Neste caso vou fazer uma classe separa Twilio enviando sms e whatsapp

        // 2. Conversão: DTO -> Entidade via MapStruct
        SMSMessageEntity entidade = smsMapper.paraSMSMessageEntity(smsDTO);

        // Define status inicial se necessário
        if (entidade.getStatus() == null) {
            entidade.setStatus(MessageStatusEnum.ENVIADO);
        }

        // 3. Persistência
        SMSMessageEntity entidadeSalva = smsMessageRepository.save(entidade);

        // 4. Retorno: Entidade -> DTO
        return smsMapper.paraSMSMessageResponseDTO(entidadeSalva);
    }


     //Busca mensagens por status nas últimas 24 horas.
    public List<SMSMessageResponseDTO> buscarRelatorioUltimas24Horas(MessageStatusEnum status) {
        LocalDateTime vinteQuatroHorasAtras = LocalDateTime.now().minusHours(24);

        return smsMessageRepository.findByStatusAndCreatedAtAfter(status, vinteQuatroHorasAtras)
                .stream()
                .map(smsMapper::paraSMSMessageResponseDTO)
                .collect(Collectors.toList());
    }


    //Atualiza apenas o status de uma mensagem existente.
    public SMSMessageResponseDTO atualizarStatus(Long id, MessageStatusEnum novoStatus) {
        SMSMessageEntity entidade = smsMessageRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Mensagem com ID " + id + " não encontrada."));

        entidade.setStatus(novoStatus);
        entidade.setUpdatedAt(LocalDateTime.now());

        return smsMapper.paraSMSMessageResponseDTO(smsMessageRepository.save(entidade));
    }
}

