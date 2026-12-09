package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class omd {
    public final nmd a;
    public final nkd b;
    public final dmd c;
    public final List d;
    public final Integer e;
    public final Integer f;
    public final Integer g;
    public final Integer h;
    public final Integer i;
    public final Integer j;
    public final Double k;
    public final Double l;
    public final Double m;
    public final Double n;
    public final List o;
    public final List p;
    public final List q;
    public final List r;
    public final List s;
    public final List t;

    public omd(nmd nmdVar, nkd nkdVar, dmd dmdVar, List list, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Double d, Double d2, Double d3, Double d4, List list2, List list3, List list4, List list5, List list6, List list7) {
        nkdVar.getClass();
        dmdVar.getClass();
        this.a = nmdVar;
        this.b = nkdVar;
        this.c = dmdVar;
        this.d = list;
        this.e = num;
        this.f = num2;
        this.g = num3;
        this.h = num4;
        this.i = num5;
        this.j = num6;
        this.k = d;
        this.l = d2;
        this.m = d3;
        this.n = d4;
        this.o = list2;
        this.p = list3;
        this.q = list4;
        this.r = list5;
        this.s = list6;
        this.t = list7;
    }

    public static omd a(omd omdVar, nmd nmdVar, nkd nkdVar, dmd dmdVar, List list, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Double d, Double d2, Double d3, Double d4, List list2, List list3, List list4, List list5, List list6, ArrayList arrayList, int i) {
        nmd nmdVar2 = (i & 1) != 0 ? omdVar.a : nmdVar;
        nkd nkdVar2 = (i & 2) != 0 ? omdVar.b : nkdVar;
        dmd dmdVar2 = (i & 4) != 0 ? omdVar.c : dmdVar;
        List list7 = (i & 8) != 0 ? omdVar.d : list;
        Integer num7 = (i & 16) != 0 ? omdVar.e : num;
        Integer num8 = (i & 32) != 0 ? omdVar.f : num2;
        Integer num9 = (i & 64) != 0 ? omdVar.g : num3;
        Integer num10 = (i & 128) != 0 ? omdVar.h : num4;
        Integer num11 = (i & 256) != 0 ? omdVar.i : num5;
        Integer num12 = (i & 512) != 0 ? omdVar.j : num6;
        Double d5 = (i & 1024) != 0 ? omdVar.k : d;
        Double d6 = (i & 2048) != 0 ? omdVar.l : d2;
        Double d7 = (i & 4096) != 0 ? omdVar.m : d3;
        Double d8 = (i & 8192) != 0 ? omdVar.n : d4;
        nmd nmdVar3 = nmdVar2;
        List list8 = (i & 16384) != 0 ? omdVar.o : list2;
        List list9 = (i & 32768) != 0 ? omdVar.p : list3;
        List list10 = (i & 65536) != 0 ? omdVar.q : list4;
        List list11 = (i & 131072) != 0 ? omdVar.r : list5;
        List list12 = (i & 262144) != 0 ? omdVar.s : list6;
        List list13 = (i & 524288) != 0 ? omdVar.t : arrayList;
        omdVar.getClass();
        nmdVar3.getClass();
        nkdVar2.getClass();
        dmdVar2.getClass();
        list7.getClass();
        list8.getClass();
        list9.getClass();
        list10.getClass();
        list11.getClass();
        list12.getClass();
        list13.getClass();
        return new omd(nmdVar3, nkdVar2, dmdVar2, list7, num7, num8, num9, num10, num11, num12, d5, d6, d7, d8, list8, list9, list10, list11, list12, list13);
    }

    public final nmd b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof omd)) {
            return false;
        }
        omd omdVar = (omd) obj;
        return this.a == omdVar.a && this.b == omdVar.b && this.c == omdVar.c && e77.i(this.d, omdVar.d) && e77.i(this.e, omdVar.e) && e77.i(this.f, omdVar.f) && e77.i(this.g, omdVar.g) && e77.i(this.h, omdVar.h) && e77.i(this.i, omdVar.i) && e77.i(this.j, omdVar.j) && e77.i(this.k, omdVar.k) && e77.i(this.l, omdVar.l) && e77.i(this.m, omdVar.m) && e77.i(this.n, omdVar.n) && e77.i(this.o, omdVar.o) && e77.i(this.p, omdVar.p) && e77.i(this.q, omdVar.q) && e77.i(this.r, omdVar.r) && e77.i(this.s, omdVar.s) && e77.i(this.t, omdVar.t);
    }

    public final int hashCode() {
        int iF = bjb.f((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
        Integer num = this.e;
        int iHashCode = (iF + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.g;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.h;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.i;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.j;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Double d = this.k;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.l;
        int iHashCode8 = (iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.m;
        int iHashCode9 = (iHashCode8 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.n;
        return this.t.hashCode() + bjb.f(bjb.f(bjb.f(bjb.f(bjb.f((iHashCode9 + (d4 != null ? d4.hashCode() : 0)) * 31, 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedFilterState(section=");
        sb.append(this.a);
        sb.append(", chart=");
        sb.append(this.b);
        sb.append(", period=");
        sb.append(this.c);
        sb.append(", genres=");
        sb.append(this.d);
        sb.append(", yearFrom=");
        fk2.y(sb, this.e, ", yearTo=", this.f, ", runtimeFrom=");
        fk2.y(sb, this.g, ", runtimeTo=", this.h, ", traktRatingFrom=");
        fk2.y(sb, this.i, ", traktRatingTo=", this.j, ", imdbRatingFrom=");
        sb.append(this.k);
        sb.append(", imdbRatingTo=");
        sb.append(this.l);
        sb.append(", tmdbRatingFrom=");
        sb.append(this.m);
        sb.append(", tmdbRatingTo=");
        sb.append(this.n);
        sb.append(", certifications=");
        b3.y(sb, this.o, ", networkIds=", this.p, ", statuses=");
        b3.y(sb, this.q, ", languages=", this.r, ", countries=");
        sb.append(this.s);
        sb.append(", passthrough=");
        sb.append(this.t);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ omd(nmd nmdVar, nkd nkdVar, dmd dmdVar, int i) {
        nmd nmdVar2 = (i & 1) != 0 ? nmd.u : nmdVar;
        nkd nkdVar2 = (i & 2) != 0 ? nkd.v : nkdVar;
        dmd dmdVar2 = (i & 4) != 0 ? dmd.t : dmdVar;
        mp4 mp4Var = mp4.q;
        this(nmdVar2, nkdVar2, dmdVar2, mp4Var, null, null, null, null, null, null, null, null, null, null, mp4Var, mp4Var, mp4Var, mp4Var, mp4Var, mp4Var);
    }
}
