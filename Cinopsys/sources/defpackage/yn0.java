package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class yn0 implements nka {
    public static final yn0 a = new yn0();
    public static final na5 b;
    public static final na5 c;

    static {
        tj0 tj0Var = new tj0(1);
        HashMap map = new HashMap();
        map.put(vfc.class, tj0Var);
        b = new na5("startMs", Collections.unmodifiableMap(new HashMap(map)));
        tj0 tj0Var2 = new tj0(2);
        HashMap map2 = new HashMap();
        map2.put(vfc.class, tj0Var2);
        c = new na5("endMs", Collections.unmodifiableMap(new HashMap(map2)));
    }

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        uah uahVar = (uah) obj;
        oka okaVar = (oka) obj2;
        okaVar.g(b, uahVar.a);
        okaVar.g(c, uahVar.b);
    }
}
