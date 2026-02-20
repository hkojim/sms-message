package miyamoto.sms_message.business.mapper;

import miyamoto.sms_message.business.dto.SMSMessageRequestDTO;
import miyamoto.sms_message.business.dto.SMSMessageResponseDTO;
import miyamoto.sms_message.infrastructure.entity.SMSMessageEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface SMSMapper {
    SMSMessageResponseDTO paraSMSMessageResponseDTO(SMSMessageEntity smsMessageEntity);

    SMSMessageEntity paraSMSMessageEntity(SMSMessageRequestDTO smsMessageRequestDTO);
}
