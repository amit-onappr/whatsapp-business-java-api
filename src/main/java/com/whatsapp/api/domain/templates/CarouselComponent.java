package com.whatsapp.api.domain.templates;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.whatsapp.api.domain.templates.type.ComponentType;

import java.util.ArrayList;
import java.util.List;

/**
 * The carousel of a media-card carousel template: 2 to 10 cards that the customer scrolls sideways.
 * It sits beside the template's main {@link BodyComponent}. Every card must have the same components.
 *
 * @see <a href="https://developers.facebook.com/docs/whatsapp/business-management-api/message-templates/media-card-carousel-templates">Media card carousel templates</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CarouselComponent extends Component<CarouselComponent> {

    @JsonProperty("cards")
    private List<CarouselCard> cards;

    /**
     * Instantiates a new Carousel component.
     */
    public CarouselComponent() {
        super(ComponentType.CAROUSEL);
    }

    /**
     * Gets cards.
     *
     * @return the cards, in the order they are shown
     */
    public List<CarouselCard> getCards() {
        return cards;
    }

    /**
     * Sets cards.
     *
     * @param cards the cards, in the order they are shown
     * @return this component
     */
    public CarouselComponent setCards(List<CarouselCard> cards) {
        this.cards = cards;
        return this;
    }

    /**
     * Adds a card after the ones already there.
     *
     * @param card the card
     * @return this component
     */
    public CarouselComponent addCard(CarouselCard card) {
        if (this.cards == null) this.cards = new ArrayList<>();
        this.cards.add(card);
        return this;
    }
}
