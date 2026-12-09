package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o04 implements gm4 {
    public final int a;
    public final int b;

    public o04(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        k17.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // defpackage.gm4
    public final void a(um4 um4Var) {
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = i + 1;
            int i4 = um4Var.b;
            if (i4 <= i3) {
                i = i4;
                break;
            }
            i = (Character.isHighSurrogate(um4Var.c((i4 - i3) + (-1))) && Character.isLowSurrogate(um4Var.c(um4Var.b - i3))) ? i + 2 : i3;
        }
        int iE = 0;
        for (int i5 = 0; i5 < this.b; i5++) {
            int i6 = iE + 1;
            int i7 = um4Var.c;
            u80 u80Var = (u80) um4Var.f;
            if (i7 + i6 >= u80Var.e()) {
                iE = u80Var.e() - um4Var.c;
                break;
            }
            iE = (Character.isHighSurrogate(um4Var.c((um4Var.c + i6) + (-1))) && Character.isLowSurrogate(um4Var.c(um4Var.c + i6))) ? iE + 2 : i6;
        }
        int i8 = um4Var.c;
        um4Var.a(i8, iE + i8);
        int i9 = um4Var.b;
        um4Var.a(i9 - i, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o04)) {
            return false;
        }
        o04 o04Var = (o04) obj;
        return this.a == o04Var.a && this.b == o04Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=", ", lengthAfterCursor=", ")");
    }
}
