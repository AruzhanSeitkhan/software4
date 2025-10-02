public class EnglishLanguage implements ILanguage {
    @Override
    public String translateGreeting() {
        return "Hello! How are you?";
    }

    @Override
    public String translateFarewell() {
        return "Goodbye! See you soon!";
    }
}