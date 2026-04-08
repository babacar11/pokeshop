package com.pokeshop.pokeshop.infrastructure.entity;

import com.pokeshop.pokeshop.domain.entity.card.*;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import com.pokeshop.pokeshop.domain.valueobject.Edition;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CardEntity extends BaseEntity {

    @Id
    private String id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Rarity rarity;

    private String edition;

    @Enumerated(EnumType.STRING)
    private PhysicalState physicalState;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Enumerated(EnumType.STRING)
    private PokemonType pokemonType;

    private Boolean isHolographic;

    private String illustration;

    private LocalDateTime creationDate;

}
