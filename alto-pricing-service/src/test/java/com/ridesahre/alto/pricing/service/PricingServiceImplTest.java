package com.ridesahre.alto.pricing.service;
import com.ridesahre.alto.pricing.dto.FareRequest;
import com.ridesahre.alto.pricing.entity.FareCalculationEntity;
import com.ridesahre.alto.pricing.model.RidePeriod;
import com.ridesahre.alto.pricing.repository.FareCalculationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class PricingServiceImplTest {
    @Mock FareCalculationRepository repo;
    @InjectMocks PricingServiceImpl service;
    @Test void calculatesAndPersistsMiddayFare(){
        var result=service.calculate(new FareRequest(new BigDecimal("100.00"),RidePeriod.MIDDAY));
        assertEquals(new BigDecimal("150.00"),result.finalFare());
        verify(repo).save(any(FareCalculationEntity.class));
    }
}
