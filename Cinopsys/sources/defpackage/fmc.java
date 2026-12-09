package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fmc {
    public final vtg a;
    public final cze b;
    public final n0a c;
    public final xzd d;
    public final lv4 e;

    public fmc(vtg vtgVar, cze czeVar, n0a n0aVar, xzd xzdVar, lv4 lv4Var, int i) {
        czeVar = (i & 2) != 0 ? null : czeVar;
        n0aVar = (i & 4) != 0 ? null : n0aVar;
        xzdVar = (i & 8) != 0 ? null : xzdVar;
        lv4Var = (i & 16) != 0 ? null : lv4Var;
        vtgVar.getClass();
        this.a = vtgVar;
        this.b = czeVar;
        this.c = n0aVar;
        this.d = xzdVar;
        this.e = lv4Var;
    }

    public final vtg a() {
        return this.a;
    }

    public final lv4 b() {
        return this.e;
    }

    public final n0a c() {
        return this.c;
    }

    public final cze d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fmc)) {
            return false;
        }
        fmc fmcVar = (fmc) obj;
        return e77.i(this.a, fmcVar.a) && e77.i(this.b, fmcVar.b) && e77.i(this.c, fmcVar.c) && e77.i(this.d, fmcVar.d) && e77.i(this.e, fmcVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cze czeVar = this.b;
        int iHashCode2 = (iHashCode + (czeVar == null ? 0 : czeVar.hashCode())) * 31;
        n0a n0aVar = this.c;
        int iHashCode3 = (iHashCode2 + (n0aVar == null ? 0 : n0aVar.hashCode())) * 31;
        xzd xzdVar = this.d;
        int iHashCode4 = (iHashCode3 + (xzdVar == null ? 0 : xzdVar.hashCode())) * 31;
        lv4 lv4Var = this.e;
        return iHashCode4 + (lv4Var != null ? lv4Var.hashCode() : 0);
    }

    public final String toString() {
        return "QueueEntryWithEntity(entry=" + this.a + ", show=" + this.b + ", movie=" + this.c + ", season=" + this.d + ", episode=" + this.e + ")";
    }
}
