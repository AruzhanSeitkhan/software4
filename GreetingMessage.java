public class GreetingMessage extends Message {
    public GreetingMessage(ILanguage language) {
        super(language);
    }

    @Override
    public void send() {
        System.out.println(language.translateGreeting());
    }
}