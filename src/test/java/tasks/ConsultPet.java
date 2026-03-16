package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Rest;

public class ConsultPet implements Task {
    private final Long petId;

    public ConsultPet(Long petId) {
        this.petId = petId;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Rest.get("/pet/{petId}")
                .with(request -> request.pathParam("petId", petId))
        );
    }

    public static ConsultPet withId(Long petId) {
        return new ConsultPet(petId);
    }
}
