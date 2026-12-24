package logs.parsing;
import java.time.LocalDateTime;
import logs.model.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.nio.file.*;
import java.io.IOException;
public class LogParser{
    private DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); // le formateur pour convertir la date
    private int invalidLines; // le nombre de lignes invalides dans le fichier
    /**
     * @return le nombre de lignes invalides d'un fichier
     */
    public int getInvalidLines(){
        return this.invalidLines;
    }
    
    /**
     * @param La ligne d'un fichier
     * @return une instance de LogEntry construit si valide avec la ligne du fichier lu
     */
    public LogEntry parseLine(String line){
        LocalDateTime date;
        String[] tab = line.split(" ");
        if(tab.length != 5){
            throw new IllegalArgumentException("Il manque un paramètre");
        }
        try{date = LocalDateTime.parse(tab[0]+ " " + tab[1], FORMATTER);
        } catch(DateTimeParseException e){throw new IllegalArgumentException("Erreur : La date n'est pas valide !!!!! ");}
        Status status = Status.valueOf(tab[2]);
        return new LogEntry(date, status, tab[3], tab[4]);}


        /**
         * @param Chemin d'un fichier dans un repertoire
         * @return une ArrayList de LogEntry construit avec les lignes valide lu du fichier
         */
        public ArrayList<LogEntry> parseFile(String path){
            ArrayList<LogEntry> valids = new ArrayList<>();
            ArrayList<String> invalids = new ArrayList<>();
            try{
            for(String lines : Files.readAllLines(Path.of(path))){
                try{
                    LogEntry res = parseLine(lines);
                    valids.add(res);

                }catch(IllegalArgumentException e){
                    invalids.add(lines);
                    this.invalidLines = invalids.size();
                }
            }
            return valids;}
            catch(IOException e){
                System.err.println("Erreur le fichier n'a pas pu etre lu");
                return new ArrayList<LogEntry>();
            }
        }

    
}