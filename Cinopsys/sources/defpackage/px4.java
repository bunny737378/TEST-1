package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class px4 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public px4(String str, int i, int i2, String str2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof px4)) {
            return false;
        }
        px4 px4Var = (px4) obj;
        return e77.i(this.a, px4Var.a) && this.b == px4Var.b && this.c == px4Var.c && e77.i(this.d, px4Var.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return b3.k(this.c, ", title=", this.d, ")", b3.n("EpisodeTitleRow(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber="));
    }
}
