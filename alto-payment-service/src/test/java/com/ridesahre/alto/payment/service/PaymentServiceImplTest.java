package com.ridesahre.alto.payment.service;
import com.ridesahre.alto.payment.dto.PaymentRequest;
import com.ridesahre.alto.payment.entity.PaymentEntity;
import com.ridesahre.alto.payment.model.PaymentStatus;
import com.ridesahre.alto.payment.repository.PaymentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class PaymentServiceImplTest {
 @Mock PaymentRepository repo; @InjectMocks PaymentServiceImpl service;
 @Test void createsApprovedPayment(){
  when(repo.findByBookingId(50L)).thenReturn(Optional.empty());
  when(repo.save(any(PaymentEntity.class))).thenAnswer(i->i.getArgument(0));
  var result=service.pay(new PaymentRequest(50L,7L,new BigDecimal("150.00"),"USD"));
  assertEquals(PaymentStatus.APPROVED,result.status());
  verify(repo).save(any(PaymentEntity.class));
 }
}
