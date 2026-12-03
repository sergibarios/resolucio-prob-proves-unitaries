package dictionary;

import dictionary.exceptions.NotDefinedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlentyDictionaryTest {

    private Dictionary dict;

    @BeforeEach
    public void setUp(){
        dict = new DictionaryImpl();
        dict.defineWord("patata", "primera patata");
        dict.defineWord("hola", "adéu");
        dict.defineWord("patata", "segona patata");
    }

    @Test
    public void defineWordCreatesListIfNotDefined(){
        dict.defineWord("adéu", "hola");
        List<String> adeu = new ArrayList<>();
        adeu.add("hola");
        assertIterableEquals(adeu, dict.getDefinitions("adéu"));

    }

    @Test
    public void defineWordAddsDefToList(){
        List<String> hola = new ArrayList<>();
        hola.add("adéu");
        assertIterableEquals(hola, dict.getDefinitions("hola"));

        dict.defineWord("hola", "què tal");
        hola.add("què tal");
        assertIterableEquals(hola, dict.getDefinitions("hola"));

    }

    @Test
    public void getDefinitionsReturnsDefinitionsList(){
        List<String> patata = new ArrayList<>();
        patata.add("primera patata");
        patata.add("segona patata");

        assertIterableEquals(patata, dict.getDefinitions("patata"));
    }
}
