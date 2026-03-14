package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransportServiceImpl implements TransportService {

    @Autowired
    private TransportRepository transportRepository;

    @Override
    public Transport addTransport(Transport transport) {
        if (transport.getTransportId() == null || transport.getTransportId().trim().isEmpty()) {
            throw new IllegalArgumentException("Transport ID must be provided and cannot be null or empty.");
        }
        if (transportRepository.existsById(transport.getTransportId())) {
            throw new IllegalArgumentException("Transport with ID '" + transport.getTransportId() + "' already exists.");
        }
        return transportRepository.save(transport);
    }

    @Override
    public String deleteTransport(String transportId) {
        if (!transportRepository.existsById(transportId)) {
            return "Transport with ID '" + transportId + "' not found. No record deleted.";
        }
        transportRepository.deleteById(transportId);
        return "Transport with ID '" + transportId + "' has been successfully deleted.";
    }

    @Override
    public List<Transport> getAllTransports() {
        return transportRepository.findAll();
    }

    @Override
    public Transport getTransportById(String transportId) {
        Optional<Transport> optional = transportRepository.findById(transportId);
        return optional.orElse(null);
    }
}
