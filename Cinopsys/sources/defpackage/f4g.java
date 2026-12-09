package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f4g implements g8b {
    public static final c4g Companion = new c4g();
    public static final zj7[] q;
    public final List a;
    public final Boolean b;
    public final t74 c;
    public final xsf d;
    public final Float e;
    public final bn2 f;
    public final t11 g;
    public final l1b h;
    public final l1b i;
    public final eje j;
    public final dl1 k;
    public final vie l;
    public final t71 m;
    public final e4g n;
    public final List o;
    public final String p;

    static {
        anf anfVar = new anf((byte) 15);
        ip7 ip7Var = ip7.t;
        q = new zj7[]{e77.H(ip7Var, anfVar), null, e77.H(ip7Var, new anf((byte) 16)), null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7Var, new anf((byte) 17)), null};
    }

    public /* synthetic */ f4g(int i, List list, Boolean bool, t74 t74Var, xsf xsfVar, Float f, bn2 bn2Var, t11 t11Var, l1b l1bVar, l1b l1bVar2, eje ejeVar, dl1 dl1Var, vie vieVar, t71 t71Var, e4g e4gVar, List list2, String str) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, b4g.a.e());
            throw null;
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
        if ((i & 4) == 0) {
            this.c = new n74(wk6.CENTER, wf5.START);
        } else {
            this.c = t74Var;
        }
        if ((i & 8) == 0) {
            this.d = new xsf(new jtf(), new mtf());
        } else {
            this.d = xsfVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = f;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bn2Var;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = t11Var;
        }
        int i2 = i & 128;
        l1b l1bVar3 = l1b.e;
        if (i2 == 0) {
            l1b.Companion.getClass();
            this.h = l1bVar3;
        } else {
            this.h = l1bVar;
        }
        if ((i & 256) == 0) {
            l1b.Companion.getClass();
            this.i = l1bVar3;
        } else {
            this.i = l1bVar2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = ejeVar;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = dl1Var;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = vieVar;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = t71Var;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = e4gVar;
        }
        this.o = (i & 16384) == 0 ? mp4.q : list2;
        if ((i & 32768) == 0) {
            this.p = null;
        } else {
            this.p = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f4g)) {
            return false;
        }
        f4g f4gVar = (f4g) obj;
        return e77.i(this.a, f4gVar.a) && e77.i(this.b, f4gVar.b) && e77.i(this.c, f4gVar.c) && e77.i(this.d, f4gVar.d) && e77.i(this.e, f4gVar.e) && e77.i(this.f, f4gVar.f) && e77.i(this.g, f4gVar.g) && e77.i(this.h, f4gVar.h) && e77.i(this.i, f4gVar.i) && e77.i(this.j, f4gVar.j) && e77.i(this.k, f4gVar.k) && e77.i(this.l, f4gVar.l) && e77.i(this.m, f4gVar.m) && this.n == f4gVar.n && e77.i(this.o, f4gVar.o) && e77.i(this.p, f4gVar.p);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        int iHashCode2 = (this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31)) * 31)) * 31;
        Float f = this.e;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        bn2 bn2Var = this.f;
        int iHashCode4 = (iHashCode3 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        t11 t11Var = this.g;
        int iHashCode5 = (this.i.hashCode() + ((this.h.hashCode() + ((iHashCode4 + (t11Var == null ? 0 : t11Var.hashCode())) * 31)) * 31)) * 31;
        eje ejeVar = this.j;
        int iHashCode6 = (iHashCode5 + (ejeVar == null ? 0 : ejeVar.hashCode())) * 31;
        dl1 dl1Var = this.k;
        int iHashCode7 = (iHashCode6 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.l;
        int iHashCode8 = (iHashCode7 + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        t71 t71Var = this.m;
        int iHashCode9 = (iHashCode8 + (t71Var == null ? 0 : t71Var.hashCode())) * 31;
        e4g e4gVar = this.n;
        int iF = bjb.f((iHashCode9 + (e4gVar == null ? 0 : e4gVar.hashCode())) * 31, 31, this.o);
        String str = this.p;
        return iF + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StackComponent(components=");
        sb.append(this.a);
        sb.append(", visible=");
        sb.append(this.b);
        sb.append(", dimension=");
        sb.append(this.c);
        sb.append(", size=");
        sb.append(this.d);
        sb.append(", spacing=");
        sb.append(this.e);
        sb.append(", backgroundColor=");
        sb.append(this.f);
        sb.append(", background=");
        sb.append(this.g);
        sb.append(", padding=");
        sb.append(this.h);
        sb.append(", margin=");
        sb.append(this.i);
        sb.append(", shape=");
        sb.append(this.j);
        sb.append(", border=");
        sb.append(this.k);
        sb.append(", shadow=");
        sb.append(this.l);
        sb.append(", badge=");
        sb.append(this.m);
        sb.append(", overflow=");
        sb.append(this.n);
        sb.append(", overrides=");
        sb.append(this.o);
        sb.append(", name=");
        return tb2.p(sb, this.p, ')');
    }
}
