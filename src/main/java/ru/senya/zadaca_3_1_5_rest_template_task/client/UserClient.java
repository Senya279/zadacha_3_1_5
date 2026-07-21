package ru.senya.zadaca_3_1_5_rest_template_task.client;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import ru.senya.zadaca_3_1_5_rest_template_task.model.User;

public class UserClient {

    private static final String URL =
            "http://94.198.50.185:7081/api/users";

    private String cookie;

    private final RestTemplate restTemplate;


    public UserClient() {
        this.restTemplate = new RestTemplate();
    }

    public void getUsers() {

        ResponseEntity<String> response =
                restTemplate.getForEntity(URL, String.class);

        cookie = response
                .getHeaders()
                .getFirst(HttpHeaders.SET_COOKIE)
                .split(";", 2)[0];

    }

    public String createUser(User user) {

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set(HttpHeaders.COOKIE, cookie);
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<User> request = new HttpEntity<>(user, httpHeaders);

        ResponseEntity<String> response =
                restTemplate.exchange(URL, HttpMethod.POST, request, String.class);

        return response.getBody();
    }


    public String updateUser(User user) {

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set(HttpHeaders.COOKIE, cookie);
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<User> userHttpEntity = new HttpEntity<>(user, httpHeaders);

        ResponseEntity<String> response =
                restTemplate.exchange(URL, HttpMethod.PUT, userHttpEntity, String.class);

        return response.getBody();

    }

    public String deleteUser(Long id) {

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set(HttpHeaders.COOKIE, cookie);


        HttpEntity<Void> idHttpEntity = new HttpEntity<>(httpHeaders);

        ResponseEntity<String> response =
                restTemplate.exchange(URL + "/" + id, HttpMethod.DELETE, idHttpEntity, String.class);

        return response.getBody();
    }

}


