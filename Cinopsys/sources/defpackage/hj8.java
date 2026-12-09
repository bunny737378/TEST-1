package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hj8 extends m2 {
    @Override // defpackage.et5
    public final Object b() {
        Map map = this.q;
        zi8 zi8Var = new zi8(map.size());
        for (Map.Entry entry : map.entrySet()) {
            zi8Var.put(entry.getKey(), ((jgc) entry.getValue()).b());
        }
        return zi8Var.b();
    }
}
