package streaming;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Streams {
    private static Random rando = new Random();
    public static byte addEmUp(InputStream input) throws IOException{
        byte sum = 0;
        int nextByte;
        if(rando.nextBoolean()){
            throw new TotallyRandoIOException("random stuff happened"); 
        }
        while((nextByte = input.read()) != -1){
            sum = (byte)(sum + nextByte);
        }
        return sum;
    }

    public static String getFile(String filename) throws IOException{
        Reader input = null;
        try{
            input =new FileReader(filename);
            int nextChar;
            StringWriter writer = new StringWriter();
            while((nextChar = input.read()) != -1){
                writer.write(nextChar);
            }
            return writer.toString();
        } finally {
            if(input != null){
                input.close();
            }
        }
    }

    public static void writeAlphabetToFileNamed(String filename) throws IOException {
        Writer output = null;
        try{
            output = new FileWriter(filename);
            for(char letter = 'A'; letter <= 'Z'; ++letter){
                output.write(letter);
            }
        }
        finally{
            if(output != null){
                output.close();
            }
        }
    }

    public static List<String> getWords(Reader aReader) throws IOException{
        List<String> words = new ArrayList<String>();
        Scanner input = new Scanner(aReader);
        input.useDelimiter("[ ,\r\t\n]+");
        while(input.hasNext()){
            words.add(input.next());
        }
        //NOTE: we don't own a reader, so we don't close the stream
        return words;
    }
}