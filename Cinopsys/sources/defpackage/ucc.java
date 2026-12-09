package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ucc {
    public final List a;
    public final List b;
    public final List c;
    public final boolean d;
    public final boolean e;
    public final v4c f;
    public final boolean g;
    public final v30 h;

    public ucc(List list, List list2, List list3, boolean z, boolean z2, v4c v4cVar, boolean z3, v30 v30Var) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        v4cVar.getClass();
        v30Var.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = z;
        this.e = z2;
        this.f = v4cVar;
        this.g = z3;
        this.h = v30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ucc)) {
            return false;
        }
        ucc uccVar = (ucc) obj;
        return e77.i(this.a, uccVar.a) && e77.i(this.b, uccVar.b) && e77.i(this.c, uccVar.c) && this.d == uccVar.d && this.e == uccVar.e && this.f == uccVar.f && this.g == uccVar.g && this.h == uccVar.h;
    }

    public final int hashCode() {
        return this.h.hashCode() + tb2.d((this.f.hashCode() + tb2.d(tb2.d(bjb.f(bjb.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sbK = ee6.k("ShowsBundle(watching=", ", watchlist=", ", watched=", this.a, this.b);
        sbK.append(this.c);
        sbK.append(", includeSpecials=");
        sbK.append(this.d);
        sbK.append(", showWatchlistInWatching=");
        sbK.append(this.e);
        sbK.append(", nextEpisodeType=");
        sbK.append(this.f);
        sbK.append(", hideCaughtUp=");
        sbK.append(this.g);
        sbK.append(", titleLanguage=");
        sbK.append(this.h);
        sbK.append(")");
        return sbK.toString();
    }
}
