package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nzk extends rzk {
    public final byte[] u;
    public final int v;
    public final int w;

    public nzk(byte[] bArr, int i, int i2) {
        rzk.m(i, i + i2, bArr.length);
        this.u = bArr;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.rzk
    public final byte b(int i) {
        return this.u[this.v + i];
    }

    @Override // defpackage.rzk
    public final int d(int i, int i2) {
        return m1l.a(i, this.u, this.v, i2);
    }

    @Override // defpackage.rzk
    public final int e() {
        return this.w;
    }

    @Override // defpackage.rzk
    public final rzk f(int i, int i2) {
        int iM = rzk.m(i, i2, this.w);
        if (iM == 0) {
            return rzk.t;
        }
        return new nzk(this.u, this.v + i, iM);
    }

    @Override // defpackage.rzk
    public final void i(int i, byte[] bArr) {
        System.arraycopy(this.u, this.v, bArr, 0, i);
    }

    @Override // defpackage.rzk
    public final void k(ij2 ij2Var) {
        ij2Var.r(this.u, this.v, this.w);
    }

    @Override // defpackage.rzk
    public final boolean l(rzk rzkVar) {
        boolean z = rzkVar instanceof tzk;
        if (!z && !(rzkVar instanceof nzk)) {
            return rzkVar.l(this);
        }
        int iE = rzkVar.e();
        int i = this.w;
        if (i > iE) {
            z4.k(i);
            return false;
        }
        if (i > rzkVar.e()) {
            ds.i(bjb.i(i, rzkVar.e(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        byte[] bArr = this.u;
        int i2 = this.v;
        if (z) {
            return rzk.p(i2, 0, i, bArr, ((tzk) rzkVar).u);
        }
        if (!(rzkVar instanceof nzk)) {
            return rzkVar.f(0, i).equals(f(i2, i + i2));
        }
        nzk nzkVar = (nzk) rzkVar;
        return rzk.p(i2, nzkVar.v, i, bArr, nzkVar.u);
    }
}
