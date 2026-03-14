package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;
import java.util.List;

public interface TransportService {
    Transport addTransport(Transport transport);
    String deleteTransport(String transportId);
    List<Transport> getAllTransports();
    Transport getTransportById(String transportId);
}
