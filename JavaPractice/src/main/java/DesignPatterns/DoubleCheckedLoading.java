package DesignPatterns;

public class DoubleCheckedLoading {
    private String url;
    private String password;
    private int maxPoolingSize;
    private  static DoubleCheckedLoading instance = null ;
    private DoubleCheckedLoading(String url, String password, int maxPoolingSize) {
        this.url = url;
        this.password = password;
        this.maxPoolingSize = maxPoolingSize;
    }
    public static DoubleCheckedLoading getInstance() {
       if (instance == null) {
           synchronized (DoubleCheckedLoading.class) {
               if(instance == null) {
                   instance = new DoubleCheckedLoading("kumar", "kumar", 10);
               }
           }
       }
       return instance;
    }
}
