package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class mfl extends upk {
    public final z8a u;
    public final HashMap v;

    public mfl(z8a z8aVar) {
        super("require");
        this.v = new HashMap();
        this.u = z8aVar;
    }

    @Override // defpackage.upk
    public final dsk a(gi giVar, List list) {
        dsk dskVar;
        u1l.a(1, "require", list);
        String strF = ((fjk) giVar.b).c(giVar, (dsk) list.get(0)).f();
        HashMap map = this.v;
        if (map.containsKey(strF)) {
            return (dsk) map.get(strF);
        }
        HashMap map2 = (HashMap) this.u.t;
        if (map2.containsKey(strF)) {
            try {
                dskVar = (dsk) ((Callable) map2.get(strF)).call();
            } catch (Exception unused) {
                ds.r("Failed to create API implementation: ".concat(String.valueOf(strF)));
                return null;
            }
        } else {
            dskVar = dsk.i;
        }
        if (dskVar instanceof upk) {
            map.put(strF, (upk) dskVar);
        }
        return dskVar;
    }
}
