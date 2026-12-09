package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t6i {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final int e;

    public t6i(int i, int i2, int i3, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6i)) {
            return false;
        }
        t6i t6iVar = (t6i) obj;
        return this.a.equals(t6iVar.a) && this.b == t6iVar.b && this.c == t6iVar.c && this.d.equals(t6iVar.d) && this.e == t6iVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + bjb.e(bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("EpisodeWatched(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber=");
        fk2.u(this.c, ", at=", this.d, ", plays=", sbN);
        return bjb.r(sbN, this.e, ")");
    }
}
