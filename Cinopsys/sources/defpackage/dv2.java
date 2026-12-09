package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dv2 implements gm4 {
    public final b40 a;
    public final int b;

    public dv2(String str, int i) {
        this(new b40(str), i);
    }

    @Override // defpackage.gm4
    public final void a(um4 um4Var) {
        int i = um4Var.d;
        b40 b40Var = this.a;
        if (i != -1) {
            um4Var.g(i, um4Var.e, b40Var.t);
        } else {
            um4Var.g(um4Var.b, um4Var.c, b40Var.t);
        }
        int i2 = um4Var.b;
        int i3 = um4Var.c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.b;
        int i6 = i4 + i5;
        int iU = zsk.u(i5 > 0 ? i6 - 1 : i6 - b40Var.t.length(), 0, ((u80) um4Var.f).e());
        um4Var.i(iU, iU);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dv2)) {
            return false;
        }
        dv2 dv2Var = (dv2) obj;
        return e77.i(this.a.t, dv2Var.a.t) && this.b == dv2Var.b;
    }

    public final int hashCode() {
        return (this.a.t.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return tb2.n("CommitTextCommand(text='", this.a.t, "', newCursorPosition=", this.b, ")");
    }

    public dv2(b40 b40Var, int i) {
        this.a = b40Var;
        this.b = i;
    }
}
