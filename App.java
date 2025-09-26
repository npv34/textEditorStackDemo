import src.TextEditorStack;

import java.util.Scanner;
import java.util.Stack;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Text Editor!");
        TextEditorStack textEditor = new TextEditorStack();
        int command;
        while (true){
            System.out.println("1: Type Text");
            System.out.println("2: Undo");
            System.out.println("3: Redo");
            System.out.println("4: Show Current Text");
            System.out.println("0: Exit");
            command = Integer.parseInt(scanner.nextLine());
            if (command == 0) {
                System.out.println("Exiting the Text Editor. Goodbye!");
                break;
            }

            switch (command) {
                case 1:
                    System.out.println("Enter text: ");
                    String text = scanner.nextLine();
                    textEditor.typing(text);
                    break;
                case 2:
                    textEditor.undo();
                    break;
                case 3:
                    textEditor.redo();
                    break;
                case 4:
                    System.out.println("-----------------------------");
                    System.out.println("Current Text: " + textEditor.getCurrentText());
                    System.out.println("-----------------------------");
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
                    break;
            }
        }


    }
}
