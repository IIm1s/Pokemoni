package uzvards1_uzvards2;

// ============================================================================
// UDENS TIPA APAKSKLASE: manto no Pokemons, realizē "Udens lielgabalu"
// (nodara bojajumus un atjauno nedaudz HP) un papildina parasto uzbrukumu.
// ============================================================================
public class UdensP extends Pokemons {
    private static final long serialVersionUID = 1L;

    // --- UDENS TIPA ATRIBUTS ---
    private int udensSpiediens;

    // --- KONSTRUKTORS ---
    public UdensP(String vards, String treneris, int limenis, String attelaCels) {
        super(vards, treneris, limenis, 95 + (limenis * 12), 60 + (limenis * 5), attelaCels);
        this.udensSpiediens = 15;
    }

    @Override
    public String getTipsNosaukums() {
        return "Ūdens";
    }

    // --- ABSTRAKTAS METODES REALIZACIJA: Udens lielgabals ---
    @Override
    public String ipasaisUzbrukums(Pokemons pretinieks) {
        if (isParalizets() && Math.random() < 0.35) {
            return getVards() + " ir paralizēts un nespēj izpildīt Ūdens lielgabalu!";
        }

        int mpMaksa = 20;
        if (!teretMP(mpMaksa)) {
            return getVards() + " nepietiek MP Ūdens lielgabalam! (Vajag " + mpMaksa + " MP)";
        }

        int bojajums = 19 + (getLimenis() * 3) + (udensSpiediens / 3);
        if (pretinieks instanceof UgunsP) {
            bojajums = (int) (bojajums * 1.35);
        } else if (pretinieks instanceof ElektriskaisP) {
            bojajums = (int) (bojajums * 1.15);
        }

        pretinieks.sanemtBojajumu(bojajums);
        dziedet(6);
        return getVards() + " izmanto Ūdens lielgabalu (-" + mpMaksa + " MP), nodara " + bojajums + " bojājumus un atjauno 6 HP!";
    }

    // --- POLIMORFISMS: papildina noklusejuma uzbrukumu ---
    @Override
    public String parastaisUzbrukums(Pokemons pretinieks) {
        String pamat = super.parastaisUzbrukums(pretinieks);
        return pamat + " (Ūdens šļakata)";
    }
}