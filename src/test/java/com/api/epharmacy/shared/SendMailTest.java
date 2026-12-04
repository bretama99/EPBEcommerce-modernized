package com.api.epharmacy.shared;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SendMailTest {

    @Test
    void shouldNotSendEmailWhenDisabled() throws Exception {
        SendMail sendMail = new SendMail();

        ReflectionTestUtils.setField(
            sendMail, "mailEnabled", false
        );

        assertEquals("Mail Disabled", sendMail.sendMail(null));
    }
}