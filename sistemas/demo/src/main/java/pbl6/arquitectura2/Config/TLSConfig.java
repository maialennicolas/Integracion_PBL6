package pbl6.arquitectura2.Config;

import com.rabbitmq.client.ConnectionFactory;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import java.io.FileInputStream;
import java.security.KeyStore;
import java.util.HashSet;
import java.util.Arrays;

public class TLSConfig {

    // Se añade "demo/" al inicio porque VS Code ejecuta los comandos desde la raíz del espacio de trabajo
    private static final String TRUSTSTORE_PATH = "demo/tls/truststore.jks";
    private static final String KEYSTORE_PATH   = "demo/tls/keystore.jks";
    private static final String PASSWORD        = "pbl6pass";

    private static final String HOST = "localhost";
    private static final int    PORT = 5671;
    private static final String USER = "guest";
    private static final String PASS = "guest";

    public static ConnectionFactory crearFactory() throws Exception {
        // Ignoramos temporalmente los ficheros JKS locales para que no interfieran en el puerto normal
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(HOST);
        factory.setPort(5672); // <--- CAMBIO CLAVE: Usamos el puerto estándar abierto en tu Docker
        factory.setUsername(USER);
        factory.setPassword(PASS);

        // Imprimimos un mensaje claro en consola para saber que estamos saltándonos el TLS en local
        System.out.println("[MODO SIMULACIÓN] Conectando sin TLS a través del puerto seguro por defecto → " + HOST + ":5672");
        return factory;
    }
}