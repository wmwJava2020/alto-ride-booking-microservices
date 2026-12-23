package com.ridesahre.alto.rider.service;
import com.ridesahre.alto.rider.customer.*;
import com.ridesahre.alto.rider.repository.AltoRiderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import static org.springframework.http.HttpStatus.NOT_FOUND;
@Service @Transactional
public class AltoRiderServiceImpl implements AltoRiderService {
 private final AltoRiderRepository riderRepository;
 public AltoRiderServiceImpl(AltoRiderRepository riderRepository){this.riderRepository=riderRepository;}
 public AltoRiders createRider(AltoRiders rider){return riderRepository.save(new AltoRiderEntity(rider)).toRecord();}
 @Transactional(readOnly=true) public List<AltoRiders> getAllRiders(){return riderRepository.findAll().stream().map(AltoRiderEntity::toRecord).toList();}
 @Transactional(readOnly=true) public AltoRiders getRiderById(Long id){return findRider(id).toRecord();}
 public void deleteRider(Long id){riderRepository.delete(findRider(id));}
 private AltoRiderEntity findRider(Long id){return riderRepository.findById(id).orElseThrow(()->new ResponseStatusException(NOT_FOUND,"Rider not found with id: "+id));}
}
