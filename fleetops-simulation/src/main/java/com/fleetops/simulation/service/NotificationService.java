/* package com.fleetops.simulation.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final SmsService smsService;

    public NotificationService(
            SmsService smsService) {

        this.smsService = smsService;
    }

    public String sendFailureAlert(
            String phoneNumber,
            String truckId,
            String failureType) {

        String message =
                "FleetOps Alert\n" +
                        "Truck: " + truckId + "\n" +
                        "Failure: " + failureType + "\n" +
                        "Action Required Immediately";

        return smsService.sendSms(
                phoneNumber,
                message
        );
    }
} */

package com.fleetops.simulation.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final TelegramService telegramService;

    public NotificationService(
            TelegramService telegramService) {

        this.telegramService = telegramService;
    }

    public String sendFailureAlert(
            String truckId,
            String failureType) {

        String message =
                "🚨 FleetOps Alert\n\n" +
                        "Truck: " + truckId + "\n" +
                        "Failure: " + failureType + "\n\n" +
                        "Action Required Immediately";

        return telegramService.sendMessage(message);
    }
}