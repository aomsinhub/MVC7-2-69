package model;

public class PromiseUpdate {
    public String promiseId;
    public String date;
    public String detail;

    public PromiseUpdate(String promiseId, String date, String detail) {
        this.promiseId = promiseId;
        this.date = date;
        this.detail = detail;
    }
}
