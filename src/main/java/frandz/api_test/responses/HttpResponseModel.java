package frandz.api_test.responses;

import org.springframework.http.HttpStatus;

public class HttpResponseModel<T> {
    private int status;
    private String message;
    private T data;

    public HttpResponseModel(int status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public int getStatus() { return status; }
    public String getMessage() { return message; }
    public T getData() { return data; }
}
