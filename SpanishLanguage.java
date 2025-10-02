public class SpanishLanguage implements ILanguage {
    @Override
    public String translateGreeting() {
        return "¡Hola! ¿Cómo estás?";
    }

    @Override
    public String translateFarewell() {
        return "¡Adiós! ¡Hasta pronto!";
    }
}