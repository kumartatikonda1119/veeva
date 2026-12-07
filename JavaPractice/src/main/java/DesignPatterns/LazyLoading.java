package DesignPatterns;

public class LazyLoading {
    private String url;
    private String password;
    private int maxPoolingSize;
    private  static  LazyLoading instance ;
    private LazyLoading(String url, String password, int maxPoolingSize) {
        this.url = url;
        this.password = password;
        this.maxPoolingSize = maxPoolingSize;
    }
    public LazyLoading getInstance() {
        if(instance == null) {
            instance = new LazyLoading("kumar", "kumar", 10);
        }
        return instance;
    }
}
