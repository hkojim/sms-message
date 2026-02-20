package miyamoto.sms_message.business.dto;

import lombok.*;
import miyamoto.sms_message.infrastructure.enums.MessageStatusEnum;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@EqualsAndHashCode

public class SMSMessageRequestDTO {
    private String phoneNumber;
    private String messageBody;
    private MessageStatusEnum status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
