package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bwf {
    public final String a;
    public final String b;
    public final boolean c;
    public final ywf d;
    public final mx6 e;
    public final int f;
    public final axf g;
    public final mx6 h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final deb q;

    public bwf(String str, String str2, boolean z, ywf ywfVar, mx6 mx6Var, int i, axf axfVar, mx6 mx6Var2, boolean z2, boolean z3, boolean z4, boolean z5, int i2, boolean z6, boolean z7, boolean z8, deb debVar) {
        mx6Var.getClass();
        mx6Var2.getClass();
        debVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = ywfVar;
        this.e = mx6Var;
        this.f = i;
        this.g = axfVar;
        this.h = mx6Var2;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = z5;
        this.m = i2;
        this.n = z6;
        this.o = z7;
        this.p = z8;
        this.q = debVar;
    }

    public static bwf a(bwf bwfVar, String str, String str2, boolean z, ywf ywfVar, mx6 mx6Var, int i, axf axfVar, mx6 mx6Var2, boolean z2, boolean z3, boolean z4, boolean z5, int i2, boolean z6, boolean z7, boolean z8, deb debVar, int i3) {
        String str3 = (i3 & 1) != 0 ? bwfVar.a : str;
        String str4 = (i3 & 2) != 0 ? bwfVar.b : str2;
        boolean z9 = (i3 & 4) != 0 ? bwfVar.c : z;
        ywf ywfVar2 = (i3 & 8) != 0 ? bwfVar.d : ywfVar;
        mx6 mx6Var3 = (i3 & 16) != 0 ? bwfVar.e : mx6Var;
        int i4 = (i3 & 32) != 0 ? bwfVar.f : i;
        axf axfVar2 = (i3 & 64) != 0 ? bwfVar.g : axfVar;
        mx6 mx6Var4 = (i3 & 128) != 0 ? bwfVar.h : mx6Var2;
        boolean z10 = (i3 & 256) != 0 ? bwfVar.i : z2;
        boolean z11 = (i3 & 512) != 0 ? bwfVar.j : z3;
        boolean z12 = (i3 & 1024) != 0 ? bwfVar.k : z4;
        boolean z13 = (i3 & 2048) != 0 ? bwfVar.l : z5;
        int i5 = (i3 & 4096) != 0 ? bwfVar.m : i2;
        boolean z14 = (i3 & 8192) != 0 ? bwfVar.n : z6;
        String str5 = str3;
        boolean z15 = (i3 & 16384) != 0 ? bwfVar.o : z7;
        boolean z16 = (i3 & 32768) != 0 ? bwfVar.p : z8;
        deb debVar2 = (i3 & 65536) != 0 ? bwfVar.q : debVar;
        bwfVar.getClass();
        str5.getClass();
        str4.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        debVar2.getClass();
        return new bwf(str5, str4, z9, ywfVar2, mx6Var3, i4, axfVar2, mx6Var4, z10, z11, z12, z13, i5, z14, z15, z16, debVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bwf)) {
            return false;
        }
        bwf bwfVar = (bwf) obj;
        return this.a.equals(bwfVar.a) && this.b.equals(bwfVar.b) && this.c == bwfVar.c && this.d == bwfVar.d && e77.i(this.e, bwfVar.e) && this.f == bwfVar.f && e77.i(this.g, bwfVar.g) && e77.i(this.h, bwfVar.h) && this.i == bwfVar.i && this.j == bwfVar.j && this.k == bwfVar.k && this.l == bwfVar.l && this.m == bwfVar.m && this.n == bwfVar.n && this.o == bwfVar.o && this.p == bwfVar.p && e77.i(this.q, bwfVar.q);
    }

    public final int hashCode() {
        int iB = bjb.b(this.f, fk2.d(this.e, (this.d.hashCode() + tb2.d(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31), 31);
        axf axfVar = this.g;
        return this.q.hashCode() + tb2.d(tb2.d(tb2.d(bjb.b(this.m, tb2.d(tb2.d(tb2.d(tb2.d(fk2.d(this.h, (iB + (axfVar == null ? 0 : axfVar.a.hashCode())) * 31, 31), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31), 31, this.n), 31, this.o), 31, this.p);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SmartListDetailUiState(localId=", this.a, ", name=", this.b, ", isPending=");
        sbT.append(this.c);
        sbT.append(", privacy=");
        sbT.append(this.d);
        sbT.append(", filterChips=");
        sbT.append(this.e);
        sbT.append(", filterMore=");
        sbT.append(this.f);
        sbT.append(", recipe=");
        sbT.append(this.g);
        sbT.append(", items=");
        sbT.append(this.h);
        sbT.append(", isLoading=");
        ee6.t(sbT, this.i, ", isLoadingMore=", this.j, ", isRefreshing=");
        ee6.t(sbT, this.k, ", hasMore=", this.l, ", totalItems=");
        bvc.y(sbT, this.m, ", error=", this.n, ", cantOpen=");
        ee6.t(sbT, this.o, ", notFound=", this.p, ", hiddenStatuses=");
        sbT.append(this.q);
        sbT.append(")");
        return sbT.toString();
    }
}
