package logs.parsing;
import java.time.LocalDateTime;
import logs.model.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
public class LogParser{
    DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public LogEntry parseLine(String line){
        LocalDateTime date;
        String[] tab = line.split(" ");
        if(tab.length != 5){
            throw new IllegalArgumentException("Il manque un paramètre");
        }
        try{date = LocalDateTime.parse(tab[0]+ " " + tab[1], FORMATTER);
        } catch(DateTimeParseException e){throw new IllegalArgumentException("Erreur : La date n'est pas valide !!!!! ");}
        Status status = Status.valueOf(tab[2]);
        return new LogEntry(date, status, tab[3], tab[4]);

        

        

    } 
}