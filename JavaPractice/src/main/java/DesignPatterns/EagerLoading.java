package DesignPatterns;

public class EagerLoading {
    private String url;
    private String password;
    private int maxPoolingSize;
    private  static final EagerLoading instance = new EagerLoading("kumar", "kumar", 10);
    private EagerLoading(String url, String password, int maxPoolingSize) {
        this.url = url;
        this.password = password;
        this.maxPoolingSize = maxPoolingSize;
    }
    public EagerLoading getInstance() {
        return instance;
    }
}
