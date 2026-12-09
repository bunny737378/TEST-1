package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class izj {
    public static final hzj Companion = new hzj();
    public final long a;

    public /* synthetic */ izj(int i, long j) {
        if (1 == (i & 1)) {
            this.a = j;
        } else {
            n7b.c0(i, 1, gzj.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof izj) && this.a == ((izj) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "WetrakrScrobbleTitle(id=", ")");
    }

    public izj(long j) {
        this.a = j;
    }
}
