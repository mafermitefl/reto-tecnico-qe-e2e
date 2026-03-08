package tcs.ecuador.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class VerificarTextoDe implements Question<String> {

    private final Target target;

    public VerificarTextoDe(Target target) {
        this.target = target;
    }

    public static VerificarTextoDe elElemento(Target target) {
        return new VerificarTextoDe(target);
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(target).answeredBy(actor);
    }

}
