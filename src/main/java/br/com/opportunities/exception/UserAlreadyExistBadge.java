package br.com.opportunities.exception;

public class UserAlreadyExistBadge extends RuntimeException {
    public UserAlreadyExistBadge(String message) {
        super(message);
    }
}
