package com.hms.hospitalmanagement;

import com.hms.hospitalmanagement.repository.AppointmentRepository;
import com.hms.hospitalmanagement.repository.DoctorRepository;
import com.hms.hospitalmanagement.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:hospital_dev_test_db;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
@ActiveProfiles("dev")
class DevProfileSeedTest {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Test
    void devProfileSeedsSampleData() {
        assertThat(doctorRepository.count()).isGreaterThanOrEqualTo(4);
        assertThat(patientRepository.count()).isGreaterThanOrEqualTo(4);
        assertThat(appointmentRepository.count()).isGreaterThanOrEqualTo(4);
    }
}
