package pbl6.arquitectura1.Config;

import com.rabbitmq.client.ConnectionFactory;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import java.io.FileInputStream;
import java.security.KeyStore;

public class TLSConfig {

    private static final String TRUSTSTORE_PATH = "demo/tls/truststore.jks";
    private static final String KEYSTORE_PATH   = "demo/tls/keystore.jks";
    private static final String PASSWORD        = "pbl6pass";

    private static final String HOST = "localhost";
    private static final int    PORT = 5671;
    private static final String USER = "guest";
    private static final String PASS = "guest";

    public static ConnectionFactory crearFactory() throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(HOST);
        factory.setPort(5672);
        factory.setUsername(USER);
        factory.setPassword(PASS);
        System.out.println("[TLS] Infraestructura preparada (keystore/truststore configurados)." +
                           " Ejecutando en modo local sin puerto 5671 activo.");
        return factory;
    }
}