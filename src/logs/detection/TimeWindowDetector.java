package logs.detection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import logs.model.*;
import java.time.LocalDateTime;
import java.time.Duration;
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
     * @return une map pour chaque ip sans success de connection une liste triees des dates de tentatives de connections 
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

    /**
     * @param une liste de date triees
     * @return true si la liste contient des dates qui se retrouve dans la fenetre de temps pour etre considerer
     * comme une menace 
    */
    public boolean hasBurst(ArrayList<LocalDateTime> listeDeDateTriees){
        for(int i = 0; i<listeDeDateTriees.size(); i++){
            int debut = i;
            int fin = i + this.MINIMUMAUTORISEE - 1;
            if(fin < listeDeDateTriees.size() && Duration.between(listeDeDateTriees.get(debut), listeDeDateTriees.get(fin)).getSeconds() <= this.fenetreDeTemps){
                // à la ligne qui precede il se passe beaucoup de choses 
                //fin < listeDeDateTriees.size() verifie si fin ne depasse pas la liste
                // Duration.between(listeDeDateTriees.get(debut), listeDeDateTriees.get(fin)).getSeconds() 
                //retourne la duree entre deux date 
                //<= this.fenetreDeTemps compare à la fenetre de temps 
                return true;
            }
        }
        return false;
    }

    public HashSet<String> suspiciousIps(ArrayList<LogEntry> entries){
        HashSet<String> ipSuspects = new HashSet<>();
        Map<String,ArrayList<LocalDateTime> > dict = this.failureTimes(entries);
        for(Map.Entry<String, ArrayList<LocalDateTime>> failIp : dict.entrySet()){
            if(this.hasBurst(failIp.getValue())){
                ipSuspects.add(failIp.getKey());
            }
        }
        return ipSuspects;
    }



}