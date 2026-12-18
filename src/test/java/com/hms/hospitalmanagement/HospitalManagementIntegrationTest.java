package com.hms.hospitalmanagement;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class HospitalManagementIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createAndListPatient() throws Exception {
        String patientJson = """
                {
                  "name": "Test Patient",
                  "age": 41,
                  "gender": "Female",
                  "phoneNumber": "+91-90000-00001",
                  "address": "Bengaluru",
                  "medicalHistory": "None"
                }
                """;

        MvcResult created = mockMvc.perform(post("/api/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(patientJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Test Patient"))
                .andReturn();

        long patientId = objectMapper.readTree(created.getResponse().getContentAsString())
                .get("id").asLong();

        mockMvc.perform(get("/api/patients/" + patientId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Patient"))
                .andExpect(jsonPath("$.age").value(41));

        mockMvc.perform(get("/api/patients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void bookAppointmentForPatientWithDoctor() throws Exception {
        long patientId = createAndReturnId("/api/patients", """
                {"name":"Booking Patient","age":30,"gender":"Male",
                 "phoneNumber":"+91-90000-00002","address":"Bengaluru","medicalHistory":"None"}
                """);

        long doctorId = createAndReturnId("/api/doctors", """
                {"name":"Dr. Test","specialization":"Cardiology",
                 "phoneNumber":"+91-90000-00003","email":"dr.test@citycare.example",
                 "availableDays":"Mon-Fri"}
                """);

        String appointmentJson = """
                {
                  "patient": {"id": %d},
                  "doctor": {"id": %d},
                  "appointmentDate": "2026-12-22",
                  "appointmentTime": "10:30:00",
                  "reason": "Cardiology consultation"
                }
                """.formatted(patientId, doctorId);

        mockMvc.perform(post("/api/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(appointmentJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.status").value("SCHEDULED"))
                .andExpect(jsonPath("$.reason").value("Cardiology consultation"));

        mockMvc.perform(get("/api/appointments/patient/" + patientId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].reason").value("Cardiology consultation"));

        mockMvc.perform(get("/api/appointments/doctor/" + doctorId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    private long createAndReturnId(String url, String json) throws Exception {
        MvcResult result = mockMvc.perform(post(url)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andReturn();
        JsonNode node = objectMapper.readTree(result.getResponse().getContentAsString());
        long id = node.get("id").asLong();
        assertThat(id).isPositive();
        return id;
    }
}
