package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a3b {
    public final v2 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final yd9 e;
    public final b3b f;

    public a3b(v2 v2Var, boolean z, boolean z2, boolean z3, yd9 yd9Var, b3b b3bVar) {
        v2Var.getClass();
        this.a = v2Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = yd9Var;
        this.f = b3bVar;
    }

    public static a3b a(a3b a3bVar, v2 v2Var, boolean z, boolean z2, boolean z3, yd9 yd9Var, b3b b3bVar, int i) {
        if ((i & 1) != 0) {
            v2Var = a3bVar.a;
        }
        v2 v2Var2 = v2Var;
        if ((i & 2) != 0) {
            z = a3bVar.b;
        }
        boolean z4 = z;
        if ((i & 4) != 0) {
            z2 = a3bVar.c;
        }
        boolean z5 = z2;
        if ((i & 8) != 0) {
            z3 = a3bVar.d;
        }
        boolean z6 = z3;
        if ((i & 16) != 0) {
            yd9Var = a3bVar.e;
        }
        yd9 yd9Var2 = yd9Var;
        if ((i & 32) != 0) {
            b3bVar = a3bVar.f;
        }
        a3bVar.getClass();
        v2Var2.getClass();
        return new a3b(v2Var2, z4, z5, z6, yd9Var2, b3bVar);
    }

    public final boolean b() {
        b3b b3bVar = this.f;
        return (b3bVar == null || !b3bVar.b() || this.c || this.b) ? false : true;
    }

    public final a3b c() {
        b3b b3bVar = this.f;
        return a(this, null, false, false, false, null, b3bVar != null ? b3b.a(b3bVar, b3bVar.a) : null, 27);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3b)) {
            return false;
        }
        a3b a3bVar = (a3b) obj;
        return e77.i(this.a, a3bVar.a) && this.b == a3bVar.b && this.c == a3bVar.c && this.d == a3bVar.d && e77.i(this.e, a3bVar.e) && e77.i(this.f, a3bVar.f);
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        yd9 yd9Var = this.e;
        int iHashCode = (iD + (yd9Var == null ? 0 : yd9Var.hashCode())) * 31;
        b3b b3bVar = this.f;
        return iHashCode + (b3bVar != null ? b3bVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaginatedState(items=");
        sb.append(this.a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", isLoadingMore=");
        ee6.t(sb, this.c, ", isRefreshing=", this.d, ", error=");
        sb.append(this.e);
        sb.append(", pagination=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public a3b() {
        this(dvf.t, false, false, false, null, null);
    }
}
