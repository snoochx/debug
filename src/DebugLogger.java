import java.util.logging.Logger;

public class DebugLogger {

    private static final Logger logger = Logger.getLogger(DebugLogger.class.getName());

    public static void info(String message) {
        logger.info(message);
    }

    public static void warning(String message) {
        logger.warning(message);
    }

}
