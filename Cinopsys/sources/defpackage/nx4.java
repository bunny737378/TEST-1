package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nx4 {
    public final int a;
    public final String b;
    public final ea8 c;
    public final String d;
    public final int e;
    public final String f;
    public final Integer g;
    public final String h;
    public final Double i;
    public final Integer j;

    public nx4(int i, int i2, ea8 ea8Var, Double d, Integer num, Integer num2, String str, String str2, String str3, String str4) {
        str3.getClass();
        this.a = i;
        this.b = str;
        this.c = ea8Var;
        this.d = str2;
        this.e = i2;
        this.f = str3;
        this.g = num;
        this.h = str4;
        this.i = d;
        this.j = num2;
    }

    public static nx4 a(nx4 nx4Var, String str, String str2, Double d, Integer num, int i) {
        int i2 = nx4Var.a;
        if ((i & 2) != 0) {
            str = nx4Var.b;
        }
        String str3 = str;
        ea8 ea8Var = nx4Var.c;
        String str4 = nx4Var.d;
        int i3 = nx4Var.e;
        String str5 = nx4Var.f;
        Integer num2 = nx4Var.g;
        if ((i & 128) != 0) {
            str2 = nx4Var.h;
        }
        String str6 = str2;
        if ((i & 256) != 0) {
            d = nx4Var.i;
        }
        Double d2 = d;
        if ((i & 512) != 0) {
            num = nx4Var.j;
        }
        str5.getClass();
        return new nx4(i2, i3, ea8Var, d2, num2, num, str3, str4, str5, str6);
    }

    public final ea8 b() {
        return this.c;
    }

    public final String c() {
        return this.f;
    }

    public final int d() {
        return this.a;
    }

    public final String e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nx4)) {
            return false;
        }
        nx4 nx4Var = (nx4) obj;
        return this.a == nx4Var.a && e77.i(this.b, nx4Var.b) && e77.i(this.c, nx4Var.c) && e77.i(this.d, nx4Var.d) && this.e == nx4Var.e && e77.i(this.f, nx4Var.f) && e77.i(this.g, nx4Var.g) && e77.i(this.h, nx4Var.h) && e77.i(this.i, nx4Var.i) && e77.i(this.j, nx4Var.j);
    }

    public final Integer f() {
        return this.g;
    }

    public final String g() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ea8 ea8Var = this.c;
        int iHashCode3 = (iHashCode2 + (ea8Var == null ? 0 : ea8Var.q.hashCode())) * 31;
        String str2 = this.d;
        int iE = bjb.e(bjb.b(this.e, (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.f);
        Integer num = this.g;
        int iHashCode4 = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.i;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.j;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("EpisodeSummary(episodeNumber=", this.a, ", title=", this.b, ", airdate=");
        sbS.append(this.c);
        sbS.append(", stillUrl=");
        sbS.append(this.d);
        sbS.append(", seasonNumber=");
        fk2.u(this.e, ", backendId=", this.f, ", runtime=", sbS);
        fk2.v(this.g, ", overview=", this.h, ", rating=", sbS);
        sbS.append(this.i);
        sbS.append(", votes=");
        sbS.append(this.j);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ nx4(int i, String str, ea8 ea8Var, String str2, int i2, String str3, Integer num, String str4, Double d, int i3) {
        this(i, i2, ea8Var, (i3 & 256) != 0 ? null : d, num, (Integer) null, str, str2, str3, (i3 & 128) != 0 ? null : str4);
    }
}
