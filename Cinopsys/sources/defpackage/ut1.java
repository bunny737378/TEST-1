package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ut1 extends rt1 {
    public final byte[] u;

    public ut1(byte[] bArr) {
        bArr.getClass();
        this.u = bArr;
    }

    @Override // defpackage.rt1
    public final void d(int i, byte[] bArr) {
        System.arraycopy(this.u, 0, bArr, 0, i);
    }

    @Override // defpackage.rt1
    public final boolean e(rt1 rt1Var) {
        boolean z = rt1Var instanceof ut1;
        byte[] bArr = this.u;
        if (z) {
            return Arrays.equals(bArr, ((ut1) rt1Var).u);
        }
        if (!(rt1Var instanceof ot1)) {
            return rt1Var.e(this);
        }
        int length = bArr.length;
        if (length > rt1Var.size()) {
            throw new IllegalArgumentException("Length too large: " + length + bArr.length);
        }
        if (length > rt1Var.size()) {
            StringBuilder sbT = lra.t(length, "Ran off end of other: 0, ", ", ");
            sbT.append(rt1Var.size());
            throw new IllegalArgumentException(sbT.toString());
        }
        if (rt1Var instanceof ut1) {
            return rt1.k(0, 0, length, bArr, ((ut1) rt1Var).u);
        }
        ot1 ot1Var = (ot1) rt1Var;
        return rt1.k(0, ot1Var.v, length, bArr, ot1Var.u);
    }

    @Override // defpackage.rt1
    public final byte f(int i) {
        return this.u[i];
    }

    @Override // defpackage.rt1
    public final int i(int i, int i2) {
        return l67.b(i, this.u, 0, i2);
    }

    @Override // defpackage.rt1
    public final rt1 l(int i, int i2) {
        byte[] bArr = this.u;
        int iB = rt1.b(0, i2, bArr.length);
        return iB == 0 ? rt1.t : new ot1(bArr, 0, iB);
    }

    @Override // defpackage.rt1
    public final void m(ij2 ij2Var) throws kj2 {
        byte[] bArr = this.u;
        ij2Var.f(bArr, 0, bArr.length);
    }

    @Override // defpackage.rt1
    public final int size() {
        return this.u.length;
    }
}
