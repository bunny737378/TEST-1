package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ot4 implements uc2 {
    public static final nt4 Companion = new nt4();
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public /* synthetic */ ot4(int i, int i2, int i3, String str, String str2) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, mt4.a.e());
            throw null;
        }
        this.a = str;
        this.b = i2;
        this.c = i3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ot4)) {
            return false;
        }
        ot4 ot4Var = (ot4) obj;
        return e77.i(this.a, ot4Var.a) && this.b == ot4Var.b && this.c == ot4Var.c && e77.i(this.d, ot4Var.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return b3.k(this.c, ", title=", this.d, ")", b3.n("EpisodeCommentsKey(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber="));
    }

    public ot4(String str, int i, int i2, String str2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }
}
