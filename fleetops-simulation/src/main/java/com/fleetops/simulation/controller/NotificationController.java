/*package com.fleetops.simulation.controller;

import com.fleetops.simulation.service.NotificationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    @GetMapping("/sms")
    public String testSms() {

        return notificationService.sendFailureAlert(
                "+919702440602",
                "TRK101",
                "ENGINE_OVERHEAT"
        );
    }
} */

package com.fleetops.simulation.controller;

import com.fleetops.simulation.service.NotificationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    @GetMapping("/api/test/telegram")
    public String testTelegram() {

        return notificationService.sendFailureAlert(
                "TRK101",
                "ENGINE_OVERHEAT"
        );
    }
}