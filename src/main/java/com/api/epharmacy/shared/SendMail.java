package com.api.epharmacy.shared;

import java.io.IOException;
import java.util.Date;
import java.util.Properties;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Multipart;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.api.epharmacy.ui.model.request.SendEmailRequestModel;

@Component
public class SendMail {

	@Value("${gmail.Username}")
    private String username;
	
	@Value("${gmail.Password}")
    private String password;

    @Value("${mail.HostDomain:localhost}")
    private String hostDomain;

    @Value("${mail.smtp.port:587}")
    private String smtpPort;

    @Value("${mail.enabled:false}")
    private boolean mailEnabled;
	
	/*
	 * @Value("${mail.HostDomain}") private String hostDomain;
	 */
	
	public String sendMail(SendEmailRequestModel sendMail) throws AddressException, MessagingException, IOException {
		
		if (!mailEnabled) {
            return "Mail Disabled";
        }

        String returnValue = "";
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", hostDomain);
		props.put("mail.smtp.port", smtpPort);
		
		Session session = Session.getInstance(props, 
		 new jakarta.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, password);
			}
		});
		
		try {
			Message msg = new MimeMessage(session);
			msg.setFrom(new InternetAddress(username, false));
			
			msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(sendMail.getToAddress()));
			msg.setSubject(sendMail.getSubject());
			msg.setContent(sendMail.getBody(),"text/html");
			msg.setSentDate(new Date());
			
			MimeBodyPart messaBodyPart = new MimeBodyPart();
			messaBodyPart.setContent(sendMail.getBody(), "text/html");
			
			Multipart multipart = new MimeMultipart();
			multipart.addBodyPart(messaBodyPart);
			MimeBodyPart attachment = new MimeBodyPart();
			
			
			/*TO SEND ATTACHEMENT
			 * 
			 * attachment.attachFile("C:\\epharmacy\\logo.jpg");
			 * multipart.addBodyPart(attachment); msg.setContent(multipart);
			 */
			
			// Send the email			
			Transport.send(msg);
			returnValue = "Mail Sent";
			
		}catch (MessagingException  e) {
			returnValue = "Mail Not Sent";
		}
		
		return returnValue;
	}
}
