package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class is6 {
    public static final hs6 Companion = new hs6();
    public final bn2 a;
    public final hl8 b;
    public final dl1 c;
    public final vie d;

    public /* synthetic */ is6(int i, bn2 bn2Var, hl8 hl8Var, dl1 dl1Var, vie vieVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, gs6.a.e());
            throw null;
        }
        this.a = bn2Var;
        this.b = hl8Var;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = dl1Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = vieVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof is6)) {
            return false;
        }
        is6 is6Var = (is6) obj;
        return e77.i(this.a, is6Var.a) && e77.i(this.b, is6Var.b) && e77.i(this.c, is6Var.c) && e77.i(this.d, is6Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        dl1 dl1Var = this.c;
        int iHashCode2 = (iHashCode + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.d;
        return iHashCode2 + (vieVar != null ? vieVar.hashCode() : 0);
    }

    public final String toString() {
        return "IconBackground(color=" + this.a + ", shape=" + this.b + ", border=" + this.c + ", shadow=" + this.d + ')';
    }
}
