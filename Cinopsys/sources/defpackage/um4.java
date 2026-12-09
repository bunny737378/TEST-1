package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class um4 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public int c;
    public int d;
    public int e;
    public Object f;

    public um4(b40 b40Var, long j) {
        String str = b40Var.t;
        u80 u80Var = new u80();
        u80Var.d = str;
        u80Var.b = -1;
        u80Var.c = -1;
        this.f = u80Var;
        this.b = h5h.g(j);
        this.c = h5h.f(j);
        this.d = -1;
        this.e = -1;
        int iG = h5h.g(j);
        int iF = h5h.f(j);
        if (iG < 0 || iG > str.length()) {
            ds.l(bjb.i(iG, str.length(), "start (", ") offset is outside of text region "));
            throw null;
        }
        if (iF < 0 || iF > str.length()) {
            ds.l(bjb.i(iF, str.length(), "end (", ") offset is outside of text region "));
            throw null;
        }
        if (iG <= iF) {
            return;
        }
        ds.i(bjb.i(iG, iF, "Do not set reversed range: ", " > "));
        throw null;
    }

    public final void a(int i, int i2) {
        long jC = ual.c(i, i2);
        ((u80) this.f).o(i, i2, "");
        long jZ = jz1.Z(ual.c(this.b, this.c), jC);
        k(h5h.g(jZ));
        j(h5h.f(jZ));
        int i3 = this.d;
        if (i3 != -1) {
            long jZ2 = jz1.Z(ual.c(i3, this.e), jC);
            if (h5h.d(jZ2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = h5h.g(jZ2);
                this.e = h5h.f(jZ2);
            }
        }
    }

    public final void b(Throwable th) {
        this.d++;
        if (((Throwable) this.f) == null) {
            this.f = th;
        }
    }

    public final char c(int i) {
        u80 u80Var = (u80) this.f;
        ou5 ou5Var = (ou5) u80Var.e;
        if (ou5Var == null) {
            return ((String) u80Var.d).charAt(i);
        }
        if (i < u80Var.b) {
            return ((String) u80Var.d).charAt(i);
        }
        int iA = ou5Var.b - ou5Var.a();
        int i2 = u80Var.b;
        if (i >= iA + i2) {
            return ((String) u80Var.d).charAt(i - ((iA - u80Var.c) + i2));
        }
        int i3 = i - i2;
        int i4 = ou5Var.d;
        char[] cArr = ou5Var.c;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + ou5Var.e];
    }

    public final h5h d() {
        int i = this.d;
        if (i != -1) {
            return new h5h(ual.c(i, this.e));
        }
        return null;
    }

    public final int e() {
        return this.e;
    }

    public final void f(int i) {
        this.c += i;
        this.b++;
    }

    public final void g(int i, int i2, String str) {
        u80 u80Var = (u80) this.f;
        if (i < 0 || i > u80Var.e()) {
            ds.l(bjb.i(i, u80Var.e(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > u80Var.e()) {
            ds.l(bjb.i(i2, u80Var.e(), "end (", ") offset is outside of text region "));
            return;
        }
        if (i > i2) {
            ds.i(bjb.i(i, i2, "Do not set reversed range: ", " > "));
            return;
        }
        u80Var.o(i, i2, str);
        k(str.length() + i);
        j(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public final void h(int i, int i2) {
        u80 u80Var = (u80) this.f;
        if (i < 0 || i > u80Var.e()) {
            ds.l(bjb.i(i, u80Var.e(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > u80Var.e()) {
            ds.l(bjb.i(i2, u80Var.e(), "end (", ") offset is outside of text region "));
        } else if (i >= i2) {
            ds.i(bjb.i(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public final void i(int i, int i2) {
        u80 u80Var = (u80) this.f;
        if (i < 0 || i > u80Var.e()) {
            ds.l(bjb.i(i, u80Var.e(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > u80Var.e()) {
            ds.l(bjb.i(i2, u80Var.e(), "end (", ") offset is outside of text region "));
        } else if (i > i2) {
            ds.i(bjb.i(i, i2, "Do not set reversed range: ", " > "));
        } else {
            k(i);
            j(i2);
        }
    }

    public final void j(int i) {
        if (!(i >= 0)) {
            k17.a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.c = i;
    }

    public final void k(int i) {
        if (!(i >= 0)) {
            k17.a("Cannot set selectionStart to a negative value: " + i);
        }
        this.b = i;
    }

    public final void l() {
        this.e++;
    }

    public final v68 m() {
        return new v68(0, this.d, false, 0L, this.b, this.c, (Throwable) this.f, 12);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return ((u80) this.f).toString();
            default:
                return super.toString();
        }
    }

    public um4() {
    }
}
