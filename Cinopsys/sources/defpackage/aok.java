package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class aok {
    public static volatile aok a;
    public static final aok b;

    static {
        aok aokVar = new aok();
        Map map = Collections.EMPTY_MAP;
        b = aokVar;
    }

    public static aok a() {
        aok aokVar = a;
        if (aokVar != null) {
            return aokVar;
        }
        synchronized (aok.class) {
            aok aokVar2 = a;
            if (aokVar2 != null) {
                return aokVar2;
            }
            int i = knk.a;
            aok aokVarL = dok.l();
            a = aokVarL;
            return aokVarL;
        }
    }
}
