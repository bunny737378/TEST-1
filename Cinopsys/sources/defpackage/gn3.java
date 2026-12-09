package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gn3 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public gn3(String str, int i, int i2, int i3, int i4) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gn3)) {
            return false;
        }
        gn3 gn3Var = (gn3) obj;
        return e77.i(this.a, gn3Var.a) && this.b == gn3Var.b && this.c == gn3Var.c && this.d == gn3Var.d && this.e == gn3Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("DailyRuntime(dayKey=", this.b, this.a, ", movieMinutes=", ", episodeMinutes=");
        lra.B(sbN, this.c, ", movieCount=", this.d, ", episodeCount=");
        return bjb.r(sbN, this.e, ")");
    }
}
