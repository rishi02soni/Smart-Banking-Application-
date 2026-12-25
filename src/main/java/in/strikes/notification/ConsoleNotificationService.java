package in.strikes.notification;

import org.springframework.stereotype.Service;

@Service
public class ConsoleNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("-----------------");
        System.out.println(message);
        System.out.println("-----------------");
    }
}
