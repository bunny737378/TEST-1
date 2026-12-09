package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class fn {
    public final gy0 a;
    public volatile LinkedHashMap b = new LinkedHashMap();

    public fn(gy0 gy0Var) {
        this.a = gy0Var;
    }

    public final void a(String str, String str2, gt5 gt5Var, gt5 gt5Var2) {
        List listM0 = ze0.M0(new String[]{str, str2});
        k3b k3bVar = new k3b(gt5Var, gt5Var2);
        synchronized (this) {
            boolean zContainsKey = this.b.containsKey(listM0);
            LinkedHashMap linkedHashMap = this.b;
            if (zContainsKey) {
                Object obj = linkedHashMap.get(listM0);
                obj.getClass();
                ((List) obj).add(k3bVar);
            } else {
                linkedHashMap.put(listM0, bn1.R(k3bVar));
                gy0 gy0Var = this.a;
                iq4 iq4Var = new iq4(str2, str);
                lz3 lz3Var = lz3.NONE;
                z zVar = new z(this, listM0, (byte) 9);
                nb nbVar = new nb(this, listM0, (byte) 2);
                lz3Var.getClass();
                gy0.o(new uv0(gy0Var, iq4Var, (Map) null, (String) null, zVar, nbVar), (sc4) gy0Var.t, lz3Var);
            }
        }
    }
}
