package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uwi implements id7 {
    public static final uwi a = new uwi();
    public static final aw7 b;
    public static final i9e c;

    static {
        ocg ocgVar = ocg.a;
        aw7 aw7VarK = rn3.k(ocgVar, ocgVar);
        b = aw7VarK;
        c = aw7VarK.c;
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        twi twiVarValueOf;
        Map map = (Map) jv3Var.e(b);
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            entry.getClass();
            try {
                String upperCase = ((String) entry.getKey()).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                twiVarValueOf = twi.valueOf(upperCase);
            } catch (IllegalArgumentException unused) {
                twiVarValueOf = null;
            }
            if (twiVarValueOf != null) {
                linkedHashMap.put(twiVarValueOf, entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((Map) obj).getClass();
    }

    @Override // defpackage.id7
    public final i9e e() {
        return c;
    }
}
