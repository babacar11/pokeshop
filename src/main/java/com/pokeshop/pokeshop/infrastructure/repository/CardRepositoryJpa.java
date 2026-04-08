package com.pokeshop.pokeshop.infrastructure.repository;

import com.pokeshop.pokeshop.domain.entity.card.Status;
import com.pokeshop.pokeshop.infrastructure.entity.CardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardRepositoryJpa extends JpaRepository<CardEntity, String>  {
    List<CardEntity> findByStatus(Status status);

}
