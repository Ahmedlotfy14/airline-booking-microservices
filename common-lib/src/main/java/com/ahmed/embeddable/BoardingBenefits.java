package com.ahmed.embeddable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class BoardingBenefits {

    @Column(name ="priority_borading" , nullable = false)
    @Builder.Default
    private Boolean priorityBoarding = false;

    @Column(name = "priority_checkin" , nullable = false)
    @Builder.Default
    private Boolean priorityChecking = false;

    @Column(name = "fast_track_security" ,  nullable = false)
    @Builder.Default
    private Boolean fastTrackSecurity = false;

}
