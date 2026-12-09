package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ww4 {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final boolean e;

    public ww4(boolean z, boolean z2, int i, int i2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = i2;
        this.e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ww4)) {
            return false;
        }
        ww4 ww4Var = (ww4) obj;
        return this.a == ww4Var.a && this.b == ww4Var.b && this.c == ww4Var.c && this.d == ww4Var.d && this.e == ww4Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + bjb.b(this.d, bjb.b(this.c, tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("EpisodeShare(counted=", this.a, ", aired=", this.b, ", minutes=");
        lra.B(sbO, this.c, ", showWatched=", this.d, ", showRated=");
        return lra.r(sbO, this.e, ")");
    }
}
