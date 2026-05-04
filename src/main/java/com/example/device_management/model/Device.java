package com.example.device_management.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name ="device")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 5, max = 150)
    private String deviceName;

    @NotBlank
    private String modelCode;

    private Double price;

    @NotNull
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    @PastOrPresent
    private LocalDate manufactureDate;

    private String  productImage;

    @ManyToOne(fetch =  FetchType.LAZY)
    private Brand brand;

    private Boolean isAvailable;
}
