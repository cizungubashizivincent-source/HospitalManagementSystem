package com.hospital.management.repository

import com.hospital.management.model.*

class HospitalRepository {
    private val patients = mutableMapOf<String, Patient>()
    private val doctors = mutableMapOf<String, Doctor>()
    private val appointments = mutableMapOf<String, Appointment>()
    private val rooms = mutableMapOf<String, Room>()
    private val bills = mutableMapOf<String, Bill>()

    // Patients
    fun savePatient(patient: Patient) { patients[patient.id] = patient }
    fun findPatientById(id: String): Patient? = patients[id]
    fun findAllPatients(): List<Patient> = patients.values.toList()
    fun deletePatient(id: String): Boolean = patients.remove(id) != null

    // Doctors
    fun saveDoctor(doctor: Doctor) { doctors[doctor.id] = doctor }
    fun findDoctorById(id: String): Doctor? = doctors[id]
    fun findAllDoctors(): List<Doctor> = doctors.values.toList()

    // Appointments
    fun saveAppointment(appointment: Appointment) { appointments[appointment.id] = appointment }
    fun findAppointmentById(id: String): Appointment? = appointments[id]
    fun findAllAppointments(): List<Appointment> = appointments.values.toList()

    // Rooms
    fun saveRoom(room: Room) { rooms[room.roomNumber] = room }
    fun findRoomByNumber(roomNumber: String): Room? = rooms[roomNumber]
    fun findAllRooms(): List<Room> = rooms.values.toList()

    // Bills
    fun saveBill(bill: Bill) { bills[bill.id] = bill }
    fun findBillById(id: String): Bill? = bills[id]
    fun findAllBills(): List<Bill> = bills.values.toList()
}
