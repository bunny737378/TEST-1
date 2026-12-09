package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zbe implements gm4 {
    public final int a;
    public final int b;

    public zbe(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.gm4
    public final void a(um4 um4Var) {
        boolean z = um4Var.d != -1;
        u80 u80Var = (u80) um4Var.f;
        if (z) {
            um4Var.d = -1;
            um4Var.e = -1;
        }
        int iU = zsk.u(this.a, 0, u80Var.e());
        int iU2 = zsk.u(this.b, 0, u80Var.e());
        if (iU != iU2) {
            if (iU < iU2) {
                um4Var.h(iU, iU2);
            } else {
                um4Var.h(iU2, iU);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zbe)) {
            return false;
        }
        zbe zbeVar = (zbe) obj;
        return this.a == zbeVar.a && this.b == zbeVar.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "SetComposingRegionCommand(start=", ", end=", ")");
    }
}
