package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mx4 {
    public static final lx4 Companion = new lx4();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public /* synthetic */ mx4(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i4;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i5;
        }
        if ((i & 16) == 0) {
            this.e = 0;
        } else {
            this.e = i6;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i7;
        }
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mx4)) {
            return false;
        }
        mx4 mx4Var = (mx4) obj;
        return this.a == mx4Var.a && this.b == mx4Var.b && this.c == mx4Var.c && this.d == mx4Var.d && this.e == mx4Var.e && this.f == mx4Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "EpisodeStats(plays=", ", watched=", ", minutes=");
        lra.B(sbS, this.c, ", collected=", this.d, ", ratings=");
        return cg5.p(sbS, this.e, ", comments=", this.f, ")");
    }
}
