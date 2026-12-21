package uz.pdp.group.exception;

public class GroupIsFull extends RuntimeException {
    public GroupIsFull(String message) {
        super(message);
    }
}
