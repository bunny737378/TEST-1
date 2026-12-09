package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zz1 {
    public static final wz1 Companion = new wz1();
    public final int a;
    public final int b;
    public final yz1 c;

    public /* synthetic */ zz1(int i, int i2, int i3, yz1 yz1Var) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, vz1.a.e());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = yz1Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zz1)) {
            return false;
        }
        zz1 zz1Var = (zz1) obj;
        return this.a == zz1Var.a && this.b == zz1Var.b && this.c == zz1Var.c;
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        yz1 yz1Var = this.c;
        return i + (yz1Var == null ? 0 : yz1Var.hashCode());
    }

    public final String toString() {
        return "AutoAdvancePages(msTimePerPage=" + this.a + ", msTransitionTime=" + this.b + ", transitionType=" + this.c + ')';
    }
}
