package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ux4 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public ux4(String str, int i, int i2, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ux4)) {
            return false;
        }
        ux4 ux4Var = (ux4) obj;
        return this.a.equals(ux4Var.a) && this.b == ux4Var.b && this.c == ux4Var.c && this.d.equals(ux4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return b3.k(this.c, ", watchedAt=", this.d, ")", b3.n("EpisodeWatchMark(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber="));
    }
}
