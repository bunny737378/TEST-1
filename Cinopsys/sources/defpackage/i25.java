package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i25 {
    public static volatile i25 a;
    public static final i25 b;

    static {
        i25 i25Var = new i25();
        Map map = Collections.EMPTY_MAP;
        b = i25Var;
    }

    public static i25 a() {
        i25 i25Var;
        Class cls = sr.a;
        i25 i25Var2 = a;
        if (i25Var2 != null) {
            return i25Var2;
        }
        synchronized (i25.class) {
            i25Var = a;
            if (i25Var == null) {
                Class cls2 = f25.a;
                i25 i25Var3 = null;
                if (cls2 != null) {
                    try {
                        i25Var3 = (i25) cls2.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                i25Var = i25Var3 != null ? i25Var3 : b;
                a = i25Var;
            }
        }
        return i25Var;
    }
}
