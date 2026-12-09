package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pt4 {
    public final int a;
    public final int b;
    public final int c;

    public pt4(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt4)) {
            return false;
        }
        pt4 pt4Var = (pt4) obj;
        return this.a == pt4Var.a && this.b == pt4Var.b && this.c == pt4Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "SeasonAiredCount(seasonNumber=", ", airedCount=", ", unairedCount="), this.c, ")");
    }
}
