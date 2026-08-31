public class Spieler {
    private String name;
    private int lebenspunkte;
    private int level;
    private int gold;

    public Spieler(String name, int lebenspunkte, int level, int gold) {
        this.name = name;
        this.lebenspunkte = lebenspunkte;
        this.level = level;
        this.gold = gold;
    }

    public void zeigeStatus() {
        System.out.println("Name: " + name + " | Lebenspunkte: " + lebenspunkte + " | Level: " + level + " | Gold: " + gold);
    }

    public void findeGold(int menge) {
        gold = gold + menge;
    }

    public void erhalteSchaden(int schaden) {
        lebenspunkte = lebenspunkte - schaden;
        if (lebenspunkte < 0) {
            lebenspunkte = 0;
        }
    }

    public void heilen(int punkte) {
        lebenspunkte = lebenspunkte + punkte;
        if (lebenspunkte > 100) {
            lebenspunkte = 100;
        }
    }

    public String getName() {
        return name;
    }

    public int getLebenspunkte() {
        return lebenspunkte;
    }

    public int getLevel() {
        return level;
    }

    public int getGold() {
        return gold;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        if (level > 1 && level < 100) {
            this.level = level;
        } else {
            System.out.println("Ungueltiges Level: " + level);
        }
    }

    public void setLebenspunkte(int lebenspunkte) {
        if (lebenspunkte > 0 && lebenspunkte < 100) {
            this.lebenspunkte = lebenspunkte;
        } else {
            System.out.println("Ungueltige Lebenspunkte: " + lebenspunkte);
        }
    }

    public static void main(String[] args) {
        Spieler spieler1 = new Spieler("Kurt", 100, 1, 50);
        Spieler spieler2 = new Spieler("Luna", 80, 3, 120);

        spieler1.zeigeStatus();
        spieler2.zeigeStatus();

        System.out.println("--- Aufgabe 4 ---");
        spieler1.findeGold(25);
        spieler1.erhalteSchaden(30);
        spieler1.heilen(10);
        spieler1.zeigeStatus();

        spieler1.erhalteSchaden(200);
        spieler1.zeigeStatus();

        spieler1.heilen(500);
        spieler1.zeigeStatus();

        spieler2.findeGold(80);
        spieler2.erhalteSchaden(15);
        spieler2.heilen(50);
        spieler2.zeigeStatus();

        System.out.println("--- Aufgabe 6 ---");
        System.out.println(spieler1.getName());
        System.out.println(spieler1.getLebenspunkte());
        System.out.println(spieler1.getLevel());
        System.out.println(spieler1.getGold());

        System.out.println("--- Aufgabe 7 ---");
        spieler1.setName("Kurt der Grosse");
        spieler1.setLevel(5);
        spieler1.setLebenspunkte(60);
        spieler1.zeigeStatus();

        spieler1.setLevel(0);
        spieler1.setLevel(150);
        spieler1.setLebenspunkte(0);
        spieler1.setLebenspunkte(120);
        spieler1.zeigeStatus();
    }
}
