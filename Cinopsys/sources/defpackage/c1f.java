package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c1f {
    public final String a;
    public final int b;
    public final int c;
    public final int d;

    public c1f(int i, int i2, int i3, String str) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1f)) {
            return false;
        }
        c1f c1fVar = (c1f) obj;
        return e77.i(this.a, c1fVar.a) && this.b == c1fVar.b && this.c == c1fVar.c && this.d == c1fVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return cg5.p(b3.n("ShowSeasonWatchProgress(showBackendId=", this.b, this.a, ", seasonNumber=", ", totalCount="), this.c, ", watchedCount=", this.d, ")");
    }
}
