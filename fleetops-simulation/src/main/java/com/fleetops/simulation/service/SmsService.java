package com.fleetops.simulation.service;

import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    @Value("${twilio.sms.from}")
    private String fromNumber;

    public String sendSms(String to, String messageText) {

        try {

            Message message = Message.creator(
                    new PhoneNumber(to),
                    new PhoneNumber(fromNumber),
                    messageText
            ).create();

            System.out.println("SMS SENT");
            System.out.println("SID: " + message.getSid());

            return "SMS Sent Successfully";

        } catch (ApiException e) {

            System.out.println("TWILIO ERROR");
            System.out.println("Code: " + e.getCode());
            System.out.println("Message: " + e.getMessage());

            return "Twilio Error: " + e.getMessage();

        } catch (Exception e) {

            e.printStackTrace();
            return "General Error: " + e.getMessage();
        }
    }
}