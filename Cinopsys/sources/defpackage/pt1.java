package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pt1 extends st1 {
    public final byte[] v;
    public final int w;
    public final int x;

    public pt1(byte[] bArr, int i, int i2) {
        st1.b(i, i + i2, bArr.length);
        this.v = bArr;
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.st1
    public final void e(int i, byte[] bArr) {
        System.arraycopy(this.v, this.w, bArr, 0, i);
    }

    @Override // defpackage.st1
    public final boolean f(st1 st1Var) {
        boolean z = st1Var instanceof vt1;
        if (!z && !(st1Var instanceof pt1)) {
            return st1Var.f(this);
        }
        int size = st1Var.size();
        int i = this.x;
        if (i > size) {
            z4.k(i);
            return false;
        }
        if (i > st1Var.size()) {
            StringBuilder sbT = lra.t(i, "Ran off end of other: 0, ", ", ");
            sbT.append(st1Var.size());
            throw new IllegalArgumentException(sbT.toString());
        }
        byte[] bArr = this.v;
        int i2 = this.w;
        if (z) {
            return st1.l(i2, 0, i, bArr, ((vt1) st1Var).v);
        }
        if (!(st1Var instanceof pt1)) {
            return st1Var.m(0, i).equals(m(i2, i + i2));
        }
        pt1 pt1Var = (pt1) st1Var;
        return st1.l(i2, pt1Var.w, i, bArr, pt1Var.v);
    }

    @Override // defpackage.st1
    public final byte i(int i) {
        return this.v[this.w + i];
    }

    @Override // defpackage.st1
    public final int k(int i, int i2) {
        return m67.b(i, this.v, this.w, i2);
    }

    @Override // defpackage.st1
    public final st1 m(int i, int i2) {
        int iB = st1.b(i, i2, this.x);
        if (iB == 0) {
            return st1.t;
        }
        return new pt1(this.v, this.w + i, iB);
    }

    @Override // defpackage.st1
    public final void o(bz bzVar) {
        bzVar.A(this.v, this.w, this.x);
    }

    @Override // defpackage.st1
    public final int size() {
        return this.x;
    }
}
