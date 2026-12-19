import java.io.Serializable;
import java.time.LocalDate;

/** Negahdari etelaat yek yaddasht . */
public class Yaddasht implements Serializable {
    private static final long serialVersionUID = 1L;
    private String onvan;
    private String matn;
    private LocalDate tarikh;


    public Yaddasht (String onvan , String matn) {
        this.onvan = onvan;
        this.matn = matn;
        this.tarikh = LocalDate.now();
    }

    public String getOnvan () {
        return onvan;
    }

    public String getMatn () {
        return matn;
    }

    public LocalDate getTarikh () {
        return tarikh;
    }

    @Override
    public String toString () {
        return onvan + "    " + tarikh;
    }
}