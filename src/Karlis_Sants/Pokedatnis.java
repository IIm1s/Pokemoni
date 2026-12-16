package Karlis_Sants;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Random;

// ============================================================================
// GALVENA KLASE (MAIN): nodrošina JOptionPane lietotāja saskarni, 1v1 cīņas,
// ķeršanu ar Pokeball GIF, turnīru, Pokecentru un datu saglabāšanu/ielādi.
// ============================================================================
public class Pokedatnis {
    // --- KOMANDAS SARAKSTS, STATISTIKA UN SAGLABASANAS FAILA NOSAUKUMS ---
    private static ArrayList<Pokemons> manaKomanda = new ArrayList<>();
    private static int uzvarasSkaits = 0;
    private static int nokertiSkaits = 0;
    private static final String DATU_FAILS = "pokemoni_dati.dat";

    // --- PIEEJAMO POKEMONU UN GIF ATTELU SARAKSTI PEC TIPIEM ---
    private static final String[][] ELEKTRISKIE_POKEMONI = {
        {"Pikachu", "atteli/pikachu.gif"},
        {"Raichu", "atteli/raichu.gif"},
        {"Jolteon", "atteli/jolteon.gif"},
        {"Electabuzz", "atteli/electabuzz.gif"},
        {"Magnemite", "atteli/magnemite.gif"}
    };

    private static final String[][] UDENS_POKEMONI = {
        {"Squirtle", "atteli/squirtle.gif"},
        {"Wartortle", "atteli/wartortle.gif"},
        {"Psyduck", "atteli/psyduck.gif"},
        {"Staryu", "atteli/staryu.gif"},
        {"Vaporeon", "atteli/vaporeon.gif"},
        {"Lapras", "atteli/lapras.gif"}
    };

    private static final String[][] UGUNS_POKEMONI = {
        {"Charmander", "atteli/charmander.gif"},
        {"Charmeleon", "atteli/charmeleon.gif"},
        {"Vulpix", "atteli/vulpix.gif"},
        {"Arcanine", "atteli/arcanine.gif"}
    };

    // --- GALVENA IZVĒLNE UN PROGRAMMAS DZĪVES CIKLS ---
    public static void main(String[] args) {
        ieladetDatus();

        if (manaKomanda.isEmpty()) {
            manaKomanda.add(new ElektriskaisP("Pikachu", "Spēlētājs", 3, "atteli/pikachu.gif"));
            manaKomanda.add(new UdensP("Squirtle", "Spēlētājs", 3, "atteli/squirtle.gif"));
            manaKomanda.add(new UgunsP("Charmander", "Spēlētājs", 3, "atteli/charmander.gif"));
        }

        boolean darbojas = true;
        while (darbojas) {
            String[] opcijas = {
                "1v1 Cīņa un Ķeršana",
                "1v1 Turnīrs (3 kārtas)",
                "Pokecentrs / Mājas",
                "Izveidot / Iegūt Pokemonu",
                "Mani Pokemoni",
                "Dzēst datus",
                "Iziet un saglabāt"
            };

            int izvele = JOptionPane.showOptionDialog(
                null,
                "Laipni lūdzam Pokedatnī!\n" +
                "Komandā: " + manaKomanda.size() + " Pokemoni | Uzvaras: " + uzvarasSkaits + " | Noķerti: " + nokertiSkaits +
                "\nIzvēlies darbību:",
                "Pokedatnis - Galvenā izvēlne",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                ieladetIkonu("atteli/pokeball.gif"),
                opcijas,
                opcijas[0]
            );

            switch (izvele) {
                case 0:
                    uzsakt1v1Cinu(false, 1);
                    break;
                case 1:
                    saktTurniru();
                    break;
                case 2:
                    apmekletPokecentru();
                    break;
                case 3:
                    izveidotVaiIegutPokemonu();
                    break;
                case 4:
                    aplukotKomandu();
                    break;
                case 5:
                    izdzestDatus();
                    break;
                case 6:
                case JOptionPane.CLOSED_OPTION:
                    saglabatDatus();
                    JOptionPane.showMessageDialog(null, "Dati veiksmīgi saglabāti! Uz redzēšanos!");
                    darbojas = false;
                    break;
            }
        }
    }

