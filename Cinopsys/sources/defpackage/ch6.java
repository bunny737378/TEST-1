package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ch6 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final List f;
    public final List g;
    public final boolean h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;

    public ch6(int i, String str, String str2, String str3, List list, List list2, List list3, boolean z, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = list;
        this.f = list2;
        this.g = list3;
        this.h = z;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = str7;
        this.m = str8;
        this.n = str9;
        this.o = str10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch6)) {
            return false;
        }
        ch6 ch6Var = (ch6) obj;
        return this.a == ch6Var.a && this.b.equals(ch6Var.b) && this.c.equals(ch6Var.c) && this.d.equals(ch6Var.d) && this.e.equals(ch6Var.e) && this.f.equals(ch6Var.f) && this.g.equals(ch6Var.g) && this.h == ch6Var.h && this.i.equals(ch6Var.i) && this.j.equals(ch6Var.j) && this.k.equals(ch6Var.k) && this.l.equals(ch6Var.l) && this.m.equals(ch6Var.m) && this.n.equals(ch6Var.n) && this.o.equals(ch6Var.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + bjb.e(bjb.e(bjb.e(bjb.e(bjb.e(bjb.e(tb2.d(bjb.f(bjb.f(bjb.f(bjb.e(bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("HomePreferences(lastTabIndex=", this.a, ", movieType=", this.b, ", showType=");
        tb2.A(sbS, this.c, ", animeType=", this.d, ", movieGenres=");
        b3.y(sbS, this.e, ", showGenres=", this.f, ", showNetworkIds=");
        sbS.append(this.g);
        sbS.append(", hasDismissedNotificationPrompt=");
        sbS.append(this.h);
        sbS.append(", movieAdvancedFilters=");
        tb2.A(sbS, this.i, ", showAdvancedFilters=", this.j, ", listSortType=");
        tb2.A(sbS, this.k, ", listFilterType=", this.l, ", simklMovieTrendingWindow=");
        tb2.A(sbS, this.m, ", simklShowTrendingWindow=", this.n, ", simklAnimeTrendingWindow=");
        return tb2.q(sbS, this.o, ")");
    }
}
