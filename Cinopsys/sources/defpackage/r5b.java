package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class r5b implements c5b {
    public static final q5b Companion = new q5b();
    public final Boolean a;
    public final xsf b;
    public final l1b c;
    public final l1b d;
    public final bn2 e;
    public final t11 f;
    public final eje g;
    public final dl1 h;
    public final vie i;

    public /* synthetic */ r5b(int i, Boolean bool, xsf xsfVar, l1b l1bVar, l1b l1bVar2, bn2 bn2Var, t11 t11Var, eje ejeVar, dl1 dl1Var, vie vieVar) {
        this.a = (i & 1) == 0 ? Boolean.TRUE : bool;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = xsfVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l1bVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l1bVar2;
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
            this.g = ejeVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = dl1Var;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = vieVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5b)) {
            return false;
        }
        r5b r5bVar = (r5b) obj;
        return e77.i(this.a, r5bVar.a) && e77.i(this.b, r5bVar.b) && e77.i(this.c, r5bVar.c) && e77.i(this.d, r5bVar.d) && e77.i(this.e, r5bVar.e) && e77.i(this.f, r5bVar.f) && e77.i(this.g, r5bVar.g) && e77.i(this.h, r5bVar.h) && e77.i(this.i, r5bVar.i);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        xsf xsfVar = this.b;
        int iHashCode2 = (iHashCode + (xsfVar == null ? 0 : xsfVar.hashCode())) * 31;
        l1b l1bVar = this.c;
        int iHashCode3 = (iHashCode2 + (l1bVar == null ? 0 : l1bVar.hashCode())) * 31;
        l1b l1bVar2 = this.d;
        int iHashCode4 = (iHashCode3 + (l1bVar2 == null ? 0 : l1bVar2.hashCode())) * 31;
        bn2 bn2Var = this.e;
        int iHashCode5 = (iHashCode4 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        t11 t11Var = this.f;
        int iHashCode6 = (iHashCode5 + (t11Var == null ? 0 : t11Var.hashCode())) * 31;
        eje ejeVar = this.g;
        int iHashCode7 = (iHashCode6 + (ejeVar == null ? 0 : ejeVar.hashCode())) * 31;
        dl1 dl1Var = this.h;
        int iHashCode8 = (iHashCode7 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.i;
        return iHashCode8 + (vieVar != null ? vieVar.hashCode() : 0);
    }

    public final String toString() {
        return "PartialTabsComponent(visible=" + this.a + ", size=" + this.b + ", padding=" + this.c + ", margin=" + this.d + ", backgroundColor=" + this.e + ", background=" + this.f + ", shape=" + this.g + ", border=" + this.h + ", shadow=" + this.i + ')';
    }
}
