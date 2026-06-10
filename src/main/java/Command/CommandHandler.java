package Command;

import java.util.Scanner;
import java.util.Stack;
import Metadata.Metadata;

public class CommandHandler
{
    //TODO: Implement undo functionality by storing previous metadata states in a stack and popping them when the undo command is issued
    Stack<Metadata> metadataHistory = new Stack<Metadata>();

    public void startCommandHandler()
    {
        Scanner scan = new Scanner(System.in);
        String command;

        while (true) {
            System.out.print("> ");

            command = scan.nextLine();
            String[] commandTokens = command.trim().split("\\s+");

            parseCommand(commandTokens);
        }
    }

    public void parseCommand(String[] commandTokens)
    {
        if (commandTokens.length == 0) {
            System.out.println("Invalid command. Please try again.");
            return;
        }

        String action = commandTokens[0].toLowerCase();

        switch (action) {
            case "read":
                ReadCommandHandler.handleReadCommand(commandTokens);
                break;
            case "write":
                WriteCommandHandler.handleWriteCommand(commandTokens, metadataHistory);
                break;
            // TODO: Implement undo command
            // case "undo":
            //     UndoCommandHandler.handleUndoCommand(commandTokens, metadataHistory);
            //     break;
            case "fuck":
                System.out.println("Well, that was rude!");
                break;
            case "clear":
                for(int i = 0; i < 50; i++)
                {
                    System.out.println();
                }
                break;
            case "help":
                Helpers.DefinedMessages.printInstructions();
                break;
            case "helpwrite":
                Helpers.DefinedMessages.printWriteHelp();
                break;
            case "exit":
                System.out.println("Exiting application. Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Unknown command. Please try again.");
        }
    }
}
