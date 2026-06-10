package Helpers;

public class DefinedMessages {
    public static void printBanner() {
        System.out.println("   $$$$$\\                              $$\\      $$\\            $$\\               $$\\      $$\\                     $$\\           \n" + //
                        "   \\__$$ |                             $$$\\    $$$ |           $$ |              $$$\\    $$$ |                    \\__|          \n" + //
                        "      $$ | $$$$$$\\ $$\\    $$\\ $$$$$$\\  $$$$\\  $$$$ | $$$$$$\\ $$$$$$\\    $$$$$$\\  $$$$\\  $$$$ |$$\\   $$\\  $$$$$$$\\ $$\\  $$$$$$$\\ \n" + //
                        "      $$ | \\____$$\\\\$$\\  $$  |\\____$$\\ $$\\$$\\$$ $$ |$$  __$$\\\\_$$  _|   \\____$$\\ $$\\$$\\$$ $$ |$$ |  $$ |$$  _____|$$ |$$  _____|\n" + //
                        "$$\\   $$ | $$$$$$$ |\\$$\\$$  / $$$$$$$ |$$ \\$$$  $$ |$$$$$$$$ | $$ |     $$$$$$$ |$$ \\$$$  $$ |$$ |  $$ |\\$$$$$$\\  $$ |$$ /      \n" + //
                        "$$ |  $$ |$$  __$$ | \\$$$  / $$  __$$ |$$ |\\$  /$$ |$$   ____| $$ |$$\\ $$  __$$ |$$ |\\$  /$$ |$$ |  $$ | \\____$$\\ $$ |$$ |      \n" + //
                        "\\$$$$$$  |\\$$$$$$$ |  \\$  /  \\$$$$$$$ |$$ | \\_/ $$ |\\$$$$$$$\\  \\$$$$  |\\$$$$$$$ |$$ | \\_/ $$ |\\$$$$$$  |$$$$$$$  |$$ |\\$$$$$$$\\ \n" + //
                        " \\______/  \\_______|   \\_/    \\_______|\\__|     \\__| \\_______|  \\____/  \\_______|\\__|     \\__| \\______/ \\_______/ \\__| \\_______|\n" + //
                        "                                                                                                                                \n" + //
                        "                                                                                                                                \n" + //
                        "                                                                                                                                ");
    }

    public static void printCredits() {
        System.out.println("  ___          _           _                   ___ \n" + //
                        " | _ )_  _    /_\\  _ _  __| |_ _ _____ __ __  / __|\n" + //
                        " | _ \\ || |  / _ \\| ' \\/ _` | '_/ -_) V  V / | (_ |\n" + //
                        " |___/\\_, | /_/ \\_\\_||_\\__,_|_| \\___|\\_/\\_/   \\___|\n" + //
                        "      |__/                                         ");
        System.out.println("\n");
    }


    public static void printInstructions() {
        System.out.println("INSTRUCTIONS:");
        System.out.println("\n");
        System.out.println("READ");
        System.out.println("To print metadata from a music file, use the command: read <file_path>");
        System.out.println("To print metadata of all music files in a directory, use the command: read <directory_path>");
        System.out.println("\n");
        System.out.println("WRITE");
        System.out.println("To write metadata to a music file, use the command: write <file_path> <metadata_key> <metadata_value>");
        System.out.println("To write metadata to all music files in a directory, use the command: write <directory_path> <metadata_key> <metadata_value>");
        System.out.println("To see a list of valid metadata keys, use the command: help write");
        System.out.println("To revert your last write, use the command: undo");
        System.out.println("To revert all your writes, use the command: undo all");
        System.out.println("\n");
        System.out.println("To see these instructions again, use the command: help");
        System.out.println("To exit the application, use the command: exit");
    }

    public static void printWriteHelp() {
        System.out.println("VALID METADATA KEYS:");
        System.out.println("title: -t");
        System.out.println("artist: -a");
        System.out.println("album: -l");
        System.out.println("year: -y");
        System.out.println("genre: -g");
        System.out.println("\n");
        System.out.println("EXAMPLE USAGE:");
        System.out.println("write C:\\Music\\song.mp3 -t \"New Title\" -a \"New Artist\" -l \"New Album\" -y 2024 -g \"New Genre\"");
        System.out.println("write C:\\Music\\album -a \"New Artist\" -l \"New Album\"");
    }
}
