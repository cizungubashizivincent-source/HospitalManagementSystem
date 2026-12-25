package com.hospital.management.service

import com.hospital.management.model.*
import com.hospital.management.repository.HospitalRepository
import java.time.LocalDateTime
import java.util.UUID

class HospitalService(private val repository: HospitalRepository) {

    // --- Patient Management ---
    fun registerPatient(
        firstName: String, lastName: String, birthDate: java.time.LocalDate,
        gender: Gender, bloodGroup: BloodGroup, phoneNumber: String, address: String
    ): Patient {
        val id = "PAT-" + UUID.randomUUID().toString().substring(0, 6).uppercase()
        val patient = Patient(id, firstName, lastName, birthDate, gender, bloodGroup, phoneNumber, address)
        repository.savePatient(patient)
        return patient
    }

    fun getPatient(id: String): Patient? = repository.findPatientById(id)
    fun listPatients(): List<Patient> = repository.findAllPatients()

    // --- Doctor Management ---
    fun registerDoctor(
        firstName: String, lastName: String, specialization: String,
        phoneNumber: String, email: String, consultationFee: Double
    ): Doctor {
        val id = "DOC-" + UUID.randomUUID().toString().substring(0, 6).uppercase()
        val doctor = Doctor(id, firstName, lastName, specialization, phoneNumber, email, consultationFee)
        repository.saveDoctor(doctor)
        return doctor
    }

    fun listDoctors(): List<Doctor> = repository.findAllDoctors()

    // --- Appointment Scheduling ---
    fun scheduleAppointment(patientId: String, doctorId: String, dateTime: LocalDateTime): Appointment {
        require(repository.findPatientById(patientId) != null) { "Patient non trouvé" }
        require(repository.findDoctorById(doctorId) != null) { "Médecin non trouvé" }

        val id = "APT-" + UUID.randomUUID().toString().substring(0, 6).uppercase()
        val appointment = Appointment(id, patientId, doctorId, dateTime)
        repository.saveAppointment(appointment)
        return appointment
    }

    fun completeAppointment(appointmentId: String, diagnosis: String, prescription: String): Appointment {
        val appointment = repository.findAppointmentById(appointmentId) ?: throw IllegalArgumentException("Rendez-vous non trouvé")
        appointment.status = AppointmentStatus.COMPLETED
        appointment.diagnosis = diagnosis
        appointment.prescription = prescription

        // Ajouter au dossier médical du patient
        val patient = repository.findPatientById(appointment.patientId)
        patient?.medicalHistory?.add("Consultation (${appointment.dateTime}): $diagnosis - Ordonnance: $prescription")

        // Générer automatiquement la facture de consultation
        val doctor = repository.findDoctorById(appointment.doctorId)
        if (doctor != null) {
            val billId = "BILL-" + UUID.randomUUID().toString().substring(0, 6).uppercase()
            val bill = Bill(billId, appointment.patientId)
            bill.items["Consultation Dr. ${doctor.lastName} (${doctor.specialization})"] = doctor.consultationFee
            repository.saveBill(bill)
        }

        repository.saveAppointment(appointment)
        return appointment
    }

    fun listAppointments(): List<Appointment> = repository.findAllAppointments()

    // --- Room & Hospitalization ---
    fun addRoom(roomNumber: String, type: String, dailyRate: Double): Room {
        val room = Room(roomNumber, type, dailyRate)
        repository.saveRoom(room)
        return room
    }

    fun admitPatient(patientId: String, roomNumber: String, days: Int): Bill {
        val patient = repository.findPatientById(patientId) ?: throw IllegalArgumentException("Patient non trouvé")
        val room = repository.findRoomByNumber(roomNumber) ?: throw IllegalArgumentException("Chambre non trouvée")
        require(!room.isOccupied) { "La chambre est déjà occupée" }

        room.isOccupied = true
        room.currentPatientId = patient.id
        repository.saveRoom(room)

        val billId = "BILL-" + UUID.randomUUID().toString().substring(0, 6).uppercase()
        val bill = Bill(billId, patient.id)
        bill.items["Hospitalisation chambre ${room.roomNumber} (${room.type}) - $days jours"] = room.dailyRate * days
        repository.saveBill(bill)

        patient.medicalHistory.add("Hospitalisation en chambre ${room.roomNumber} pour $days jours")
        repository.savePatient(patient)

        return bill
    }

    fun listRooms(): List<Room> = repository.findAllRooms()

    // --- Billing & Payments ---
    fun getPatientBills(patientId: String): List<Bill> =
        repository.findAllBills().filter { it.patientId == patientId }

    fun payBill(billId: String): Bill {
        val bill = repository.findBillById(billId) ?: throw IllegalArgumentException("Facture non trouvée")
        bill.isPaid = true
        repository.saveBill(bill)
        return bill
    }

    fun listBills(): List<Bill> = repository.findAllBills()
}
