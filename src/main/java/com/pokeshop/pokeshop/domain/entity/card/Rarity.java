package com.pokeshop.pokeshop.domain.entity.card;

import com.pokeshop.pokeshop.domain.exception.ObjectValidationFailureException;
import lombok.Getter;

@Getter
public enum Rarity {

    COMMON("Cartes les plus courantes", Symbol.CERCLE),
    UNCOMMON("Cartes intermédiaires", Symbol.DIAMOND),
    RARE("Cartes recherchées", Symbol.STAR),
    RARE_HOLO("Cartes rares avec effet brillant", Symbol.STAR_AND_HOLO),
    ULTRA_RARE("Cartes premium (EX, GX, V, VMAX)", Symbol.DIAMOND),
    SECRET("Cartes dont le numéro dépasse la taille du set", Symbol.SECRET);

    private String desciption;
    private Symbol  raritySymbol;

    Rarity(String desciption, Symbol raritySymbol) {
        this.desciption = desciption;
        this.raritySymbol = raritySymbol;
    }

    public static boolean validate(Rarity rarity) {
      if( rarity != null && Symbol.validate(rarity.getRaritySymbol())
              && rarity.getDesciption() != null
              && !rarity.getDesciption().isEmpty()) return true;
          throw new ObjectValidationFailureException("Fail to validate rarity object");
    }

}
