package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rd3 {
    public final String a;
    public final mx6 b;
    public final mx6 c;
    public final boolean d;
    public final boolean e;
    public final j31 f;
    public final mx6 g;
    public final boolean h;
    public final boolean i;

    public rd3(String str, mx6 mx6Var, mx6 mx6Var2, boolean z, boolean z2, j31 j31Var, mx6 mx6Var3, boolean z3, boolean z4) {
        mx6Var.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        this.a = str;
        this.b = mx6Var;
        this.c = mx6Var2;
        this.d = z;
        this.e = z2;
        this.f = j31Var;
        this.g = mx6Var3;
        this.h = z3;
        this.i = z4;
    }

    public static rd3 a(rd3 rd3Var, String str, mx6 mx6Var, mx6 mx6Var2, boolean z, boolean z2, j31 j31Var, mx6 mx6Var3, boolean z3, boolean z4, int i) {
        if ((i & 1) != 0) {
            str = rd3Var.a;
        }
        String str2 = str;
        if ((i & 2) != 0) {
            mx6Var = rd3Var.b;
        }
        mx6 mx6Var4 = mx6Var;
        if ((i & 4) != 0) {
            mx6Var2 = rd3Var.c;
        }
        mx6 mx6Var5 = mx6Var2;
        if ((i & 8) != 0) {
            z = rd3Var.d;
        }
        boolean z5 = z;
        if ((i & 16) != 0) {
            z2 = rd3Var.e;
        }
        boolean z6 = z2;
        j31 j31Var2 = (i & 32) != 0 ? rd3Var.f : j31Var;
        mx6 mx6Var6 = (i & 64) != 0 ? rd3Var.g : mx6Var3;
        boolean z7 = (i & 128) != 0 ? rd3Var.h : z3;
        boolean z8 = (i & 256) != 0 ? rd3Var.i : z4;
        rd3Var.getClass();
        str2.getClass();
        mx6Var4.getClass();
        mx6Var5.getClass();
        mx6Var6.getClass();
        return new rd3(str2, mx6Var4, mx6Var5, z5, z6, j31Var2, mx6Var6, z7, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rd3)) {
            return false;
        }
        rd3 rd3Var = (rd3) obj;
        return e77.i(this.a, rd3Var.a) && e77.i(this.b, rd3Var.b) && e77.i(this.c, rd3Var.c) && this.d == rd3Var.d && this.e == rd3Var.e && e77.i(this.f, rd3Var.f) && e77.i(this.g, rd3Var.g) && this.h == rd3Var.h && this.i == rd3Var.i;
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(fk2.d(this.c, fk2.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d), 31, this.e);
        j31 j31Var = this.f;
        return Boolean.hashCode(this.i) + tb2.d(fk2.d(this.g, (iD + (j31Var == null ? 0 : j31Var.hashCode())) * 31, 31), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CoverTitlePickerUiState(query=");
        sb.append(this.a);
        sb.append(", suggestions=");
        sb.append(this.b);
        sb.append(", results=");
        b3.w(sb, this.c, ", searching=", this.d, ", searchFailed=");
        sb.append(this.e);
        sb.append(", title=");
        sb.append(this.f);
        sb.append(", backdrops=");
        b3.w(sb, this.g, ", loadingBackdrops=", this.h, ", backdropsFailed=");
        return lra.r(sb, this.i, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public rd3() {
        dvf dvfVar = dvf.t;
        this("", dvfVar, dvfVar, false, false, null, dvfVar, false, false);
    }
}
