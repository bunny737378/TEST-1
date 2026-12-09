package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gng {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final ezh z;

    public gng(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, ezh ezhVar) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
        this.i = z9;
        this.j = z10;
        this.k = z11;
        this.l = z12;
        this.m = z13;
        this.n = z14;
        this.o = z15;
        this.p = z16;
        this.q = z17;
        this.r = z18;
        this.s = z19;
        this.t = z20;
        this.u = z21;
        this.v = z22;
        this.w = z23;
        this.x = z24;
        this.y = z25;
        this.z = ezhVar;
    }

    public static gng a(gng gngVar, boolean z, boolean z2) {
        boolean z3 = gngVar.a;
        boolean z4 = gngVar.b;
        boolean z5 = gngVar.c;
        boolean z6 = gngVar.d;
        boolean z7 = gngVar.e;
        boolean z8 = gngVar.f;
        boolean z9 = gngVar.g;
        boolean z10 = gngVar.h;
        boolean z11 = gngVar.i;
        boolean z12 = gngVar.j;
        boolean z13 = gngVar.k;
        boolean z14 = gngVar.l;
        boolean z15 = gngVar.n;
        boolean z16 = gngVar.o;
        boolean z17 = gngVar.p;
        boolean z18 = gngVar.q;
        boolean z19 = gngVar.r;
        boolean z20 = gngVar.s;
        boolean z21 = gngVar.t;
        boolean z22 = gngVar.u;
        boolean z23 = gngVar.w;
        boolean z24 = gngVar.x;
        boolean z25 = gngVar.y;
        ezh ezhVar = gngVar.z;
        gngVar.getClass();
        return new gng(z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z, z15, z16, z17, z18, z19, z20, z21, z22, z2, z23, z24, z25, ezhVar);
    }

    public final int b() {
        List listO = bn1.O(Boolean.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Boolean.valueOf(this.f), Boolean.valueOf(this.g), Boolean.valueOf(this.h), Boolean.valueOf(this.i), Boolean.valueOf(this.j), Boolean.valueOf(this.k), Boolean.valueOf(this.l), Boolean.valueOf(this.m), Boolean.valueOf(this.n), Boolean.valueOf(this.o), Boolean.valueOf(this.p), Boolean.valueOf(this.q), Boolean.valueOf(this.r), Boolean.valueOf(this.s), Boolean.valueOf(this.t), Boolean.valueOf(this.u), Boolean.valueOf(this.v), Boolean.valueOf(this.w), Boolean.valueOf(this.x), Boolean.valueOf(this.y));
        int i = 0;
        if (listO.isEmpty()) {
            return 0;
        }
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                bn1.a0();
                throw null;
            }
        }
        return i;
    }

    public final boolean c() {
        return this.a || this.b || this.c || this.d || this.e || this.f || this.g || this.h || this.i || this.j || this.k || this.l || this.m || this.n || this.o || this.p || this.q || this.r || this.s || this.t || this.u || this.v || this.w || this.x || this.y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gng)) {
            return false;
        }
        gng gngVar = (gng) obj;
        return this.a == gngVar.a && this.b == gngVar.b && this.c == gngVar.c && this.d == gngVar.d && this.e == gngVar.e && this.f == gngVar.f && this.g == gngVar.g && this.h == gngVar.h && this.i == gngVar.i && this.j == gngVar.j && this.k == gngVar.k && this.l == gngVar.l && this.m == gngVar.m && this.n == gngVar.n && this.o == gngVar.o && this.p == gngVar.p && this.q == gngVar.q && this.r == gngVar.r && this.s == gngVar.s && this.t == gngVar.t && this.u == gngVar.u && this.v == gngVar.v && this.w == gngVar.w && this.x == gngVar.x && this.y == gngVar.y && this.z.equals(gngVar.z);
    }

    public final int hashCode() {
        return this.z.hashCode() + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31, this.u), 31, this.v), 31, this.w), 31, this.x), 31, this.y);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("SyncPlan(shouldPullMoviesWatched=", this.a, ", shouldPullMoviesCollected=", this.b, ", shouldPullMoviesRated=");
        ee6.t(sbO, this.c, ", shouldPullMoviesWatchlisted=", this.d, ", shouldPullShowsRated=");
        ee6.t(sbO, this.e, ", shouldPullShowsWatchlisted=", this.f, ", shouldPullEpisodesWatched=");
        ee6.t(sbO, this.g, ", shouldPullEpisodesCollected=", this.h, ", shouldPullEpisodesRated=");
        ee6.t(sbO, this.i, ", shouldPullSeasonsRated=", this.j, ", shouldPullSeasonsWatchlisted=");
        ee6.t(sbO, this.k, ", shouldPullWatchlist=", this.l, ", shouldPullFavorites=");
        ee6.t(sbO, this.m, ", shouldPullCommentsLiked=", this.n, ", shouldPullMyComments=");
        ee6.t(sbO, this.o, ", shouldPullHiddenCalendarMovies=", this.p, ", shouldPullHiddenCalendarShows=");
        ee6.t(sbO, this.q, ", shouldPullHiddenProgressWatchedShows=", this.r, ", shouldPullHiddenProgressWatchedSeasons=");
        ee6.t(sbO, this.s, ", shouldPullDroppedShows=", this.t, ", shouldPullNotes=");
        ee6.t(sbO, this.u, ", shouldPullPersonalLists=", this.v, ", shouldPullListsLiked=");
        ee6.t(sbO, this.w, ", shouldPullSocialFollowing=", this.x, ", shouldPullSocialFollowers=");
        sbO.append(this.y);
        sbO.append(", remoteActivities=");
        sbO.append(this.z);
        sbO.append(")");
        return sbO.toString();
    }
}
