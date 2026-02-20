package miyamoto.sms_message.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;
import miyamoto.sms_message.infrastructure.enums.MessageStatusEnum;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "message")
@Builder

public class SMSMessageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "phoneNumber", nullable = false, unique = true)
    private String phoneNumber;

    @Column(name = "messageBody", nullable = false)
    private String messageBody;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private MessageStatusEnum status;

    @Column(name = "createdAt", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updatedAt")
    private LocalDateTime updatedAt;

}
