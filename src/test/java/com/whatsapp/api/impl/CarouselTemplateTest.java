package com.whatsapp.api.impl;

import com.whatsapp.api.MockServerUtilsTest;
import com.whatsapp.api.domain.messages.ButtonPayloadParameter;
import com.whatsapp.api.domain.messages.Image;
import com.whatsapp.api.domain.messages.ImageParameter;
import com.whatsapp.api.domain.messages.Language;
import com.whatsapp.api.domain.messages.Message.MessageBuilder;
import com.whatsapp.api.domain.messages.TemplateMessage;
import com.whatsapp.api.domain.messages.TextParameter;
import com.whatsapp.api.domain.messages.type.ButtonSubType;
import com.whatsapp.api.domain.templates.BodyComponent;
import com.whatsapp.api.domain.templates.ButtonComponent;
import com.whatsapp.api.domain.templates.CarouselCard;
import com.whatsapp.api.domain.templates.CarouselComponent;
import com.whatsapp.api.domain.templates.Example;
import com.whatsapp.api.domain.templates.HeaderComponent;
import com.whatsapp.api.domain.templates.MessageTemplate;
import com.whatsapp.api.domain.templates.QuickReplyButton;
import com.whatsapp.api.domain.templates.UrlButton;
import com.whatsapp.api.domain.templates.type.Category;
import com.whatsapp.api.domain.templates.type.ComponentType;
import com.whatsapp.api.domain.templates.type.HeaderFormat;
import com.whatsapp.api.domain.templates.type.LanguageType;
import mockwebserver3.MockResponse;
import org.json.JSONException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

import static com.whatsapp.api.configuration.WhatsappApiConfig.getApiVersion;

/**
 * Media-card carousel templates: reading one back from Meta, creating one, and sending one.
 * {@code retTemplateCarousel.json} is what Meta returned for a real two-card template on 5 Dec 2026,
 * with the media links and paging cursors shortened.
 */
class CarouselTemplateTest extends MockServerUtilsTest {

    private static final String WABA_ID = "57856727575875757";
    private static final String PHONE_NUMBER_ID = "411001010101010";
    private static final String TO = "a_phone_number_to_test";

    @Test
    void aFetchedCarouselTemplateKeepsItsCards() throws IOException, URISyntaxException {
        mockWebServer.enqueue(new MockResponse().newBuilder().code(200).body(fromResource("/retTemplateCarousel.json")).build());

        var template = whatsappBusinessManagementApi.retrieveTemplates(WABA_ID, "baat_carousel_test").data().get(0);

        Assertions.assertEquals(2, template.components().size());
        Assertions.assertEquals(ComponentType.BODY, template.components().get(0).getType());
        var carousel = Assertions.assertInstanceOf(CarouselComponent.class, template.components().get(1));
        Assertions.assertEquals(ComponentType.CAROUSEL, carousel.getType());
        Assertions.assertEquals(2, carousel.getCards().size());

        var secondCard = carousel.getCards().get(1).getComponents();
        var header = Assertions.assertInstanceOf(HeaderComponent.class, secondCard.get(0));
        Assertions.assertEquals(HeaderFormat.IMAGE, header.getFormat());
        Assertions.assertEquals(List.of("https://scontent.whatsapp.net/v/t61.29466-34/card2.jpg?ccb=1-7"),
                header.getExample().getHeaderHandle());
        Assertions.assertEquals("Second pick of the week.",
                Assertions.assertInstanceOf(BodyComponent.class, secondCard.get(1)).getText());
        var buttons = Assertions.assertInstanceOf(ButtonComponent.class, secondCard.get(2)).getButtons();
        Assertions.assertInstanceOf(QuickReplyButton.class, buttons.get(0));
        Assertions.assertEquals("Tell me more", buttons.get(0).getText());
        Assertions.assertEquals("https://www.baat.ai/", Assertions.assertInstanceOf(UrlButton.class, buttons.get(1)).getUrl());
    }

