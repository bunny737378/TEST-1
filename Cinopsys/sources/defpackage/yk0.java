package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yk0 {
    public final String a;
    public final int b;
    public final boolean c;
    public final String d;
    public final Integer e;
    public final String f;
    public final un9 g;
    public final wv0 h;
    public final mx6 i;
    public final Integer j;
    public final Integer k;
    public final int l;
    public final long m;
    public final int n;
    public final mx6 o;
    public final boolean p;
    public final String q;
    public final boolean r;
    public final boolean s;
    public final vm9 t;

    public yk0(String str, int i, boolean z, String str2, Integer num, String str3, un9 un9Var, wv0 wv0Var, mx6 mx6Var, Integer num2, Integer num3, int i2, long j, int i3, mx6 mx6Var2, boolean z2, String str4, boolean z3, boolean z4, vm9 vm9Var) {
        str2.getClass();
        wv0Var.getClass();
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = str2;
        this.e = num;
        this.f = str3;
        this.g = un9Var;
        this.h = wv0Var;
        this.i = mx6Var;
        this.j = num2;
        this.k = num3;
        this.l = i2;
        this.m = j;
        this.n = i3;
        this.o = mx6Var2;
        this.p = z2;
        this.q = str4;
        this.r = z3;
        this.s = z4;
        this.t = vm9Var;
    }

    public final boolean a() {
        return (this.g != un9.u || this.c || this.j == null || this.q == null || ((k0) this.o).b() != 1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk0)) {
            return false;
        }
        yk0 yk0Var = (yk0) obj;
        return this.a.equals(yk0Var.a) && this.b == yk0Var.b && this.c == yk0Var.c && e77.i(this.d, yk0Var.d) && e77.i(this.e, yk0Var.e) && e77.i(this.f, yk0Var.f) && this.g == yk0Var.g && this.h == yk0Var.h && e77.i(this.i, yk0Var.i) && e77.i(this.j, yk0Var.j) && e77.i(this.k, yk0Var.k) && this.l == yk0Var.l && this.m == yk0Var.m && this.n == yk0Var.n && e77.i(this.o, yk0Var.o) && this.p == yk0Var.p && e77.i(this.q, yk0Var.q) && this.r == yk0Var.r && this.s == yk0Var.s && this.t == yk0Var.t;
    }

    public final int hashCode() {
        int iE = bjb.e(tb2.d(bjb.b(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
        Integer num = this.e;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        int iD = fk2.d(this.i, (this.h.hashCode() + ((this.g.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31);
        Integer num2 = this.j;
        int iHashCode2 = (iD + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.k;
        int iD2 = tb2.d(fk2.d(this.o, bjb.b(this.n, bjb.d(bjb.b(this.l, (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31, 31), 31, this.m), 31), 31), 31, this.p);
        String str2 = this.q;
        int iD3 = tb2.d(tb2.d((iD2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.r), 31, this.s);
        vm9 vm9Var = this.t;
        return iD3 + (vm9Var != null ? vm9Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("AttentionRow(id=", this.b, this.a, ", tmdbId=", ", isMovie=");
        bjb.A(", title=", this.d, ", year=", sbN, this.c);
        fk2.v(this.e, ", posterUrl=", this.f, ", reason=", sbN);
        sbN.append(this.g);
        sbN.append(", source=");
        sbN.append(this.h);
        sbN.append(", badges=");
        sbN.append(this.i);
        sbN.append(", season=");
        sbN.append(this.j);
        sbN.append(", episode=");
        sbN.append(this.k);
        sbN.append(", episodeCount=");
        sbN.append(this.l);
        sbN.append(", lastFailedAt=");
        sbN.append(this.m);
        sbN.append(", attempts=");
        sbN.append(this.n);
        sbN.append(", keys=");
        sbN.append(this.o);
        sbN.append(", retrying=");
        sbN.append(this.p);
        sbN.append(", matchedBackendId=");
        sbN.append(this.q);
        sbN.append(", matchedIsAnime=");
        sbN.append(this.r);
        sbN.append(", hasEpisodeList=");
        sbN.append(this.s);
        sbN.append(", hold=");
        sbN.append(this.t);
        sbN.append(")");
        return sbN.toString();
    }
}