    // --- POKECENTRS / MAJAS: pilniba atjauno HP un MP visai komandai ---
    private static void apmekletPokecentru() {
        for (Pokemons p : manaKomanda) {
            p.pilnaAtjaunosana();
        }
        JOptionPane.showMessageDialog(
            null,
            "Laipni lūdzam Pokecentrā / Mājās!\nVisi tavi Pokemoni ir atpūtušies — HP un MP ir pilnībā atjaunoti!",
            "Pokecentrs",
            JOptionPane.PLAIN_MESSAGE,
            ieladetIkonu("atteli/pokecenter.gif")
        );
    }

    // --- 1V1 TURNIRS: 3 secīgas cīņas kārtas ar VS, uzvaras un zaudējuma GIF ---
    private static void saktTurniru() {
        JOptionPane.showMessageDialog(
            null,
            "Sākas 1v1 Pokemonu turnīrs (3 kārtas)!\nUzvari visas 3 kārtas, lai kļūtu par čempionu!",
            "1v1 Turnīrs",
            JOptionPane.INFORMATION_MESSAGE,
            ieladetIkonu("atteli/vs.gif")
        );

        for (int karda = 1; karda <= 3; karda++) {
            boolean uzvarejaKardu = uzsakt1v1Cinu(true, karda);
            if (!uzvarejaKardu) {
                JOptionPane.showMessageDialog(
                    null,
                    "Turnīrs noslēdzās " + karda + ". kārtā.",
                    "Turnīra beigas",
                    JOptionPane.PLAIN_MESSAGE,
                    ieladetIkonu("atteli/loss.gif")
                );
                return;
            }
        }

        JOptionPane.showMessageDialog(
            null,
            "APSVEICAM! Tu uzvarēji visās 3 turnīra kārtās un kļuvi par čempionu!",
            "Turnīra čempions!",
            JOptionPane.PLAIN_MESSAGE,
            ieladetIkonu("atteli/victory.gif")
        );
    }

