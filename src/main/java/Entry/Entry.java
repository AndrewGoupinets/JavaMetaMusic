package Entry;

import Command.CommandHandler;
import Helpers.*;

public class Entry {

    public static void main(String[] args) {
        DefinedMessages.printBanner();
        DefinedMessages.printCredits();
        DefinedMessages.printInstructions();

        CommandHandler commandHandler = new CommandHandler();
        commandHandler.startCommandHandler();
    }
}
