public class BridgePatternDemo {
    public static void main(String[] args) {
        Message greetingInEnglish = new GreetingMessage(new EnglishLanguage());
        greetingInEnglish.send();

        Message greetingInSpanish = new GreetingMessage(new SpanishLanguage());
        greetingInSpanish.send();
        Message farewellInFrench = new FarewellMessage(new FrenchLanguage());
        farewellInFrench.send();
    }
}