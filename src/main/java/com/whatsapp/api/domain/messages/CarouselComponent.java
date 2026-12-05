package com.whatsapp.api.domain.messages;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.whatsapp.api.domain.messages.type.ComponentType;

import java.util.ArrayList;
import java.util.List;

/**
 * The cards to send with a carousel template. A send must carry as many cards as the template was
 * created with. The carousel has no parameters of its own; each {@link CarouselCard} has them.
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
     * @return the cards
     */
    public List<CarouselCard> getCards() {
        return cards;
    }

    /**
     * Sets cards.
     *
     * @param cards the cards
     * @return this component
     */
    public CarouselComponent setCards(List<CarouselCard> cards) {
        this.cards = cards;
        return this;
    }

    /**
     * Adds a card.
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
