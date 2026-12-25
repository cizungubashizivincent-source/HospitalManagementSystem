package com.hospital.management.model

import java.time.LocalDate
import java.time.LocalDateTime

enum class Gender { MALE, FEMALE, OTHER }

enum class BloodGroup { A_POS, A_NEG, B_POS, B_NEG, AB_POS, AB_NEG, O_POS, O_NEG }

data class Patient(
    val id: String,
    val firstName: String,
    val lastName: String,
    val birthDate: LocalDate,
    val gender: Gender,
    val bloodGroup: BloodGroup,
    val phoneNumber: String,
    val address: String,
    val medicalHistory: MutableList<String> = mutableListOf()
)

data class Doctor(
    val id: String,
    val firstName: String,
    val lastName: String,
    val specialization: String,
    val phoneNumber: String,
    val email: String,
    val consultationFee: Double
)

enum class AppointmentStatus { SCHEDULED, COMPLETED, CANCELLED }

data class Appointment(
    val id: String,
    val patientId: String,
    val doctorId: String,
    val dateTime: LocalDateTime,
    var status: AppointmentStatus = AppointmentStatus.SCHEDULED,
    var diagnosis: String? = null,
    var prescription: String? = null
)

data class Room(
    val roomNumber: String,
    val type: String, // ex: "ICU", "Standard", "Surgery"
    val dailyRate: Double,
    var isOccupied: Boolean = false,
    var currentPatientId: String? = null
)

data class Bill(
    val id: String,
    val patientId: String,
    val items: MutableMap<String, Double> = mutableMapOf(), // Description -> Prix
    var isPaid: Boolean = false
) {
    val totalAmount: Double
        get() = items.values.sum()
}
