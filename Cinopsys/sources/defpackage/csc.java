package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class csc {
    public final boolean a;
    public final lrc b;
    public final a3b c;
    public final a3b d;
    public final a3b e;
    public final a3b f;
    public final a3b g;
    public final mx6 h;
    public final deb i;
    public final boolean j;
    public final mx6 k;
    public final mx6 l;
    public final mx6 m;
    public final mx6 n;
    public final mx6 o;
    public final boolean p;
    public final src q;
    public final boolean r;
    public final wv0 s;

    public csc(boolean z, lrc lrcVar, a3b a3bVar, a3b a3bVar2, a3b a3bVar3, a3b a3bVar4, a3b a3bVar5, mx6 mx6Var, deb debVar, boolean z2, mx6 mx6Var2, mx6 mx6Var3, mx6 mx6Var4, mx6 mx6Var5, mx6 mx6Var6, boolean z3, src srcVar, boolean z4, wv0 wv0Var) {
        mx6Var.getClass();
        debVar.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        mx6Var5.getClass();
        mx6Var6.getClass();
        wv0Var.getClass();
        this.a = z;
        this.b = lrcVar;
        this.c = a3bVar;
        this.d = a3bVar2;
        this.e = a3bVar3;
        this.f = a3bVar4;
        this.g = a3bVar5;
        this.h = mx6Var;
        this.i = debVar;
        this.j = z2;
        this.k = mx6Var2;
        this.l = mx6Var3;
        this.m = mx6Var4;
        this.n = mx6Var5;
        this.o = mx6Var6;
        this.p = z3;
        this.q = srcVar;
        this.r = z4;
        this.s = wv0Var;
    }

    public static csc a(csc cscVar, lrc lrcVar, a3b a3bVar, a3b a3bVar2, a3b a3bVar3, a3b a3bVar4, a3b a3bVar5, mx6 mx6Var, deb debVar, boolean z, mx6 mx6Var2, mx6 mx6Var3, mx6 mx6Var4, mx6 mx6Var5, mx6 mx6Var6, boolean z2, src srcVar, boolean z3, wv0 wv0Var, int i) {
        boolean z4 = cscVar.a;
        lrc lrcVar2 = (i & 2) != 0 ? cscVar.b : lrcVar;
        a3b a3bVar6 = (i & 4) != 0 ? cscVar.c : a3bVar;
        a3b a3bVar7 = (i & 8) != 0 ? cscVar.d : a3bVar2;
        a3b a3bVar8 = (i & 16) != 0 ? cscVar.e : a3bVar3;
        a3b a3bVar9 = (i & 32) != 0 ? cscVar.f : a3bVar4;
        a3b a3bVar10 = (i & 64) != 0 ? cscVar.g : a3bVar5;
        mx6 mx6Var7 = (i & 128) != 0 ? cscVar.h : mx6Var;
        deb debVar2 = (i & 256) != 0 ? cscVar.i : debVar;
        boolean z5 = (i & 512) != 0 ? cscVar.j : z;
        mx6 mx6Var8 = (i & 1024) != 0 ? cscVar.k : mx6Var2;
        mx6 mx6Var9 = (i & 2048) != 0 ? cscVar.l : mx6Var3;
        mx6 mx6Var10 = (i & 4096) != 0 ? cscVar.m : mx6Var4;
        mx6 mx6Var11 = (i & 8192) != 0 ? cscVar.n : mx6Var5;
        mx6 mx6Var12 = (i & 16384) != 0 ? cscVar.o : mx6Var6;
        cscVar.getClass();
        boolean z6 = (i & 65536) != 0 ? cscVar.p : z2;
        src srcVar2 = (i & 131072) != 0 ? cscVar.q : srcVar;
        boolean z7 = (i & 262144) != 0 ? cscVar.r : z3;
        wv0 wv0Var2 = (i & 524288) != 0 ? cscVar.s : wv0Var;
        cscVar.getClass();
        lrcVar2.getClass();
        mx6Var7.getClass();
        debVar2.getClass();
        mx6Var8.getClass();
        mx6Var9.getClass();
        mx6Var10.getClass();
        mx6Var11.getClass();
        mx6Var12.getClass();
        wv0Var2.getClass();
        return new csc(z4, lrcVar2, a3bVar6, a3bVar7, a3bVar8, a3bVar9, a3bVar10, mx6Var7, debVar2, z5, mx6Var8, mx6Var9, mx6Var10, mx6Var11, mx6Var12, z6, srcVar2, z7, wv0Var2);
    }

    public final boolean b(lrc lrcVar) {
        boolean z = this.d.b;
        boolean z2 = this.e.b;
        boolean z3 = this.f.b;
        boolean z4 = this.g.b;
        lrcVar.getClass();
        int iOrdinal = lrcVar.ordinal();
        if (iOrdinal == 0) {
            if (this.a) {
                return z || z2 || z3 || z4;
            }
            return this.c.b;
        }
        if (iOrdinal == 1) {
            return z;
        }
        if (iOrdinal == 2) {
            return z2;
        }
        if (iOrdinal == 3) {
            return z3;
        }
        if (iOrdinal == 4) {
            return z4;
        }
        qp3.c();
        return false;
    }

    public final mx6 c(lrc lrcVar) {
        boolean z = this.a;
        if (!z || this.i.isEmpty()) {
            int iOrdinal = lrcVar.ordinal();
            if (iOrdinal == 0) {
                return z ? this.h : this.c.a;
            }
            if (iOrdinal == 1) {
                return this.d.a;
            }
            if (iOrdinal == 2) {
                return this.e.a;
            }
            if (iOrdinal == 3) {
                return this.f.a;
            }
            if (iOrdinal == 4) {
                return this.g.a;
            }
            qp3.c();
            return null;
        }
        int iOrdinal2 = lrcVar.ordinal();
        if (iOrdinal2 == 0) {
            return this.k;
        }
        if (iOrdinal2 == 1) {
            return this.l;
        }
        if (iOrdinal2 == 2) {
            return this.m;
        }
        if (iOrdinal2 == 3) {
            return this.n;
        }
        if (iOrdinal2 == 4) {
            return this.o;
        }
        qp3.c();
        return null;
    }

    public final a3b d(lrc lrcVar) {
        lrcVar.getClass();
        int iOrdinal = lrcVar.ordinal();
        if (iOrdinal == 0) {
            return this.a ? new a3b() : this.c;
        }
        if (iOrdinal == 1) {
            return this.d;
        }
        if (iOrdinal == 2) {
            return this.e;
        }
        if (iOrdinal == 3) {
            return this.f;
        }
        if (iOrdinal == 4) {
            return this.g;
        }
        qp3.c();
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof csc)) {
            return false;
        }
        csc cscVar = (csc) obj;
        return this.a == cscVar.a && this.b == cscVar.b && this.c.equals(cscVar.c) && this.d.equals(cscVar.d) && this.e.equals(cscVar.e) && this.f.equals(cscVar.f) && this.g.equals(cscVar.g) && e77.i(this.h, cscVar.h) && e77.i(this.i, cscVar.i) && this.j == cscVar.j && e77.i(this.k, cscVar.k) && e77.i(this.l, cscVar.l) && e77.i(this.m, cscVar.m) && e77.i(this.n, cscVar.n) && e77.i(this.o, cscVar.o) && this.p == cscVar.p && e77.i(this.q, cscVar.q) && this.r == cscVar.r && this.s == cscVar.s;
    }

    public final int hashCode() {
        int iD = tb2.d(fk2.d(this.o, fk2.d(this.n, fk2.d(this.m, fk2.d(this.l, fk2.d(this.k, tb2.d(ee6.f(this.i, fk2.d(this.h, (this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31, this.j), 31), 31), 31), 31), 961), 31, this.p);
        src srcVar = this.q;
        return this.s.hashCode() + tb2.d((iD + (srcVar == null ? 0 : srcVar.hashCode())) * 31, 31, this.r);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatedMediaUiState(isOwnProfile=");
        sb.append(this.a);
        sb.append(", selectedFilter=");
        sb.append(this.b);
        sb.append(", allItemsState=");
        sb.append(this.c);
        sb.append(", movies=");
        sb.append(this.d);
        sb.append(", shows=");
        sb.append(this.e);
        sb.append(", seasons=");
        sb.append(this.f);
        sb.append(", episodes=");
        sb.append(this.g);
        sb.append(", combinedOwnItems=");
        sb.append(this.h);
        sb.append(", selectedRatings=");
        sb.append(this.i);
        sb.append(", showRatingFilterSheet=");
        sb.append(this.j);
        sb.append(", filteredCombinedOwnItems=");
        fk2.w(sb, this.k, ", filteredMovies=", this.l, ", filteredShows=");
        fk2.w(sb, this.m, ", filteredSeasons=", this.n, ", filteredEpisodes=");
        b3.w(sb, this.o, ", globalError=null, showRateSheet=", this.p, ", selectedItemForRating=");
        sb.append(this.q);
        sb.append(", isSubmittingRating=");
        sb.append(this.r);
        sb.append(", activeBackend=");
        sb.append(this.s);
        sb.append(")");
        return sb.toString();
    }
}
