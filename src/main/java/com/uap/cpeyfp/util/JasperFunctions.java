package com.uap.cpeyfp.util;

import net.sf.jasperreports.functions.standard.DateTimeFunctions;

import java.util.Date;

public class JasperFunctions {
    private static final DateTimeFunctions dameTimeFunctions = new DateTimeFunctions();
    public static Date NOW() {
        return dameTimeFunctions.NOW();
    }

    public static Date TODAY() {
        return dameTimeFunctions.TODAY();
    }

    public static String DATEFORMAT(Date dateObj, String formatPattern) {
        return dameTimeFunctions.DATEFORMAT(dateObj, formatPattern);
    }
}