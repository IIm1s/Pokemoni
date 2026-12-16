package uzvards1_uzvards2;

import java.util.Random;

// ============================================================================
// UGUNS TIPA APAKSKLASE: manto no Pokemons, realizē "Liesmu triecienu"
// (ar apdedzinasanas iespeju) un aktivizē karsto auru pie parasta uzbrukuma.
// ============================================================================
public class UgunsP extends Pokemons {
    private static final long serialVersionUID = 1L;

    // --- UGUNS TIPA ATRIBUTI ---
    private int liesmasSpeks;
    private int apdedzinasanasIespeja;
    private int degosanasBojajums;
    private boolean karstaAura;

    // --- KONSTRUKTORS ---
    public UgunsP(String vards, String treneris, int limenis, String attelaCels) {
        super(vards, treneris, limenis, 85 + (limenis * 11), 58 + (limenis * 5), attelaCels);
        this.liesmasSpeks = 18 + (limenis * 2);
        this.apdedzinasanasIespeja = 30;
        this.degosanasBojajums = 7;
        this.karstaAura = false;
    }

    @Override
    public String getTipsNosaukums() {
        return "Uguns";
    }

    // --- ABSTRAKTAS METODES REALIZACIJA: Liesmu trieciens ---
    @Override
    public String ipasaisUzbrukums(Pokemons pretinieks) {
        if (isParalizets() && Math.random() < 0.35) {
            return getVards() + " ir paralizēts un nespēj izpildīt Liesmu triecienu!";
        }

        int mpMaksa = 20;
        if (!teretMP(mpMaksa)) {
            return getVards() + " nepietiek MP Liesmu triecienam! (Vajag " + mpMaksa + " MP)";
        }

        int bojajums = 21 + (getLimenis() * 3) + (liesmasSpeks / 3);
        if (pretinieks instanceof UdensP) {
            bojajums = (int) (bojajums * 0.75);
        } else if (pretinieks instanceof ElektriskaisP) {
            bojajums = (int) (bojajums * 1.15);
        }

        pretinieks.sanemtBojajumu(bojajums);
        String zina = getVards() + " izmanto Liesmu triecienu (-" + mpMaksa + " MP) un nodara " + bojajums + " bojājumus!";

        if (new Random().nextInt(100) < apdedzinasanasIespeja) {
            pretinieks.sanemtBojajumu(degosanasBojajums);
            zina += " Pretinieks apdedzināts (-" + degosanasBojajums + " papildu HP)!";
        }
        return zina;
    }

    // --- POLIMORFISMS: pievieno karstās auras papildu bojājumus ---
    @Override
    public String parastaisUzbrukums(Pokemons pretinieks) {
        String pamat = super.parastaisUzbrukums(pretinieks);
        int karstsPapildus = aktivizetKarstoAuru();
        pretinieks.sanemtBojajumu(karstsPapildus);
        return pamat + " [Karstā aura +" + karstsPapildus + " uguns bojājumi]";
    }

    // --- UGUNS POKEMONA PAPILDU METODES ---
    public int aktivizetKarstoAuru() {
        this.karstaAura = true;
        return 3 + (getLimenis() / 2);
    }

    public void uzlabotLiesmuSpeku(int papildus) {
        this.liesmasSpeks += papildus;
        if (this.apdedzinasanasIespeja < 65) {
            this.apdedzinasanasIespeja += 5;
        }
    }

    public boolean irKarstaAuraAktiva() {
        return karstaAura;
    }

    @Override
    public void attistit() {
        super.attistit();
        uzlabotLiesmuSpeku(4);
    }
}