package org.example.b5;

import org.example.b5.entity.Trip;
import org.example.b5.repository.TripRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class B5Application {

    public static void main(String[] args) {
        SpringApplication.run(B5Application.class, args);
    }
    @Bean
    CommandLineRunner init(TripRepository tripRepository) {
        return args -> {

            tripRepository.save(new Trip(null, "Hà Nội", "TP.HCM", 850000, true));

            tripRepository.save(new Trip(null, "Hà Nội", "Đà Nẵng", 500000, true));

            tripRepository.save(new Trip(null, "Hải Phòng", "Hà Nội", 200000, true));

            tripRepository.save(new Trip(null, "Huế", "Đà Nẵng", 150000, true));

            tripRepository.save(new Trip(null, "Cần Thơ", "TP.HCM", 180000, true));

            tripRepository.save(new Trip(null, "Nha Trang", "Đà Lạt", 250000, true));

            tripRepository.save(new Trip(null, "Vũng Tàu", "TP.HCM", 120000, true));

            tripRepository.save(new Trip(null, "Quảng Ninh", "Hà Nội", 220000, true));

            tripRepository.save(new Trip(null, "Thanh Hóa", "Hà Nội", 170000, true));

            tripRepository.save(new Trip(null, "Đà Nẵng", "TP.HCM", 650000, true));
        };
    }

}
