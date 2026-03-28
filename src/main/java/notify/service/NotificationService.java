package notify.service;

import notify.sender.NotificationMethod;

public class NotificationService <T>{
    private NotificationMethod<T> notificationMethod;

    public NotificationService(NotificationMethod<T> notificationMethod) {
        this.notificationMethod = notificationMethod;
    }

    public void notify(T data) {
        notificationMethod.notify(data);
    }
}
