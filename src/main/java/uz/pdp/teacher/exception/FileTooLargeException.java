package uz.pdp.teacher.exception;

public class FileTooLargeException extends RuntimeException {
    public FileTooLargeException() {
        super("File is larger than 2 MB");
    }
}
