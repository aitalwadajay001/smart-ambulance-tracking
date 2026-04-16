package com.ambulance.service;

import com.ambulance.model.Ambulance;
import com.ambulance.model.Hospital;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class DispatchService {

    private static final double EARTH_RADIUS_KM = 6371.0;

    public double haversine(double lat1, double lng1, double lat2, double lng2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLng / 2) * Math.sin(dLng / 2);
        return EARTH_RADIUS_KM * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }

    public Optional<Ambulance> findNearestAmbulance(double lat, double lng, List<Ambulance> ambulances) {
        return ambulances.stream()
                .min(Comparator.comparingDouble(a -> haversine(lat, lng, a.getLat(), a.getLng())));
    }

    public Optional<Hospital> findNearestHospital(double lat, double lng, List<Hospital> hospitals) {
        return hospitals.stream()
                .filter(h -> h.getAvailableBeds() > 0)
                .min(Comparator.comparingDouble(h -> haversine(lat, lng, h.getLat(), h.getLng())));
    }

    public int calculateEtaMinutes(double fromLat, double fromLng, double toLat, double toLng) {
        double distanceKm = haversine(fromLat, fromLng, toLat, toLng);
        return (int) Math.ceil((distanceKm / 40.0) * 60);
    }
}
