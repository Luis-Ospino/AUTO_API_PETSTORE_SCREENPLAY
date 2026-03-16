package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import utils.ResponseHolder;

public class LastResponseCode implements Question<Integer> {

    @Override
    public Integer answeredBy(Actor actor) {
        return ResponseHolder.getLastResponse().statusCode();
    }

    public static LastResponseCode statusCode() {
        return new LastResponseCode();
    }
}
