package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.restassured.RestAssured;
import models.PetModel;
import net.serenitybdd.screenplay.Actor;
import questions.LastResponseCode;
import questions.PetNameResponse;
import tasks.CreatePet;
import tasks.ConsultPet;
import tasks.UpdatePet;
import tasks.DeletePet;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class PetStoreStepDefinitions {
    private static final String PETSTORE_BASE_URL = "https://petstore.swagger.io/v2";
    
    private Actor actor;
    private PetModel petModel;

    @Before
    public void setUp() {
        RestAssured.baseURI = PETSTORE_BASE_URL;
        actor = Actor.named("User");
    }

    @After
    public void tearDown() {
        actor = null;
        petModel = null;
    }

    @Dado("que tengo una mascota con id {long}, nombre {string}, y estado {string}")
    public void preparePetData(Long petId, String petName, String petStatus) {
        petModel = new PetModel();
        petModel.setId(petId);
        petModel.setName(petName);
        petModel.setStatus(petStatus);
    }

    @Cuando("creo la mascota")
    public void createNewPet() {
        actor.attemptsTo(CreatePet.withPetData(petModel));
    }

    @Entonces("el código de estado de la respuesta de creación es {int}")
    public void verifyCreationStatusCode(Integer expectedStatusCode) {
        assertThat(
            LastResponseCode.statusCode().answeredBy(actor),
            equalTo(expectedStatusCode)
        );
    }

    @Cuando("consulto la mascota con id {long}")
    public void retrievePetById(Long petId) {
        actor.attemptsTo(ConsultPet.withId(petId));
    }

    @Entonces("el código de estado de la respuesta de consulta es {int}")
    public void verifyConsultationStatusCode(Integer expectedStatusCode) {
        assertThat(
            LastResponseCode.statusCode().answeredBy(actor),
            equalTo(expectedStatusCode)
        );
    }

    @Entonces("el nombre de la mascota en la respuesta es {string}")
    public void verifyPetNameInResponse(String expectedName) {
        assertThat(
            PetNameResponse.petName().answeredBy(actor),
            equalTo(expectedName)
        );
    }

    @Cuando("actualizo el nombre de la mascota a {string}")
    public void updatePetName(String newName) {
        petModel.setName(newName);
        actor.attemptsTo(UpdatePet.withPetData(petModel));
    }

    @Entonces("el código de estado de la respuesta de actualización es {int}")
    public void verifyUpdateStatusCode(Integer expectedStatusCode) {
        assertThat(
            LastResponseCode.statusCode().answeredBy(actor),
            equalTo(expectedStatusCode)
        );
    }

    @Cuando("elimino la mascota con id {long}")
    public void deletePetById(Long petId) {
        actor.attemptsTo(DeletePet.withId(petId));
    }

    @Entonces("el código de estado de la respuesta de eliminación es {int}")
    public void verifyDeletionStatusCode(Integer expectedStatusCode) {
        assertThat(
            LastResponseCode.statusCode().answeredBy(actor),
            equalTo(expectedStatusCode)
        );
    }
}
