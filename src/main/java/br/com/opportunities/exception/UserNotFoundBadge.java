package br.com.opportunities.exception;

public class UserNotFoundBadge extends RuntimeException {
    public UserNotFoundBadge(String message) {
        super(message);
    }
}
