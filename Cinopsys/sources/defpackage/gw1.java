package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gw1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final List h;
    public final List i;
    public final List j;
    public final String k;
    public final String l;

    public gw1(String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, List list4, List list5, String str6, String str7) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = list;
        this.g = list2;
        this.h = list3;
        this.i = list4;
        this.j = list5;
        this.k = str6;
        this.l = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gw1)) {
            return false;
        }
        gw1 gw1Var = (gw1) obj;
        return this.a.equals(gw1Var.a) && this.b.equals(gw1Var.b) && this.c.equals(gw1Var.c) && this.d.equals(gw1Var.d) && this.e.equals(gw1Var.e) && this.f.equals(gw1Var.f) && this.g.equals(gw1Var.g) && this.h.equals(gw1Var.h) && this.i.equals(gw1Var.i) && this.j.equals(gw1Var.j) && this.k.equals(gw1Var.k) && this.l.equals(gw1Var.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + bjb.e(bjb.f(bjb.f(bjb.f(bjb.f(bjb.f(bjb.e(bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("CalendarPreferences(mediaType=", this.a, ", showType=", this.b, ", animeType=");
        tb2.A(sbT, this.c, ", movieType=", this.d, ", dateFilter=");
        b3.x(sbT, this.e, ", showGenres=", this.f, ", animeGenres=");
        b3.y(sbT, this.g, ", movieGenres=", this.h, ", showNetworkIds=");
        b3.y(sbT, this.i, ", animeNetworkIds=", this.j, ", showAdvancedFilters=");
        return cg5.r(sbT, this.k, ", movieAdvancedFilters=", this.l, ")");
    }
}
