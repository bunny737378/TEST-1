package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v09 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;

    public /* synthetic */ v09(int i, int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) == 0);
    }

    public static v09 a(v09 v09Var, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = v09Var.a;
        }
        if ((i4 & 2) != 0) {
            i2 = v09Var.b;
        }
        return new v09(i, i2, i3, v09Var.d);
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    public final boolean d() {
        return this.d;
    }

    public final int e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v09)) {
            return false;
        }
        v09 v09Var = (v09) obj;
        return this.a == v09Var.a && this.b == v09Var.b && this.c == v09Var.c && this.d == v09Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "BatchResult(synced=", ", failed=", ", cleanedUp=");
        sbS.append(this.c);
        sbS.append(", rateLimited=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }

    public v09(int i, int i2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
    }
}
