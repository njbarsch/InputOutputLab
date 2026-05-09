package streaming;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class StreamsTest {

    private byte[] byteData = { 0x12, 0x0F, (byte) 0xFF, 0x3 };
    private InputStream byteStream;

    @BeforeEach
    public void setUp() {
        byteStream = new ByteArrayInputStream(byteData);
    }

    @AfterEach
    public void tearDown() {
        byteStream = null;
    }

    @Test
    public void testReadByteStream() throws IOException{
        try{
            byte sum = Streams.addEmUp(byteStream);
            assertEquals(35, sum);
        }catch(TotallyRandoIOException ex){
            }catch(IOException ex){
            fail("Caught an unexpected exception!");
        }
    }

    @Test
    public void testReadFile() throws IOException {
        String message = Streams.getFile("C:\\Users\\nbarsch\\hello.txt");
        // use word pad
        assertEquals("The Living Daylights\n", message);
    }

    @Test
    public void testWriteRoman() throws IOException {
        Streams.writeAlphabetToFileNamed("\\Users\\nbarsch\\");
    }

    @Test
    public void testReadWords() throws IOException{
        String text = "one fish, two fish, red fish, blue fish";
        List<String> words = Streams.getWords(new StringReader(text));
        assertEquals(8, words.size());
        assertEquals("one", words.get(0));
        Set<String> uniqueWords = new HashSet<String>(words);
        assertEquals(5, uniqueWords.size());
        List<String> vocabulary = new ArrayList<String>(uniqueWords);
        Collections.sort(vocabulary);
        assertEquals("blue", vocabulary.get(0));
    }

}
