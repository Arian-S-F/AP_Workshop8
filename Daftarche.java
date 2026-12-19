import java.io.*;
import java.util.ArrayList;

/** Modiriyat va zakhire yaddasht ha . */
public class Daftarche {
    private ArrayList<Yaddasht> yaddashtHa = new ArrayList<>();
    private final String masir = "yaddashtHa.bin";


    public void bazyabi () throws IOException , ClassNotFoundException {
        if (!new File(masir).exists()) {
            return;
        }

        try (FileInputStream voroodi = new FileInputStream(masir);
             ObjectInputStream khanande = new ObjectInputStream(voroodi)) {
            Yaddasht [] yaddashtHayeZakhire = (Yaddasht[]) khanande.readObject();
            yaddashtHa.clear();
            for (Yaddasht yaddasht : yaddashtHayeZakhire) {
                yaddashtHa.add(yaddasht);
            }
        }
    }

    private void zakhire () throws IOException {
        try (FileOutputStream khorooji = new FileOutputStream(masir);
             ObjectOutputStream nevisande = new ObjectOutputStream(khorooji)) {
            nevisande.writeObject(
                    yaddashtHa.toArray(new Yaddasht[0]));
        }
    }

    public void barrasiOnvan (String onvan) throws OnvanTekrariException {
        if (onvan.trim().isEmpty() || onvan.endsWith(".")) {
            throw new IllegalArgumentException(
                    "Onvan namotabar ast .");
        }
        for (int shomare = 0 ; shomare < onvan.length() ; shomare++) {
            char harf = onvan.charAt(shomare);
            if ("\\/:*?\"<>|".indexOf(harf) >= 0 || harf < 32) {
                throw new IllegalArgumentException(
                        "Onvan karaktar gheyr mojaz darad matn .");
            }
        }
        String nam = onvan.toUpperCase();
        int noghte = nam.indexOf('.');
        if (noghte >= 0) {
            nam = nam.substring(0 , noghte);
        }
        if (nam.equals("CON") || nam.equals("PRN")
                || nam.equals("AUX") || nam.equals("NUL")
                || (nam.length() == 4
                && (nam.startsWith("COM")
                || nam.startsWith("LPT"))
                && nam.charAt(3) >= '1'
                && nam.charAt(3) <= '9')) {
            throw new IllegalArgumentException(
                    "In onvan baraye nam file mojaz nist .");
        }
        for (Yaddasht yaddasht : yaddashtHa) {
            if (yaddasht.getOnvan().equalsIgnoreCase(onvan)) {
                throw new OnvanTekrariException(
                        "In onvan ghablan sabt shode ast .");
            }
        }
    }

    public void ezafe (Yaddasht yaddasht) throws IOException , OnvanTekrariException {
        barrasiOnvan(yaddasht.getOnvan());
        yaddashtHa.add(yaddasht);
        try {
            zakhire();
        }
        catch (IOException khata) {
            yaddashtHa.remove(yaddashtHa.size() - 1);
            throw khata;
        }
    }

    public void hazf (int shomare) throws IOException {
        Yaddasht yaddasht = yaddashtHa.remove(shomare - 1);
        try {
            zakhire();
        }
        catch (IOException khata) {
            yaddashtHa.add(shomare - 1 , yaddasht);
            throw khata;
        }
    }

    public int tedad () {
        return yaddashtHa.size();
    }

    public Yaddasht gereftan (int shomare) {
        return yaddashtHa.get(shomare - 1);
    }

    public void khorooji (int shomare) throws IOException {
        Yaddasht yaddasht = gereftan(shomare);
        File pooshe = new File("export");
        if (!pooshe.isDirectory() && !pooshe.mkdir()) {
            throw new IOException(
                    "Pooshe export sakhte nashod .");
        }
        try (FileWriter nevisande = new FileWriter (new File (pooshe,
                yaddasht.getOnvan () + ".txt")))
        {
            nevisande.write(yaddasht.getMatn());
        }
    }
}