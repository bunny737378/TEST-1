package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ys6 {
    public static final z1d a = new z1d("imdb\\.com/(title|name)/((?:tt|nm)\\d+)");
    public static final z1d b = new z1d("(?:tt|nm)\\d{5,10}");

    public static xs6 a(String str) {
        str.getClass();
        String string = xcg.y1(str).toString();
        ol8 ol8VarA = a.a(0, string);
        if (ol8VarA != null) {
            return new xs6((String) ((ml8) ol8VarA.a()).get(2));
        }
        if (b.e(string)) {
            return new xs6(string);
        }
        return null;
    }

    public static boolean b(String str) {
        return b.e(str);
    }

    public static String c(String str) {
        str.getClass();
        String lowerCase = xcg.y1(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
