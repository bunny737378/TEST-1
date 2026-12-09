package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rkg {
    public final wv0 a;
    public final v2 b;
    public final boolean c;
    public final deb d;

    public rkg(wv0 wv0Var, v2 v2Var, boolean z, deb debVar) {
        wv0Var.getClass();
        v2Var.getClass();
        debVar.getClass();
        this.a = wv0Var;
        this.b = v2Var;
        this.c = z;
        this.d = debVar;
    }

    public final hw0 a(wv0 wv0Var) {
        wv0Var.getClass();
        for (hw0 hw0Var : this.b) {
            if (hw0Var.a == wv0Var) {
                return hw0Var;
            }
        }
        vbd.m("Collection contains no element matching the predicate.");
        return null;
    }

    public final boolean b(wv0 wv0Var) {
        wv0Var.getClass();
        if (this.c) {
            return true;
        }
        deb debVar = this.d;
        return debVar.contains(wv0Var) || debVar.contains(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rkg)) {
            return false;
        }
        rkg rkgVar = (rkg) obj;
        return this.a == rkgVar.a && e77.i(this.b, rkgVar.b) && this.c == rkgVar.c && e77.i(this.d, rkgVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + tb2.d(ee6.e(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "SyncBackendsState(active=" + this.a + ", backends=" + this.b + ", isSyncing=" + this.c + ", leased=" + this.d + ")";
    }

    public rkg(v2 v2Var, wv0 wv0Var) {
        this(wv0Var, v2Var, false, deb.v);
    }
}
