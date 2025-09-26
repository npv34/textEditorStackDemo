package src;

import java.util.Stack;

public class TextEditorStack implements ITextEditor {
    private final Stack<String> undoStack;
    private final Stack<String> redoStack;
    private String currentText;


    public TextEditorStack() {
        undoStack = new Stack<>();
        redoStack = new Stack<>();
        currentText = "";
    }

    public void typing(String text) {
        undoStack.push(text);
        currentText = text;
    }

    public void redo() {
        if (!redoStack.isEmpty()){
            String text = redoStack.pop();
            undoStack.push(text);
            currentText = text;
        } else {
            System.out.println("No actions to redo.");
        }
    }

    @Override
    public String getCurrentText() {
        return this.currentText;
    }

    public void undo() {
        if (!undoStack.isEmpty()){
            String text = undoStack.pop();
            redoStack.push(text);
            currentText = undoStack.isEmpty() ? "" : undoStack.peek();
        } else {
            System.out.println("No actions to undo.");
        }
    }
}
