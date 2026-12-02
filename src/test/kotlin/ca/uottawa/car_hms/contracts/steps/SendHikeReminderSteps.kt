package ca.uottawa.car_hms.contracts.steps

import io.cucumber.java.PendingException
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

/** Définitions d'étapes pour send_hike_reminder.feature. Squelette : remplacez chaque PendingException. */
class SendHikeReminderSteps {

    @Given("a non-cancelled hike is scheduled for the following day")
    fun aNonCancelledHikeIsScheduledForTheFollowingDay() {
        throw PendingException()
    }

    @Given("confirmed participants exist")
    fun confirmedParticipantsExist() {
        throw PendingException()
    }

    @Given("the weather service provides a forecast of rain or snow")
    fun theWeatherServiceProvidesAForecastOfRainOrSnow() {
        throw PendingException()
    }

    @When("the system sends the hike reminder")
    fun theSystemSendsTheHikeReminder() {
        throw PendingException()
    }

    @Then("confirmed participants receive the hike date, time, trail, and starting point")
    fun confirmedParticipantsReceiveTheHikeDateTimeTrailAndStartingPoint() {
        throw PendingException()
    }

    @Then("the reminder includes a weather warning")
    fun theReminderIncludesAWeatherWarning() {
        throw PendingException()
    }

    @Given("the weather service is unavailable")
    fun theWeatherServiceIsUnavailable() {
        throw PendingException()
    }

    @Then("confirmed participants receive the hike details")
    fun confirmedParticipantsReceiveTheHikeDetails() {
        throw PendingException()
    }

    @Then("no weather warning is included")
    fun noWeatherWarningIsIncluded() {
        throw PendingException()
    }

    @When("the system attempts to send reminders")
    fun theSystemAttemptsToSendReminders() {
        throw PendingException()
    }

    @Then("unsent reminders are retained for retry")
    fun unsentRemindersAreRetainedForRetry() {
        throw PendingException()
    }
}
