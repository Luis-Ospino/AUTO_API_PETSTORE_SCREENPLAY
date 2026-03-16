package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import models.PetModel;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import questions.LastResponseCode;
import questions.PetNameResponse;
import tasks.CreatePet;
import tasks.ConsultPet;
import tasks.UpdatePet;
import tasks.DeletePet;

import static net.serenitybdd.screenplay.GivenWhenThen.seesTheAnswer;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class PetStoreStepDefinitions {
    private static final String PETSTORE_BASE_URL = "https://petstore.swagger.io/v2";
    
    private Actor actor;
    private PetModel petModel;

    @Before
    public void setUp() {
        actor = Actor.named("User")
            .whoCan(CallAnApi.at(PETSTORE_BASE_URL));
    }

    @After
    public void tearDown() {
        actor = null;
        petModel = null;
    }

    @Given("I have a pet with id {long}, name {string}, and status {string}")
    public void preparePetData(Long petId, String petName, String petStatus) {
        petModel = new PetModel();
        petModel.setId(petId);
        petModel.setName(petName);
        petModel.setStatus(petStatus);
    }

    @When("I create the pet")
    public void createNewPet() {
        actor.attemptsTo(CreatePet.withPetData(petModel));
    }

    @Then("the creation response status code is {int}")
    public void verifyCreationStatusCode(Integer expectedStatusCode) {
        actor.should(seesTheAnswer(
            LastResponseCode.statusCode(),
            equalTo(expectedStatusCode)
        ));
    }

    @When("I consult the pet with id {long}")
    public void retrievePetById(Long petId) {
        actor.attemptsTo(ConsultPet.withId(petId));
    }

    @Then("the consultation response status code is {int}")
    public void verifyConsultationStatusCode(Integer expectedStatusCode) {
        actor.should(seesTheAnswer(
            LastResponseCode.statusCode(),
            equalTo(expectedStatusCode)
        ));
    }

    @Then("the pet name in response is {string}")
    public void verifyPetNameInResponse(String expectedName) {
        actor.should(seesTheAnswer(
            PetNameResponse.petName(),
            equalTo(expectedName)
        ));
    }

    @When("I update the pet name to {string}")
    public void updatePetName(String newName) {
        petModel.setName(newName);
        actor.attemptsTo(UpdatePet.withPetData(petModel));
    }

    @Then("the update response status code is {int}")
    public void verifyUpdateStatusCode(Integer expectedStatusCode) {
        actor.should(seesTheAnswer(
            LastResponseCode.statusCode(),
            equalTo(expectedStatusCode)
        ));
    }

    @When("I delete the pet with id {long}")
    public void deletePetById(Long petId) {
        actor.attemptsTo(DeletePet.withId(petId));
    }

    @Then("the deletion response status code is {int}")
    public void verifyDeletionStatusCode(Integer expectedStatusCode) {
        actor.should(seesTheAnswer(
            LastResponseCode.statusCode(),
            equalTo(expectedStatusCode)
        ));
    }
}
