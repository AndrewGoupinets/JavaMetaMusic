package Command;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.AudioFileIO;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.Tag;

import Metadata.Metadata;

public class WriteCommandHandler {
    static Stack<Metadata> history;

    public static void handleWriteCommand(String[] commandTokens, Stack<Metadata> metadataHistory)
    {
        //TODO: Implement history
        history = metadataHistory;

        if(commandTokens.length < 2) 
        {
            System.out.println("Error: No file path provided. Please provide a file path to read");
            return;
        }

        else
        {
            WriteCommandResult data;
            try
            {
                //Extract file path and metadata key-value pairs from command tokens
                data = parseWriteCommand(commandTokens);
            }
            catch(Exception e)
            {
                System.out.println("Error: Invalid command format. Please use the format: write <file_path> <metadata_key> <metadata_value>");
                return;
            }
            
            File target = new File(data.getFilePath());

            if (target.isDirectory())
            {
                try
                {
                    writeAudioFolder(data);
                }
                catch (Exception e)
                {
                    System.out.println("Error: Could not write to the folder. Please make sure the file path is correct and the folder contains valid audio files");
                }
            }
            else
            {
                try
                {
                    writeAudioFile(data);
                }
                catch (Exception e)
                {
                    System.out.println("Error: Could not write to the file. Please make sure the file path is correct and the folder contains valid audio files");
                }
            }
        }
    }

    private static void writeAudioFile(WriteCommandResult data) throws Exception
    {
        AudioFile audioFile = AudioFileIO.read(new File(data.getFilePath()));
        Tag tag = audioFile.getTag();

        Map<String, String> metadata = data.getMetadata();

        for (Map.Entry<String, String> entry : metadata.entrySet())
        {
            String flag = entry.getKey();
            String value = entry.getValue();

            try
            {
                switch (flag)
                {
                    case "-t":
                        tag.setField(FieldKey.TITLE, value);
                        break;

                    case "-a":
                        tag.setField(FieldKey.ARTIST, value);
                        break;

                    case "-l":
                        tag.setField(FieldKey.ALBUM, value);
                        break;

                    case "-y":
                        tag.setField(FieldKey.YEAR, value);
                        break;

                    case "-g":
                        tag.setField(FieldKey.GENRE, value);
                        break;

                    default:
                        // already validated earlier ideally
                        break;
                }
            }
            catch (Exception e)
            {
                System.out.println("Warning: Could not update " + flag + " for " + data.getFilePath());
            }
        }
        audioFile.commit();
        System.out.println("Successfully updated: " + data.getFilePath());
    }

    private static void writeAudioFolder(WriteCommandResult data) throws Exception
    {
        File folder = new File(data.getFilePath());

        if (!folder.exists() || !folder.isDirectory())
        {
            throw new Exception("Not a valid folder: " + data.getFilePath());
        }

        File[] files = folder.listFiles();

        if (files == null)
        {
            return;
        }

        for (File file : files)
        {
            if (file.isDirectory())
            {
                // recursive call
                writeAudioFolder(new WriteCommandResult(file.getAbsolutePath(), data.getMetadata()));
            }
            else
            {
                if (isAudioFile(file))
                {
                    writeAudioFile(new WriteCommandResult(file.getAbsolutePath(), data.getMetadata()));
                }
            }
        }
    }

    private static boolean isAudioFile(File file)
    {
        if (file == null || !file.isFile()) {
            return false;
        }

        String name = file.getName().toLowerCase();

        return name.endsWith(".mp3")
            || name.endsWith(".wav")
            || name.endsWith(".flac")
            || name.endsWith(".aac")
            || name.endsWith(".ogg")
            || name.endsWith(".m4a");
    }

    private static WriteCommandResult parseWriteCommand(String[] commandTokens) throws Exception
    {
        if (commandTokens == null || commandTokens.length == 0) {
            throw new Exception("Empty command");
        }

        //Supported file types
        Set<String> extensions = Set.of("mp3", "wav", "flac", "aac", "ogg", "m4a");

        //Capture filename
        int end = -1;

        for (int i = 1; i < commandTokens.length; i++)
        {
            if (commandTokens[i].startsWith("-"))
            {
                end = i - 1;
                break;
            }
        }

        if (end == -1)
        {
            end = commandTokens.length - 1;
        }

        String filePath = String.join(" ", Arrays.copyOfRange(commandTokens, 1, end + 1));

        //capture metadata key-value pairs
        Map<String, String> metadataMap = new HashMap<>();

        String currentFlag = null;
        StringBuilder currentValue = new StringBuilder();

        for (int i = end + 1; i < commandTokens.length; i++) {
            String token = commandTokens[i];

            if (token.startsWith("-")) {

                //Flush previous flag
                if (currentFlag != null) {
                    metadataMap.put(currentFlag, currentValue.toString().trim());
                }

                currentFlag = token;
                currentValue.setLength(0);

            } else {
                if (currentFlag == null) {
                    throw new Exception("Value without flag: " + token);
                }

                if (currentValue.length() > 0) {
                    currentValue.append(" ");
                }

                currentValue.append(token);
            }
        }

        // flush last flag
        if (currentFlag != null) {
            metadataMap.put(currentFlag, currentValue.toString().trim());
        }

        return new WriteCommandResult(filePath, metadataMap);
    }

    //HELPER CLASS TO RETURN FILEPATH AND METADATA MAP FROM PARSEWRITECOMMAND
    private static class WriteCommandResult
    {
    
        String filePath;
        Map<String, String> metadata;

        WriteCommandResult(String filePath, Map<String, String> metadata) {
            this.filePath = filePath;
            this.metadata = metadata;
        }

        public String getFilePath() {
            return filePath;
        }
        
        public Map<String, String> getMetadata() {
            return metadata;
        }
    }
}

