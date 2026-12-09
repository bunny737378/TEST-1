package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ace implements gm4 {
    public final b40 a;
    public final int b;

    public ace(String str, int i) {
        this.a = new b40(str);
        this.b = i;
    }

    @Override // defpackage.gm4
    public final void a(um4 um4Var) {
        String str = this.a.t;
        int i = um4Var.d;
        if (i != -1) {
            um4Var.g(i, um4Var.e, str);
            if (str.length() > 0) {
                um4Var.h(i, str.length() + i);
            }
        } else {
            int i2 = um4Var.b;
            um4Var.g(i2, um4Var.c, str);
            if (str.length() > 0) {
                um4Var.h(i2, str.length() + i2);
            }
        }
        int i3 = um4Var.b;
        int i4 = um4Var.c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.b;
        int i7 = i5 + i6;
        int iU = zsk.u(i6 > 0 ? i7 - 1 : i7 - str.length(), 0, ((u80) um4Var.f).e());
        um4Var.i(iU, iU);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ace)) {
            return false;
        }
        ace aceVar = (ace) obj;
        return e77.i(this.a.t, aceVar.a.t) && this.b == aceVar.b;
    }

    public final int hashCode() {
        return (this.a.t.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return tb2.n("SetComposingTextCommand(text='", this.a.t, "', newCursorPosition=", this.b, ")");
    }
}
