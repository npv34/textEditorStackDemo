package src;

public interface ITextEditor {
    void typing(String text);
    void undo();
    void redo();
    String getCurrentText();
}
