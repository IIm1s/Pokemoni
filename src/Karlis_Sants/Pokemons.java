package uzvards1_uzvards2;

import java.io.Serializable;

// ============================================================================
// ABSTRAKTA BAZES KLASE: apraksta kopigo katram Pokemonam un nodrosina
// iekapsulesanu, abstrakcijas un polimorfisma pamatprincipus.
// ============================================================================
public abstract class Pokemons implements Serializable {
    private static final long serialVersionUID = 1L;

    // --- IEKAPSULETIE ATRIBUTI (privati lauki ar piekluvi caur geteriem/seteriem) ---
    private String vards;
    private String treneris;
    private int limenis;
    private int dziviba;
    private int maxDziviba;
    private int energijaMP;
    private int maxEnergijaMP;
    private boolean paralizets;
    private String attelaCels;

    // --- KONSTRUKTORS: inicialize sakuma vertibas jaunam Pokemonam ---
    public Pokemons(String vards, String treneris, int limenis, int maxDziviba, int maxEnergijaMP, String attelaCels) {
        this.vards = vards;
        this.treneris = treneris;
        this.limenis = limenis;
        this.maxDziviba = maxDziviba;
        this.dziviba = maxDziviba;
        this.maxEnergijaMP = maxEnergijaMP;
        this.energijaMP = maxEnergijaMP;
        this.paralizets = false;
        this.attelaCels = attelaCels;
    }

    // --- ABSTRAKTAS METODES: nav noklusejuma varianta, obligati jaieveido apaksklasem ---
    public abstract String ipasaisUzbrukums(Pokemons pretinieks);

    public abstract String getTipsNosaukums();

    // --- POLIMORFISMA METODE: ir sakuma variants pec noklusejuma ("Aukstais sitiens") ---
    public String parastaisUzbrukums(Pokemons pretinieks) {
        if (this.paralizets && Math.random() < 0.35) {
            return this.vards + " ir paralizēts un nespēj pakustēties šajā gājienā!";
        }
        int bojajums = 10 + (this.limenis * 2);
        String kritZime = "";
        if (Math.random() < 0.15) {
            bojajums = (int) (bojajums * 1.5);
            kritZime = " [KRITISKAIS TRIECIENS!]";
        }
        pretinieks.sanemtBojajumu(bojajums);
        return this.vards + " izmanto Auksto sitienu" + kritZime + " un nodara " + bojajums + " bojājumus!";
    }

    // --- DZIVIBAS, ENERGIJAS (MP) UN ATTISTIBAS METODES ---
    public void sanemtBojajumu(int bojajums) {
        this.dziviba -= bojajums;
        if (this.dziviba < 0) {
            this.dziviba = 0;
        }
    }

    public void dziedet(int daudzums) {
        this.dziviba += daudzums;
        if (this.dziviba > this.maxDziviba) {
            this.dziviba = this.maxDziviba;
        }
        this.energijaMP += 15;
        if (this.energijaMP > this.maxEnergijaMP) {
            this.energijaMP = this.maxEnergijaMP;
        }
        this.paralizets = false;
    }

    public void pilnaAtjaunosana() {
        this.dziviba = this.maxDziviba;
        this.energijaMP = this.maxEnergijaMP;
        this.paralizets = false;
    }

    public void attistit() {
        this.limenis++;
        this.maxDziviba += 15;
        this.maxEnergijaMP += 10;
        pilnaAtjaunosana();
    }

    public boolean teretMP(int daudzums) {
        if (this.energijaMP >= daudzums) {
            this.energijaMP -= daudzums;
            return true;
        }
        return false;
    }

    // --- GETERI UN SETERI: drosha piekluve iekapsuletajiem laukiem ---
    public void setParalizets(boolean paralizets) {
        this.paralizets = paralizets;
    }

    public boolean isParalizets() {
        return paralizets;
    }

    public String getVards() { return vards; }
    public String getTreneris() { return treneris; }
    public void setTreneris(String treneris) { this.treneris = treneris; }
    public int getLimenis() { return limenis; }
    public int getDziviba() { return dziviba; }
    public int getMaxDziviba() { return maxDziviba; }
    public int getEnergijaMP() { return energijaMP; }
    public int getMaxEnergijaMP() { return maxEnergijaMP; }
    public String getAttelaCels() { return attelaCels; }
}