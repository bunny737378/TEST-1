package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class sn0 implements nka {
    public static final sn0 a = new sn0();
    public static final na5 b;
    public static final na5 c;
    public static final na5 d;
    public static final na5 e;

    static {
        tj0 tj0Var = new tj0(1);
        HashMap map = new HashMap();
        map.put(vfc.class, tj0Var);
        b = new na5("window", Collections.unmodifiableMap(new HashMap(map)));
        tj0 tj0Var2 = new tj0(2);
        HashMap map2 = new HashMap();
        map2.put(vfc.class, tj0Var2);
        c = new na5("logSourceMetrics", Collections.unmodifiableMap(new HashMap(map2)));
        tj0 tj0Var3 = new tj0(3);
        HashMap map3 = new HashMap();
        map3.put(vfc.class, tj0Var3);
        d = new na5("globalMetrics", Collections.unmodifiableMap(new HashMap(map3)));
        tj0 tj0Var4 = new tj0(4);
        HashMap map4 = new HashMap();
        map4.put(vfc.class, tj0Var4);
        e = new na5("appNamespace", Collections.unmodifiableMap(new HashMap(map4)));
    }

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        yh2 yh2Var = (yh2) obj;
        oka okaVar = (oka) obj2;
        okaVar.a(b, yh2Var.a);
        okaVar.a(c, yh2Var.b);
        okaVar.a(d, yh2Var.c);
        okaVar.a(e, yh2Var.d);
    }
}
