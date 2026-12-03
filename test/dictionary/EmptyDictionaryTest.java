package dictionary;

import dictionary.exceptions.NotDefinedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class EmptyDictionaryTest {

    private Dictionary dict;

    @BeforeEach
    public void setUp(){
        dict = new DictionaryImpl();
    }

    @Test
    public void getDefinitionsThrowsNotDefinedException(){
        assertThrows(NotDefinedException.class,
                () -> dict.getDefinitions("patata"));
    }

}
