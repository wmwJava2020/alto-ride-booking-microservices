package com.ridesahre.alto.pricing.entity;
import com.ridesahre.alto.pricing.model.RidePeriod;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="ride_fare_calculations")
public class FareCalculationEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,precision=12,scale=2) private BigDecimal totalRate;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private RidePeriod ridePeriod;
    @Column(nullable=false,precision=8,scale=2) private BigDecimal appliedRate;
    @Column(nullable=false,precision=12,scale=2) private BigDecimal finalFare;
    private LocalDateTime createdAt=LocalDateTime.now();
    protected FareCalculationEntity(){}
    public FareCalculationEntity(BigDecimal totalRate,RidePeriod ridePeriod,BigDecimal appliedRate,BigDecimal finalFare){
        this.totalRate=totalRate;this.ridePeriod=ridePeriod;this.appliedRate=appliedRate;this.finalFare=finalFare;
    }
    public Long getId(){return id;}
}
