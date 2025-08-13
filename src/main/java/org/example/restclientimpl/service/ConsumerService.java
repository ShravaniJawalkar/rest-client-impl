package org.example.restclientimpl.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ConsumerService {

    @Autowired
    public RestClient restClient;

    public String getDataFromService(String value) {
        return restClient.get().uri("https://jsonplaceholder.typicode.com/posts/1")
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(String.class);
    }
}
