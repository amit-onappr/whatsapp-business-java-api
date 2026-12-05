package com.whatsapp.api.domain.templates;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * One card of a {@link CarouselComponent}: a {@link HeaderComponent} with an image or a video, an
 * optional {@link BodyComponent}, and a {@link ButtonComponent} with up to two buttons.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CarouselCard {

    @JsonProperty("components")
    private List<Component<?>> components;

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
