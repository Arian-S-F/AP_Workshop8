import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/** Ejraye daftarche yaddasht dar console . */
public class Main {
    private static final Scanner voroodi = new Scanner(System.in);
    private static final Daftarche daftarche = new Daftarche();
    public static void main(String[] args) {
        try {
            daftarche.bazyabi();
        }
        catch (FileNotFoundException khata) {
            System.out.println("File yaddasht ha baz nashod .");
            return;
        }
        catch (IOException | ClassNotFoundException | ClassCastException khata) {
            System.out.println("Bazyabi yaddasht ha momken nist .");
            return;
        }
        while (true) {
            System.out.println("\n----- Daftarche Yaddasht -----");
            System.out.println("1 - Add");
            System.out.println("2 - Remove");
            System.out.println("3 - Notes");
            System.out.println("4 - Export");
            System.out.println("0 - Exit");
            int entekhab = gereftanShomare(4);
            if (entekhab == 0) {
                System.out.println("Khodahafez , roze khobi dashte bashid !");
                break;
            }
            try {
                switch (entekhab) {
                    case 1:
                        ezafeKardan();
                        break;
                    case 2:
                        hazfKardan();
                        break;
                    case 3:
                        namayesh();
                        break;
                    case 4:
                        khoroojiGereftan();
                        break;
                }
            }
            catch (FileNotFoundException khata) {
                System.out.println("File baz nashod .");
            }
            catch (IOException khata) {
                System.out.println("Khata dar kar ba file ha !");
            }
        }
        voroodi.close();
    }

    private static int gereftanShomare (int bishtarin) {
        while (true) {
            System.out.print("Shomare ra vared konid : ");
            if (!voroodi.hasNextLine()) {
                return 0;
            }
            try {
                int shomare = Integer.parseInt(voroodi.nextLine().trim());
                if (shomare >= 0 && shomare <= bishtarin) {
                    return shomare;
                }
                System.out.println("Shomare kharej az bazeye mojaz ast .");
            }
            catch (NumberFormatException khata) {
                System.out.println("Lotfan yek adad sahih vared konid .");
            }
        }
    }

    private static void ezafeKardan () throws IOException {
        String onvan;
        while (true) {
            System.out.println("Onvan yaddasht ra vared konid ( 0 : bazgasht ) :");
            if (!voroodi.hasNextLine()) {
                return;
            }
            onvan = voroodi.nextLine().trim();
            if (onvan.equals("0")) {
                return;
            }
            try {
                daftarche.barrasiOnvan(onvan);
                break;
            }
            catch (OnvanTekrariException | IllegalArgumentException khata) {
                System.out.println(khata.getMessage());
            }
        }
        System.out.println("Matn ra benevisid ( #: payan , /cancel : enseraf ) :");
        String matn = "";
        boolean khatAval = true;
        while (voroodi.hasNextLine()) {
            String khat = voroodi.nextLine();
            if (khat.equals("/cancel")) {
                return;
            }
            if (khat.equals("#")) {
                if (matn.trim().isEmpty()) {
                    System.out.println("Matn nabayad khali bashad .");
                    continue;
                }
                try {
                    daftarche.ezafe(new Yaddasht(onvan, matn));
                    System.out.println("Yaddasht ba movafaghiat ezafe shod .");
                }
                catch (OnvanTekrariException khata) {
                    System.out.println(khata.getMessage());
                }
                return;
            }
            if (!khatAval) {
                matn += "\n";
            }
            matn += khat;
            khatAval = false;
        }
    }

    private static int entekhabYaddasht (String payam) {
        if (daftarche.tedad() == 0) {
            System.out.println("Hich yaddashti vojood nadarad .");
            return 0;
        }
        System.out.println(payam);
        for (int shomare = 1 ; shomare <= daftarche.tedad() ; shomare++) {
            System.out.println(shomare + " - " + daftarche.gereftan(shomare));
        }
        System.out.println("0 - Bazgasht be menoye asli");
        return gereftanShomare(daftarche.tedad());
    }

    private static void hazfKardan () throws IOException {
        int shomare = entekhabYaddasht("Yaddasht mored nazar baraye hazf :");
        if (shomare == 0) {
            return;
        }
        daftarche.hazf(shomare);
        System.out.println("Yaddasht ba movafaghiat hazf shod .");
    }

    private static void namayesh () {
        int shomare = entekhabYaddasht("Yaddasht mored nazar baraye namayesh :");
        if (shomare == 0) {
            return;
        }
        Yaddasht yaddasht = daftarche.gereftan(shomare);
        System.out.println("\n----- " + yaddasht.getOnvan() + " -----");
        System.out.println("Tarikh : " + yaddasht.getTarikh());
        System.out.println(yaddasht.getMatn());
    }

    private static void khoroojiGereftan () throws IOException {
        int shomare = entekhabYaddasht("Yaddasht mored nazar baraye khorooji :");
        if (shomare == 0) {
            return;
        }
        daftarche.khorooji(shomare);
        System.out.println("Khorooji ba movafaghiat dar pooshe export zakhire shod .");
    }
}