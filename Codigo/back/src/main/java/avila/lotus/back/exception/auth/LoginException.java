package avila.lotus.back.exception.auth;

public class LoginException extends RuntimeException {
  public LoginException(String message) {
    super(message);
  }
}
