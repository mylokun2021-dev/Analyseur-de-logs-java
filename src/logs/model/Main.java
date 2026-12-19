package logs.model;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args){
        LogEntry journal = new LogEntry(LocalDateTime.of(2026,11,14,18,10,51), Status.SUCCESS, "Mylo", "256.000.65");
        System.out.println(journal.toString());

    }
}