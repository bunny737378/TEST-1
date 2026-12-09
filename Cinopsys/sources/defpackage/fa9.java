package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fa9 {
    public static final ea9 Companion = new ea9();
    public final ca9 a;
    public final String b;
    public final Double c;
    public final String d;

    public /* synthetic */ fa9(int i, ca9 ca9Var, String str, Double d, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, da9.a.e());
            throw null;
        }
        this.a = ca9Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d;
        }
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
        if (!(obj instanceof fa9)) {
            return false;
        }
        fa9 fa9Var = (fa9) obj;
        return e77.i(this.a, fa9Var.a) && e77.i(this.b, fa9Var.b) && e77.i(this.c, fa9Var.c) && e77.i(this.d, fa9Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.c;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistWriteMovie(ids=" + this.a + ", watchedAt=" + this.b + ", rating=" + this.c + ", ratedAt=" + this.d + ")";
    }

    public fa9(ca9 ca9Var, String str, Double d, String str2) {
        this.a = ca9Var;
        this.b = str;
        this.c = d;
        this.d = str2;
    }
}
