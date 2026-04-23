
package de.hft_stuttgart.ip1;

import java.util.*;

class Escape {
    /**
     * Compute the magic number that opens the lock. Once upon a time a knight
     * was captured in a foreign land while trying to rescue his beloved from
     * the stepfather who kept her in jail. He was found guilty of treason, so
     * he was sentenced to death, and the next morning he should be eaten by
     * a dragon.
     *
     * The evening before he would be executed the prison guard told him that
     * there was a door inside the prison cell that would lead the knight to
     * freedom, however it was closed by a combination lock whose combination
     * got lost many years ago. But the following information was kept on an
     * old papyrus:
     * <ul>
     *     <li>The combination contains 10 digits</li>
     *     <li>Every decimal digit appears exactly once in the combination</li>
     *     <li>For all k from 1 to 10 the first k digits are evenly divisible
     *     by k. So the number could start with 123, since 1 is evenly divisible
     *     by 1, 12 is evenly divisible by 2, 123 is evenly divisible by 3. But
     *     it could not start with 1234, because 1234 is not evenly divisible by
     *     4.</li>
     * </ul>
     * Can you help the knight to escape and write a program that computes
     * this number? But hurry up, tomorrow at dawn the knight will be eaten by
     * the dragon!
     * @return The escape number
     */
    public static final int KOMBINATION = 10;
    public static String getEscapeKey() {
        //-
        // This is your homework


       // throw new UnsupportedOperationException("This is your homework");
        return findeZahl("", new HashSet<>());
    }

    private static String findeZahl(String bisher, Set<Integer> benutzt) {
        int position = bisher.length() + 1;

        // Wenn 10 Ziffern verwendet wurden, geben wir die Kombination zurück
        if (position == 11) {
            return bisher;
        }

        for (int i = 0; i <= 9; i++) {
            if (!benutzt.contains(i)) {
                String neueZahl = bisher + i;
                long teilwert = Long.parseLong(neueZahl);

                if (teilwert % position == 0) {
                    benutzt.add(i);
                    String ergebnis = findeZahl(neueZahl, benutzt);
                    if (ergebnis != null) {
                        return ergebnis;
                    }
                    benutzt.remove(i);
                }
            }
        }

        return null;
    }


    public static void main(String[] args) {
        System.out.println(getEscapeKey());
    }
}

