package data;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import model.*;

public class CSVDatabase {

    private static final String POLITICIANS_FILE = "src/data/politicians.csv";
    private static final String PROMISES_FILE = "src/data/promises.csv";
    private static final String UPDATES_FILE = "src/data/promise_updates.csv";

    public static List<Politician> loadPoliticians() {
        List<Politician> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(POLITICIANS_FILE), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 3) {
                    list.add(new Politician(data[0], data[1], data[2]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static List<Promise> loadPromises() {
        List<Promise> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(PROMISES_FILE), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 5) {
                    list.add(new Promise(data[0], data[1], data[2], data[3], data[4]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static List<PromiseUpdate> loadUpdates(String promiseId) {
        List<PromiseUpdate> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(UPDATES_FILE), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 3 && data[0].equals(promiseId)) {
                    list.add(new PromiseUpdate(data[0], data[1], data[2]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void addUpdate(PromiseUpdate u) {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(UPDATES_FILE, true), StandardCharsets.UTF_8))) {
            bw.write(u.promiseId + "," + u.date + "," + u.detail);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void updatePromiseStatus(String promiseId, String newStatus) {
        List<Promise> allPromises = loadPromises();
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(PROMISES_FILE), StandardCharsets.UTF_8))) {
            for (Promise p : allPromises) {
                if (p.id.equals(promiseId)) {
                    p.status = newStatus;
                }
                bw.write(p.id + "," + p.politicianId + "," + p.description + "," + p.date + "," + p.status);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
