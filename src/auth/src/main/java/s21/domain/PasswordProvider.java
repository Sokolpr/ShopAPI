package s21.domain;

public interface PasswordProvider {

    String hashPassword(String password);

    Boolean checkPassword(String password, String hashPassword);

    String generateNewPassword();
}
