package logs.detection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import logs.model.*;
import java.time.LocalDateTime;
import static java.util.Collections.sort;


public class TimeWindowDetector{
    private final int MINIMUMAUTORISEE;
    private final int fenetreDeTemps;

    public TimeWindowDetector(int minimumAutorisee, int fenetreDeTemps){
        if(minimumAutorisee <= 0  || fenetreDeTemps <= 0 ){
            throw new IllegalArgumentException("Les valeurs doivent être positive");
        }
        this.MINIMUMAUTORISEE = minimumAutorisee;
        this.fenetreDeTemps = fenetreDeTemps;

    }
    /**
     * @param une liste de LogEntry
     * @return une map pour chaqur ip sans success de connection une liste triees des dates de tentatives de connections 
    */
    public HashMap<String, ArrayList<LocalDateTime>> failureTimes(ArrayList<LogEntry> entries){
        HashMap<String, ArrayList<LocalDateTime>> dict  = new HashMap<>();
        for(LogEntry entrie : entries){
            if (entrie.getStatus() == Status.FAILED){
                if(dict.containsKey(entrie.getIp())){
                
                dict.get(entrie.getIp()).add(entrie.getTimestamp());// tres complique aussi mais deja fait dans une autre classe
                // dict.get(entrie.getIp()) recupère la valeur de correspondant à l'ip cad la liste des dates 
                // .add(entrie.getTimestamp()) ajoute à cette liste la date de l'entrie à cette iteration
                
                }else{// l'entree ne figure pas dans la map
                ArrayList<LocalDateTime> listeDeDate = new ArrayList<>();// creation d'une liste de date
                listeDeDate.add(entrie.getTimestamp());// ajout de la date de l'entree
                dict.put(entrie.getIp(), listeDeDate);// ajout de l'entree à la map
                }
            }
           
        }
        for(ArrayList<LocalDateTime> date : dict.values()){
            sort(date);
        }

        return dict;
    }



}