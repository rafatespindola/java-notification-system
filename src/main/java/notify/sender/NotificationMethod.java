package notify.sender;

public interface NotificationMethod<T> {
    void notify(T data);
}
