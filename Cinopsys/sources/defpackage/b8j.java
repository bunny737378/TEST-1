package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b8j {
    public static final a8j Companion = new a8j();
    public final int a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final hai f;

    public /* synthetic */ b8j(int i, int i2, long j, String str, String str2, String str3, hai haiVar) {
        if (55 != (i & 55)) {
            n7b.c0(i, 55, z7j.a.e());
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
        this.f = haiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8j)) {
            return false;
        }
        b8j b8jVar = (b8j) obj;
        return this.a == b8jVar.a && this.b == b8jVar.b && e77.i(this.c, b8jVar.c) && e77.i(this.d, b8jVar.d) && e77.i(this.e, b8jVar.e) && e77.i(this.f, b8jVar.f);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return this.f.hashCode() + bjb.e((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatchlistShowItem(rank=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        tb2.A(sb, ", listedAt=", this.c, ", notes=", this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", show=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