    // --- 1V1 CINA UN KERSANA: gājienu loģika, uzbrukumi, dziedēšana, Pokeball ---
    private static boolean uzsakt1v1Cinu(boolean turniraRezims, int turniraKarta) {
        if (manaKomanda.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Tev nav neviena Pokemona!");
            return false;
        }

        String[] vardi = new String[manaKomanda.size()];
        for (int i = 0; i < manaKomanda.size(); i++) {
            Pokemons p = manaKomanda.get(i);
            vardi[i] = p.getVards() + " [" + p.getTipsNosaukums() + "] Līm." + p.getLimenis() +
                       " (HP: " + p.getDziviba() + "/" + p.getMaxDziviba() + ", MP: " + p.getEnergijaMP() + "/" + p.getMaxEnergijaMP() + ")";
        }

        String izveletais = (String) JOptionPane.showInputDialog(
            null,
            "Izvēlies savu Pokemonu cīņai:",
            "Cīņas dalībnieka izvēle",
            JOptionPane.QUESTION_MESSAGE,
            null,
            vardi,
            vardi[0]
        );
        if (izveletais == null) return false;

        int idx = java.util.Arrays.asList(vardi).indexOf(izveletais);
        Pokemons mansP = manaKomanda.get(idx);
        Pokemons pretinieks = generetPretinieku(mansP.getLimenis() + (turniraRezims ? turniraKarta - 1 : 0));

        String virsraksts = turniraRezims ? "TURNĪRS - " + turniraKarta + ". KĀRTA" : "1V1 CĪŅA";
        JOptionPane.showMessageDialog(
            null,
            virsraksts + "\n" + mansP.getVards() + " (Līm." + mansP.getLimenis() + ")  VS  " +
            pretinieks.getVards() + " (Līm." + pretinieks.getLimenis() + ")",
            "VS!",
            JOptionPane.PLAIN_MESSAGE,
            ieladetIkonu("atteli/vs.gif")
        );

        String cinasLogs = "Cīņa sākas! Pretī stājas " + pretinieks.getVards() + "!";

        while (mansP.getDziviba() > 0 && pretinieks.getDziviba() > 0) {
            JPanel panelis = izveidotCinasPaneli(mansP, pretinieks, cinasLogs);

            String[] darbibas = turniraRezims
                ? new String[]{"Parastais uzbrukums", "Īpašais uzbrukums (20 MP)", "Dziedēt", "Padoties"}
                : new String[]{"Parastais uzbrukums", "Īpašais uzbrukums (20 MP)", "Dziedēt", "Mest Pokeball", "Bēgt"};

            int gajiens = JOptionPane.showOptionDialog(
                null,
                panelis,
                virsraksts + ": " + mansP.getVards() + " pret " + pretinieks.getVards(),
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                darbibas,
                darbibas[0]
            );

            if (gajiens == JOptionPane.CLOSED_OPTION || (turniraRezims && gajiens == 3) || (!turniraRezims && gajiens == 4)) {
                return false;
            }

            if (gajiens == 0) {
                cinasLogs = mansP.parastaisUzbrukums(pretinieks);
            } else if (gajiens == 1) {
                cinasLogs = mansP.ipasaisUzbrukums(pretinieks);
            } else if (gajiens == 2) {
                mansP.dziedet(20);
                cinasLogs = mansP.getVards() + " atpūtās un atjaunoja 20 HP un 15 MP!";
            } else if (!turniraRezims && gajiens == 3) {
                if (meginaNokert(pretinieks)) {
                    nokertiSkaits++;
                    Pokemons jauns = parkopetKaSavu(pretinieks);
                    manaKomanda.add(jauns);
                    JOptionPane.showMessageDialog(
                        null,
                        "Super! " + pretinieks.getVards() + " ir noķerts un pievienots tavai komandai!",
                        "Noķerts!",
                        JOptionPane.PLAIN_MESSAGE,
                        ieladetIkonu("atteli/victory.gif")
                    );
                    return true;
                } else {
                    cinasLogs = pretinieks.getVards() + " izlauzās no Pokeball!";
                }
            }

            if (pretinieks.getDziviba() <= 0) {
                uzvarasSkaits++;
                mansP.attistit();
                JOptionPane.showMessageDialog(
                    null,
                    "UZVARA! " + pretinieks.getVards() + " ir uzvarēts!\n" +
                    mansP.getVards() + " paaugstināja līmeni uz " + mansP.getLimenis() + "!",
                    "Uzvara!",
                    JOptionPane.PLAIN_MESSAGE,
                    ieladetIkonu("atteli/victory.gif")
                );
                return true;
            }

            String pretZina;
            if (pretinieks.getEnergijaMP() >= 20 && new Random().nextBoolean()) {
                pretZina = pretinieks.ipasaisUzbrukums(mansP);
            } else {
                pretZina = pretinieks.parastaisUzbrukums(mansP);
            }
            cinasLogs += "\n" + pretZina;

            if (mansP.getDziviba() <= 0) {
                JOptionPane.showMessageDialog(
                    null,
                    "ZAUDEJUMS! " + mansP.getVards() + " zaudēja visus HP.\nDodies uz Pokecentru, lai atjaunotu komandu!",
                    "Zaudējums",
                    JOptionPane.PLAIN_MESSAGE,
                    ieladetIkonu("atteli/loss.gif")
                );
                return false;
            }
        }
        return false;
    }

