package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p7j {
    public static final o7j Companion = new o7j();
    public final int a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final l1i f;

    public /* synthetic */ p7j(int i, int i2, long j, String str, String str2, String str3, l1i l1iVar) {
        if (55 != (i & 55)) {
            n7b.c0(i, 55, n7j.a.e());
            throw null;
        }
        this.a = i2;
        this.b = j;
        this.c = str;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        this.e = str3;
        this.f = l1iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p7j)) {
            return false;
        }
        p7j p7jVar = (p7j) obj;
        return this.a == p7jVar.a && this.b == p7jVar.b && e77.i(this.c, p7jVar.c) && e77.i(this.d, p7jVar.d) && e77.i(this.e, p7jVar.e) && e77.i(this.f, p7jVar.f);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return this.f.hashCode() + bjb.e((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchlistMovieItem(rank=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        tb2.A(sb, ", listedAt=", this.c, ", notes=", this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", movie=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
