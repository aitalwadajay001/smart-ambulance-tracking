package com.ambulance.config;

import com.ambulance.model.*;
import com.ambulance.repository.*;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements ApplicationRunner {

    private final UserRepository userRepo;
    private final HospitalRepository hospitalRepo;
    private final AmbulanceRepository ambulanceRepo;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepo, HospitalRepository hospitalRepo,
                      AmbulanceRepository ambulanceRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.hospitalRepo = hospitalRepo;
        this.ambulanceRepo = ambulanceRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        // Only seed if empty
        if (userRepo.count() > 0) return;

        String pw = passwordEncoder.encode("password123");

        // Users
        User admin   = save(new User(null, "Admin User",        "admin@ambulance.com",    pw, User.Role.ADMIN,    "+91-9000000001"));
        User d1      = save(new User(null, "Rahul Shinde",      "driver1@ambulance.com",  pw, User.Role.DRIVER,   "+91-9000000011"));
        User d2      = save(new User(null, "Suresh Patil",      "driver2@ambulance.com",  pw, User.Role.DRIVER,   "+91-9000000012"));
        User d3      = save(new User(null, "Amit Jadhav",       "driver3@ambulance.com",  pw, User.Role.DRIVER,   "+91-9000000013"));
        User d4      = save(new User(null, "Vijay More",        "driver4@ambulance.com",  pw, User.Role.DRIVER,   "+91-9000000014"));
        User d5      = save(new User(null, "Kiran Bhosale",     "driver5@ambulance.com",  pw, User.Role.DRIVER,   "+91-9000000015"));
        User h1      = save(new User(null, "KEM Hospital",      "kems@hospital.com",      pw, User.Role.HOSPITAL, "+91-9000000021"));
        User h2      = save(new User(null, "Sassoon Hospital",  "sassoon@hospital.com",   pw, User.Role.HOSPITAL, "+91-9000000022"));
        User p1      = save(new User(null, "Arjun Kulkarni",    "patient1@test.com",      pw, User.Role.PATIENT,  "+91-9000000031"));
        User p2      = save(new User(null, "Priya Sharma",      "patient2@test.com",      pw, User.Role.PATIENT,  "+91-9000000032"));
        User p3      = save(new User(null, "Nikhil Deshpande",  "patient3@test.com",      pw, User.Role.PATIENT,  "+91-9000000033"));

        // Hospitals — real Pune locations
        Hospital h_kem   = saveH(new Hospital(null, "KEM Hospital",                   "Rasta Peth, Pune 411011",               18.5167, 73.8553, 12, "020-26127000"));
        Hospital h_sas   = saveH(new Hospital(null, "Sassoon General Hospital",       "Near Pune Railway Station, Pune 411001",18.5198, 73.8719, 8,  "020-26128000"));
        Hospital h_ruby  = saveH(new Hospital(null, "Ruby Hall Clinic",               "Sassoon Road, Pune 411001",             18.5236, 73.8809, 15, "020-66455100"));
        Hospital h_jeh   = saveH(new Hospital(null, "Jehangir Hospital",              "Sassoon Road, Pune 411001",             18.5224, 73.8802, 10, "020-66814444"));
        Hospital h_dee   = saveH(new Hospital(null, "Deenanath Mangeshkar Hospital",  "Erandwane, Pune 411004",                18.5073, 73.8296, 20, "020-49150400"));
        Hospital h_adi   = saveH(new Hospital(null, "Aditya Birla Memorial Hospital", "Thergaon, Pune 411033",                 18.5954, 73.7611, 18, "020-30715000"));
        Hospital h_poo   = saveH(new Hospital(null, "Poona Hospital",                 "Sadashiv Peth, Pune 411030",            18.5142, 73.8498, 6,  "020-24356000"));
        Hospital h_bha   = saveH(new Hospital(null, "Bharati Hospital",               "Dhankawadi, Pune 411043",               18.4636, 73.8614, 14, "020-24393666"));
        Hospital h_nob   = saveH(new Hospital(null, "Noble Hospital",                 "Hadapsar, Pune 411013",                 18.4975, 73.9233, 9,  "020-66017000"));
        Hospital h_sah   = saveH(new Hospital(null, "Sahyadri Hospital",              "Nagar Road, Pune 411014",               18.5383, 73.9028, 11, "020-67210000"));

        // Ambulances
        saveA(new Ambulance(null, "MH12-AB-1001", d1, 18.5204, 73.8567, Ambulance.Status.AVAILABLE));
        saveA(new Ambulance(null, "MH12-AB-1002", d2, 18.5314, 73.8446, Ambulance.Status.AVAILABLE));
        saveA(new Ambulance(null, "MH12-AB-1003", d3, 18.5073, 73.8076, Ambulance.Status.AVAILABLE));
        saveA(new Ambulance(null, "MH12-AB-1004", d4, 18.4954, 73.8560, Ambulance.Status.AVAILABLE));
        saveA(new Ambulance(null, "MH12-AB-1005", d5, 18.5623, 73.8965, Ambulance.Status.AVAILABLE));
        saveA(new Ambulance(null, "MH12-AB-1006", null, 18.5204, 73.9165, Ambulance.Status.AVAILABLE));
        saveA(new Ambulance(null, "MH12-AB-1007", null, 18.6298, 73.7997, Ambulance.Status.AVAILABLE));
        saveA(new Ambulance(null, "MH12-AB-1008", null, 18.5890, 73.7410, Ambulance.Status.AVAILABLE));
        saveA(new Ambulance(null, "MH12-AB-1009", null, 18.4745, 73.8954, Ambulance.Status.AVAILABLE));
        saveA(new Ambulance(null, "MH12-AB-1010", null, 18.5453, 73.8156, Ambulance.Status.AVAILABLE));

        System.out.println("✅ Database seeded: 11 users, 10 hospitals, 10 ambulances");
        System.out.println("🔑 All passwords: password123");
    }

    private User save(User u) { return userRepo.save(u); }
    private Hospital saveH(Hospital h) { return hospitalRepo.save(h); }
    private Ambulance saveA(Ambulance a) { return ambulanceRepo.save(a); }
}
