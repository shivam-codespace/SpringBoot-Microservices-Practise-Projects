package in.ashokit.rest;

import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class DataRestController {

    @GetMapping("/data")
    @CircuitBreaker(name = "redisService", fallbackMethod = "getDataFromDB")
    public String getDataFromRedis() {

        System.out.println("**Redis() method called**");

        // simulate failure
        if (new Random().nextInt(10) <= 10) {
            throw new RuntimeException("Redis Server Is Down");
        }

        return "data accessed from redis (main logic) ...";
    }

    // fallback method
    public String getDataFromDB(Exception ex) {
        System.out.println("**DB() method called**");
        return "data accessed from database (fallback logic) ...";
    }
}

