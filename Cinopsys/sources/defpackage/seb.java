package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class seb {
    public final int a;
    public final boolean b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;

    public seb(int i, boolean z, String str, String str2, boolean z2, boolean z3) {
        str.getClass();
        this.a = i;
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof seb)) {
            return false;
        }
        seb sebVar = (seb) obj;
        return this.a == sebVar.a && this.b == sebVar.b && e77.i(this.c, sebVar.c) && e77.i(this.d, sebVar.d) && this.e == sebVar.e && this.f == sebVar.f;
    }

    public final int hashCode() {
        int iE = bjb.e(tb2.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return Boolean.hashCode(this.f) + tb2.d((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersonCredit(creditTmdbId=");
        sb.append(this.a);
        sb.append(", isMovie=");
        sb.append(this.b);
        sb.append(", title=");
        tb2.A(sb, this.c, ", releaseDate=", this.d, ", joinsExistingSeries=");
        return lra.s(sb, this.e, ", isSelf=", this.f, ")");
    }
}
