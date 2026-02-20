package miyamoto.sms_message.infrastructure.repository;

import miyamoto.sms_message.infrastructure.entity.SMSMessageEntity;
import miyamoto.sms_message.infrastructure.enums.MessageStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository

public interface SMSMessageRepository extends JpaRepository<SMSMessageEntity, Long> {
    //Verificar nas últimas 24h
    List<SMSMessageEntity> findByStatusAndCreatedAtAfter(MessageStatusEnum status, LocalDateTime dateTime);

}
