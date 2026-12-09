package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f29 {
    public static final List a = bn1.O("not found", "not_found", "notfound", "unknown id", "invalid id", "no such", "not in watch history");

    public static final boolean a(y99 y99Var) {
        String str = y99Var.c;
        if (str == null) {
            str = "";
        }
        String str2 = y99Var.a;
        String lowerCase = lra.p(str, " ", str2 != null ? str2 : "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List list = a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (xcg.K0(lowerCase, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean b(y99 y99Var) {
        String str = y99Var.c;
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return xcg.K0(lowerCase, "not in watch history", false);
    }
}
