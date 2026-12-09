package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q12 {
    public final String a;
    public final v2 b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public q12(String str, v2 v2Var, String str2, boolean z, boolean z2, boolean z3) {
        v2Var.getClass();
        this.a = str;
        this.b = v2Var;
        this.c = str2;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    public static q12 a(q12 q12Var, String str, v2 v2Var, String str2, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            str = q12Var.a;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            v2Var = q12Var.b;
        }
        v2 v2Var2 = v2Var;
        if ((i & 4) != 0) {
            str2 = q12Var.c;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            z = q12Var.d;
        }
        boolean z4 = z;
        if ((i & 16) != 0) {
            z2 = q12Var.e;
        }
        boolean z5 = z2;
        if ((i & 32) != 0) {
            z3 = q12Var.f;
        }
        q12Var.getClass();
        str3.getClass();
        v2Var2.getClass();
        return new q12(str3, v2Var2, str4, z4, z5, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q12)) {
            return false;
        }
        q12 q12Var = (q12) obj;
        return this.a.equals(q12Var.a) && e77.i(this.b, q12Var.b) && this.c.equals(q12Var.c) && this.d == q12Var.d && this.e == q12Var.e && this.f == q12Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + tb2.d(tb2.d(bjb.e(ee6.e(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CastCrewUiState(title=");
        sb.append(this.a);
        sb.append(", sections=");
        sb.append(this.b);
        sb.append(", searchQuery=");
        bvc.x(this.c, ", isLoading=", ", isEmpty=", sb, this.d);
        return lra.s(sb, this.e, ", isSearchVisible=", this.f, ")");
    }
}
