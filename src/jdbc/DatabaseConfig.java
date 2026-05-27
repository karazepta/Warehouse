package jdbc;

public class DatabaseConfig {
    private final String url;
    private final String user;
    private final String password;


    public DatabaseConfig(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public static DatabaseConfig fromSystem() {
        String url = readValue("warehouse.db.url", "WAREHOUSE_DB_URL", "jdbc:postgresql://localhost:5432/warehouse");
        String user = readValue("warehouse.db.user", "WAREHOUSE_DB_USER", "postgres");
        String password = readValue("warehouse.db.password", "WAREHOUSE_DB_PASSWORD", "postgres");
        return new DatabaseConfig(url, user, password);
    }

    public String getUrl() {
        return url;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    private static String readValue(String propertyKey, String envKey, String defaultValue) {
        String propertyValue = System.getProperty(propertyKey);
        if (propertyValue != null && !propertyValue.isBlank()) {
            return propertyValue;
        }

        String envValue = System.getenv(envKey);
        if (envValue != null && !envValue.isBlank()) {
            return envValue;
        }

        return defaultValue;
    }
}
