package utils;

import java.util.logging.LogManager;
import java.util.logging.Logger;

public class LoggerUtil {
     public static Logger getLogger(Class<?> cls) {
         return LogManager.getLogManager().getLogger(cls.getName());
     }

}
