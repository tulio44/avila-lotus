package avila.lotus.back.exception.auth;

public class TokenInvalidoException extends RuntimeException {
  public TokenInvalidoException(String message) {
    super(message);
  }
}
