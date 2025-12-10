package com.skylink.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "passengers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    private Integer age;

    private String gender;

    private String idProofType;

    private String idProofNumber;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;
}
