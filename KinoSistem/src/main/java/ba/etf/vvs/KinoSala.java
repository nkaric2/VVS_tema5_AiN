package ba.etf.vvs;

import java.util.ArrayList;
import java.util.List;

public class KinoSala {

    private boolean[][] mjesta;

    public KinoSala(int brojRedova, int brojMjestaURedu) {
        mjesta = new boolean[brojRedova][brojMjestaURedu];
    }

    public boolean jeSlobodno(int red, int mjesto) {
        return !mjesta[red][mjesto];
    }

    public void zauzmiMjesto(int red, int mjesto) {
        mjesta[red][mjesto] = true;
    }

    public void oslobodiMjesto(int red, int mjesto) {
        mjesta[red][mjesto] = false;
    }

    public int brojSlobodnihMjesta() {
        int broj = 0;

        for (int i = 0; i < mjesta.length; i++) {
            for (int j = 0; j < mjesta[i].length; j++) {
                if (!mjesta[i][j]) {
                    broj++;
                }
            }
        }

        return broj;
    }

    public List<String> pronadjiSusjednaMjesta(int broj) {

        List<String> rezultat = new ArrayList<>();

        if (broj <= 0) {
            return rezultat;
        }

        for (int i = 0; i < mjesta.length; i++) {

            int uzastopna = 0;

            for (int j = 0; j < mjesta[i].length; j++) {

                if (!mjesta[i][j]) {
                    uzastopna++;
                } else {
                    uzastopna = 0;
                }

                if (uzastopna == broj) {

                    for (int k = j - broj + 1; k <= j; k++) {
                        rezultat.add(
                                (char) ('A' + i) + String.valueOf(k + 1)
                        );
                    }

                    return rezultat;
                }
            }
        }

        return rezultat;
    }
}