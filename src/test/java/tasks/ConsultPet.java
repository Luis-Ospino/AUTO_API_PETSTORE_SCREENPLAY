package tasks;

import io.restassured.RestAssured;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import utils.ResponseHolder;

public class ConsultPet implements Task {
    private final Long petId;

    public ConsultPet(Long petId) {
        this.petId = petId;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var response = RestAssured.given()
            .pathParam("petId", petId)
            .get("/pet/{petId}");
        ResponseHolder.setLastResponse(response);
    }

    public static ConsultPet withId(Long petId) {
        return new ConsultPet(petId);
    }
}
