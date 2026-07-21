package ru.senya.zadaca_3_1_5_rest_template_task;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ru.senya.zadaca_3_1_5_rest_template_task.client.UserClient;
import ru.senya.zadaca_3_1_5_rest_template_task.model.User;

@SpringBootApplication
public class Zadaca315RestTemplateTaskApplication {

    public static void main(String[] args) {
        SpringApplication.run(Zadaca315RestTemplateTaskApplication.class, args);

        UserClient userClient = new UserClient();
        userClient.getUsers();

        User user = new User(3L, "James", "Brown", (byte) 33);

        String firstPart = userClient.createUser(user);

        user.setName("Thomas");
        user.setLastName("Shelby");

        String secondPart = userClient.updateUser(user);

        String thirdPart = userClient.deleteUser(user.getId());

        String finalCode = firstPart + secondPart + thirdPart;

        System.out.println("Итоговый код " + finalCode + "\n" + "Длинна: " + finalCode.length());

    }


}