    // --- CINAS PANELIS: izveido HP un MP joslas, mērogotus GIF paneļus un ziņojumu lauku ---
    private static JPanel izveidotCinasPaneli(Pokemons mansP, Pokemons pretinieks, String zina) {
        JPanel galvenais = new JPanel(new BorderLayout(10, 10));
        galvenais.setPreferredSize(new Dimension(620, 380));

        JPanel arena = new JPanel(new GridLayout(1, 2, 20, 10));

        JPanel mansBloks = new JPanel();
        mansBloks.setLayout(new BoxLayout(mansBloks, BoxLayout.Y_AXIS));
        String mansStatuss = mansP.isParalizets() ? " [PARALIZĒTS]" : "";
        mansBloks.setBorder(BorderFactory.createTitledBorder("TAVS: " + mansP.getVards() + " (Līm." + mansP.getLimenis() + ")" + mansStatuss));

        JProgressBar mansHP = new JProgressBar(0, mansP.getMaxDziviba());
        mansHP.setValue(mansP.getDziviba());
        mansHP.setString("HP: " + mansP.getDziviba() + "/" + mansP.getMaxDziviba());
        mansHP.setStringPainted(true);
        mansHP.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        mansHP.setForeground(new Color(46, 204, 113));

        JProgressBar mansMP = new JProgressBar(0, mansP.getMaxEnergijaMP());
        mansMP.setValue(mansP.getEnergijaMP());
        mansMP.setString("MP: " + mansP.getEnergijaMP() + "/" + mansP.getMaxEnergijaMP());
        mansMP.setStringPainted(true);
        mansMP.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        mansMP.setForeground(new Color(52, 152, 219));

        MerogotsGifPanelis mansAttels = new MerogotsGifPanelis(mansP.getAttelaCels(), 150, 150);
        mansAttels.setAlignmentX(Component.CENTER_ALIGNMENT);

        mansBloks.add(mansHP);
        mansBloks.add(Box.createVerticalStrut(5));
        mansBloks.add(mansMP);
        mansBloks.add(Box.createVerticalStrut(10));
        mansBloks.add(mansAttels);

        JPanel pretBloks = new JPanel();
        pretBloks.setLayout(new BoxLayout(pretBloks, BoxLayout.Y_AXIS));
        String pretStatuss = pretinieks.isParalizets() ? " [PARALIZĒTS]" : "";
        pretBloks.setBorder(BorderFactory.createTitledBorder("PRETĪ: " + pretinieks.getVards() + " (Līm." + pretinieks.getLimenis() + ")" + pretStatuss));

        JProgressBar pretHP = new JProgressBar(0, pretinieks.getMaxDziviba());
        pretHP.setValue(pretinieks.getDziviba());
        pretHP.setString("HP: " + pretinieks.getDziviba() + "/" + pretinieks.getMaxDziviba());
        pretHP.setStringPainted(true);
        pretHP.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        pretHP.setForeground(new Color(231, 76, 60));

        JProgressBar pretMP = new JProgressBar(0, pretinieks.getMaxEnergijaMP());
        pretMP.setValue(pretinieks.getEnergijaMP());
        pretMP.setString("MP: " + pretinieks.getEnergijaMP() + "/" + pretinieks.getMaxEnergijaMP());
        pretMP.setStringPainted(true);
        pretMP.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        pretMP.setForeground(new Color(52, 152, 219));

        MerogotsGifPanelis pretAttels = new MerogotsGifPanelis(pretinieks.getAttelaCels(), 150, 150);
        pretAttels.setAlignmentX(Component.CENTER_ALIGNMENT);

        pretBloks.add(pretHP);
        pretBloks.add(Box.createVerticalStrut(5));
        pretBloks.add(pretMP);
        pretBloks.add(Box.createVerticalStrut(10));
        pretBloks.add(pretAttels);

        arena.add(mansBloks);
        arena.add(pretBloks);

        JTextArea logLauks = new JTextArea(zina, 3, 40);
        logLauks.setEditable(false);
        logLauks.setLineWrap(true);
        logLauks.setWrapStyleWord(true);

        galvenais.add(arena, BorderLayout.CENTER);
        galvenais.add(new JScrollPane(logLauks), BorderLayout.SOUTH);
        return galvenais;
    }

    // --- KERSANAS MEHANIKA: parāda Pokeball GIF un aprēķina iespēju pēc atlikušā HP ---
    private static boolean meginaNokert(Pokemons pretinieks) {
        JOptionPane.showMessageDialog(
            null,
            "Tu meti Pokeball uz " + pretinieks.getVards() + "!",
            "Pokeball metiens",
            JOptionPane.PLAIN_MESSAGE,
            ieladetIkonu("atteli/pokeball_throw.gif")
        );

        double hpAttieciba = (double) pretinieks.getDziviba() / pretinieks.getMaxDziviba();
        int iespeja = (int) ((1.0 - hpAttieciba) * 80) + 15;
        return new Random().nextInt(100) < iespeja;
    }

    // --- PRETINIEKA GENERESANA UN NOĶERTA POKEMONA PIEVIENOŠANA KOMANDAI ---
    private static Pokemons generetPretinieku(int bazeLimenis) {
        Random r = new Random();
        int lim = Math.max(1, bazeLimenis + r.nextInt(3) - 1);
        int tips = r.nextInt(3);
        if (tips == 0) {
            String[] dati = ELEKTRISKIE_POKEMONI[r.nextInt(ELEKTRISKIE_POKEMONI.length)];
            return new ElektriskaisP(dati[0], "Savvaļas", lim, dati[1]);
        } else if (tips == 1) {
            String[] dati = UDENS_POKEMONI[r.nextInt(UDENS_POKEMONI.length)];
            return new UdensP(dati[0], "Savvaļas", lim, dati[1]);
        } else {
            String[] dati = UGUNS_POKEMONI[r.nextInt(UGUNS_POKEMONI.length)];
            return new UgunsP(dati[0], "Savvaļas", lim, dati[1]);
        }
    }

