package tasks;

import io.restassured.http.ContentType;
import models.PetModel;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Rest;

public class CreatePet implements Task {
    private final PetModel petModel;

    public CreatePet(PetModel petModel) {
        this.petModel = petModel;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Rest.post("/pet")
                .with(request -> request
                    .contentType(ContentType.JSON)
                    .body(petModel))
        );
    }

    public static CreatePet withPetData(PetModel petModel) {
        return new CreatePet(petModel);
    }
}