    @Test
    void aCarouselTemplateIsCreatedWithItsCards() throws IOException, URISyntaxException, InterruptedException, JSONException {
        mockWebServer.enqueue(new MockResponse().newBuilder().code(200)
                .body("{\"id\":\"1470105974517776\",\"status\":\"PENDING\",\"category\":\"MARKETING\"}").build());

        var template = new MessageTemplate()//
                .setName("baat_carousel_test")//
                .setCategory(Category.MARKETING)//
                .setLanguage(LanguageType.EN)//
                .addComponent(new BodyComponent()//
                        .setText("Hi {{1}}, here are two picks for you this week.")//
                        .setExample(new Example().addBodyTextExamples("Amit")))//
                .addComponent(new CarouselComponent()//
                        .addCard(templateCard("First pick of the week.", "4::aW1hZ2UvanBlZw==:handle1"))//
                        .addCard(templateCard("Second pick of the week.", "4::aW1hZ2UvanBlZw==:handle2")));

        whatsappBusinessManagementApi.createMessageTemplate(WABA_ID, template);

        var request = mockWebServer.takeRequest();
        Assertions.assertEquals("/" + getApiVersion().getValue() + "/" + WABA_ID + "/message_templates", request.getPath());
        JSONAssert.assertEquals(fromResource("/expected/template/expectedTemplateCarousel.json"),
                request.getBody().readUtf8(), JSONCompareMode.STRICT);
    }

    @Test
    void aCarouselTemplateIsSentWithEachCardsMediaAndButtons() throws IOException, URISyntaxException, InterruptedException, JSONException {
        mockWebServer.enqueue(new MockResponse().newBuilder().code(200)
                .body("{\"messaging_product\":\"whatsapp\",\"contacts\":[{\"input\":\"48XXXXXXXXX\",\"wa_id\":\"48XXXXXXXXX\"}],\"messages\":[{\"id\":\"wamid.gBGGSFcCNEOPAgkO_KJ55r4w_ww\"}]}")
                .build());

        var templateMessage = new TemplateMessage()//
                .setLanguage(new Language(LanguageType.EN))//
                .setName("baat_carousel_test")//
                .addComponent(new com.whatsapp.api.domain.messages.BodyComponent()//
                        .addParameter(new TextParameter("Amit")))//
                .addComponent(new com.whatsapp.api.domain.messages.CarouselComponent()//
                        .addCard(sentCard(0, "https://example.com/card1.jpg", "card-0-more"))//
                        .addCard(sentCard(1, "https://example.com/card2.jpg", "card-1-more")));

        whatsappBusinessCloudApi.sendMessage(PHONE_NUMBER_ID, MessageBuilder.builder().setTo(TO).buildTemplateMessage(templateMessage));

        var request = mockWebServer.takeRequest();
        Assertions.assertEquals("/" + getApiVersion().getValue() + "/" + PHONE_NUMBER_ID + "/messages", request.getPath());
        JSONAssert.assertEquals(fromResource("/expected/message/expectedMessageCarousel.json"),
                request.getBody().readUtf8(), JSONCompareMode.STRICT);
    }

    private static CarouselCard templateCard(String text, String sampleMediaHandle) {
        return new CarouselCard()//
                .addComponent(new HeaderComponent()//
                        .setFormat(HeaderFormat.IMAGE)//
                        .setExample(new Example().addHeaderHandleExamples(sampleMediaHandle)))//
                .addComponent(new BodyComponent().setText(text))//
                .addComponent(new ButtonComponent()//
                        .addButton(new QuickReplyButton("Tell me more"))//
                        .addButton(new UrlButton("Open website").setUrl("https://www.baat.ai/")));
    }

    private static com.whatsapp.api.domain.messages.CarouselCard sentCard(int index, String imageLink, String payload) {
        return new com.whatsapp.api.domain.messages.CarouselCard(index)//
                .addComponent(new com.whatsapp.api.domain.messages.HeaderComponent()//
                        .addParameter(new ImageParameter(new Image().setLink(imageLink))))//
                .addComponent(new com.whatsapp.api.domain.messages.ButtonComponent(0, ButtonSubType.QUICK_REPLY)//
                        .addParameter(new ButtonPayloadParameter(payload)));
    }
}
