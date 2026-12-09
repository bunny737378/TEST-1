package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wkg {
    public final wv0 a;
    public final boolean b;
    public final rg5 c;

    public wkg(wv0 wv0Var, boolean z, rg5 rg5Var) {
        wv0Var.getClass();
        rg5Var.getClass();
        this.a = wv0Var;
        this.b = z;
        this.c = rg5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wkg)) {
            return false;
        }
        wkg wkgVar = (wkg) obj;
        return this.a == wkgVar.a && this.b == wkgVar.b && e77.i(this.c, wkgVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + tb2.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "SyncCycle(backend=" + this.a + ", authed=" + this.b + ", progress=" + this.c + ")";
    }
}
