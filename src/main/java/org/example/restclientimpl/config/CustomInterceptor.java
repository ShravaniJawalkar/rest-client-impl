package org.example.restclientimpl.config;

import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import java.io.IOException;

public class CustomInterceptor implements ClientHttpRequestInterceptor {
    @Override
    public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {

        request.getHeaders().add("X-Custom-Header", "value");
        request.getHeaders().add("Authorization"," Bearer your_token_here");
        request.getHeaders().add("Content-Type", "application/json");
        return execution.execute(request, body);
    }
}