    private static Pokemons parkopetKaSavu(Pokemons savvalas) {
        if (savvalas instanceof ElektriskaisP) {
            return new ElektriskaisP(savvalas.getVards(), "Spēlētājs", savvalas.getLimenis(), savvalas.getAttelaCels());
        } else if (savvalas instanceof UgunsP) {
            return new UgunsP(savvalas.getVards(), "Spēlētājs", savvalas.getLimenis(), savvalas.getAttelaCels());
        } else {
            return new UdensP(savvalas.getVards(), "Spēlētājs", savvalas.getLimenis(), savvalas.getAttelaCels());
        }
    }

    // --- JAUNA POKEMONA IZVEIDE AR IEVADES PARBAUDEM ---
    private static void izveidotVaiIegutPokemonu() {
        String[] tipi = {"Elektriskais Pokemons", "Ūdens Pokemons", "Uguns Pokemons"};
        int tips = JOptionPane.showOptionDialog(
            null,
            "Izvēlies tipu, kādu Pokemonu vēlies izveidot / iegūt:",
            "Jauns Pokemons",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            tipi,
            tipi[0]
        );
        if (tips == JOptionPane.CLOSED_OPTION) return;

        String[][] saraksts = (tips == 0) ? ELEKTRISKIE_POKEMONI : (tips == 1 ? UDENS_POKEMONI : UGUNS_POKEMONI);
        String[] varianti = new String[saraksts.length + 1];
        for (int i = 0; i < saraksts.length; i++) {
            varianti[i] = saraksts[i][0];
        }
        varianti[saraksts.length] = "Savs nosaukums";

        String izvele = (String) JOptionPane.showInputDialog(
            null,
            "Izvēlies Pokemonu:",
            "Pokemona izvēle",
            JOptionPane.QUESTION_MESSAGE,
            null,
            varianti,
            varianti[0]
        );
        if (izvele == null) return;

        String vards = izvele;
        String attels = (tips == 0) ? "atteli/pikachu.gif" : (tips == 1 ? "atteli/squirtle.gif" : "atteli/charmander.gif");

        if (izvele.equals("Savs nosaukums")) {
            vards = JOptionPane.showInputDialog("Ievadi Pokemona vārdu:");
            if (vards == null || vards.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Vārds nedrīkst būt tukšs!");
                return;
            }
            vards = vards.trim();
        } else {
            for (String[] d : saraksts) {
                if (d[0].equals(izvele)) {
                    attels = d[1];
                    break;
                }
            }
        }

        String treneris = JOptionPane.showInputDialog("Ievadi trenera vārdu:");
        if (treneris == null || treneris.trim().isEmpty()) {
            treneris = "Spēlētājs";
        }

        int limenis = 1;
        try {
            String limTeksts = JOptionPane.showInputDialog("Ievadi līmeni (1 - 50):");
            if (limTeksts == null) return;
            limenis = Integer.parseInt(limTeksts.trim());
            if (limenis < 1 || limenis > 50) {
                limenis = 1;
            }
        } catch (NumberFormatException e) {
            limenis = 1;
        }

        if (tips == 0) {
            manaKomanda.add(new ElektriskaisP(vards, treneris.trim(), limenis, attels));
        } else if (tips == 1) {
            manaKomanda.add(new UdensP(vards, treneris.trim(), limenis, attels));
        } else {
            manaKomanda.add(new UgunsP(vards, treneris.trim(), limenis, attels));
        }

        JOptionPane.showMessageDialog(null, vards + " pievienots tavai komandai!");
    }

