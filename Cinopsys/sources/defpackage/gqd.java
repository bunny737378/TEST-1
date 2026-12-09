package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class gqd implements u0b {
    public final int q;
    public final ArrayList t;
    public Float u = null;
    public Float v = null;
    public spd w = null;
    public spd x = null;

    public gqd(int i, ArrayList arrayList) {
        this.q = i;
        this.t = arrayList;
    }

    @Override // defpackage.u0b
    public final boolean E() {
        return this.t.contains(this);
    }

    public final int a() {
        return this.q;
    }

    public final void b(spd spdVar) {
        this.w = spdVar;
    }

    public final void c(spd spdVar) {
        this.x = spdVar;
    }
}
