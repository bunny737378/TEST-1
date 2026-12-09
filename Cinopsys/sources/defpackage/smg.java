package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class smg {
    public static final smg d = new smg(0, 0, 0);
    public final int a;
    public final int b;
    public final int c;

    public smg(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof smg)) {
            return false;
        }
        smg smgVar = (smg) obj;
        return this.a == smgVar.a && this.b == smgVar.b && this.c == smgVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "RefreshCounts(refreshed=", ", skipped=", ", failed="), this.c, ")");
    }

    public /* synthetic */ smg(int i, int i2, int i3, int i4) {
        this(i, 0, (i3 & 4) != 0 ? 0 : i2);
    }
}
