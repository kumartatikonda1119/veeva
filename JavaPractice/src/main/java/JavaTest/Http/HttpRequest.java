package JavaTest.Http;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HttpRequest {
    private final String url;
    private final String method;
    private final Map<String, String> headers;
    private final int timeoutSeconds;
    HttpRequest(Builder builder) {
        this.url = builder.url;
        this.headers = Collections.unmodifiableMap(new HashMap<>(builder.headers));
        this.timeoutSeconds = builder.timeoutSeconds;
        this.method = builder.method;
    }
    public String getUrl() {
        return url;
    }

    public String getMethod() {
        return method;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }
    public  static class Builder{
        private final String url;
        private final String method;
        private Map<String, String> headers;
        private int timeoutSeconds = 30;
        public Builder(String url, String method) {
            this.url = url;
            this.method = method;
        }
        public Builder withHeaders(Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public Builder withTimeout(int timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public HttpRequest build() {
            if(this.timeoutSeconds < 0) throw new IllegalArgumentException("time should be positive");
            if(this.method == "GET" && this.headers.size() > 0) throw  new IllegalArgumentException("get method should not contain the headers");
            if(!this.url.startsWith("http")) throw new IllegalStateException("url must start with http");
            return new HttpRequest(this);
        }

    }
}
class Main{
    static void main() {
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json");
        header.put("Authorization", "Bearer token123");
        HttpRequest builder =
                new HttpRequest.Builder("http://localhost:5000", "POST")
                .withHeaders(header)
                .withTimeout(99).build();
        System.out.println(builder.getHeaders() + builder.getMethod() + builder.getUrl());
    }
}
