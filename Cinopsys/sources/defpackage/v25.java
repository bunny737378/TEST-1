package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v25 {
    public final LinkedHashMap a;

    public v25(x25 x25Var) {
        this.a = jk8.d0(x25Var.a);
    }

    public final void a(w25 w25Var, Object obj) {
        LinkedHashMap linkedHashMap = this.a;
        if (obj != null) {
            linkedHashMap.put(w25Var, obj);
        } else {
            linkedHashMap.remove(w25Var);
        }
    }

    public v25() {
        this.a = new LinkedHashMap();
    }
}
