package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jx4 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    public jx4(int i, int i2, int i3, String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx4)) {
            return false;
        }
        jx4 jx4Var = (jx4) obj;
        return e77.i(this.a, jx4Var.a) && this.b == jx4Var.b && this.c == jx4Var.c && this.d == jx4Var.d && this.e.equals(jx4Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("EpisodeSig(show=", this.b, this.a, ", season=", ", episode=");
        lra.B(sbN, this.c, ", plays=", this.d, ", watchedAt=");
        return tb2.q(sbN, this.e, ")");
    }
}
