package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.rest.questions.LastResponse;

public class LastResponseCode implements Question<Integer> {

    @Override
    public Integer answeredBy(Actor actor) {
        return LastResponse.statusCode().answeredBy(actor);
    }

    public static LastResponseCode statusCode() {
        return new LastResponseCode();
    }
}
