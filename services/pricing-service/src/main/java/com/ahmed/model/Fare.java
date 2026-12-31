package com.ahmed.model;

import com.ahmed.embeddable.BoardingBenefits;
import com.ahmed.embeddable.InFlightBenefits;
import com.ahmed.embeddable.SeatBenefits;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Getter
@Setter
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners((AuditingEntityListener.class))
public class Fare {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private long flightId;

    @Column(nullable = false)
    private long cabinClassId;

    @Enumerated(EnumType.STRING)
    private CabinClassType cabinClass;

    @Column(nullable = false)
    private Double baseFare;

    @Column(nullable = false)
    private Character rbdCode;

    private Double taxesAndFees;
    private Double airlineFees;
    @Column(nullable = false)
    private Double currentPrice;

    private String fareLabel;

    @Embedded
    private SeatBenefits seatBenefits = new SeatBenefits();

    @Embedded
    private BoardingBenefits boardingBenefits = new BoardingBenefits();

    @Embedded
    private InFlightBenefits inFlightBenefits = new InFlightBenefits();

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
