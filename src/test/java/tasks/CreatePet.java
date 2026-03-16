package tasks;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import models.PetModel;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import utils.ResponseHolder;

public class CreatePet implements Task {
    private final PetModel petModel;

    public CreatePet(PetModel petModel) {
        this.petModel = petModel;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var response = RestAssured.given()
            .contentType(ContentType.JSON)
            .body(petModel)
            .post("/pet");
        ResponseHolder.setLastResponse(response);
    }

    public static CreatePet withPetData(PetModel petModel) {
        return new CreatePet(petModel);
    }
}
