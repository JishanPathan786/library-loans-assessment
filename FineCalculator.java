
package com.library.loans.util;

import java.util.List;

public class FineCalculator {

    public static long totalFineCents(List<Integer> loans) {

        long total = 0;

        for (Integer days : loans) {

            if (days == null) {
                continue;
            }

            if (days <= 2) {
                continue;
            } 
            else if (days <= 7) {
                total += (days - 2) * 50;
            } 
            else {
                total += (5 * 50) + ((days - 7) * 100);
            }
        }

        return total;
    }
}
