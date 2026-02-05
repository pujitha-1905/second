package demo_log;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;

public class Log4j_Demo {
private static Logger logger=  (Logger) LogManager.getLogger (Log4j_Demo.class);
public static void main(String[]args) {
	System.out.println("Hello World");
	logger.info("This is a information message");
	logger.trace("This is debug message");
	logger.debug("This is a debug message");
	System.out.println("completed");
}
}

