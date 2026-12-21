package uz.pdp.teacher.exception;

public class InvalidFileTypeException extends RuntimeException {
    public InvalidFileTypeException() {
        super("Only PDF allowed");
    }
}
