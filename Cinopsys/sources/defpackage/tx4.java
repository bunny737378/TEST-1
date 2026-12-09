package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tx4 {
    public final String a;
    public final int b;
    public final int c;
    public final e5d d;

    public tx4(String str, int i, int i2, e5d e5dVar) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = e5dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tx4)) {
            return false;
        }
        tx4 tx4Var = (tx4) obj;
        return e77.i(this.a, tx4Var.a) && this.b == tx4Var.b && this.c == tx4Var.c && this.d == tx4Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("EpisodeUnwatchTarget(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber=");
        sbN.append(this.c);
        sbN.append(", ratingPrompt=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ tx4(int i, int i2, String str) {
        this(str, i, i2, e5d.q);
    }
}
