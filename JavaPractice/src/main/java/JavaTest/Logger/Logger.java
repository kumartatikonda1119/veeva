package JavaTest.Logger;

import java.util.ArrayList;
import java.util.List;

public class Logger { 
    private static Logger instance = null;
    private Logger() {
          
    }
      
    List<String> logs = new ArrayList<>();
    void log(String message) {
          logs.add(message);
    }
      
    int getLogCount() {
          return logs.size();
    }
    static Logger getInstance() {
        if(instance == null) {
            synchronized (Logger.class) {
                if(instance == null)
                        instance = new Logger();
            }
        }
        return instance;
    }
}
class Main{
    static void main() {
//        Logger logger = Logger.getInstance();
//        Logger logger1 = Logger.getInstance();
//        logger.log("hello i am a log");
//        for(String i: logger.logs) {
//            System.out.println(i);
//        }
//        System.out.println(logger1.getLogCount());
        int n = 5;
        Logger[] loggers = new Logger[5];
        for(int i = 0; i < n; i++) {
            loggers[i] = () -> {

            }
        }


    }
}
