// Question 4: Notification runtime dispatch and parameter-list rules
class Notification {
    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }

    // This is an overload, not an override, because Object differs from String.
    public void sendNotification(Object message) {
        System.out.println("Email Notification with Object overload: " + message);
    }
}

class SMSNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Question4_Notifications {
    static void notifyUser(Notification notification, String message) {
        notification.sendNotification(message);
    }

    public static void main(String[] args) {
        notifyUser(new EmailNotification(), "Your order has shipped.");
        notifyUser(new SMSNotification(), "Your OTP is 123456.");
        notifyUser(new PushNotification(), "You have a new message.");

        Notification general = new Notification();
        general.sendNotification("System maintenance tonight.");

        EmailNotification email = new EmailNotification();
        email.sendNotification((Object) "Object overload demonstration");
    }
}

/*
Answers:
1. sendNotification(Object) does NOT override sendNotification(String); it overloads it.
2. Parameter type is part of a method signature. Changing String to Object creates a different
   signature. Return type is not part of the signature and cannot alone distinguish overloads.
3. Same name with a different parameter list is overloading, not overriding.
4. Use exactly sendNotification(String message) in EmailNotification.
5. @Override tells the compiler to check the intended override and reports an error if no matching
   inherited method exists. It catches accidental signature mismatches.
6. protected -> public is legal because access is widened.
*/
