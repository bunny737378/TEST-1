package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pp9 {
    public final int a;
    public final String b;
    public final Integer c;
    public final String d;
    public final Integer e;
    public final boolean f;

    public pp9(int i, String str, Integer num, String str2, Integer num2, boolean z) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = num;
        this.d = str2;
        this.e = num2;
        this.f = z;
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public final Integer d() {
        return this.e;
    }

    public final Integer e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pp9)) {
            return false;
        }
        pp9 pp9Var = (pp9) obj;
        return this.a == pp9Var.a && e77.i(this.b, pp9Var.b) && e77.i(this.c, pp9Var.c) && e77.i(this.d, pp9Var.d) && e77.i(this.e, pp9Var.e) && this.f == pp9Var.f;
    }

    public final boolean f() {
        return this.f;
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.e;
        return Boolean.hashCode(this.f) + ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("MirrorShow(tmdbId=", this.a, ", title=", this.b, ", year=");
        fk2.v(this.c, ", imdbId=", this.d, ", tvdbId=", sbS);
        sbS.append(this.e);
        sbS.append(", isAnime=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
