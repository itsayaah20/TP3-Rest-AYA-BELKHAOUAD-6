package ma.emsi.belkhaouad.tp3;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Configuration de JAX-RS : toutes les URLs REST de l'application
 * commencent par "api".
 */
@ApplicationPath("/api")
public class RestConfig extends Application {
}
