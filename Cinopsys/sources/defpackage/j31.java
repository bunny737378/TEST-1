package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j31 {
    public final int a;
    public final boolean b;
    public final String c;
    public final Integer d;
    public final String e;

    public j31(int i, boolean z, String str, Integer num, String str2) {
        str.getClass();
        this.a = i;
        this.b = z;
        this.c = str;
        this.d = num;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j31)) {
            return false;
        }
        j31 j31Var = (j31) obj;
        return this.a == j31Var.a && this.b == j31Var.b && e77.i(this.c, j31Var.c) && e77.i(this.d, j31Var.d) && e77.i(this.e, j31Var.e);
    }

    public final int hashCode() {
        int iE = bjb.e(tb2.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.e;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackgroundTitle(tmdbId=");
        sb.append(this.a);
        sb.append(", isMovie=");
        sb.append(this.b);
        sb.append(", title=");
        b3.v(this.d, this.c, ", year=", ", posterUrl=", sb);
        return tb2.q(sb, this.e, ")");
    }
}
