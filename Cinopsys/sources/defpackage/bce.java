package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bce implements gm4 {
    public final int a;
    public final int b;

    public bce(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.gm4
    public final void a(um4 um4Var) {
        int iU = zsk.u(this.a, 0, ((u80) um4Var.f).e());
        int iU2 = zsk.u(this.b, 0, ((u80) um4Var.f).e());
        if (iU < iU2) {
            um4Var.i(iU, iU2);
        } else {
            um4Var.i(iU2, iU);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bce)) {
            return false;
        }
        bce bceVar = (bce) obj;
        return this.a == bceVar.a && this.b == bceVar.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "SetSelectionCommand(start=", ", end=", ")");
    }
}
