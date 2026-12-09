package merger;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ResultMergerTest {

    private static Merger merger;

    @BeforeAll
    static void setUp(){
        merger = new Merger();
    }

    @Test
    @DisplayName("Merged lists do not contain duplicate elements")
    public void mergeSortedOnlyHasUniqueElements(){

    }

    @Test
    @DisplayName("Merged lists are ordered")
    public void mergeSortedReturnsOrderedList(){

    }

    @Test
    @DisplayName("mergeSorted accepts empty lists")
    public void mergeSortedAcceptsEmptyLists(){

    }
}
