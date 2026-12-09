package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class tmd {
    public final LinkedHashMap a;
    public final bm2 b;

    public tmd() {
        this.a = new LinkedHashMap();
        this.b = new bm2(np4.q);
    }

    public final void a(String str) {
        List list = vmd.a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Class) it.next()).isInstance(str)) {
                    Object obj = this.a.get("nav_back_stack");
                    d3a d3aVar = obj instanceof d3a ? (d3a) obj : null;
                    if (d3aVar != null) {
                        d3aVar.i(str);
                    }
                    this.b.s("nav_back_stack", str);
                    return;
                }
            }
        }
        vbd.r(str.getClass(), " into saved state", "Can't put value with type ");
    }

    public tmd(zi8 zi8Var) {
        this.a = new LinkedHashMap();
        this.b = new bm2(zi8Var);
    }
}
