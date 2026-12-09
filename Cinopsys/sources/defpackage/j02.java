package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j02 implements g8b {
    public static final a02 Companion = new a02();
    public static final zj7[] u;
    public final List a;
    public final Boolean b;
    public final Integer c;
    public final eyi d;
    public final xsf e;
    public final Integer f;
    public final Float g;
    public final bn2 h;
    public final t11 i;
    public final l1b j;
    public final l1b k;
    public final eje l;
    public final dl1 m;
    public final vie n;
    public final i02 o;
    public final Boolean p;
    public final zz1 q;
    public final List r;
    public final String s;
    public final List t;

    static {
        rq1 rq1Var = new rq1((byte) 6);
        ip7 ip7Var = ip7.t;
        u = new zj7[]{e77.H(ip7Var, rq1Var), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7Var, new rq1((byte) 7)), null, e77.H(ip7Var, new rq1((byte) 8))};
    }

    public /* synthetic */ j02(int i, List list, Boolean bool, Integer num, eyi eyiVar, xsf xsfVar, Integer num2, Float f, bn2 bn2Var, t11 t11Var, l1b l1bVar, l1b l1bVar2, eje ejeVar, dl1 dl1Var, vie vieVar, i02 i02Var, Boolean bool2, zz1 zz1Var, List list2, String str, List list3) {
        if (9 != (i & 9)) {
            n7b.c0(i, 9, uz1.a.e());
            throw null;
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        this.d = eyiVar;
        if ((i & 16) == 0) {
            this.e = new xsf(new mtf(), new mtf());
        } else {
            this.e = xsfVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = f;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = bn2Var;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = t11Var;
        }
        int i2 = i & 512;
        l1b l1bVar3 = l1b.e;
        if (i2 == 0) {
            l1b.Companion.getClass();
            this.j = l1bVar3;
        } else {
            this.j = l1bVar;
        }
        if ((i & 1024) == 0) {
            l1b.Companion.getClass();
            this.k = l1bVar3;
        } else {
            this.k = l1bVar2;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = ejeVar;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = dl1Var;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = vieVar;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = i02Var;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = bool2;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = zz1Var;
        }
        this.r = (131072 & i) == 0 ? mp4.q : list2;
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = str;
        }
        if ((i & 524288) == 0) {
            this.t = null;
        } else {
            this.t = list3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j02)) {
            return false;
        }
        j02 j02Var = (j02) obj;
        return e77.i(this.a, j02Var.a) && e77.i(this.b, j02Var.b) && e77.i(this.c, j02Var.c) && this.d == j02Var.d && e77.i(this.e, j02Var.e) && e77.i(this.f, j02Var.f) && e77.i(this.g, j02Var.g) && e77.i(this.h, j02Var.h) && e77.i(this.i, j02Var.i) && e77.i(this.j, j02Var.j) && e77.i(this.k, j02Var.k) && e77.i(this.l, j02Var.l) && e77.i(this.m, j02Var.m) && e77.i(this.n, j02Var.n) && e77.i(this.o, j02Var.o) && e77.i(this.p, j02Var.p) && e77.i(this.q, j02Var.q) && e77.i(this.r, j02Var.r) && e77.i(this.s, j02Var.s) && e77.i(this.t, j02Var.t);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (this.e.hashCode() + ((this.d.hashCode() + ((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31)) * 31)) * 31;
        Integer num2 = this.f;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f = this.g;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        bn2 bn2Var = this.h;
        int iHashCode6 = (iHashCode5 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        t11 t11Var = this.i;
        int iHashCode7 = (this.k.hashCode() + ((this.j.hashCode() + ((iHashCode6 + (t11Var == null ? 0 : t11Var.hashCode())) * 31)) * 31)) * 31;
        eje ejeVar = this.l;
        int iHashCode8 = (iHashCode7 + (ejeVar == null ? 0 : ejeVar.hashCode())) * 31;
        dl1 dl1Var = this.m;
        int iHashCode9 = (iHashCode8 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.n;
        int iHashCode10 = (iHashCode9 + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        i02 i02Var = this.o;
        int iHashCode11 = (iHashCode10 + (i02Var == null ? 0 : i02Var.hashCode())) * 31;
        Boolean bool2 = this.p;
        int iHashCode12 = (iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        zz1 zz1Var = this.q;
        int iF = bjb.f((iHashCode12 + (zz1Var == null ? 0 : zz1Var.hashCode())) * 31, 31, this.r);
        String str = this.s;
        int iHashCode13 = (iF + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.t;
        return iHashCode13 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "CarouselComponent(pages=" + this.a + ", visible=" + this.b + ", initialPageIndex=" + this.c + ", pageAlignment=" + this.d + ", size=" + this.e + ", pagePeek=" + this.f + ", pageSpacing=" + this.g + ", backgroundColor=" + this.h + ", background=" + this.i + ", padding=" + this.j + ", margin=" + this.k + ", shape=" + this.l + ", border=" + this.m + ", shadow=" + this.n + ", pageControl=" + this.o + ", loop=" + this.p + ", autoAdvance=" + this.q + ", overrides=" + this.r + ", name=" + this.s + ", stateUpdates=" + this.t + ')';
    }
}
