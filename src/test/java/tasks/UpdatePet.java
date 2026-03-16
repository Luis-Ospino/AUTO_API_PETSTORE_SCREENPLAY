package tasks;

import io.restassured.http.ContentType;
import models.PetModel;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Rest;

public class UpdatePet implements Task {
    private final PetModel petModel;

    public UpdatePet(PetModel petModel) {
        this.petModel = petModel;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Rest.put("/pet")
                .with(request -> request
                    .contentType(ContentType.JSON)
                    .body(petModel))
        );
    }

    public static UpdatePet withPetData(PetModel petModel) {
        return new UpdatePet(petModel);
    }
}
