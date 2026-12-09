package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n04 implements gm4 {
    public final int a;
    public final int b;

    public n04(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        k17.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // defpackage.gm4
    public final void a(um4 um4Var) {
        int i = um4Var.c;
        u80 u80Var = (u80) um4Var.f;
        int i2 = this.b;
        int iE = i + i2;
        if (((i ^ iE) & (i2 ^ iE)) < 0) {
            iE = u80Var.e();
        }
        um4Var.a(um4Var.c, Math.min(iE, u80Var.e()));
        int i3 = um4Var.b;
        int i4 = this.a;
        int i5 = i3 - i4;
        if (((i4 ^ i3) & (i3 ^ i5)) < 0) {
            i5 = 0;
        }
        um4Var.a(Math.max(0, i5), um4Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n04)) {
            return false;
        }
        n04 n04Var = (n04) obj;
        return this.a == n04Var.a && this.b == n04Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "DeleteSurroundingTextCommand(lengthBeforeCursor=", ", lengthAfterCursor=", ")");
    }
}
