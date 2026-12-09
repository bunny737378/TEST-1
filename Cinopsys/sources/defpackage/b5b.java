package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class b5b implements c5b {
    public static final a5b Companion = new a5b();
    public final Boolean a;
    public final Integer b;
    public final eyi c;
    public final xsf d;
    public final Integer e;
    public final Float f;
    public final bn2 g;
    public final t11 h;
    public final l1b i;
    public final l1b j;
    public final eje k;
    public final dl1 l;
    public final vie m;
    public final i02 n;
    public final Boolean o;
    public final zz1 p;

    public /* synthetic */ b5b(int i, Boolean bool, Integer num, eyi eyiVar, xsf xsfVar, Integer num2, Float f, bn2 bn2Var, t11 t11Var, l1b l1bVar, l1b l1bVar2, eje ejeVar, dl1 dl1Var, vie vieVar, i02 i02Var, Boolean bool2, zz1 zz1Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = eyiVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = xsfVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = f;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = bn2Var;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = t11Var;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = l1bVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = l1bVar2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = ejeVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = dl1Var;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = vieVar;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = i02Var;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = bool2;
        }
        if ((i & 32768) == 0) {
            this.p = null;
        } else {
            this.p = zz1Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5b)) {
            return false;
        }
        b5b b5bVar = (b5b) obj;
        return e77.i(this.a, b5bVar.a) && e77.i(this.b, b5bVar.b) && this.c == b5bVar.c && e77.i(this.d, b5bVar.d) && e77.i(this.e, b5bVar.e) && e77.i(this.f, b5bVar.f) && e77.i(this.g, b5bVar.g) && e77.i(this.h, b5bVar.h) && e77.i(this.i, b5bVar.i) && e77.i(this.j, b5bVar.j) && e77.i(this.k, b5bVar.k) && e77.i(this.l, b5bVar.l) && e77.i(this.m, b5bVar.m) && e77.i(this.n, b5bVar.n) && e77.i(this.o, b5bVar.o) && e77.i(this.p, b5bVar.p);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        eyi eyiVar = this.c;
        int iHashCode3 = (iHashCode2 + (eyiVar == null ? 0 : eyiVar.hashCode())) * 31;
        xsf xsfVar = this.d;
        int iHashCode4 = (iHashCode3 + (xsfVar == null ? 0 : xsfVar.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f = this.f;
        int iHashCode6 = (iHashCode5 + (f == null ? 0 : f.hashCode())) * 31;
        bn2 bn2Var = this.g;
        int iHashCode7 = (iHashCode6 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        t11 t11Var = this.h;
        int iHashCode8 = (iHashCode7 + (t11Var == null ? 0 : t11Var.hashCode())) * 31;
        l1b l1bVar = this.i;
        int iHashCode9 = (iHashCode8 + (l1bVar == null ? 0 : l1bVar.hashCode())) * 31;
        l1b l1bVar2 = this.j;
        int iHashCode10 = (iHashCode9 + (l1bVar2 == null ? 0 : l1bVar2.hashCode())) * 31;
        eje ejeVar = this.k;
        int iHashCode11 = (iHashCode10 + (ejeVar == null ? 0 : ejeVar.hashCode())) * 31;
        dl1 dl1Var = this.l;
        int iHashCode12 = (iHashCode11 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.m;
        int iHashCode13 = (iHashCode12 + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        i02 i02Var = this.n;
        int iHashCode14 = (iHashCode13 + (i02Var == null ? 0 : i02Var.hashCode())) * 31;
        Boolean bool2 = this.o;
        int iHashCode15 = (iHashCode14 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        zz1 zz1Var = this.p;
        return iHashCode15 + (zz1Var != null ? zz1Var.hashCode() : 0);
    }

    public final String toString() {
        return "PartialCarouselComponent(visible=" + this.a + ", initialPageIndex=" + this.b + ", pageAlignment=" + this.c + ", size=" + this.d + ", pagePeek=" + this.e + ", pageSpacing=" + this.f + ", backgroundColor=" + this.g + ", background=" + this.h + ", padding=" + this.i + ", margin=" + this.j + ", shape=" + this.k + ", border=" + this.l + ", shadow=" + this.m + ", pageControl=" + this.n + ", loop=" + this.o + ", autoAdvance=" + this.p + ')';
    }
}
