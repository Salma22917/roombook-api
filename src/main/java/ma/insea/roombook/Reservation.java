package ma.insea.roombook;
import java.time.LocalDateTime;
public record Reservation(Salle salle, String demandeur, LocalDateTime debut, LocalDateTime fin, int participants){
  public Reservation{
    if(!fin.isAfter(debut)) throw new IllegalArgumentException("La fin doit être postérieure au début");
  }
  public boolean chevauche(Reservation autre){
    return salle.equals(autre.salle) && debut.isBefore(autre.fin) && autre.debut.isBefore(fin);
  }
}
