package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z0g {
    public final boolean a;
    public final boolean b;
    public final mx6 c;
    public final boolean d;
    public final String e;
    public final boolean f;

    public z0g(boolean z, boolean z2, mx6 mx6Var, boolean z3, String str, boolean z4) {
        mx6Var.getClass();
        this.a = z;
        this.b = z2;
        this.c = mx6Var;
        this.d = z3;
        this.e = str;
        this.f = z4;
    }

    public static z0g a(z0g z0gVar, boolean z, boolean z2, mx6 mx6Var, boolean z3, String str, int i) {
        if ((i & 1) != 0) {
            z = z0gVar.a;
        }
        boolean z4 = z;
        if ((i & 2) != 0) {
            z2 = z0gVar.b;
        }
        boolean z5 = z2;
        if ((i & 4) != 0) {
            mx6Var = z0gVar.c;
        }
        mx6 mx6Var2 = mx6Var;
        if ((i & 8) != 0) {
            z3 = z0gVar.d;
        }
        boolean z6 = z3;
        if ((i & 16) != 0) {
            str = z0gVar.e;
        }
        String str2 = str;
        boolean z7 = (i & 32) != 0 ? z0gVar.f : true;
        z0gVar.getClass();
        mx6Var2.getClass();
        return new z0g(z4, z5, mx6Var2, z6, str2, z7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0g)) {
            return false;
        }
        z0g z0gVar = (z0g) obj;
        return this.a == z0gVar.a && this.b == z0gVar.b && e77.i(this.c, z0gVar.c) && this.d == z0gVar.d && e77.i(this.e, z0gVar.e) && this.f == z0gVar.f;
    }

    public final int hashCode() {
        int iD = tb2.d(fk2.d(this.c, tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d);
        String str = this.e;
        return Boolean.hashCode(this.f) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("SocialTabState(isLoading=", this.a, ", isLoadingMore=", this.b, ", users=");
        b3.w(sbO, this.c, ", hasMore=", this.d, ", error=");
        sbO.append(this.e);
        sbO.append(", hidden=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }

    public z0g() {
        this(true, false, dvf.t, false, null, false);
    }
}
