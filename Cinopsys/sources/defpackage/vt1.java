package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class vt1 extends st1 {
    public final byte[] v;

    public vt1(byte[] bArr) {
        bArr.getClass();
        this.v = bArr;
    }

    @Override // defpackage.st1
    public final void e(int i, byte[] bArr) {
        System.arraycopy(this.v, 0, bArr, 0, i);
    }

    @Override // defpackage.st1
    public final boolean f(st1 st1Var) {
        boolean z = st1Var instanceof vt1;
        byte[] bArr = this.v;
        if (z) {
            return Arrays.equals(bArr, ((vt1) st1Var).v);
        }
        if (!(st1Var instanceof pt1)) {
            return st1Var.f(this);
        }
        int length = bArr.length;
        if (length > st1Var.size()) {
            throw new IllegalArgumentException("Length too large: " + length + bArr.length);
        }
        if (length > st1Var.size()) {
            StringBuilder sbT = lra.t(length, "Ran off end of other: 0, ", ", ");
            sbT.append(st1Var.size());
            throw new IllegalArgumentException(sbT.toString());
        }
        if (st1Var instanceof vt1) {
            return st1.l(0, 0, length, bArr, ((vt1) st1Var).v);
        }
        pt1 pt1Var = (pt1) st1Var;
        return st1.l(0, pt1Var.w, length, bArr, pt1Var.v);
    }

    @Override // defpackage.st1
    public final byte i(int i) {
        return this.v[i];
    }

    @Override // defpackage.st1
    public final int k(int i, int i2) {
        return m67.b(i, this.v, 0, i2);
    }

    @Override // defpackage.st1
    public final st1 m(int i, int i2) {
        byte[] bArr = this.v;
        int iB = st1.b(0, i2, bArr.length);
        return iB == 0 ? st1.t : new pt1(bArr, 0, iB);
    }

    @Override // defpackage.st1
    public final void o(bz bzVar) {
        byte[] bArr = this.v;
        bzVar.A(bArr, 0, bArr.length);
    }

    @Override // defpackage.st1
    public final int size() {
        return this.v.length;
    }
}
