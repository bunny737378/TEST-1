package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c17 {
    public static final Set a = ze0.f1(new v42[]{v42.t, v42.u, v42.v});

    public static final String a(String str) {
        String string = str != null ? xcg.y1(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return "";
        }
        int i = 1;
        if (string.length() > 1 && Character.isHighSurrogate(string.charAt(0)) && Character.isLowSurrogate(string.charAt(1))) {
            i = 2;
        }
        while (i < string.length()) {
            int type = Character.getType(string.charAt(i));
            v42.q.getClass();
            if (!a.contains(ae0.q(type))) {
                break;
            }
            i++;
        }
        String upperCase = string.substring(0, i).toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }
}
