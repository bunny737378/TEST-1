package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jtd {
    public final String a;
    public final v2 b;
    public final v2 c;
    public final v2 d;
    public final qh9 e;
    public final boolean f;
    public final boolean g;
    public final yd9 h;
    public final b3b i;
    public final itd j;
    public final v2 k;
    public final v2 l;
    public final wv0 m;
    public final deb n;
    public final v2 o;
    public final boolean p;
    public final v2 q;
    public final boolean r;
    public final zs6 s;

    public jtd(String str, v2 v2Var, v2 v2Var2, v2 v2Var3, qh9 qh9Var, boolean z, boolean z2, yd9 yd9Var, b3b b3bVar, itd itdVar, v2 v2Var4, v2 v2Var5, wv0 wv0Var, deb debVar, v2 v2Var6, boolean z3, v2 v2Var7, boolean z4, zs6 zs6Var) {
        v2Var.getClass();
        v2Var2.getClass();
        v2Var3.getClass();
        v2Var4.getClass();
        v2Var5.getClass();
        v2Var6.getClass();
        v2Var7.getClass();
        this.a = str;
        this.b = v2Var;
        this.c = v2Var2;
        this.d = v2Var3;
        this.e = qh9Var;
        this.f = z;
        this.g = z2;
        this.h = yd9Var;
        this.i = b3bVar;
        this.j = itdVar;
        this.k = v2Var4;
        this.l = v2Var5;
        this.m = wv0Var;
        this.n = debVar;
        this.o = v2Var6;
        this.p = z3;
        this.q = v2Var7;
        this.r = z4;
        this.s = zs6Var;
    }

    public static jtd a(jtd jtdVar, String str, v2 v2Var, v2 v2Var2, v2 v2Var3, qh9 qh9Var, boolean z, boolean z2, yd9 yd9Var, b3b b3bVar, itd itdVar, v2 v2Var4, v2 v2Var5, wv0 wv0Var, deb debVar, v2 v2Var6, boolean z3, v2 v2Var7, boolean z4, zs6 zs6Var, int i) {
        String str2 = (i & 1) != 0 ? jtdVar.a : str;
        v2 v2Var8 = (i & 2) != 0 ? jtdVar.b : v2Var;
        v2 v2Var9 = (i & 4) != 0 ? jtdVar.c : v2Var2;
        v2 v2Var10 = (i & 8) != 0 ? jtdVar.d : v2Var3;
        qh9 qh9Var2 = (i & 16) != 0 ? jtdVar.e : qh9Var;
        boolean z5 = (i & 32) != 0 ? jtdVar.f : z;
        boolean z6 = (i & 64) != 0 ? jtdVar.g : z2;
        yd9 yd9Var2 = (i & 128) != 0 ? jtdVar.h : yd9Var;
        b3b b3bVar2 = (i & 256) != 0 ? jtdVar.i : b3bVar;
        itd itdVar2 = (i & 512) != 0 ? jtdVar.j : itdVar;
        v2 v2Var11 = (i & 1024) != 0 ? jtdVar.k : v2Var4;
        v2 v2Var12 = (i & 2048) != 0 ? jtdVar.l : v2Var5;
        wv0 wv0Var2 = (i & 4096) != 0 ? jtdVar.m : wv0Var;
        deb debVar2 = (i & 8192) != 0 ? jtdVar.n : debVar;
        String str3 = str2;
        v2 v2Var13 = (i & 16384) != 0 ? jtdVar.o : v2Var6;
        boolean z7 = (i & 32768) != 0 ? jtdVar.p : z3;
        v2 v2Var14 = (i & 65536) != 0 ? jtdVar.q : v2Var7;
        boolean z8 = (i & 131072) != 0 ? jtdVar.r : z4;
        zs6 zs6Var2 = (i & 262144) != 0 ? jtdVar.s : zs6Var;
        jtdVar.getClass();
        str3.getClass();
        v2Var8.getClass();
        v2Var9.getClass();
        v2Var10.getClass();
        itdVar2.getClass();
        v2Var11.getClass();
        v2Var12.getClass();
        wv0Var2.getClass();
        debVar2.getClass();
        v2Var13.getClass();
        v2Var14.getClass();
        return new jtd(str3, v2Var8, v2Var9, v2Var10, qh9Var2, z5, z6, yd9Var2, b3bVar2, itdVar2, v2Var11, v2Var12, wv0Var2, debVar2, v2Var13, z7, v2Var14, z8, zs6Var2);
    }

    public final boolean b() {
        b3b b3bVar = this.i;
        return (b3bVar == null || !b3bVar.b() || this.g || this.f) ? false : true;
    }

    public final boolean c() {
        return this.d.b() + (this.c.b() + this.b.b()) > 0 || this.e != null;
    }

    public final zs6 d() {
        return this.s;
    }

    public final b3b e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jtd)) {
            return false;
        }
        jtd jtdVar = (jtd) obj;
        return e77.i(this.a, jtdVar.a) && e77.i(this.b, jtdVar.b) && e77.i(this.c, jtdVar.c) && e77.i(this.d, jtdVar.d) && e77.i(this.e, jtdVar.e) && this.f == jtdVar.f && this.g == jtdVar.g && e77.i(this.h, jtdVar.h) && e77.i(this.i, jtdVar.i) && this.j == jtdVar.j && e77.i(this.k, jtdVar.k) && e77.i(this.l, jtdVar.l) && this.m == jtdVar.m && e77.i(this.n, jtdVar.n) && e77.i(this.o, jtdVar.o) && this.p == jtdVar.p && e77.i(this.q, jtdVar.q) && this.r == jtdVar.r && this.s == jtdVar.s;
    }

    public final String f() {
        return this.a;
    }

    public final itd g() {
        return this.j;
    }

    public final qh9 h() {
        return this.e;
    }

    public final int hashCode() {
        int iE = ee6.e(this.d, ee6.e(this.c, ee6.e(this.b, this.a.hashCode() * 31, 31), 31), 31);
        qh9 qh9Var = this.e;
        int iD = tb2.d(tb2.d((iE + (qh9Var == null ? 0 : qh9Var.hashCode())) * 31, 31, this.f), 31, this.g);
        yd9 yd9Var = this.h;
        int iHashCode = (iD + (yd9Var == null ? 0 : yd9Var.hashCode())) * 31;
        b3b b3bVar = this.i;
        int iD2 = tb2.d(ee6.e(this.q, tb2.d(ee6.e(this.o, ee6.f(this.n, (this.m.hashCode() + ee6.e(this.l, ee6.e(this.k, (this.j.hashCode() + ((iHashCode + (b3bVar == null ? 0 : b3bVar.hashCode())) * 31)) * 31, 31), 31)) * 31, 31), 31), 31, this.p), 31), 31, this.r);
        zs6 zs6Var = this.s;
        return iD2 + (zs6Var != null ? zs6Var.hashCode() : 0);
    }

    public final String toString() {
        return "SearchUiState(query=" + this.a + ", results=" + this.b + ", personResults=" + this.c + ", listResults=" + this.d + ", topHit=" + this.e + ", isSearching=" + this.f + ", isLoadingMore=" + this.g + ", error=" + this.h + ", pagination=" + this.i + ", searchType=" + this.j + ", recentSearches=" + this.k + ", trendingSearches=" + this.l + ", activeBackend=" + this.m + ", enabledContentTabs=" + this.n + ", librarySuggestions=" + this.o + ", isSubmitted=" + this.p + ", userResults=" + this.q + ", userLookupAttempted=" + this.r + ", idMode=" + this.s + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public jtd(wv0 wv0Var, deb debVar) {
        dvf dvfVar = dvf.t;
        this("", dvfVar, dvfVar, dvfVar, null, false, false, null, null, itd.u, dvfVar, dvfVar, wv0Var, debVar, dvfVar, false, dvfVar, false, null);
    }
}
