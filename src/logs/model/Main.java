package logs.model;

import java.time.LocalDateTime;

import logs.parsing.LogParser;


public class Main {
    public static void main(String[] args){
        LogEntry journal = new LogEntry(LocalDateTime.of(2026,11,14,18,10,51), Status.SUCCESS, "Mylo", "256.000.65");
        System.out.println(journal);
        System.out.println(journal.getIp());
        System.out.println(journal.getStatus());
        System.out.println(journal.getUserName());
        System.out.println(journal.getTimestamp());



        LogParser parser = new LogParser();
        LogEntry entry = parser.parseLine("2026-11-14 10:01:12 FAILED admin 203.0.113.5");
        System.out.println(entry);
        //System.out.println(parser.parseLine("2026-13-45 10:00:00 FAILED admin 203.0.113.5"));
        //System.out.println(parser.parseLine("2026-13-45 10:00:00 FAILED admin "));

        System.out.println(parser.parseFile("src/sample_invalid.log"));

        


    }
}