package s21.domain.impl;

import com.password4j.BcryptFunction;
import com.password4j.Password;
import com.password4j.types.Bcrypt;
import lombok.extern.slf4j.Slf4j;
import s21.domain.PasswordProvider;
import org.passay.data.EnglishCharacterData;
import org.passay.generate.PasswordGenerator;
import org.passay.rule.CharacterRule;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PasswordProviderImpl implements PasswordProvider {

    private static final BcryptFunction BCRYPT = BcryptFunction.getInstance(Bcrypt.B, 10);

    @Override
    public String hashPassword(String password) {
        return Password.hash(password)
                .with(BCRYPT)
                .getResult();
    }

    @Override
    public Boolean checkPassword(String password, String hashPassword) {

        boolean matches = Password.check(password, hashPassword).withBcrypt();

        if (!matches) {
            // Если не совпадает, попробуем найти причину
            log.warn("Password check failed. Provided: '{}', Stored Hash: '{}'", password, hashPassword);
            // Попробуем явно проверить, является ли хеш валидным Bcrypt
            if (hashPassword != null && !hashPassword.matches("^\\$2[abxy]?\\$[0-9]{2}\\$.{56}$")) {
                log.error("Stored hash '{}' does not match Bcrypt pattern.", hashPassword);
                // Здесь можно бросить исключение, если хеш явно невалиден
                // throw new RuntimeException("Invalid stored password hash format");
            } else if (password == null) {
                log.error("Provided password is null.");
            } else if (hashPassword == null) {
                log.error("Stored hash is null.");
            } else if (password.isEmpty()) {
                log.error("Provided password is empty.");
            } else if (hashPassword.isEmpty()) {
                log.error("Stored hash is empty.");
            }
        } else {
            log.debug("Password check successful for provided password.");
        }
        log.info("все хорошо");
        return matches;
    }

    @Override
    public String generateNewPassword() {
        CharacterRule lowerCaseRule = new CharacterRule(EnglishCharacterData.LowerCase);

        CharacterRule upperCaseRule = new CharacterRule(EnglishCharacterData.UpperCase);

        CharacterRule digitRule = new CharacterRule(EnglishCharacterData.Digit);

        CharacterRule specialRule = new CharacterRule(EnglishCharacterData.Special);

        PasswordGenerator gen = new PasswordGenerator(12, lowerCaseRule, upperCaseRule, digitRule, specialRule);

        return gen.generate().toString();
    }
}
