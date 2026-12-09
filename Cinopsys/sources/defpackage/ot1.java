package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ot1 extends rt1 {
    public final byte[] u;
    public final int v;
    public final int w;

    public ot1(byte[] bArr, int i, int i2) {
        rt1.b(i, i + i2, bArr.length);
        this.u = bArr;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.rt1
    public final void d(int i, byte[] bArr) {
        System.arraycopy(this.u, this.v, bArr, 0, i);
    }

    @Override // defpackage.rt1
    public final boolean e(rt1 rt1Var) {
        boolean z = rt1Var instanceof ut1;
        if (!z && !(rt1Var instanceof ot1)) {
            return rt1Var.e(this);
        }
        int size = rt1Var.size();
        int i = this.w;
        if (i > size) {
            z4.k(i);
            return false;
        }
        if (i > rt1Var.size()) {
            StringBuilder sbT = lra.t(i, "Ran off end of other: 0, ", ", ");
            sbT.append(rt1Var.size());
            throw new IllegalArgumentException(sbT.toString());
        }
        byte[] bArr = this.u;
        int i2 = this.v;
        if (z) {
            return rt1.k(i2, 0, i, bArr, ((ut1) rt1Var).u);
        }
        if (!(rt1Var instanceof ot1)) {
            return rt1Var.l(0, i).equals(l(i2, i + i2));
        }
        ot1 ot1Var = (ot1) rt1Var;
        return rt1.k(i2, ot1Var.v, i, bArr, ot1Var.u);
    }

    @Override // defpackage.rt1
    public final byte f(int i) {
        return this.u[this.v + i];
    }

    @Override // defpackage.rt1
    public final int i(int i, int i2) {
        return l67.b(i, this.u, this.v, i2);
    }

    @Override // defpackage.rt1
    public final rt1 l(int i, int i2) {
        int iB = rt1.b(i, i2, this.w);
        if (iB == 0) {
            return rt1.t;
        }
        return new ot1(this.u, this.v + i, iB);
    }

    @Override // defpackage.rt1
    public final void m(ij2 ij2Var) throws kj2 {
        ij2Var.f(this.u, this.v, this.w);
    }

    @Override // defpackage.rt1
    public final int size() {
        return this.w;
    }
}
