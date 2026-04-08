
package com.pokeshop.pokeshop.domain.entity.card;

import com.pokeshop.pokeshop.domain.exception.ObjectValidationFailureException;
import lombok.Getter;

@Getter
public enum PhysicalState {
    MINT("Parfait état, jamais jouée, coins intacts"),
    NEAR_MINT("Quasi parfait, usure minimale à peine visible"),
    EXCELLENT("Légère usure visible sur les bords"),
    PLAYED("Usure notable, traces de jeu, mais carte lisible"),
    DAMAGED("Dommages significatifs (pliures, déchirures, taches)");

    private String description;

    PhysicalState(String description) {
        this.description = description;
    }

    public static boolean validate(PhysicalState physicalState) {
        if(physicalState != null && physicalState.description != null && !physicalState.description.isEmpty()) return true;
            throw new ObjectValidationFailureException("Fail to validate physical state object");
    }
}
