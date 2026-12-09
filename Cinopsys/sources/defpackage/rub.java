package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rub {
    public final String a;
    public final String b;
    public final String c;
    public final kz1 d;
    public final h3j e;
    public final Integer f;
    public final quc g;
    public final List h;
    public final List i;
    public final List j;
    public final ArrayList k;
    public final int l;
    public final ArrayList m;
    public final es9 n;
    public final dab o;
    public final List p;
    public final List q;
    public final oa8 r;

    public rub(String str, String str2, String str3, kz1 kz1Var, h3j h3jVar, Integer num, quc qucVar, List list, List list2, List list3, ArrayList arrayList, int i, ArrayList arrayList2, es9 es9Var, dab dabVar, List list4, List list5, oa8 oa8Var) {
        str.getClass();
        kz1Var.getClass();
        h3jVar.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        arrayList2.getClass();
        dabVar.getClass();
        list4.getClass();
        list5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = kz1Var;
        this.e = h3jVar;
        this.f = num;
        this.g = qucVar;
        this.h = list;
        this.i = list2;
        this.j = list3;
        this.k = arrayList;
        this.l = i;
        this.m = arrayList2;
        this.n = es9Var;
        this.o = dabVar;
        this.p = list4;
        this.q = list5;
        this.r = oa8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rub)) {
            return false;
        }
        rub rubVar = (rub) obj;
        return e77.i(this.a, rubVar.a) && e77.i(this.b, rubVar.b) && e77.i(this.c, rubVar.c) && this.d == rubVar.d && e77.i(this.e, rubVar.e) && e77.i(this.f, rubVar.f) && e77.i(this.g, rubVar.g) && e77.i(this.h, rubVar.h) && e77.i(this.i, rubVar.i) && e77.i(this.j, rubVar.j) && e77.i(this.k, rubVar.k) && this.l == rubVar.l && this.m.equals(rubVar.m) && e77.i(this.n, rubVar.n) && e77.i(this.o, rubVar.o) && e77.i(this.p, rubVar.p) && e77.i(this.q, rubVar.q) && e77.i(this.r, rubVar.r);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (this.e.hashCode() + ((this.d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31;
        Integer num = this.f;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        quc qucVar = this.g;
        int iF = bjb.f(bjb.f(bjb.f((iHashCode4 + (qucVar == null ? 0 : qucVar.hashCode())) * 31, 31, this.h), 31, this.i), 31, this.j);
        ArrayList arrayList = this.k;
        int iG = ee6.g(this.m, bjb.b(this.l, (iF + (arrayList == null ? 0 : arrayList.hashCode())) * 31, 31), 31);
        es9 es9Var = this.n;
        int iF2 = bjb.f(bjb.f((this.o.hashCode() + ((iG + (es9Var == null ? 0 : es9Var.hashCode())) * 31)) * 31, 31, this.p), 31, this.q);
        oa8 oa8Var = this.r;
        return iF2 + (oa8Var != null ? oa8Var.q.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ProfileCardFacts(name=", this.a, ", username=", this.b, ", avatarUrl=");
        sbT.append(this.c);
        sbT.append(", period=");
        sbT.append(this.d);
        sbT.append(", watch=");
        sbT.append(this.e);
        sbT.append(", longestStreakDays=");
        sbT.append(this.f);
        sbT.append(", ratingSpread=");
        sbT.append(this.g);
        sbT.append(", genres=");
        sbT.append(this.h);
        sbT.append(", recentPosters=");
        b3.y(sbT, this.i, ", recent=", this.j, ", yearMinutes=");
        sbT.append(this.k);
        sbT.append(", yearDays=");
        sbT.append(this.l);
        sbT.append(", week=");
        sbT.append(this.m);
        sbT.append(", month=");
        sbT.append(this.n);
        sbT.append(", gate=");
        sbT.append(this.o);
        sbT.append(", profiles=");
        sbT.append(this.p);
        sbT.append(", titles=");
        sbT.append(this.q);
        sbT.append(", madeAt=");
        sbT.append(this.r);
        sbT.append(")");
        return sbT.toString();
    }
}
