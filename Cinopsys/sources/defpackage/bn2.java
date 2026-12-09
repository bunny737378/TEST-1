package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bn2 {
    public static final an2 Companion = new an2();
    public static final zj7[] c;
    public final um2 a;
    public final um2 b;

    static {
        fd2 fd2Var = new fd2((byte) 9);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, fd2Var), e77.H(ip7Var, new fd2((byte) 10))};
    }

    public /* synthetic */ bn2(int i, um2 um2Var, um2 um2Var2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, zm2.a.e());
            throw null;
        }
        this.a = um2Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = um2Var2;
        }
    }

    public static final /* synthetic */ void b(bn2 bn2Var, i13 i13Var, i9e i9eVar) {
        zj7[] zj7VarArr = c;
        id7 id7Var = (id7) zj7VarArr[0].getValue();
        um2 um2Var = bn2Var.a;
        um2 um2Var2 = bn2Var.b;
        i13Var.o(i9eVar, 0, id7Var, um2Var);
        if (i13Var.f(i9eVar) || um2Var2 != null) {
            i13Var.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), um2Var2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bn2)) {
            return false;
        }
        bn2 bn2Var = (bn2) obj;
        return e77.i(this.a, bn2Var.a) && e77.i(this.b, bn2Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        um2 um2Var = this.b;
        return iHashCode + (um2Var == null ? 0 : um2Var.hashCode());
    }

    public final String toString() {
        return "ColorScheme(light=" + this.a + ", dark=" + this.b + ')';
    }
}
