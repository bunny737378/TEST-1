package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cg0 {
    public final dw6 a;
    public final mx6 b;
    public final mx6 c;
    public final boolean d;
    public final boolean e;

    public cg0(dw6 dw6Var, mx6 mx6Var, mx6 mx6Var2, boolean z, boolean z2) {
        dw6Var.getClass();
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = dw6Var;
        this.b = mx6Var;
        this.c = mx6Var2;
        this.d = z;
        this.e = z2;
    }

    public static cg0 a(cg0 cg0Var, dw6 dw6Var, mx6 mx6Var, mx6 mx6Var2, boolean z, int i) {
        if ((i & 1) != 0) {
            dw6Var = cg0Var.a;
        }
        dw6 dw6Var2 = dw6Var;
        if ((i & 2) != 0) {
            mx6Var = cg0Var.b;
        }
        mx6 mx6Var3 = mx6Var;
        if ((i & 4) != 0) {
            mx6Var2 = cg0Var.c;
        }
        mx6 mx6Var4 = mx6Var2;
        boolean z2 = (i & 8) != 0 ? cg0Var.d : false;
        if ((i & 16) != 0) {
            z = cg0Var.e;
        }
        cg0Var.getClass();
        dw6Var2.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        return new cg0(dw6Var2, mx6Var3, mx6Var4, z2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg0)) {
            return false;
        }
        cg0 cg0Var = (cg0) obj;
        return this.a == cg0Var.a && e77.i(this.b, cg0Var.b) && e77.i(this.c, cg0Var.c) && this.d == cg0Var.d && this.e == cg0Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(fk2.d(this.c, fk2.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtworkPickerUiState(selectedTab=");
        sb.append(this.a);
        sb.append(", posters=");
        sb.append(this.b);
        sb.append(", backdrops=");
        b3.w(sb, this.c, ", isLoading=", this.d, ", isSaving=");
        return lra.r(sb, this.e, ")");
    }
}
