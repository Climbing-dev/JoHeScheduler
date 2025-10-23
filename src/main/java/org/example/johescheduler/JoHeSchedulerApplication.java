package org.example.johescheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class JoHeSchedulerApplication {

    public static void main(String[] args) {
        System.out.print(helloWorld());
        SpringApplication.run(JoHeSchedulerApplication.class, args);
    }

    public static String helloWorld() {
        return "Hello GaylienSwarm!";
    }
    @GetMapping("/joel")
    public String helloWorld2(@RequestParam(value="message", defaultValue = "Gaylien Swarm is NOT gay") String msg) {
        return "the message is " + msg;
    }
    @GetMapping("/animal")
    public String animal(@RequestParam(value="type", defaultValue = "hest") String animalMsg) {
        return "Joel er en snel " + animalMsg + "!";
    }
}





