package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h75 {
    public final tdb a;
    public final mx6 b;
    public final g75 c;
    public final e75 d;
    public final d75 e;
    public final boolean f;
    public final boolean g;
    public final yd9 h;
    public final yd9 i;
    public final int j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final snc n;
    public final boolean o;
    public final v2 p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final String z;

    public h75(tdb tdbVar, mx6 mx6Var, g75 g75Var, e75 e75Var, d75 d75Var, boolean z, boolean z2, yd9 yd9Var, yd9 yd9Var2, int i, int i2, boolean z3, boolean z4, snc sncVar, boolean z5, v2 v2Var, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str) {
        mx6Var.getClass();
        this.a = tdbVar;
        this.b = mx6Var;
        this.c = g75Var;
        this.d = e75Var;
        this.e = d75Var;
        this.f = z;
        this.g = z2;
        this.h = yd9Var;
        this.i = yd9Var2;
        this.j = i;
        this.k = i2;
        this.l = z3;
        this.m = z4;
        this.n = sncVar;
        this.o = z5;
        this.p = v2Var;
        this.q = z6;
        this.r = z7;
        this.s = z8;
        this.t = z9;
        this.u = z10;
        this.v = z11;
        this.w = z12;
        this.x = z13;
        this.y = z14;
        this.z = str;
    }

    public static h75 a(h75 h75Var, tdb tdbVar, v2 v2Var, g75 g75Var, e75 e75Var, d75 d75Var, boolean z, boolean z2, yd9 yd9Var, yd9 yd9Var2, int i, int i2, boolean z3, snc sncVar, boolean z4, v2 v2Var2, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str, int i3) {
        tdb tdbVar2 = (i3 & 1) != 0 ? h75Var.a : tdbVar;
        mx6 mx6Var = (i3 & 2) != 0 ? h75Var.b : v2Var;
        g75 g75Var2 = (i3 & 4) != 0 ? h75Var.c : g75Var;
        e75 e75Var2 = (i3 & 8) != 0 ? h75Var.d : e75Var;
        d75 d75Var2 = (i3 & 16) != 0 ? h75Var.e : d75Var;
        boolean z13 = (i3 & 32) != 0 ? h75Var.f : z;
        boolean z14 = (i3 & 64) != 0 ? h75Var.g : z2;
        yd9 yd9Var3 = (i3 & 128) != 0 ? h75Var.h : yd9Var;
        yd9 yd9Var4 = (i3 & 256) != 0 ? h75Var.i : yd9Var2;
        int i4 = (i3 & 512) != 0 ? h75Var.j : i;
        int i5 = (i3 & 1024) != 0 ? h75Var.k : i2;
        boolean z15 = h75Var.l;
        boolean z16 = (i3 & 4096) != 0 ? h75Var.m : z3;
        snc sncVar2 = (i3 & 8192) != 0 ? h75Var.n : sncVar;
        boolean z17 = (i3 & 16384) != 0 ? h75Var.o : z4;
        v2 v2Var3 = (32768 & i3) != 0 ? h75Var.p : v2Var2;
        boolean z18 = (65536 & i3) != 0 ? h75Var.q : z5;
        boolean z19 = (131072 & i3) != 0 ? h75Var.r : z6;
        boolean z20 = (262144 & i3) != 0 ? h75Var.s : z7;
        boolean z21 = (524288 & i3) != 0 ? h75Var.t : z8;
        boolean z22 = (1048576 & i3) != 0 ? h75Var.u : z9;
        boolean z23 = (2097152 & i3) != 0 ? h75Var.v : z10;
        boolean z24 = (4194304 & i3) != 0 ? h75Var.w : z11;
        boolean z25 = (8388608 & i3) != 0 ? h75Var.x : true;
        boolean z26 = (16777216 & i3) != 0 ? h75Var.y : z12;
        String str2 = (i3 & 33554432) != 0 ? h75Var.z : str;
        h75Var.getClass();
        tdbVar2.getClass();
        mx6Var.getClass();
        return new h75(tdbVar2, mx6Var, g75Var2, e75Var2, d75Var2, z13, z14, yd9Var3, yd9Var4, i4, i5, z15, z16, sncVar2, z17, v2Var3, z18, z19, z20, z21, z22, z23, z24, z25, z26, str2);
    }

    public final boolean b() {
        f75 f75Var;
        mx6 mx6Var;
        if (!this.l || !this.s) {
            return false;
        }
        g75 g75Var = this.c;
        g75 g75Var2 = g75.q;
        return g75Var == g75Var2 && this.d == e75.q && (f75Var = (f75) this.a.get(g75Var2)) != null && (mx6Var = f75Var.a) != null && (mx6Var.isEmpty() ^ true);
    }

    public final boolean c() {
        return (this.x || this.f) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h75)) {
            return false;
        }
        h75 h75Var = (h75) obj;
        return this.a.equals(h75Var.a) && e77.i(this.b, h75Var.b) && this.c == h75Var.c && this.d == h75Var.d && this.e == h75Var.e && this.f == h75Var.f && this.g == h75Var.g && e77.i(this.h, h75Var.h) && e77.i(this.i, h75Var.i) && this.j == h75Var.j && this.k == h75Var.k && this.l == h75Var.l && this.m == h75Var.m && e77.i(this.n, h75Var.n) && this.o == h75Var.o && e77.i(this.p, h75Var.p) && this.q == h75Var.q && this.r == h75Var.r && this.s == h75Var.s && this.t == h75Var.t && this.u == h75Var.u && this.v == h75Var.v && this.w == h75Var.w && this.x == h75Var.x && this.y == h75Var.y && this.z.equals(h75Var.z);
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + fk2.d(this.b, this.a.hashCode() * 31, 31)) * 31)) * 31)) * 31, 31, this.f), 31, this.g);
        yd9 yd9Var = this.h;
        int iHashCode = (iD + (yd9Var == null ? 0 : yd9Var.hashCode())) * 31;
        yd9 yd9Var2 = this.i;
        int iD2 = tb2.d(tb2.d(bjb.b(this.k, bjb.b(this.j, (iHashCode + (yd9Var2 == null ? 0 : yd9Var2.hashCode())) * 31, 31), 31), 31, this.l), 31, this.m);
        snc sncVar = this.n;
        int iD3 = tb2.d((iD2 + (sncVar == null ? 0 : sncVar.hashCode())) * 31, 31, this.o);
        v2 v2Var = this.p;
        return this.z.hashCode() + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d((iD3 + (v2Var != null ? v2Var.hashCode() : 0)) * 31, 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31, this.u), 31, this.v), 31, this.w), 31, this.x), 31, this.y);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FavouritesUiState(tabs=");
        sb.append(this.a);
        sb.append(", availableTypeFilters=");
        sb.append(this.b);
        sb.append(", typeFilter=");
        sb.append(this.c);
        sb.append(", sortOption=");
        sb.append(this.d);
        sb.append(", sortDirection=");
        sb.append(this.e);
        sb.append(", isLoading=");
        sb.append(this.f);
        sb.append(", isRefreshing=");
        sb.append(this.g);
        sb.append(", error=");
        sb.append(this.h);
        sb.append(", failure=");
        sb.append(this.i);
        sb.append(", totalCount=");
        sb.append(this.j);
        sb.append(", favouritesLimit=");
        bvc.y(sb, this.k, ", isOwnProfile=", this.l, ", showSortSheet=");
        sb.append(this.m);
        sb.append(", selectedQuickMenuData=");
        sb.append(this.n);
        sb.append(", isReorderMode=");
        sb.append(this.o);
        sb.append(", reorderItems=");
        sb.append(this.p);
        sb.append(", isReorderSaving=");
        ee6.t(sb, this.q, ", ignoreLeadingArticles=", this.r, ", reorderSupported=");
        ee6.t(sb, this.s, ", supportsSeasons=", this.t, ", supportsEpisodes=");
        ee6.t(sb, this.u, ", supportsPeople=", this.v, ", isHiddenByUser=");
        ee6.t(sb, this.w, ", serverListing=", this.x, ", isSearchVisible=");
        sb.append(this.y);
        sb.append(", searchQuery=");
        sb.append(this.z);
        sb.append(")");
        return sb.toString();
    }
}
