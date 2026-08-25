package api.client;

import java.util.HashMap;
import java.util.Map;

public class RequestBuilder {
    private Object body;

    private Map<String, String> headers = new HashMap<>();
    private Map<String, Object> pathParams = new HashMap<>();
    private Map<String, Object> queryParams = new HashMap<>();

    public Object getBody() {
        return body;
    }

    public void setBody(Object body) {
        this.body = body;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

    public Map<String, Object> getPathParams() {
        return pathParams;
    }

    public void setPathParams(Map<String, Object> pathParams) {
        this.pathParams = pathParams;
    }

    public Map<String, Object> getQueryParams() {
        return queryParams;
    }

    public void setQueryParams(Map<String, Object> queryParams) {
        this.queryParams = queryParams;
    }

    public void setBearerToken(String token){
        headers.put("Authorization", "Bearer " + token);
    }

    public void setCookie(String cookie){ headers.put("Cookie", cookie); }
}
