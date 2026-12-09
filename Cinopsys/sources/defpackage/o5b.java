package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class o5b implements c5b {
    public static final n5b Companion = new n5b();
    public static final zj7[] o = {null, e77.H(ip7.t, new gq9(15)), null, null, null, null, null, null, null, null, null, null, null, null};
    public final Boolean a;
    public final t74 b;
    public final xsf c;
    public final Float d;
    public final bn2 e;
    public final t11 f;
    public final l1b g;
    public final l1b h;
    public final eje i;
    public final dl1 j;
    public final vie k;
    public final t71 l;
    public final e4g m;
    public final String n;

    public /* synthetic */ o5b(int i, Boolean bool, t74 t74Var, xsf xsfVar, Float f, bn2 bn2Var, t11 t11Var, l1b l1bVar, l1b l1bVar2, eje ejeVar, dl1 dl1Var, vie vieVar, t71 t71Var, e4g e4gVar, String str) {
        this.a = (i & 1) == 0 ? Boolean.TRUE : bool;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = t74Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = xsfVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = f;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bn2Var;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = t11Var;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = l1bVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = l1bVar2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = ejeVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = dl1Var;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = vieVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = t71Var;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = e4gVar;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o5b)) {
            return false;
        }
        o5b o5bVar = (o5b) obj;
        return e77.i(this.a, o5bVar.a) && e77.i(this.b, o5bVar.b) && e77.i(this.c, o5bVar.c) && e77.i(this.d, o5bVar.d) && e77.i(this.e, o5bVar.e) && e77.i(this.f, o5bVar.f) && e77.i(this.g, o5bVar.g) && e77.i(this.h, o5bVar.h) && e77.i(this.i, o5bVar.i) && e77.i(this.j, o5bVar.j) && e77.i(this.k, o5bVar.k) && e77.i(this.l, o5bVar.l) && this.m == o5bVar.m && e77.i(this.n, o5bVar.n);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        t74 t74Var = this.b;
        int iHashCode2 = (iHashCode + (t74Var == null ? 0 : t74Var.hashCode())) * 31;
        xsf xsfVar = this.c;
        int iHashCode3 = (iHashCode2 + (xsfVar == null ? 0 : xsfVar.hashCode())) * 31;
        Float f = this.d;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        bn2 bn2Var = this.e;
        int iHashCode5 = (iHashCode4 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        t11 t11Var = this.f;
        int iHashCode6 = (iHashCode5 + (t11Var == null ? 0 : t11Var.hashCode())) * 31;
        l1b l1bVar = this.g;
        int iHashCode7 = (iHashCode6 + (l1bVar == null ? 0 : l1bVar.hashCode())) * 31;
        l1b l1bVar2 = this.h;
        int iHashCode8 = (iHashCode7 + (l1bVar2 == null ? 0 : l1bVar2.hashCode())) * 31;
        eje ejeVar = this.i;
        int iHashCode9 = (iHashCode8 + (ejeVar == null ? 0 : ejeVar.hashCode())) * 31;
        dl1 dl1Var = this.j;
        int iHashCode10 = (iHashCode9 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.k;
        int iHashCode11 = (iHashCode10 + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        t71 t71Var = this.l;
        int iHashCode12 = (iHashCode11 + (t71Var == null ? 0 : t71Var.hashCode())) * 31;
        e4g e4gVar = this.m;
        int iHashCode13 = (iHashCode12 + (e4gVar == null ? 0 : e4gVar.hashCode())) * 31;
        String str = this.n;
        return iHashCode13 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PartialStackComponent(visible=");
        sb.append(this.a);
        sb.append(", dimension=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", spacing=");
        sb.append(this.d);
        sb.append(", backgroundColor=");
        sb.append(this.e);
        sb.append(", background=");
        sb.append(this.f);
        sb.append(", padding=");
        sb.append(this.g);
        sb.append(", margin=");
        sb.append(this.h);
        sb.append(", shape=");
        sb.append(this.i);
        sb.append(", border=");
        sb.append(this.j);
        sb.append(", shadow=");
        sb.append(this.k);
        sb.append(", badge=");
        sb.append(this.l);
        sb.append(", overflow=");
        sb.append(this.m);
        sb.append(", name=");
        return tb2.p(sb, this.n, ')');
    }
}
