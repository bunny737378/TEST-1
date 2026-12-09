package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class tn0 implements nka {
    public static final tn0 a = new tn0();
    public static final na5 b;

    static {
        tj0 tj0Var = new tj0(1);
        HashMap map = new HashMap();
        map.put(vfc.class, tj0Var);
        b = new na5("storageMetrics", Collections.unmodifiableMap(new HashMap(map)));
    }

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        ((oka) obj2).a(b, ((q26) obj).a);
    }
}
