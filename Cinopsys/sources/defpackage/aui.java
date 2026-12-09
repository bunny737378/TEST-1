package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aui {
    public final mx6 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final String f;
    public final tdb g;
    public final tdb h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public aui(mx6 mx6Var, boolean z, boolean z2, boolean z3, String str, String str2, tdb tdbVar, tdb tdbVar2, boolean z4, boolean z5, boolean z6) {
        mx6Var.getClass();
        this.a = mx6Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = str;
        this.f = str2;
        this.g = tdbVar;
        this.h = tdbVar2;
        this.i = z4;
        this.j = z5;
        this.k = z6;
    }

    public static aui a(aui auiVar, mx6 mx6Var, boolean z, boolean z2, boolean z3, String str, String str2, tdb tdbVar, tdb tdbVar2, boolean z4, boolean z5, boolean z6, int i) {
        if ((i & 1) != 0) {
            mx6Var = auiVar.a;
        }
        mx6 mx6Var2 = mx6Var;
        if ((i & 2) != 0) {
            z = auiVar.b;
        }
        boolean z7 = z;
        if ((i & 4) != 0) {
            z2 = auiVar.c;
        }
        boolean z8 = z2;
        boolean z9 = (i & 8) != 0 ? auiVar.d : z3;
        auiVar.getClass();
        String str3 = (i & 32) != 0 ? auiVar.e : str;
        String str4 = (i & 64) != 0 ? auiVar.f : str2;
        tdb tdbVar3 = (i & 128) != 0 ? auiVar.g : tdbVar;
        tdb tdbVar4 = (i & 256) != 0 ? auiVar.h : tdbVar2;
        boolean z10 = (i & 512) != 0 ? auiVar.i : z4;
        boolean z11 = (i & 1024) != 0 ? auiVar.j : z5;
        boolean z12 = (i & 2048) != 0 ? auiVar.k : z6;
        auiVar.getClass();
        mx6Var2.getClass();
        str3.getClass();
        tdbVar3.getClass();
        tdbVar4.getClass();
        return new aui(mx6Var2, z7, z8, z9, str3, str4, tdbVar3, tdbVar4, z10, z11, z12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aui)) {
            return false;
        }
        aui auiVar = (aui) obj;
        return e77.i(this.a, auiVar.a) && this.b == auiVar.b && this.c == auiVar.c && this.d == auiVar.d && this.e.equals(auiVar.e) && this.f.equals(auiVar.f) && this.g.equals(auiVar.g) && this.h.equals(auiVar.h) && this.i == auiVar.i && this.j == auiVar.j && this.k == auiVar.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + tb2.d(tb2.d(fk2.f(this.h, fk2.f(this.g, bjb.e(bjb.e((((Boolean.hashCode(this.d) + tb2.d(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31) + 1231) * 31, 31, this.e), 31, this.f), 31), 31), 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserCommentsUiState(comments=");
        sb.append(this.a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", isLoadingMore=");
        ee6.t(sb, this.c, ", hasMore=", this.d, ", kindFilterApplies=true, typeFilter=");
        tb2.A(sb, this.e, ", kindFilter=", this.f, ", replies=");
        sb.append(this.g);
        sb.append(", reactions=");
        sb.append(this.h);
        sb.append(", isLoggedIn=");
        ee6.t(sb, this.i, ", isError=", this.j, ", loadMoreFailed=");
        return lra.r(sb, this.k, ")");
    }
}
