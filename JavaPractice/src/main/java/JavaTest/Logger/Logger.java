package JavaTest.Logger;

import java.util.ArrayList;
import java.util.List;

public class Logger { 
    private static Logger instance = null;
    private Logger() {
          
    }
      
    static List<String> logs = new ArrayList<>();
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
class Main {
    public static void main(String[] args) throws InterruptedException {
        int n = 5;
        Thread[] threads = new Thread[n];
        Logger[] instances = new Logger[n];

        for (int i = 0; i < n; i++) {
            final int ind = i;
            threads[i] = new Thread(() -> {
                Logger logger = Logger.getInstance();
                instances[ind] = logger;
                logger.log("Message from Thread " + (ind + 1));
            });
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }

        boolean allSameInstance = true;
        for (int i = 1; i < n; i++) {
            if (instances[i] != instances[0]) {
                allSameInstance = false;
                break;
            }
        }

        System.out.println(" same instance: " + allSameInstance);
        System.out.println("log count: " + Logger.getInstance().getLogCount() + Logger.logs);
    }
}

