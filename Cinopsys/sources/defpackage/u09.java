package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u09 {
    public final vtg a;
    public final cze b;
    public final n0a c;
    public final xzd d;
    public final lv4 e;

    public /* synthetic */ u09(vtg vtgVar, cze czeVar, n0a n0aVar, xzd xzdVar, lv4 lv4Var, int i) {
        this(vtgVar, (i & 2) != 0 ? null : czeVar, (i & 4) != 0 ? null : n0aVar, (i & 8) != 0 ? null : xzdVar, (i & 16) != 0 ? null : lv4Var);
    }

    public static u09 a(u09 u09Var, vtg vtgVar) {
        return new u09(vtgVar, u09Var.b, u09Var.c, u09Var.d, u09Var.e);
    }

    public final vtg b() {
        return this.a;
    }

    public final lv4 c() {
        return this.e;
    }

    public final n0a d() {
        return this.c;
    }

    public final xzd e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u09)) {
            return false;
        }
        u09 u09Var = (u09) obj;
        return e77.i(this.a, u09Var.a) && e77.i(this.b, u09Var.b) && e77.i(this.c, u09Var.c) && e77.i(this.d, u09Var.d) && e77.i(this.e, u09Var.e);
    }

    public final cze f() {
        return this.b;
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
        return "MdblistPushItem(entry=" + this.a + ", show=" + this.b + ", movie=" + this.c + ", season=" + this.d + ", episode=" + this.e + ")";
    }

    public u09(vtg vtgVar, cze czeVar, n0a n0aVar, xzd xzdVar, lv4 lv4Var) {
        vtgVar.getClass();
        this.a = vtgVar;
        this.b = czeVar;
        this.c = n0aVar;
        this.d = xzdVar;
        this.e = lv4Var;
    }
}
