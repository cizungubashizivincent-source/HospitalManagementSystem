package com.hospital.management.service

import com.hospital.management.model.BloodGroup
import com.hospital.management.model.Gender
import com.hospital.management.repository.HospitalRepository
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.LocalDateTime

class HospitalServiceTest {

    private lateinit var repository: HospitalRepository
    private lateinit var service: HospitalService

    @BeforeEach
    fun setUp() {
        repository = HospitalRepository()
        service = HospitalService(repository)
    }

    @Test
    fun testRegisterPatient() {
        val patient = service.registerPatient(
            "John", "Doe", LocalDate.of(1995, 3, 10),
            Gender.MALE, BloodGroup.O_POS, "+33611111111", "10 rue Test"
        )
        assertNotNull(patient.id)
        assertEquals("John", patient.firstName)
        assertEquals(1, service.listPatients().size)
    }

    @Test
    fun testScheduleAndCompleteAppointment() {
        val doc = service.registerDoctor("House", "Gregory", "Diagnostic", "+33622222222", "house@clinic.com", 200.0)
        val pat = service.registerPatient("Jane", "Doe", LocalDate.of(1992, 7, 15), Gender.FEMALE, BloodGroup.AB_POS, "+33633333333", "20 rue Test")

        val apt = service.scheduleAppointment(pat.id, doc.id, LocalDateTime.now().plusDays(1))
        assertNotNull(apt.id)

        service.completeAppointment(apt.id, "Lupus", "Vicodin")
        val bills = service.getPatientBills(pat.id)
        assertEquals(1, bills.size)
        assertEquals(200.0, bills[0].totalAmount)
    }

    @Test
    fun testRoomAdmission() {
        val pat = service.registerPatient("Mark", "Smith", LocalDate.of(1980, 1, 1), Gender.MALE, BloodGroup.B_POS, "+33644444444", "30 rue Test")
        service.addRoom("202", "ICU", 400.0)

        val bill = service.admitPatient(pat.id, "202", 2)
        assertEquals(800.0, bill.totalAmount)
    }
}
