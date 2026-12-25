package com.hospital.management

import com.hospital.management.model.BloodGroup
import com.hospital.management.model.Gender
import com.hospital.management.repository.HospitalRepository
import com.hospital.management.service.HospitalService
import java.time.LocalDate
import java.time.LocalDateTime

fun main() {
    println("==================================================")
    println("   SYSTÈME DE GESTION HOSPITALIÈRE (KOTLIN)       ")
    println("==================================================")

    val repository = HospitalRepository()
    val service = HospitalService(repository)

    // 1. Enregistrement de médecins
    val doc1 = service.registerDoctor("Jean", "Dupont", "Cardiologie", "+33612345678", "j.dupont@hospital.com", 150.0)
    val doc2 = service.registerDoctor("Marie", "Curie", "Radiologie", "+33698765432", "m.curie@hospital.com", 120.0)
    println("[+] Médecins enregistrés : ${doc1.firstName} ${doc1.lastName} (${doc1.specialization}), ${doc2.firstName} ${doc2.lastName} (${doc2.specialization})")

    // 2. Enregistrement de patients
    val pat1 = service.registerPatient("Alice", "Martin", LocalDate.of(1990, 5, 14), Gender.FEMALE, BloodGroup.A_POS, "+33600112233", "12 Rue de Paris")
    val pat2 = service.registerPatient("Bob", "Lefevre", LocalDate.of(1985, 11, 22), Gender.MALE, BloodGroup.O_NEG, "+33644556677", "45 Avenue Victor Hugo")
    println("[+] Patients enregistrés : ${pat1.firstName} ${pat1.lastName} (ID: ${pat1.id}), ${pat2.firstName} ${pat2.lastName} (ID: ${pat2.id})")

    // 3. Gestion des chambres
    service.addRoom("101", "Standard", 80.0)
    service.addRoom("ICU-01", "Soins Intensifs", 350.0)
    println("[+] Chambres configurées : 101 (Standard), ICU-01 (Soins Intensifs)")

    // 4. Prise de rendez-vous
    val apt1 = service.scheduleAppointment(pat1.id, doc1.id, LocalDateTime.now().plusDays(1))
    println("[+] Rendez-vous planifié : ID ${apt1.id} pour ${pat1.firstName} avec Dr. ${doc1.lastName}")

    // 5. Consultation et fin de rendez-vous
    service.completeAppointment(apt1.id, "Hypertension artérielle légère", "Repos et régime hyposodé")
    println("[+] Consultation terminée pour ${apt1.id}. Facture générée.")

    // 6. Hospitalisation
    val billHospital = service.admitPatient(pat2.id, "101", 3)
    println("[+] Patient ${pat2.firstName} hospitalisé en chambre 101 pour 3 jours. Facture: ${billHospital.totalAmount}€")

    // 7. Affichage du bilan de l'hôpital
    println("\n--- BILAN DE L'HOPITAL ---")
    println("Total Patients : ${service.listPatients().size}")
    println("Total Médecins : ${service.listDoctors().size}")
    println("Total Factures : ${service.listBills().size}")
    service.listBills().forEach { bill ->
        val status = if (bill.isPaid) "Payée" else "Impayée"
        println("  Facture ${bill.id} (Patient: ${bill.patientId}) - Montant: ${bill.totalAmount}€ - Statut: $status")
    }
    println("==================================================")
}
