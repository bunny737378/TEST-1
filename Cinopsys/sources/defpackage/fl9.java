package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fl9 implements qod {
    public final n2 a;
    public final cpi b;
    public final j25 c;

    public fl9(cpi cpiVar, j25 j25Var, n2 n2Var) {
        this.b = cpiVar;
        j25Var.getClass();
        this.c = j25Var;
        this.a = n2Var;
    }

    @Override // defpackage.qod
    public final void a(Object obj, Object obj2) {
        yod.k(this.b, obj, obj2);
    }

    @Override // defpackage.qod
    public final void b(Object obj) {
        this.b.getClass();
        zoi zoiVar = ((pv5) obj).unknownFields;
        if (zoiVar.e) {
            zoiVar.e = false;
        }
        this.c.getClass();
        lra.z(obj);
        throw null;
    }

    @Override // defpackage.qod
    public final boolean c(Object obj) {
        this.c.getClass();
        lra.z(obj);
        throw null;
    }

    @Override // defpackage.qod
    public final pv5 d() {
        n2 n2Var = this.a;
        return n2Var instanceof pv5 ? ((pv5) n2Var).i() : ((jv5) ((pv5) n2Var).c(5)).c();
    }

    @Override // defpackage.qod
    public final int e(pv5 pv5Var) {
        this.b.getClass();
        zoi zoiVar = pv5Var.unknownFields;
        int i = zoiVar.d;
        if (i != -1) {
            return i;
        }
        int iE = 0;
        for (int i2 = 0; i2 < zoiVar.a; i2++) {
            int i3 = zoiVar.b[i2] >>> 3;
            yt1 yt1Var = (yt1) zoiVar.c[i2];
            int iE2 = mj2.e(i3) + mj2.d(2) + (mj2.d(1) << 1);
            int iD = mj2.d(3);
            int size = yt1Var.size();
            iE += mj2.e(size) + size + iD + iE2;
        }
        zoiVar.d = iE;
        return iE;
    }

    @Override // defpackage.qod
    public final void f(Object obj, lj1 lj1Var, g25 g25Var) {
        this.b.getClass();
        cpi.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.qod
    public final void g(Object obj, ztk ztkVar) {
        this.c.getClass();
        lra.z(obj);
        throw null;
    }

    @Override // defpackage.qod
    public final int h(pv5 pv5Var) {
        this.b.getClass();
        return pv5Var.unknownFields.hashCode();
    }

    @Override // defpackage.qod
    public final void i(Object obj, byte[] bArr, int i, int i2, ie0 ie0Var) {
        pv5 pv5Var = (pv5) obj;
        if (pv5Var.unknownFields == zoi.f) {
            pv5Var.unknownFields = zoi.c();
        }
        throw lra.k(obj);
    }

    @Override // defpackage.qod
    public final boolean j(pv5 pv5Var, pv5 pv5Var2) {
        this.b.getClass();
        return pv5Var.unknownFields.equals(pv5Var2.unknownFields);
    }
}
