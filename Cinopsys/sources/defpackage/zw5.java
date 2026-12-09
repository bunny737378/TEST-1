package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zw5 {
    public final String a;
    public final v2 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final v2 g;

    public zw5(String str, v2 v2Var, boolean z, boolean z2, boolean z3, boolean z4, v2 v2Var2) {
        v2Var.getClass();
        v2Var2.getClass();
        this.a = str;
        this.b = v2Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = v2Var2;
    }

    public static zw5 a(zw5 zw5Var, String str, v2 v2Var, boolean z, boolean z2, boolean z3, boolean z4, v2 v2Var2, int i) {
        if ((i & 1) != 0) {
            str = zw5Var.a;
        }
        String str2 = str;
        if ((i & 2) != 0) {
            v2Var = zw5Var.b;
        }
        v2 v2Var3 = v2Var;
        if ((i & 4) != 0) {
            z = zw5Var.c;
        }
        boolean z5 = z;
        if ((i & 8) != 0) {
            z2 = zw5Var.d;
        }
        boolean z6 = z2;
        if ((i & 16) != 0) {
            z3 = zw5Var.e;
        }
        boolean z7 = z3;
        if ((i & 32) != 0) {
            z4 = zw5Var.f;
        }
        boolean z8 = z4;
        if ((i & 64) != 0) {
            v2Var2 = zw5Var.g;
        }
        v2 v2Var4 = v2Var2;
        zw5Var.getClass();
        str2.getClass();
        v2Var3.getClass();
        v2Var4.getClass();
        return new zw5(str2, v2Var3, z5, z6, z7, z8, v2Var4);
    }

    public final boolean b() {
        return this.e;
    }

    public final v2 c() {
        return this.b;
    }

    public final boolean d() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zw5)) {
            return false;
        }
        zw5 zw5Var = (zw5) obj;
        return e77.i(this.a, zw5Var.a) && e77.i(this.b, zw5Var.b) && this.c == zw5Var.c && this.d == zw5Var.d && this.e == zw5Var.e && this.f == zw5Var.f && e77.i(this.g, zw5Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + tb2.d(tb2.d(tb2.d(tb2.d(ee6.e(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GifPickerUiState(query=");
        sb.append(this.a);
        sb.append(", items=");
        sb.append(this.b);
        sb.append(", isLoading=");
        ee6.t(sb, this.c, ", isLoadingMore=", this.d, ", hasNext=");
        ee6.t(sb, this.e, ", isError=", this.f, ", categories=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zw5() {
        dvf dvfVar = dvf.t;
        this("", dvfVar, true, false, false, false, dvfVar);
    }
}
