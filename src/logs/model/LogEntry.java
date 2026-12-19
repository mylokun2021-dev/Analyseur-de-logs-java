package logs.model;
import java.time.LocalDateTime;

public class LogEntry {
    private LocalDateTime date;
    private Status status;
    private String userName; 
    private String ip;


    public LogEntry(LocalDateTime date, Status status, String userName, String ip){
        this.date = date;
        this.status = status;
        this.userName = userName;
        this.ip = ip;
    }
    /***
    *
    * @return retourne la date 
    */
    public LocalDateTime getTimestamp(){return this.date;}

    /**
     * 
     * @return retourne le status du log
     */
    public Status getStatus(){return this.status;}

    /**
     * @return retourne le nom de l'utilisateur
     */
    public String getUserName(){ return this.userName;}

    /**
     * @return retourne l'adresse IP de l'utilisateur
     */
    public String getIp(){return this.ip;}

    /**
     * @return retourne la represantation d'un log
     */
    @Override 
    public String toString(){
        return this.date + " " + this.status + " " + this.userName + " " + this.ip ;
    }
}