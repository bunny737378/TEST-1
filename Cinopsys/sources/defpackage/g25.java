package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class g25 {
    public static volatile g25 a;
    public static final g25 b;

    static {
        g25 g25Var = new g25();
        Map map = Collections.EMPTY_MAP;
        b = g25Var;
    }

    public static g25 a() {
        g25 g25Var;
        ufc ufcVar = ufc.c;
        g25 g25Var2 = a;
        if (g25Var2 != null) {
            return g25Var2;
        }
        synchronized (g25.class) {
            g25Var = a;
            if (g25Var == null) {
                Class cls = d25.a;
                g25 g25Var3 = null;
                if (cls != null) {
                    try {
                        g25Var3 = (g25) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                g25Var = g25Var3 != null ? g25Var3 : b;
                a = g25Var;
            }
        }
        return g25Var;
    }
}
