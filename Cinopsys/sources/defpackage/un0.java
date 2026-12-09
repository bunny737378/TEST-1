package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class un0 implements nka {
    public static final un0 a = new un0();
    public static final na5 b;
    public static final na5 c;

    static {
        tj0 tj0Var = new tj0(1);
        HashMap map = new HashMap();
        map.put(vfc.class, tj0Var);
        b = new na5("eventsDroppedCount", Collections.unmodifiableMap(new HashMap(map)));
        tj0 tj0Var2 = new tj0(3);
        HashMap map2 = new HashMap();
        map2.put(vfc.class, tj0Var2);
        c = new na5("reason", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        oe8 oe8Var = (oe8) obj;
        oka okaVar = (oka) obj2;
        okaVar.g(b, oe8Var.a);
        okaVar.a(c, oe8Var.b);
    }
}
