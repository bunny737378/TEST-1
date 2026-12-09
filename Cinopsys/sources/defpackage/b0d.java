package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b0d {
    public static final a0d Companion = new a0d();
    public final String a;
    public final int b;
    public final String c;

    public /* synthetic */ b0d(int i, int i2, String str, String str2) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, zzc.a.e());
            throw null;
        }
        this.a = str;
        this.b = i2;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0d)) {
            return false;
        }
        b0d b0dVar = (b0d) obj;
        return e77.i(this.a, b0dVar.a) && this.b == b0dVar.b && e77.i(this.c, b0dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return tb2.q(b3.n("RecentSearchRequest(query=", this.b, this.a, ", id=", ", type="), this.c, ")");
    }

    public b0d(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
    }
}
