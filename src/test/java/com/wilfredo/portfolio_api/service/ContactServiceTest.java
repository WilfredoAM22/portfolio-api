package com.wilfredo.portfolio_api.service;

import com.wilfredo.portfolio_api.dto.ContactRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ContactServiceTest {

    @Test
    void processContactBuildsTheRedesignedEmailAndEscapesUserInput() {
        String[] sentBody = new String[1];
        EmailService emailService = (to, subject, body) -> sentBody[0] = body;
        ContactService contactService = new ContactService(emailService, "owner@example.com");
        ContactRequest request = new ContactRequest(
                "<script>Alex</script>",
                "alex@example.com",
                "Propuesta web",
                "Hola <b>Wilfredo</b>\n¿Conversamos?"
        );

        contactService.processContact(request);

        assertTrue(sentBody[0].contains("01 · Nuevo contacto"));
        assertTrue(sentBody[0].contains("#182434"));
        assertTrue(sentBody[0].contains("Alguien quiere hablar contigo"));
        assertTrue(sentBody[0].contains(">De</div>"));
        assertTrue(sentBody[0].contains("Asunto"));
        assertTrue(sentBody[0].contains("Mensaje"));
        assertFalse(sentBody[0].contains("contact-form"));
        assertFalse(sentBody[0].contains("min-height:22px"));
        assertTrue(sentBody[0].contains("&lt;script&gt;Alex&lt;/script&gt;"));
        assertTrue(sentBody[0].contains("Hola &lt;b&gt;Wilfredo&lt;/b&gt;<br>"));
        assertFalse(sentBody[0].contains("<script>"));
    }
}
