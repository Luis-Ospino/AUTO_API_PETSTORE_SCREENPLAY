package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.rest.questions.LastResponse;

public class PetNameResponse implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return LastResponse.body()
            .path("name")
            .answeredBy(actor);
    }

    public static PetNameResponse petName() {
        return new PetNameResponse();
    }
}
