package com.ridesahre.alto.service;

import com.ridesahre.alto.customer.AltoRiderEntity;
import com.ridesahre.alto.customer.AltoRiders;
import com.ridesahre.alto.repository.AltoRiderRepository;
import com.ridesahre.alto.utility.AltoEnum;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@Transactional
public non-sealed class AltoRiderServiceImpl implements AltoRiderService {

    private final AltoRiderRepository riderRepository;

    public AltoRiderServiceImpl(AltoRiderRepository riderRepository) {
        this.riderRepository = riderRepository;
    }

    @Override
    public AltoRiders createRider(AltoRiders rider) {
        AltoRiderEntity saved = riderRepository.save(new AltoRiderEntity(rider));
        return saved.toRecord();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AltoRiders> getAllRiders() {
        return riderRepository.findAll()
                .stream()
                .map(AltoRiderEntity::toRecord)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AltoRiders getRiderById(Long id) {
        return findRider(id).toRecord();
    }


    @Override
    public void deleteRider(Long id) {
        AltoRiderEntity rider = findRider(id);
        riderRepository.delete(rider);
    }

    private AltoRiderEntity findRider(Long id) {
        return riderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        NOT_FOUND, "Rider not found with id: " + id));
    }
}
