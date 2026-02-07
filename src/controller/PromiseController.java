package controller;

import data.CSVDatabase;
import model.Promise;
import model.PromiseUpdate;

public class PromiseController {

    public static void addUpdate(Promise p, String date, String detail) {
        PromiseUpdate update = new PromiseUpdate(p.id, date, detail);
        CSVDatabase.addUpdate(update);

        if (p.status.equals("ยังไม่เริ่ม")) {
            p.status = "กำลังดำเนินการ";
            CSVDatabase.updatePromiseStatus(p.id, "กำลังดำเนินการ");
        }
    }
}