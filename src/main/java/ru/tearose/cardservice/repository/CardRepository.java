package ru.tearose.cardservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.tearose.cardservice.model.entity.Card;

import java.util.List;
import java.util.UUID;

public interface CardRepository extends JpaRepository<Card, UUID> {

    List<Card> findAllByUserId(UUID userId);

    Page<Card> findByUserId(UUID userId, Pageable pageable);
}
