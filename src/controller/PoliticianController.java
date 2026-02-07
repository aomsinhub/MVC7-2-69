package controller;

import data.CSVDatabase;
import java.util.*;
import model.Promise;

public class PoliticianController {

    public static List<Promise> getPromisesByPolitician(String politicianId) {
        List<Promise> result = new ArrayList<>();
        for (Promise p : CSVDatabase.loadPromises()) {
            if (p.politicianId.equals(politicianId)) {
                result.add(p);
            }
        }
        return result;
    }
}
