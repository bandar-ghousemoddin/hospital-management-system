package com.hms.hospitalmanagement.config;

import com.hms.hospitalmanagement.model.Appointment;
import com.hms.hospitalmanagement.model.Doctor;
import com.hms.hospitalmanagement.model.Patient;
import com.hms.hospitalmanagement.repository.AppointmentRepository;
import com.hms.hospitalmanagement.repository.DoctorRepository;
import com.hms.hospitalmanagement.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Seeds realistic sample data for the dev profile so the dashboard and APIs
 * have content immediately on a zero-setup run. Only runs when tables are empty.
 */
@Configuration
@Profile("dev")
public class DevDataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DevDataSeeder.class);

    @Bean
    CommandLineRunner seedDevData(DoctorRepository doctorRepository,
                                  PatientRepository patientRepository,
                                  AppointmentRepository appointmentRepository) {
        return args -> {
            if (doctorRepository.count() > 0 || patientRepository.count() > 0) {
                log.info("Dev seed skipped: data already present");
                return;
            }

            List<Doctor> doctors = doctorRepository.saveAll(List.of(
                    new Doctor("Dr. Ananya Sharma", "Cardiology", "+91-98450-11223",
                            "ananya.sharma@citycare.example", "Mon-Fri"),
                    new Doctor("Dr. Rohan Mehta", "Orthopedics", "+91-98450-44556",
                            "rohan.mehta@citycare.example", "Mon, Wed, Fri"),
                    new Doctor("Dr. Priya Nair", "Pediatrics", "+91-98450-77889",
                            "priya.nair@citycare.example", "Tue-Sat"),
                    new Doctor("Dr. Vikram Rao", "General Medicine", "+91-98450-99001",
                            "vikram.rao@citycare.example", "Mon-Sat")
            ));

            List<Patient> patients = patientRepository.saveAll(List.of(
                    new Patient("Arjun Patel", 34, "Male", "+91-90080-12345",
                            "HSR Layout, Bengaluru", "Hypertension, on medication since 2023"),
                    new Patient("Sneha Kulkarni", 28, "Female", "+91-90080-67890",
                            "Koramangala, Bengaluru", "No known allergies"),
                    new Patient("Mohammed Faiz", 52, "Male", "+91-90080-24680",
                            "Whitefield, Bengaluru", "Type 2 diabetes, knee osteoarthritis"),
                    new Patient("Divya Reddy", 8, "Female", "+91-90080-13579",
                            "Indiranagar, Bengaluru", "Seasonal asthma")
            ));

            appointmentRepository.saveAll(List.of(
                    new Appointment(patients.get(0), doctors.get(0),
                            LocalDate.now().plusDays(1), LocalTime.of(10, 30),
                            "SCHEDULED", "Routine cardiology review and BP check"),
                    new Appointment(patients.get(2), doctors.get(1),
                            LocalDate.now().plusDays(2), LocalTime.of(11, 0),
                            "SCHEDULED", "Knee pain follow-up"),
                    new Appointment(patients.get(3), doctors.get(2),
                            LocalDate.now().plusDays(1), LocalTime.of(9, 15),
                            "SCHEDULED", "Asthma review and inhaler technique check"),
                    new Appointment(patients.get(1), doctors.get(3),
                            LocalDate.now().plusDays(3), LocalTime.of(16, 45),
                            "SCHEDULED", "Annual health check-up")
            ));

            log.info("Dev seed complete: {} doctors, {} patients, {} appointments",
                    doctors.size(), patients.size(), appointmentRepository.count());
        };
    }
}
