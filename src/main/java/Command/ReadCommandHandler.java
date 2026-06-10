package Command;

import java.io.File;
import org.jaudiotagger.audio.*;
import org.jaudiotagger.tag.*;

public class ReadCommandHandler
{
    public static void handleReadCommand(String[] commandTokens)
    {
        if(commandTokens.length < 2) 
        {
            System.out.println("Error: No file path provided. Please provide a file path to read");
            return;
        }

        else
        {
            String filePath = commandTokens[1];

            if(commandTokens.length > 2)
            {
                for(int i = 2; i < commandTokens.length; i++)
                {
                    // If there are spaces in titles
                    filePath += " " + commandTokens[i];
                }
            }
            
            try
            {
                // Attempt to read the file and print metadata
                readAudioFile(filePath);
            }
            catch (Exception e)
            {
                // Attempt to read it as a folder and print metadata for all audio files in the folder recursively
                try
                {
                    readAudioFolder(filePath);
                }
                catch (Exception ex)
                {
                    System.out.println("Error: Could not read the file or folder. Please make sure the file path is correct and the file is a valid audio file or folder");
                }
            }
        }
    }

    private static void readAudioFile(String filePath) throws Exception
    {
        AudioFile audioFile = AudioFileIO.read(new File(filePath));
        Tag tag = audioFile.getTag();

        System.out.println("FILEPATH: " + filePath);
        System.out.println("Title: " + tag.getFirst(FieldKey.TITLE));
        System.out.println("Artist: " + tag.getFirst(FieldKey.ARTIST));
        System.out.println("Album: " + tag.getFirst(FieldKey.ALBUM));
        System.out.println("Year: " + tag.getFirst(FieldKey.YEAR));
        System.out.println("Genre: " + tag.getFirst(FieldKey.GENRE));
    }

    private static void readAudioFolder(String filePath) throws Exception
    {
        //recursively prints out metadata for all audio files in all folders in given folder
        File folder = new File(filePath);
        if(!folder.isDirectory())
        {
            throw new Exception("Not a folder");
        }

        // Get all files in the folder and loop through them
        File[] files = folder.listFiles();
        for(File file : files)
        {
            if(file.isDirectory())
            {
                //Go inside the folder
                readAudioFolder(file.getAbsolutePath());
            }
            else
            {
                try
                {
                    readAudioFile(file.getAbsolutePath());
                }
                catch (Exception e)
                {
                    // Not an audio file, skip it
                }
            }
        }
    }
}
