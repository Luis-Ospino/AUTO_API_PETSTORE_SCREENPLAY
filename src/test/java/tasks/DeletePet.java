package tasks;

import io.restassured.RestAssured;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import utils.ResponseHolder;

public class DeletePet implements Task {
    private final Long petId;

    public DeletePet(Long petId) {
        this.petId = petId;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        var response = RestAssured.given()
            .pathParam("petId", petId)
            .delete("/pet/{petId}");
        ResponseHolder.setLastResponse(response);
    }

    public static DeletePet withId(Long petId) {
        return new DeletePet(petId);
    }
}
