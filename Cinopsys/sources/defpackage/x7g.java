package defpackage;

import android.icu.text.DateFormat;
import android.icu.text.DateFormatSymbols;
import android.icu.text.DateTimePatternGenerator;
import android.icu.text.SimpleDateFormat;
import android.icu.util.TimeZone;
import android.icu.util.ULocale;
import j$.time.DayOfWeek;
import j$.time.Month;
import j$.time.format.TextStyle;
import java.text.NumberFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x7g {
    public static final z1d a = new z1d("(?<=y)[^yML]*$");

    public static final String a(String str) {
        str.getClass();
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        hu huVar = hu.a;
        sb.append((Object) jn4.g0(cCharAt, hu.b));
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static final String b(long j, gt5 gt5Var, gt5 gt5Var2) {
        if (j >= 1000) {
            Object objJ = gt5Var2.j(Long.valueOf(j));
            String str = (String) objJ;
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    objJ = null;
                    break;
                }
                if (Character.isLetter(str.charAt(i))) {
                    break;
                }
                i++;
            }
            String str2 = (String) objJ;
            if (str2 != null) {
                return str2;
            }
        }
        return (String) gt5Var.j(Long.valueOf(j));
    }

    public static final String c(int i, TextStyle textStyle) {
        textStyle.getClass();
        if (textStyle != TextStyle.NARROW) {
            DayOfWeek dayOfWeekOf = DayOfWeek.of(i);
            hu huVar = hu.a;
            String displayName = dayOfWeekOf.getDisplayName(textStyle, hu.b);
            displayName.getClass();
            return displayName;
        }
        hu huVar2 = hu.a;
        DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(ULocale.forLocale(hu.b));
        dateFormatSymbols.getClass();
        String[] weekdays = dateFormatSymbols.getWeekdays(1, 2);
        weekdays.getClass();
        return weekdays[(i % 7) + 1];
    }

    public static final String d(long j) {
        hu huVar = hu.a;
        String str = NumberFormat.getIntegerInstance(hu.b).format(j);
        str.getClass();
        return str;
    }

    public static final String e(ea8 ea8Var, String str) {
        hu huVar = hu.a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, hu.c());
        instanceForSkeleton.getClass();
        instanceForSkeleton.setTimeZone(TimeZone.GMT_ZONE);
        String str2 = instanceForSkeleton.format(new Date(ea8Var.q.toEpochDay() * 86400000));
        str2.getClass();
        return str2;
    }

    public static final String f(double d) {
        hu huVar = hu.a;
        NumberFormat numberInstance = NumberFormat.getNumberInstance(hu.b);
        numberInstance.setMinimumFractionDigits(1);
        numberInstance.setMaximumFractionDigits(1);
        String str = numberInstance.format(d);
        str.getClass();
        return str;
    }

    public static final String g(float f) {
        hu huVar = hu.a;
        String str = NumberFormat.getPercentInstance(hu.b).format(f);
        str.getClass();
        return str;
    }

    public static final String h(ea8 ea8Var) {
        hu huVar = hu.a;
        Locale localeC = hu.c();
        String bestPattern = DateTimePatternGenerator.getInstance(localeC).getBestPattern("yMMM");
        bestPattern.getClass();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(a.g(bestPattern, ""), localeC);
        simpleDateFormat.setTimeZone(TimeZone.GMT_ZONE);
        String str = simpleDateFormat.format(new Date(ea8Var.q.toEpochDay() * 86400000));
        str.getClass();
        return str;
    }

    public static final String i(double d) {
        Double dValueOf = Double.valueOf(d);
        if (d % 1.0d == 0.0d) {
            dValueOf = null;
        }
        if (dValueOf == null) {
            return d((long) d);
        }
        return d % 1.0d == 0.0d ? String.valueOf((int) d) : String.valueOf(d);
    }

    public static final String j(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        String strReplace = str.replace(' ', (char) 160);
        strReplace.getClass();
        int iCharCount = 0;
        int i = -1;
        while (iCharCount < strReplace.length()) {
            int iCodePointAt = strReplace.codePointAt(iCharCount);
            if (i >= 0 && (Character.getType(i) == 20 || ((i != 160 && Character.isSpaceChar(i)) || Character.isIdeographic(i) || Character.getType(iCodePointAt) == 20 || ((iCodePointAt != 160 && Character.isSpaceChar(iCodePointAt)) || Character.isIdeographic(iCodePointAt))))) {
                sb.append((char) 8288);
            }
            sb.appendCodePoint(iCodePointAt);
            iCharCount += Character.charCount(iCodePointAt);
            i = iCodePointAt;
        }
        return sb.toString();
    }

    public static final String k(int i, TextStyle textStyle) {
        textStyle.getClass();
        if (textStyle != TextStyle.NARROW) {
            Month monthOf = Month.of(i);
            hu huVar = hu.a;
            String displayName = monthOf.getDisplayName(textStyle, hu.b);
            displayName.getClass();
            return displayName;
        }
        hu huVar2 = hu.a;
        DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(ULocale.forLocale(hu.b));
        dateFormatSymbols.getClass();
        String str = dateFormatSymbols.getMonths(1, 2)[i - 1];
        str.getClass();
        return str;
    }
}
