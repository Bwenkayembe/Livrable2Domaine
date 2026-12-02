package ca.uottawa.car_hms.application.services

/** Service de courriel, extérieur au domaine. L'implémentation réelle viendra au livrable 3. */
interface EmailService {
    fun send(recipientEmail: String, subject: String, body: String)
}
