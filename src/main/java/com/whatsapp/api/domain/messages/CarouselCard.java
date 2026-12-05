package com.whatsapp.api.domain.messages;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * What one card of a {@link CarouselComponent} is sent with: a {@link HeaderComponent} carrying the
 * card's image or video, and the {@link BodyComponent} and {@link ButtonComponent} parameters the
 * card's template text needs.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CarouselCard {

    @JsonProperty("card_index")
    private int cardIndex;

    @JsonProperty("components")
    private List<Component<?>> components;

    /**
     * Instantiates a new Carousel card.
     */
    public CarouselCard() {
    }

    /**
     * Instantiates a new Carousel card.
     *
     * @param cardIndex the card's place in the carousel, counted from 0
     */
    public CarouselCard(int cardIndex) {
        this.cardIndex = cardIndex;
    }

    /**
     * Gets card index.
     *
     * @return the card's place in the carousel, counted from 0
     */
    public int getCardIndex() {
        return cardIndex;
    }

    /**
     * Sets card index.
     *
     * @param cardIndex the card's place in the carousel, counted from 0
     * @return this card
     */
    public CarouselCard setCardIndex(int cardIndex) {
        this.cardIndex = cardIndex;
        return this;
    }

    /**
     * Gets components.
     *
     * @return the card's components
     */
    public List<Component<?>> getComponents() {
        return components;
    }

    /**
     * Sets components.
     *
     * @param components the card's components
     * @return this card
     */
    public CarouselCard setComponents(List<Component<?>> components) {
        this.components = components;
        return this;
    }

    /**
     * Adds a component to the card.
     *
     * @param component the component
     * @return this card
     */
    public CarouselCard addComponent(Component<?> component) {
        if (this.components == null) this.components = new ArrayList<>();
        this.components.add(component);
        return this;
    }
}
