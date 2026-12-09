package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pyb {
    public final wv0 a;
    public final boolean b;
    public final boolean c;
    public final String d;

    public pyb(wv0 wv0Var, String str, boolean z, boolean z2) {
        wv0Var.getClass();
        this.a = wv0Var;
        this.b = z;
        this.c = z2;
        this.d = str;
    }

    public final wv0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pyb)) {
            return false;
        }
        pyb pybVar = (pyb) obj;
        return this.a == pybVar.a && this.b == pybVar.b && this.c == pybVar.c && e77.i(this.d, pybVar.d);
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ProfileServiceBadge(backend=" + this.a + ", isActive=" + this.b + ", isPaid=" + this.c + ", tier=" + this.d + ")";
    }
}
