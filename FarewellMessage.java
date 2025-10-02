public class FarewellMessage extends Message {
    public FarewellMessage(ILanguage language) {
        super(language);
    }

    @Override
    public void send() {
        System.out.println(language.translateFarewell());
    }
}