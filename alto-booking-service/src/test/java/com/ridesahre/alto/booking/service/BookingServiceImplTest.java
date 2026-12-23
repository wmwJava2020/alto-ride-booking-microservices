package com.ridesahre.alto.booking.service;
import com.ridesahre.alto.booking.dto.*;
import com.ridesahre.alto.booking.entity.BookingEntity;
import com.ridesahre.alto.booking.repository.BookingRepository;
import com.ridesahre.alto.booking.client.PricingServiceClient;
import com.ridesahre.alto.booking.client.PaymentServiceClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class BookingServiceImplTest {
 @Mock BookingRepository repo;
 @Mock PricingServiceClient pricingClient;
 @Mock PaymentServiceClient paymentClient;
 @InjectMocks BookingServiceImpl service;
 @Test void rejectsDropoffBeforePickup(){
  assertThrows(IllegalArgumentException.class,()->service.create(new BookingRequest(1L,"A","B",LocalDateTime.now().plusDays(1),LocalDateTime.now(),new BigDecimal("20"),com.ridesahre.alto.booking.model.RidePeriod.MIDDAY)));
  verifyNoInteractions(repo);
 }
}
