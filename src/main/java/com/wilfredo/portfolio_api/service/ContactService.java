package com.wilfredo.portfolio_api.service;

import com.wilfredo.portfolio_api.dto.ContactRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.util.HtmlUtils;

@Service
public class ContactService {

    private static final Logger log =
            LoggerFactory.getLogger(ContactService.class);

    private final EmailService emailService;
    private final String recipientEmail;

    public ContactService(
            EmailService emailService,
            @Value("${app.contact.recipient}") String recipientEmail) {

        this.emailService = emailService;
        this.recipientEmail = recipientEmail;
    }

    public void processContact(ContactRequest request) {

        log.info(
                "Nuevo mensaje de contacto recibido de: {}",
                request.name()
        );

        String emailSubject = "Nuevo mensaje desde tu portafolio";

        String body = buildContactHtml(request);

        emailService.sendEmail(recipientEmail, emailSubject, body);
    }

    private String buildContactHtml(ContactRequest request) {

        String name = HtmlUtils.htmlEscape(request.name());
        String email = HtmlUtils.htmlEscape(request.email());
        String subject = HtmlUtils.htmlEscape(request.subject());

        String message = HtmlUtils.htmlEscape(request.message())
                .replace("\r\n", "<br>")
                .replace("\n", "<br>")
                .replace("\r", "<br>");

        return """
            <div style="margin:0; padding:28px 14px; background-color:#101923;
                        font-family:'Roboto Mono','Fira Code',Menlo,Consolas,'Courier New',monospace;">
                <table width="100%%" cellpadding="0" cellspacing="0" role="presentation"
                       style="max-width:680px; margin:0 auto; border:1px solid #34465d;
                              background-color:#182434;">
                    <tr>
                        <td style="padding:26px 26px 24px;">
                            <table width="100%%" cellpadding="0" cellspacing="0" role="presentation">
                                <tr>
                                    <td style="color:#55c8ff; font-size:13px; font-weight:bold;
                                               letter-spacing:4px; text-transform:uppercase;">
                                        01 · Nuevo contacto
                                    </td>
                                    <td align="right" style="color:#9eacbd; font-size:13px;">
                                        PORTAFOLIO
                                    </td>
                                </tr>
                            </table>
                            <h1 style="margin:26px 0 10px; color:#f1f3f5; font-size:28px;
                                       font-weight:600; line-height:1.3;">
                                Alguien quiere hablar contigo
                            </h1>
                            <p style="margin:0; color:#cbd4e0; font-size:14px;
                                      line-height:1.7;">
                                Recibiste un mensaje a través del formulario de tu portafolio.
                            </p>
                        </td>
                    </tr>
                    <tr>
                        <td style="padding:0 26px 28px;">
                            <table width="100%%" cellpadding="0" cellspacing="0" role="presentation"
                                   style="background-color:#111b28; border-left:3px solid #55c8ff;">
                                <tr>
                                    <td style="padding:16px 18px;">
                                        <div style="margin-bottom:7px; color:#9eacbd; font-size:11px;
                                                    letter-spacing:2px; text-transform:uppercase;">De</div>
                                        <div style="color:#f1f3f5; font-size:17px; font-weight:bold;
                                                    line-height:1.5; overflow-wrap:break-word;">%s</div>
                                        <div style="margin-top:3px; color:#55c8ff; font-size:13px;
                                                    line-height:1.5; overflow-wrap:break-word;">%s</div>
                                    </td>
                                </tr>
                            </table>
                            <div style="margin-top:26px; color:#55c8ff; font-size:11px;
                                        font-weight:bold; letter-spacing:3px; text-transform:uppercase;">
                                Asunto
                            </div>
                            <h2 style="margin:8px 0 24px; color:#f1f3f5; font-size:19px;
                                       font-weight:600; line-height:1.5; overflow-wrap:break-word;">
                                %s
                            </h2>
                            <div style="margin-bottom:10px; color:#9eacbd; font-size:11px;
                                        font-weight:bold; letter-spacing:3px; text-transform:uppercase;">
                                Mensaje
                            </div>
                            <table width="100%%" cellpadding="0" cellspacing="0" role="presentation"
                                   style="border-top:1px solid #34465d; border-bottom:1px solid #34465d;">
                                <tr>
                                    <td style="padding:18px 4px; color:#d5dce6; font-size:14px;
                                               line-height:1.9; overflow-wrap:break-word;
                                               word-break:break-word;">
                                        %s
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td style="padding:16px 26px; border-top:1px solid #34465d;
                                   color:#9eacbd; font-size:11px; text-align:center;">
                            Mensaje enviado desde tu portafolio · Contacto
                        </td>
                    </tr>
                </table>
            </div>
            """.formatted(name, email, subject, message);
    }
}
