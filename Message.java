public abstract class Message {
    protected ILanguage language;

    protected Message(ILanguage language) {
        this.language = language;
    }

    public abstract void send();
}
