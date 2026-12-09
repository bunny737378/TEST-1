package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ix4 {
    public final hx4 a;
    public final tdb b;
    public final deb c;
    public final boolean d;
    public final Integer e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final Integer i;
    public final boolean j;
    public final Integer k;
    public final boolean l;
    public final tx4 m;

    public ix4(hx4 hx4Var, tdb tdbVar, deb debVar, boolean z, Integer num, boolean z2, boolean z3, boolean z4, Integer num2, boolean z5, Integer num3, boolean z6, tx4 tx4Var) {
        debVar.getClass();
        this.a = hx4Var;
        this.b = tdbVar;
        this.c = debVar;
        this.d = z;
        this.e = num;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = num2;
        this.j = z5;
        this.k = num3;
        this.l = z6;
        this.m = tx4Var;
    }

    public static ix4 a(ix4 ix4Var, hx4 hx4Var, tdb tdbVar, deb debVar, boolean z, Integer num, boolean z2, boolean z3, boolean z4, Integer num2, boolean z5, Integer num3, boolean z6, tx4 tx4Var, int i) {
        if ((i & 1) != 0) {
            hx4Var = ix4Var.a;
        }
        hx4 hx4Var2 = hx4Var;
        tdb tdbVar2 = (i & 2) != 0 ? ix4Var.b : tdbVar;
        deb debVar2 = (i & 4) != 0 ? ix4Var.c : debVar;
        boolean z7 = (i & 8) != 0 ? ix4Var.d : z;
        Integer num4 = (i & 16) != 0 ? ix4Var.e : num;
        boolean z8 = (i & 32) != 0 ? ix4Var.f : z2;
        boolean z9 = (i & 64) != 0 ? ix4Var.g : z3;
        boolean z10 = (i & 128) != 0 ? ix4Var.h : z4;
        Integer num5 = (i & 256) != 0 ? ix4Var.i : num2;
        boolean z11 = (i & 512) != 0 ? ix4Var.j : z5;
        Integer num6 = (i & 1024) != 0 ? ix4Var.k : num3;
        boolean z12 = (i & 2048) != 0 ? ix4Var.l : z6;
        tx4 tx4Var2 = (i & 4096) != 0 ? ix4Var.m : tx4Var;
        ix4Var.getClass();
        tdbVar2.getClass();
        debVar2.getClass();
        return new ix4(hx4Var2, tdbVar2, debVar2, z7, num4, z8, z9, z10, num5, z11, num6, z12, tx4Var2);
    }

    public final hx4 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix4)) {
            return false;
        }
        ix4 ix4Var = (ix4) obj;
        return e77.i(this.a, ix4Var.a) && this.b.equals(ix4Var.b) && e77.i(this.c, ix4Var.c) && this.d == ix4Var.d && e77.i(this.e, ix4Var.e) && this.f == ix4Var.f && this.g == ix4Var.g && this.h == ix4Var.h && e77.i(this.i, ix4Var.i) && this.j == ix4Var.j && e77.i(this.k, ix4Var.k) && this.l == ix4Var.l && e77.i(this.m, ix4Var.m);
    }

    public final int hashCode() {
        hx4 hx4Var = this.a;
        int iD = tb2.d(ee6.f(this.c, fk2.f(this.b, (hx4Var == null ? 0 : hx4Var.hashCode()) * 31, 31), 31), 31, this.d);
        Integer num = this.e;
        int iD2 = tb2.d(tb2.d(tb2.d((iD + (num == null ? 0 : num.hashCode())) * 31, 31, this.f), 31, this.g), 31, this.h);
        Integer num2 = this.i;
        int iD3 = tb2.d((iD2 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.j);
        Integer num3 = this.k;
        int iD4 = tb2.d((iD3 + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.l);
        tx4 tx4Var = this.m;
        return iD4 + (tx4Var != null ? tx4Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodeSheetUiState(sheet=");
        sb.append(this.a);
        sb.append(", episodeCredits=");
        sb.append(this.b);
        sb.append(", episodeCreditsLoading=");
        sb.append(this.c);
        sb.append(", showEpisodeNoteSheet=");
        sb.append(this.d);
        sb.append(", selectedNoteEpisodeNumber=");
        sb.append(this.e);
        sb.append(", isEpisodeNoteSaving=");
        sb.append(this.f);
        sb.append(", isEpisodeNoteDeleting=");
        ee6.t(sb, this.g, ", showEpisodeRewatchSheet=", this.h, ", pendingRewatchEpisodeNumber=");
        sb.append(this.i);
        sb.append(", isRewatchingEpisode=");
        sb.append(this.j);
        sb.append(", rewatchingEpisodeNumber=");
        sb.append(this.k);
        sb.append(", rewatchRefused=");
        sb.append(this.l);
        sb.append(", pendingEpisodeUnwatch=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }
}
