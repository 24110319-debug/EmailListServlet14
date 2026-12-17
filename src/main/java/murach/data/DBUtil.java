package murach.data;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class DBUtil {
    private static final EntityManagerFactory emf = createEntityManagerFactory();

    private static EntityManagerFactory createEntityManagerFactory() {
        Map<String, String> props = new HashMap<>();
        putIfPresent(props, "jakarta.persistence.jdbc.url", System.getenv("DB_URL"));
        putIfPresent(props, "jakarta.persistence.jdbc.user", System.getenv("DB_USER"));
        putIfPresent(props, "jakarta.persistence.jdbc.password", System.getenv("DB_PASSWORD"));
        return Persistence.createEntityManagerFactory("emailListPU", props);
    }

    private static void putIfPresent(Map<String, String> props, String key, String value) {
        if (value != null && !value.isBlank()) {
            props.put(key, value);
        }
    }

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
}