package com.ridesahre.alto.pricing.service;
import com.ridesahre.alto.pricing.dto.*;
import com.ridesahre.alto.pricing.entity.FareCalculationEntity;
import com.ridesahre.alto.pricing.repository.FareCalculationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.RoundingMode;
@Service
public class PricingServiceImpl implements PricingService {
    private final FareCalculationRepository repo;
    public PricingServiceImpl(FareCalculationRepository repo){this.repo=repo;}
    @Transactional public FareResponse calculate(FareRequest request){
        var rate=request.ridePeriod().getRate();
        var fare=request.totalRate().multiply(rate).setScale(2,RoundingMode.HALF_UP);
        repo.save(new FareCalculationEntity(request.totalRate(),request.ridePeriod(),rate,fare));
        return new FareResponse(request.totalRate(),request.ridePeriod(),rate,fare);
    }
}