    // --- KOMANDAS APLUKOSANA UN METOZU IZSAUKSHANA ---
    private static void aplukotKomandu() {
        if (manaKomanda.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Komanda ir tukša!");
            return;
        }

        String[] saraksts = new String[manaKomanda.size()];
        for (int i = 0; i < manaKomanda.size(); i++) {
            Pokemons p = manaKomanda.get(i);
            saraksts[i] = p.getVards() + " [" + p.getTipsNosaukums() + "] | Līm." + p.getLimenis() +
                          " | HP: " + p.getDziviba() + "/" + p.getMaxDziviba() + " | MP: " + p.getEnergijaMP() + "/" + p.getMaxEnergijaMP();
        }

        String izvele = (String) JOptionPane.showInputDialog(
            null,
            "Izvēlies Pokemonu:",
            "Mani Pokemoni",
            JOptionPane.PLAIN_MESSAGE,
            null,
            saraksts,
            saraksts[0]
        );
        if (izvele == null) return;

        int idx = java.util.Arrays.asList(saraksts).indexOf(izvele);
        Pokemons p = manaKomanda.get(idx);

        String[] darbibas = {"Dziedēt", "Attīstīt (+1 Līmenis)", "Atpakaļ"};
        int d = JOptionPane.showOptionDialog(
            null,
            "Vārds: " + p.getVards() + "\nTips: " + p.getTipsNosaukums() + "\nTreneris: " + p.getTreneris() +
            "\nLīmenis: " + p.getLimenis() + "\nHP: " + p.getDziviba() + "/" + p.getMaxDziviba() +
            "\nMP: " + p.getEnergijaMP() + "/" + p.getMaxEnergijaMP(),
            p.getVards() + " dati",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            ieladetIkonu(p.getAttelaCels()),
            darbibas,
            darbibas[0]
        );

        if (d == 0) {
            p.pilnaAtjaunosana();
            JOptionPane.showMessageDialog(null, p.getVards() + " pilnībā atjaunots!");
        } else if (d == 1) {
            p.attistit();
            JOptionPane.showMessageDialog(null, p.getVards() + " attīstījās līdz " + p.getLimenis() + ". līmenim!");
        }
    }

    // --- DATU SAGLABASANA, IELADE UN DZSESANA FAILA ---
    private static void saglabatDatus() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATU_FAILS))) {
            oos.writeObject(manaKomanda);
            oos.writeInt(uzvarasSkaits);
            oos.writeInt(nokertiSkaits);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Kļūda saglabājot datus: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void ieladetDatus() {
        File fails = new File(DATU_FAILS);
        if (!fails.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fails))) {
            manaKomanda = (ArrayList<Pokemons>) ois.readObject();
            uzvarasSkaits = ois.readInt();
            nokertiSkaits = ois.readInt();
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Neizdevās pilnībā ielādēt iepriekšējos datus.");
        }
    }

    private static void izdzestDatus() {
        int apst = JOptionPane.showConfirmDialog(
            null,
            "Vai tiešām vēlies izdzēst visus saglabātos datus?",
            "Dzēst datus",
            JOptionPane.YES_NO_OPTION
        );

        if (apst == JOptionPane.YES_OPTION) {
            File fails = new File(DATU_FAILS);
            if (fails.exists()) {
                fails.delete();
            }
            manaKomanda.clear();
            uzvarasSkaits = 0;
            nokertiSkaits = 0;
            JOptionPane.showMessageDialog(null, "Saglabātie dati izdzēsti!");
        }
    }

    // --- IKONU / GIF IELADE: saglabā GIF kustību un droši apstrādā trūkstošu failu ---
    private static ImageIcon ieladetIkonu(String cels) {
        File fails = new File(cels);
        if (!fails.exists()) {
            return new ImageIcon();
        }
        return new ImageIcon(cels);
    }

    // --- PALĪGKLASE: mērogo GIF uz norādīto izmēru, saglabājot kustību ---
    private static class MerogotsGifPanelis extends JPanel {
        private final ImageIcon ikona;
        private final int platums;
        private final int augstums;

        public MerogotsGifPanelis(String cels, int platums, int augstums) {
            this.ikona = new File(cels).exists() ? new ImageIcon(cels) : new ImageIcon();
            this.platums = platums;
            this.augstums = augstums;
            setPreferredSize(new Dimension(platums, augstums));
            setMinimumSize(new Dimension(platums, augstums));
            setMaximumSize(new Dimension(platums, augstums));
            setOpaque(false);
            this.ikona.setImageObserver(this);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Image img = ikona.getImage();
            if (img != null) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2.drawImage(img, 0, 0, platums, augstums, this);
            }
        }
    }
}