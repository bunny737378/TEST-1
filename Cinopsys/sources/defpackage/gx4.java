package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gx4 {
    public final yk0 a;
    public final mx6 b;
    public final Integer c;
    public final mx6 d;
    public final boolean e;
    public final boolean f;

    public gx4(yk0 yk0Var, mx6 mx6Var, Integer num, mx6 mx6Var2, boolean z, boolean z2) {
        yk0Var.getClass();
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = yk0Var;
        this.b = mx6Var;
        this.c = num;
        this.d = mx6Var2;
        this.e = z;
        this.f = z2;
    }

    public static gx4 a(gx4 gx4Var, mx6 mx6Var, Integer num, mx6 mx6Var2, boolean z, boolean z2, int i) {
        mx6 mx6Var3 = mx6Var;
        yk0 yk0Var = gx4Var.a;
        if ((i & 2) != 0) {
            mx6Var3 = gx4Var.b;
        }
        if ((i & 4) != 0) {
            num = gx4Var.c;
        }
        if ((i & 8) != 0) {
            mx6Var2 = gx4Var.d;
        }
        if ((i & 32) != 0) {
            z2 = gx4Var.f;
        }
        gx4Var.getClass();
        yk0Var.getClass();
        mx6Var3.getClass();
        mx6Var2.getClass();
        mx6 mx6Var4 = mx6Var2;
        Integer num2 = num;
        return new gx4(yk0Var, mx6Var3, num2, mx6Var4, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gx4)) {
            return false;
        }
        gx4 gx4Var = (gx4) obj;
        return e77.i(this.a, gx4Var.a) && e77.i(this.b, gx4Var.b) && e77.i(this.c, gx4Var.c) && e77.i(this.d, gx4Var.d) && this.e == gx4Var.e && this.f == gx4Var.f;
    }

    public final int hashCode() {
        int iD = fk2.d(this.b, this.a.hashCode() * 31, 31);
        Integer num = this.c;
        return Boolean.hashCode(this.f) + tb2.d(fk2.d(this.d, (iD + (num == null ? 0 : num.hashCode())) * 31, 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodeSheetState(row=");
        sb.append(this.a);
        sb.append(", seasons=");
        sb.append(this.b);
        sb.append(", season=");
        sb.append(this.c);
        sb.append(", episodes=");
        sb.append(this.d);
        sb.append(", loading=");
        return lra.s(sb, this.e, ", failed=", this.f, ")");
    }
}
