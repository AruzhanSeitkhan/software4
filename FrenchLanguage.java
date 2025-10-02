public class FrenchLanguage implements ILanguage {
    @Override
    public String translateGreeting() {
        return "Bonjour ! Comment ça va ?";
    }

    @Override
    public String translateFarewell() {
        return "Au revoir ! À bientôt !";
    }
}