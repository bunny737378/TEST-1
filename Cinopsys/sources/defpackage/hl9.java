package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hl9 implements sod {
    public final rv5 a;
    public final pp6 b;

    public hl9(pp6 pp6Var, rv5 rv5Var) {
        this.b = pp6Var;
        this.a = rv5Var;
    }

    public static hl9 j(pp6 pp6Var, rv5 rv5Var) {
        return new hl9(pp6Var, rv5Var);
    }

    @Override // defpackage.sod
    public final void a(Object obj, Object obj2) {
        apd.k(this.b, obj, obj2);
    }

    @Override // defpackage.sod
    public final void b(Object obj) {
        this.b.getClass();
        bpi bpiVar = ((rv5) obj).unknownFields;
        if (bpiVar.e) {
            bpiVar.e = false;
        }
        lra.z(obj);
        throw null;
    }

    @Override // defpackage.sod
    public final boolean c(Object obj) {
        lra.z(obj);
        throw null;
    }

    @Override // defpackage.sod
    public final rv5 d() {
        rv5 rv5Var = this.a;
        return rv5Var != null ? rv5Var.h() : ((lv5) rv5Var.b(5)).b();
    }

    @Override // defpackage.sod
    public final boolean e(rv5 rv5Var, rv5 rv5Var2) {
        pp6 pp6Var = this.b;
        pp6Var.getClass();
        bpi bpiVar = rv5Var.unknownFields;
        pp6Var.getClass();
        return bpiVar.equals(rv5Var2.unknownFields);
    }

    @Override // defpackage.sod
    public final void f(Object obj, hj2 hj2Var, i25 i25Var) {
        this.b.n(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.sod
    public final int g(rv5 rv5Var) {
        this.b.getClass();
        return rv5Var.unknownFields.hashCode();
    }

    @Override // defpackage.sod
    public final int h(rv5 rv5Var) {
        this.b.getClass();
        bpi bpiVar = rv5Var.unknownFields;
        int i = bpiVar.d;
        if (i != -1) {
            return i;
        }
        int iH = 0;
        for (int i2 = 0; i2 < bpiVar.a; i2++) {
            int i3 = bpiVar.b[i2] >>> 3;
            st1 st1Var = (st1) bpiVar.c[i2];
            int iH2 = bz.h(i3) + bz.g(2) + (bz.g(1) << 1);
            int iG = bz.g(3);
            int size = st1Var.size();
            iH += bz.h(size) + size + iG + iH2;
        }
        bpiVar.d = iH;
        return iH;
    }

    @Override // defpackage.sod
    public final void i(Object obj, p26 p26Var) {
        lra.z(obj);
        throw null;
    }
}
