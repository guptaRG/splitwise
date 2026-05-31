package util;

import constants.IntegerConstants;

public class NumberUtil {

    public static long applyPercentPoints(long percentPoints, long value) {
        return value * percentPoints / (long)(IntegerConstants.Percent100 * 100);
    }
}
