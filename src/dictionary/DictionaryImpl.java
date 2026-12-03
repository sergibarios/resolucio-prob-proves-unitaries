package dictionary;

import dictionary.exceptions.NotDefinedException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DictionaryImpl implements Dictionary{

    private HashMap<String, List<String>> dict;

    public DictionaryImpl(){
        dict = new HashMap<>();
    }

    @Override
    public void defineWord(String word, String definition){
        List<String> defs = dict.get(word);
        if(defs != null)
            defs.add(definition);

        else {
            defs = new ArrayList<>();
            defs.add(definition);
            dict.put(word, defs);
        }
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        List<String> defs = dict.get(word);
        if (defs == null) throw new NotDefinedException("Word is not defined");
        return defs;

    }
}
