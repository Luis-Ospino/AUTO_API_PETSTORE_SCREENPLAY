package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import utils.ResponseHolder;

public class PetNameResponse implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return ResponseHolder.getLastResponse().body().path("name");
    }

    public static PetNameResponse petName() {
        return new PetNameResponse();
    }
}
