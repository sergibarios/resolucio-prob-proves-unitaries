package merger;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExceptionMergerTest {

    /* Merger agafa dues llistes ordenades de forma creixent i les ajunta
    de tal manera que la llista resultant també està ordenada de forma
    creixent i no conté elements repetits. Per tant, què hem de provar?
        * Que es llanci IllegalArgumentException quan alguna de les llistes
        sigui invàlida (sigui la primera o la segona), és a dir, compliment
        de precondicions, també inclou llistes nul·les.
        * Que el resultat final estigui ordenat de forma creixent.
        * Que el resultat final no contingui elements repetits.
    De fet, es pot utilitzar la funció isValid del mateix Merger per fer les
    comprovacions del resultat...
     */

    private static Merger merger;

    @BeforeAll
    static void setUp(){
        merger = new Merger();
    }

    @Test
    @DisplayName("mergeSorted throws IllegalArgumentException when one of the lists is unordered")
    public void unorderedListMergeSortedThrowsIAE(){
        List<Integer> list1 = Arrays.asList(1, 4, 3, 2);
        List<Integer> list2 = Arrays.asList(1, 5, 6);
        assertThrows(IllegalArgumentException.class, () ->
            merger.mergeSorted(list1, list2)
        );
    }

    @Test
    @DisplayName("mergeSorted throws IllegalArgumentException when one of the lists has duplicate elements")
    public void listWithDuplicatesMergeSortedThrowsIAE(){
        List<Integer> list1 = Arrays.asList(1, 2, 2, 3);
        List<Integer> list2 = Arrays.asList(1, 5, 6);
        assertThrows(IllegalArgumentException.class, () ->
            merger.mergeSorted(list1, list2)
        );
    }

    @Test
    @DisplayName("mergeSorted throws IllegalArgumentException when one of the lists is empty")
    public void emptyListMergeSortedThrowsIAE(){
        List<Integer> list1 = Arrays.asList(1, 2, 3);
        assertThrows(IllegalArgumentException.class, () ->
            merger.mergeSorted(list1, null)
        );
    }

}
