package ru.productstar.client.rmi;

import java.net.URL;

public class SSLConfig {
    public static void setupCientSSL() {
        // Получаем URL файла
        URL truststoreUrl = SSLConfig.class.getClassLoader()
                .getResource("ssl/ssl_for_rmi_truststore.jks");

        if (truststoreUrl != null) {
            // Можно использовать путь к файлу
            String keystorePath = truststoreUrl.getPath();
            System.setProperty("javax.net.ssl.trustStore", keystorePath);
        } else {
            // Fallback на относительный путь
            System.setProperty("javax.net.ssl.trustStore", "ssl/ssl_for_rmi_truststore.jks");
        }

        System.setProperty("javax.net.ssl.trustStorePassword", "changeit");
        //System.setProperty("javax.net.ssl.trustPassword", "changeit"); // Если пароль не совпадает с паролём хранилища
    }
}
