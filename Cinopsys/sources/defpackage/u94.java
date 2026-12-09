package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class u94 {
    public final boolean A;
    public final s4c B;
    public final lv1 C;
    public final boolean D;
    public final wv0 E;
    public final tv1 a;
    public final bx1 b;
    public final bx1 c;
    public final ew1 d;
    public final mx6 e;
    public final mx6 f;
    public final mx6 g;
    public final boolean h;
    public final boolean i;
    public final yd9 j;
    public final fw1 k;
    public final fw1 l;
    public final fw1 m;
    public final rc5 n;
    public final rc5 o;
    public final rc5 p;
    public final mx6 q;
    public final mx6 r;
    public final mx6 s;
    public final boolean t;
    public final boolean u;
    public final mx6 v;
    public final mx6 w;
    public final mx6 x;
    public final boolean y;
    public final String z;

    public u94() {
        boolean z = false;
        String str = null;
        fw1 fw1Var = new fw1(63, null, str, false, z);
        boolean z2 = false;
        String str2 = null;
        fw1 fw1Var2 = new fw1(63, str, str2, z, z2);
        fw1 fw1Var3 = new fw1(63, str2, null, z2, false);
        rc5 rc5Var = new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047);
        rc5 rc5Var2 = new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047);
        rc5 rc5Var3 = new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047);
        tv1 tv1Var = tv1.u;
        tv1 tv1Var2 = tv1.q;
        v2 v2VarW = ayc.W(tv1Var2, tv1Var);
        ws4 ws4Var = ew1.x;
        ws4Var.getClass();
        ew1[] ew1VarArr = (ew1[]) bki.c0(ws4Var, new ew1[0]);
        v2 v2VarW2 = ayc.W(Arrays.copyOf(ew1VarArr, ew1VarArr.length));
        ws4 ws4Var2 = bx1.w;
        ws4Var2.getClass();
        bx1[] bx1VarArr = (bx1[]) bki.c0(ws4Var2, new bx1[0]);
        v2 v2VarW3 = ayc.W(Arrays.copyOf(bx1VarArr, bx1VarArr.length));
        lv1 lv1Var = lv1.v;
        wv0.Companion.getClass();
        wv0 wv0Var = wv0.q;
        bx1 bx1Var = bx1.t;
        ew1 ew1Var = ew1.t;
        dvf dvfVar = dvf.t;
        this(tv1Var2, bx1Var, bx1Var, ew1Var, null, null, null, false, false, null, fw1Var, fw1Var2, fw1Var3, rc5Var, rc5Var2, rc5Var3, v2VarW, v2VarW2, v2VarW3, false, false, dvfVar, dvfVar, dvfVar, false, null, false, s4c.q, lv1Var, false, wv0Var);
    }

    public static u94 a(u94 u94Var, tv1 tv1Var, bx1 bx1Var, bx1 bx1Var2, ew1 ew1Var, mx6 mx6Var, mx6 mx6Var2, mx6 mx6Var3, boolean z, boolean z2, yd9 yd9Var, fw1 fw1Var, fw1 fw1Var2, fw1 fw1Var3, rc5 rc5Var, rc5 rc5Var2, rc5 rc5Var3, v2 v2Var, v2 v2Var2, v2 v2Var3, boolean z3, v2 v2Var4, v2 v2Var5, v2 v2Var6, boolean z4, String str, boolean z5, s4c s4cVar, lv1 lv1Var, wv0 wv0Var, int i) {
        tv1 tv1Var2 = (i & 1) != 0 ? u94Var.a : tv1Var;
        bx1 bx1Var3 = (i & 2) != 0 ? u94Var.b : bx1Var;
        bx1 bx1Var4 = (i & 4) != 0 ? u94Var.c : bx1Var2;
        ew1 ew1Var2 = (i & 8) != 0 ? u94Var.d : ew1Var;
        mx6 mx6Var4 = (i & 16) != 0 ? u94Var.e : mx6Var;
        mx6 mx6Var5 = (i & 32) != 0 ? u94Var.f : mx6Var2;
        mx6 mx6Var6 = (i & 64) != 0 ? u94Var.g : mx6Var3;
        boolean z6 = (i & 128) != 0 ? u94Var.h : z;
        boolean z7 = (i & 256) != 0 ? u94Var.i : z2;
        yd9 yd9Var2 = (i & 512) != 0 ? u94Var.j : yd9Var;
        fw1 fw1Var4 = (i & 1024) != 0 ? u94Var.k : fw1Var;
        fw1 fw1Var5 = (i & 2048) != 0 ? u94Var.l : fw1Var2;
        fw1 fw1Var6 = (i & 4096) != 0 ? u94Var.m : fw1Var3;
        rc5 rc5Var4 = (i & 8192) != 0 ? u94Var.n : rc5Var;
        rc5 rc5Var5 = (i & 16384) != 0 ? u94Var.o : rc5Var2;
        rc5 rc5Var6 = (32768 & i) != 0 ? u94Var.p : rc5Var3;
        mx6 mx6Var7 = (65536 & i) != 0 ? u94Var.q : v2Var;
        mx6 mx6Var8 = (131072 & i) != 0 ? u94Var.r : v2Var2;
        mx6 mx6Var9 = (262144 & i) != 0 ? u94Var.s : v2Var3;
        boolean z8 = (524288 & i) != 0 ? u94Var.t : true;
        boolean z9 = (1048576 & i) != 0 ? u94Var.u : z3;
        mx6 mx6Var10 = (2097152 & i) != 0 ? u94Var.v : v2Var4;
        mx6 mx6Var11 = (4194304 & i) != 0 ? u94Var.w : v2Var5;
        mx6 mx6Var12 = (8388608 & i) != 0 ? u94Var.x : v2Var6;
        boolean z10 = (16777216 & i) != 0 ? u94Var.y : z4;
        String str2 = (33554432 & i) != 0 ? u94Var.z : str;
        boolean z11 = (67108864 & i) != 0 ? u94Var.A : z5;
        s4c s4cVar2 = (134217728 & i) != 0 ? u94Var.B : s4cVar;
        lv1 lv1Var2 = (268435456 & i) != 0 ? u94Var.C : lv1Var;
        boolean z12 = (536870912 & i) != 0 ? u94Var.D : true;
        wv0 wv0Var2 = (i & 1073741824) != 0 ? u94Var.E : wv0Var;
        u94Var.getClass();
        tv1Var2.getClass();
        bx1Var3.getClass();
        bx1Var4.getClass();
        ew1Var2.getClass();
        fw1Var4.getClass();
        fw1Var5.getClass();
        fw1Var6.getClass();
        rc5Var4.getClass();
        rc5Var5.getClass();
        rc5Var6.getClass();
        mx6Var7.getClass();
        mx6Var8.getClass();
        mx6Var9.getClass();
        mx6Var10.getClass();
        mx6Var11.getClass();
        mx6Var12.getClass();
        s4cVar2.getClass();
        lv1Var2.getClass();
        wv0Var2.getClass();
        return new u94(tv1Var2, bx1Var3, bx1Var4, ew1Var2, mx6Var4, mx6Var5, mx6Var6, z6, z7, yd9Var2, fw1Var4, fw1Var5, fw1Var6, rc5Var4, rc5Var5, rc5Var6, mx6Var7, mx6Var8, mx6Var9, z8, z9, mx6Var10, mx6Var11, mx6Var12, z10, str2, z11, s4cVar2, lv1Var2, z12, wv0Var2);
    }

    public final mx6 b() {
        return this.f;
    }

    public final rc5 c() {
        return this.o;
    }

    public final fw1 d() {
        return this.l;
    }

    public final bx1 e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u94)) {
            return false;
        }
        u94 u94Var = (u94) obj;
        return this.a == u94Var.a && this.b == u94Var.b && this.c == u94Var.c && this.d == u94Var.d && e77.i(this.e, u94Var.e) && e77.i(this.f, u94Var.f) && e77.i(this.g, u94Var.g) && this.h == u94Var.h && this.i == u94Var.i && e77.i(this.j, u94Var.j) && e77.i(this.k, u94Var.k) && e77.i(this.l, u94Var.l) && e77.i(this.m, u94Var.m) && e77.i(this.n, u94Var.n) && e77.i(this.o, u94Var.o) && e77.i(this.p, u94Var.p) && e77.i(this.q, u94Var.q) && e77.i(this.r, u94Var.r) && e77.i(this.s, u94Var.s) && this.t == u94Var.t && this.u == u94Var.u && e77.i(this.v, u94Var.v) && e77.i(this.w, u94Var.w) && e77.i(this.x, u94Var.x) && this.y == u94Var.y && e77.i(this.z, u94Var.z) && this.A == u94Var.A && this.B == u94Var.B && this.C == u94Var.C && this.D == u94Var.D && this.E == u94Var.E;
    }

    public final lv1 f() {
        return this.C;
    }

    public final tv1 g() {
        return this.a;
    }

    public final mx6 h() {
        return this.g;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        mx6 mx6Var = this.e;
        int iHashCode2 = (iHashCode + (mx6Var == null ? 0 : mx6Var.hashCode())) * 31;
        mx6 mx6Var2 = this.f;
        int iHashCode3 = (iHashCode2 + (mx6Var2 == null ? 0 : mx6Var2.hashCode())) * 31;
        mx6 mx6Var3 = this.g;
        int iD = tb2.d(tb2.d((iHashCode3 + (mx6Var3 == null ? 0 : mx6Var3.hashCode())) * 31, 31, this.h), 31, this.i);
        yd9 yd9Var = this.j;
        int iD2 = tb2.d(fk2.d(this.x, fk2.d(this.w, fk2.d(this.v, tb2.d(tb2.d(fk2.d(this.s, fk2.d(this.r, fk2.d(this.q, (this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((iD + (yd9Var == null ? 0 : yd9Var.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31), 31, this.t), 31, this.u), 31), 31), 31), 31, this.y);
        String str = this.z;
        return this.E.hashCode() + tb2.d((this.C.hashCode() + ((this.B.hashCode() + tb2.d((iD2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.A)) * 31)) * 31, 31, this.D);
    }

    public final rc5 i() {
        return this.p;
    }

    public final mx6 j() {
        return this.v;
    }

    public final fw1 k() {
        return this.m;
    }

    public final ew1 l() {
        return this.d;
    }

    public final mx6 m() {
        return this.x;
    }

    public final mx6 n() {
        return this.e;
    }

    public final rc5 o() {
        return this.n;
    }

    public final fw1 p() {
        return this.k;
    }

    public final bx1 q() {
        return this.b;
    }

    public final boolean r() {
        return this.h;
    }

    public final boolean s() {
        return this.y;
    }

    public final boolean t() {
        return this.A;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoverCalendarUiState(mediaType=");
        sb.append(this.a);
        sb.append(", showType=");
        sb.append(this.b);
        sb.append(", animeType=");
        sb.append(this.c);
        sb.append(", movieType=");
        sb.append(this.d);
        sb.append(", showCalendarSections=");
        fk2.w(sb, this.e, ", animeCalendarSections=", this.f, ", movieCalendarSections=");
        b3.w(sb, this.g, ", isLoading=", this.h, ", isRefreshing=");
        sb.append(this.i);
        sb.append(", error=");
        sb.append(this.j);
        sb.append(", showPagination=");
        sb.append(this.k);
        sb.append(", animePagination=");
        sb.append(this.l);
        sb.append(", moviePagination=");
        sb.append(this.m);
        sb.append(", showFilters=");
        sb.append(this.n);
        sb.append(", animeFilters=");
        sb.append(this.o);
        sb.append(", movieFilters=");
        sb.append(this.p);
        sb.append(", availableMediaTypes=");
        fk2.w(sb, this.q, ", availableMovieTypes=", this.r, ", availableShowTypes=");
        b3.w(sb, this.s, ", supportsGenreFilter=", this.t, ", supportsAdvancedFilters=");
        sb.append(this.u);
        sb.append(", movieGenres=");
        sb.append(this.v);
        sb.append(", showGenres=");
        fk2.w(sb, this.w, ", networks=", this.x, ", isLoadingGenres=");
        bjb.A(", networkRegion=", this.z, ", isLoadingNetworks=", sb, this.y);
        sb.append(this.A);
        sb.append(", layoutStyle=");
        sb.append(this.B);
        sb.append(", dateFilter=");
        sb.append(this.C);
        sb.append(", dateFilterResolved=");
        sb.append(this.D);
        sb.append(", activeBackend=");
        sb.append(this.E);
        sb.append(")");
        return sb.toString();
    }

    public u94(tv1 tv1Var, bx1 bx1Var, bx1 bx1Var2, ew1 ew1Var, mx6 mx6Var, mx6 mx6Var2, mx6 mx6Var3, boolean z, boolean z2, yd9 yd9Var, fw1 fw1Var, fw1 fw1Var2, fw1 fw1Var3, rc5 rc5Var, rc5 rc5Var2, rc5 rc5Var3, mx6 mx6Var4, mx6 mx6Var5, mx6 mx6Var6, boolean z3, boolean z4, mx6 mx6Var7, mx6 mx6Var8, mx6 mx6Var9, boolean z5, String str, boolean z6, s4c s4cVar, lv1 lv1Var, boolean z7, wv0 wv0Var) {
        mx6Var4.getClass();
        mx6Var5.getClass();
        mx6Var6.getClass();
        mx6Var7.getClass();
        mx6Var8.getClass();
        mx6Var9.getClass();
        wv0Var.getClass();
        this.a = tv1Var;
        this.b = bx1Var;
        this.c = bx1Var2;
        this.d = ew1Var;
        this.e = mx6Var;
        this.f = mx6Var2;
        this.g = mx6Var3;
        this.h = z;
        this.i = z2;
        this.j = yd9Var;
        this.k = fw1Var;
        this.l = fw1Var2;
        this.m = fw1Var3;
        this.n = rc5Var;
        this.o = rc5Var2;
        this.p = rc5Var3;
        this.q = mx6Var4;
        this.r = mx6Var5;
        this.s = mx6Var6;
        this.t = z3;
        this.u = z4;
        this.v = mx6Var7;
        this.w = mx6Var8;
        this.x = mx6Var9;
        this.y = z5;
        this.z = str;
        this.A = z6;
        this.B = s4cVar;
        this.C = lv1Var;
        this.D = z7;
        this.E = wv0Var;
    }
}
