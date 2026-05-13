import java.util.UUID;


interface AuthService {
    void login(String username, String password);
    void logout();
    boolean validateToken(String token);
}


class OAuthAdapter implements AuthService {
    @Override
    public void login(String username, String password) {
        System.out.println("[OAuth] Авторизациялау: " + username);
        System.out.println("[OAuth] HTTP POST сұранысы жіберілді...");
    }

    @Override
    public void logout() {
        System.out.println("[OAuth] Токен жойылды, сессия аяқталды.");
    }

    @Override
    public boolean validateToken(String token) {
        System.out.println("[OAuth] Токен тексерілуде: " + token);
        return token != null && !token.isEmpty();
    }
}


class LDAPAdapter implements AuthService {
    @Override
    public void login(String username, String password) {
        System.out.println("[LDAP] Директорияға қосылу: " + username);
        System.out.println("[LDAP] Domain Controller арқылы тексеру...");
    }

    @Override
    public void logout() {
        System.out.println("[LDAP] Байланыс үзілді.");
    }

    @Override
    public boolean validateToken(String token) {
        System.out.println("[LDAP] LDAP сессиясын тексеру...");
        return true;
    }
}


class SAMLAdapter implements AuthService {
    @Override
    public void login(String username, String password) {
        System.out.println("[SAML] Assertion сұранысы жіберілді: " + username);
        System.out.println("[SAML] Identity Provider (IdP) жауабы күтілуде...");
    }

    @Override
    public void logout() {
        System.out.println("[SAML] Single Log-Out орындалды.");
    }

    @Override
    public boolean validateToken(String token) {
        System.out.println("[SAML] XML қолтаңбасын тексеру...");
        return true;
    }
}


public class IntegrationSystem {
    public static void main(String[] args) {
        System.out.println("=== Жүйе іске қосылды ===\n");


        AuthService auth = new OAuthAdapter();
        runBusinessLogic(auth, "user_alpha", "pass123");

        System.out.println("\n--- Провайдерді ауыстыру ---\n");


        auth = new LDAPAdapter();
        runBusinessLogic(auth, "corp_admin", "secure_pass");

        System.out.println("\n--- Провайдерді ауыстыру ---\n");


        auth = new SAMLAdapter();
        runBusinessLogic(auth, "enterprise_user", "saml_key_77");

        System.out.println("\n=== Жұмыс аяқталды ===");
    }


    private static void runBusinessLogic(AuthService service, String user, String pass) {
        service.login(user, pass);

        String dummyToken = UUID.randomUUID().toString();
        if (service.validateToken(dummyToken)) {
            System.out.println("Нәтиже: Пайдаланушы жүйеге кірді.");
        }

        service.logout();
    }
}