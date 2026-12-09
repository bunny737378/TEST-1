package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vv4 {
    public final int a;
    public final int b;
    public final String c;

    public vv4(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vv4)) {
            return false;
        }
        vv4 vv4Var = (vv4) obj;
        return this.a == vv4Var.a && this.b == vv4Var.b && e77.i(this.c, vv4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return tb2.q(cg5.s(this.a, this.b, "EpisodePlayTime(seasonNumber=", ", episodeNumber=", ", watchedAt="), this.c, ")");
    }
}
