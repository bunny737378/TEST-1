package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class h25 {
    public static volatile h25 a;
    public static final h25 b;

    static {
        h25 h25Var = new h25();
        Map map = Collections.EMPTY_MAP;
        b = h25Var;
    }

    public static h25 a() {
        h25 h25Var;
        Class cls = rr.a;
        h25 h25Var2 = a;
        if (h25Var2 != null) {
            return h25Var2;
        }
        synchronized (h25.class) {
            h25Var = a;
            if (h25Var == null) {
                Class cls2 = e25.a;
                h25 h25Var3 = null;
                if (cls2 != null) {
                    try {
                        h25Var3 = (h25) cls2.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                h25Var = h25Var3 != null ? h25Var3 : b;
                a = h25Var;
            }
        }
        return h25Var;
    }
}
