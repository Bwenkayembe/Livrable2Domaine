package ca.uottawa.car_hms.contracts.steps

import io.cucumber.java.PendingException
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

/** Définitions d'étapes pour close_hike.feature. Squelette : remplacez chaque PendingException. */
class CloseHikeSteps {

    @Given("a hike has not been cancelled")
    fun aHikeHasNotBeenCancelled() {
        throw PendingException()
    }

    @Given("its registration deadline has been reached")
    fun itsRegistrationDeadlineHasBeenReached() {
        throw PendingException()
    }

    @When("the system closes the hike")
    fun theSystemClosesTheHike() {
        throw PendingException()
    }

    @Then("the hike status becomes closed")
    fun theHikeStatusBecomesClosed() {
        throw PendingException()
    }

    @Then("new sign-ups and cancellations are no longer accepted")
    fun newSignUpsAndCancellationsAreNoLongerAccepted() {
        throw PendingException()
    }

    @Then("the status transition and its time are recorded")
    fun theStatusTransitionAndItsTimeAreRecorded() {
        throw PendingException()
    }

    @Given("a hike is full and has not been cancelled")
    fun aHikeIsFullAndHasNotBeenCancelled() {
        throw PendingException()
    }

    @Then("the hike's capacity information is preserved")
    fun theHikeSCapacityInformationIsPreserved() {
        throw PendingException()
    }
}
