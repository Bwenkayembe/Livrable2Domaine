package ca.uottawa.car_hms.contracts.steps

import io.cucumber.java.PendingException
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

/** Définitions d'étapes pour create_hike.feature. Squelette : remplacez chaque PendingException. */
class CreateHikeSteps {

    @Given("an approved organizer has a certification valid on the hike date")
    fun anApprovedOrganizerHasACertificationValidOnTheHikeDate() {
        throw PendingException()
    }

    @Given("the organizer's level is sufficient for the hike difficulty")
    fun theOrganizerSLevelIsSufficientForTheHikeDifficulty() {
        throw PendingException()
    }

    @Given("the selected NCC trail permits hiking during the selected season")
    fun theSelectedNccTrailPermitsHikingDuringTheSelectedSeason() {
        throw PendingException()
    }

    @Given("all required hike details are valid")
    fun allRequiredHikeDetailsAreValid() {
        throw PendingException()
    }

    @Given("the registration deadline is within the permitted two-week period before the hike")
    fun theRegistrationDeadlineIsWithinThePermittedTwoWeekPeriodBeforeTheHike() {
        throw PendingException()
    }

    @When("the organizer submits the hike details")
    fun theOrganizerSubmitsTheHikeDetails() {
        throw PendingException()
    }

    @Then("the system creates the hike with a unique identifier")
    fun theSystemCreatesTheHikeWithAUniqueIdentifier() {
        throw PendingException()
    }

    @Then("the hike status is open")
    fun theHikeStatusIsOpen() {
        throw PendingException()
    }

    @Then("the system records the creating organizer")
    fun theSystemRecordsTheCreatingOrganizer() {
        throw PendingException()
    }

    @Given("the selected trail is not permitted for the proposed hike")
    fun theSelectedTrailIsNotPermittedForTheProposedHike() {
        throw PendingException()
    }

    @Then("the system rejects hike creation")
    fun theSystemRejectsHikeCreation() {
        throw PendingException()
    }

    @Given("the organizer's certification is expired or insufficient for the hike")
    fun theOrganizerSCertificationIsExpiredOrInsufficientForTheHike() {
        throw PendingException()
    }

    @Given("the NCC trail data cannot be validated")
    fun theNccTrailDataCannotBeValidated() {
        throw PendingException()
    }

    @Then("the system does not create an unvalidated hike")
    fun theSystemDoesNotCreateAnUnvalidatedHike() {
        throw PendingException()
    }

    @Then("the operation is rejected or deferred until validation is possible")
    fun theOperationIsRejectedOrDeferredUntilValidationIsPossible() {
        throw PendingException()
    }
}
