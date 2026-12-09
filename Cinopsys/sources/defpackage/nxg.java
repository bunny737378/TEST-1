package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class nxg implements g8b {
    public static final bxg Companion = new bxg();
    public static final zj7[] p;
    public final String a;
    public final Boolean b;
    public final xsf c;
    public final l1b d;
    public final l1b e;
    public final bn2 f;
    public final t11 g;
    public final eje h;
    public final dl1 i;
    public final vie j;
    public final mxg k;
    public final List l;
    public final String m;
    public final List n;
    public final List o;

    static {
        neg negVar = new neg((byte) 12);
        ip7 ip7Var = ip7.t;
        p = new zj7[]{null, null, null, null, null, null, null, null, null, null, e77.H(ip7Var, negVar), e77.H(ip7Var, new neg((byte) 13)), null, e77.H(ip7Var, new neg((byte) 14)), e77.H(ip7Var, new neg((byte) 15))};
    }

    public /* synthetic */ nxg(int i, String str, Boolean bool, xsf xsfVar, l1b l1bVar, l1b l1bVar2, bn2 bn2Var, t11 t11Var, eje ejeVar, dl1 dl1Var, vie vieVar, mxg mxgVar, List list, String str2, List list2, List list3) {
        if (3072 != (i & 3072)) {
            n7b.c0(i, 3072, axg.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
        if ((i & 4) == 0) {
            this.c = new xsf(new jtf(), new mtf());
        } else {
            this.c = xsfVar;
        }
        int i2 = i & 8;
        l1b l1bVar3 = l1b.e;
        if (i2 == 0) {
            l1b.Companion.getClass();
            this.d = l1bVar3;
        } else {
            this.d = l1bVar;
        }
        if ((i & 16) == 0) {
            l1b.Companion.getClass();
            this.e = l1bVar3;
        } else {
            this.e = l1bVar2;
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
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = ejeVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = dl1Var;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = vieVar;
        }
        this.k = mxgVar;
        this.l = list;
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str2;
        }
        this.n = (i & 8192) == 0 ? mp4.q : list2;
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = list3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nxg)) {
            return false;
        }
        nxg nxgVar = (nxg) obj;
        return e77.i(this.a, nxgVar.a) && e77.i(this.b, nxgVar.b) && e77.i(this.c, nxgVar.c) && e77.i(this.d, nxgVar.d) && e77.i(this.e, nxgVar.e) && e77.i(this.f, nxgVar.f) && e77.i(this.g, nxgVar.g) && e77.i(this.h, nxgVar.h) && e77.i(this.i, nxgVar.i) && e77.i(this.j, nxgVar.j) && e77.i(this.k, nxgVar.k) && e77.i(this.l, nxgVar.l) && e77.i(this.m, nxgVar.m) && e77.i(this.n, nxgVar.n) && e77.i(this.o, nxgVar.o);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31)) * 31)) * 31)) * 31;
        bn2 bn2Var = this.f;
        int iHashCode3 = (iHashCode2 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        t11 t11Var = this.g;
        int iHashCode4 = (iHashCode3 + (t11Var == null ? 0 : t11Var.hashCode())) * 31;
        eje ejeVar = this.h;
        int iHashCode5 = (iHashCode4 + (ejeVar == null ? 0 : ejeVar.hashCode())) * 31;
        dl1 dl1Var = this.i;
        int iHashCode6 = (iHashCode5 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.j;
        int iF = bjb.f((this.k.hashCode() + ((iHashCode6 + (vieVar == null ? 0 : vieVar.hashCode())) * 31)) * 31, 31, this.l);
        String str2 = this.m;
        int iF2 = bjb.f((iF + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.n);
        List list = this.o;
        return iF2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "TabsComponent(name=" + this.a + ", visible=" + this.b + ", size=" + this.c + ", padding=" + this.d + ", margin=" + this.e + ", backgroundColor=" + this.f + ", background=" + this.g + ", shape=" + this.h + ", border=" + this.i + ", shadow=" + this.j + ", control=" + this.k + ", tabs=" + this.l + ", defaultTabId=" + this.m + ", overrides=" + this.n + ", stateUpdates=" + this.o + ')';
    }
}
