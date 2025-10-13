package ru.tearose.cardservice.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.dialect.PostgreSQLEnumJdbcType;
import ru.tearose.cardservice.model.enums.CardStatus;
import ru.tearose.cardservice.model.enums.CardType;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
@ToString
@Entity
@Table(name = "card")
public class Card {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "encrypt_card_number", nullable = false)
    private String encryptCardNumber;

    @Column(name = "encrypt_cvv", nullable = false)
    private String encryptCvv;

    @Column(name = "expiry_month", nullable = false)
    private Integer expiryMonth;

    @Column(name = "expiry_year", nullable = false)
    private Integer expiryYear;

    @Enumerated(EnumType.STRING)
    @Column(name = "card_type", columnDefinition = "card_type")
    @JdbcType(PostgreSQLEnumJdbcType.class)
    private CardType cardType;

    @Enumerated(EnumType.STRING)
    @Column(name = "card_status", columnDefinition = "card_status")
    @JdbcType(PostgreSQLEnumJdbcType.class)
    private CardStatus cardStatus;

    @Column(name = "cardholder_name")
    private String cardholderName;

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
