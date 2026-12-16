package uzvards1_uzvards2;

import java.util.Random;

// ============================================================================
// ELEKTRISKA TIPA APAKSKLASE: manto no Pokemons, realizē ipaso uzbrukumu
// ("Perkona shoks" ar paralizes iespeju) un papildina parasto uzbrukumu.
// ============================================================================
public class ElektriskaisP extends Pokemons {
    private static final long serialVersionUID = 1L;

    // --- ELEKTRISKA TIPA ATRIBUTS ---
    private int paralizesIespeja;

    // --- KONSTRUKTORS: izsauc bazes klases konstruktoru un iestata MP/HP ---
    public ElektriskaisP(String vards, String treneris, int limenis, String attelaCels) {
        super(vards, treneris, limenis, 80 + (limenis * 10), 55 + (limenis * 5), attelaCels);
        this.paralizesIespeja = 35;
    }

    @Override
    public String getTipsNosaukums() {
        return "Elektriskais";
    }

    // --- ABSTRAKTAS METODES REALIZACIJA: Perkona shoks (tere MP, var paralizet) ---
    @Override
    public String ipasaisUzbrukums(Pokemons pretinieks) {
        if (isParalizets() && Math.random() < 0.35) {
            return getVards() + " ir paralizēts un nespēj izpildīt Pērkona šoku!";
        }

        int mpMaksa = 20;
        if (!teretMP(mpMaksa)) {
            return getVards() + " nepietiek MP Pērkona šokam! (Vajag " + mpMaksa + " MP)";
        }

        int bojajums = 22 + (getLimenis() * 3);
        if (pretinieks instanceof UdensP) {
            bojajums = (int) (bojajums * 1.35);
        }

        pretinieks.sanemtBojajumu(bojajums);
        String zina = getVards() + " izmanto Pērkona šoku (-" + mpMaksa + " MP) un nodara " + bojajums + " bojājumus!";

        if (new Random().nextInt(100) < paralizesIespeja) {
            pretinieks.setParalizets(true);
            pretinieks.sanemtBojajumu(8);
            zina += " Pretinieks paralizēts (+8 papildu bojājumi)!";
        }
        return zina;
    }

    // --- POLIMORFISMS: izsauc sakuma "Auksto sitienu" un pievieno dzirksteles bojajumu ---
    @Override
    public String parastaisUzbrukums(Pokemons pretinieks) {
        String pamat = super.parastaisUzbrukums(pretinieks);
        pretinieks.sanemtBojajumu(3);
        return pamat + " (+3 dzirksteles bojājumi)";
    }
}