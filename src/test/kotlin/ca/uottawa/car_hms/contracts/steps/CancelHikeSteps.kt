package ca.uottawa.car_hms.contracts.steps

import io.cucumber.java.PendingException
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

/** Définitions d'étapes pour cancel_hike.feature. Squelette : remplacez chaque PendingException. */
class CancelHikeSteps {

    @Given("an organizer or administrator is authorized to cancel a hike")
    fun anOrganizerOrAdministratorIsAuthorizedToCancelAHike() {
        throw PendingException()
    }

    @Given("the hike exists and has not started or already been cancelled")
    fun theHikeExistsAndHasNotStartedOrAlreadyBeenCancelled() {
        throw PendingException()
    }

    @When("the user cancels the hike with a reason")
    fun theUserCancelsTheHikeWithAReason() {
        throw PendingException()
    }

    @Then("the hike status becomes cancelled")
    fun theHikeStatusBecomesCancelled() {
        throw PendingException()
    }

    @Then("the cancellation reason is recorded")
    fun theCancellationReasonIsRecorded() {
        throw PendingException()
    }

    @Then("all confirmed and waitlisted registrations are cancelled")
    fun allConfirmedAndWaitlistedRegistrationsAreCancelled() {
        throw PendingException()
    }

    @Then("affected participants are notified of the reason")
    fun affectedParticipantsAreNotifiedOfTheReason() {
        throw PendingException()
    }

    @Given("the user is neither the hike's organizer nor an administrator")
    fun theUserIsNeitherTheHikeSOrganizerNorAnAdministrator() {
        throw PendingException()
    }

    @When("the user attempts to cancel the hike")
    fun theUserAttemptsToCancelTheHike() {
        throw PendingException()
    }

    @Then("the system rejects the cancellation")
    fun theSystemRejectsTheCancellation() {
        throw PendingException()
    }

    @Then("the hike remains unchanged")
    fun theHikeRemainsUnchanged() {
        throw PendingException()
    }

    @Given("an authorized user cancels a hike before it starts")
    fun anAuthorizedUserCancelsAHikeBeforeItStarts() {
        throw PendingException()
    }

    @Given("the email service is unavailable")
    fun theEmailServiceIsUnavailable() {
        throw PendingException()
    }

    @When("the system processes cancellation notifications")
    fun theSystemProcessesCancellationNotifications() {
        throw PendingException()
    }

    @Then("the hike and its registrations remain cancelled")
    fun theHikeAndItsRegistrationsRemainCancelled() {
        throw PendingException()
    }

    @Then("unsent notifications are retained for retry")
    fun unsentNotificationsAreRetainedForRetry() {
        throw PendingException()
    }
}
