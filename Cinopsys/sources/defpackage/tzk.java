package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class tzk extends rzk {
    public final byte[] u;

    public tzk(byte[] bArr) {
        this.u = bArr;
    }

    @Override // defpackage.rzk
    public final byte b(int i) {
        return this.u[i];
    }

    @Override // defpackage.rzk
    public final int d(int i, int i2) {
        return m1l.a(i, this.u, 0, i2);
    }

    @Override // defpackage.rzk
    public final int e() {
        return this.u.length;
    }

    @Override // defpackage.rzk
    public final rzk f(int i, int i2) {
        byte[] bArr = this.u;
        int iM = rzk.m(0, i2, bArr.length);
        return iM == 0 ? rzk.t : new nzk(bArr, 0, iM);
    }

    @Override // defpackage.rzk
    public final void i(int i, byte[] bArr) {
        System.arraycopy(this.u, 0, bArr, 0, i);
    }

    @Override // defpackage.rzk
    public final void k(ij2 ij2Var) {
        byte[] bArr = this.u;
        ij2Var.r(bArr, 0, bArr.length);
    }

    @Override // defpackage.rzk
    public final boolean l(rzk rzkVar) {
        boolean z = rzkVar instanceof tzk;
        byte[] bArr = this.u;
        if (z) {
            return Arrays.equals(bArr, ((tzk) rzkVar).u);
        }
        boolean z2 = rzkVar instanceof nzk;
        if (!z2) {
            return rzkVar.l(this);
        }
        int iE = rzkVar.e();
        int length = bArr.length;
        if (length > iE) {
            z4.k(length);
            return false;
        }
        if (length > rzkVar.e()) {
            ds.i(bjb.i(length, rzkVar.e(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (z) {
            return rzk.p(0, 0, length, bArr, ((tzk) rzkVar).u);
        }
        if (!z2) {
            return rzkVar.f(0, length).equals(f(0, length));
        }
        nzk nzkVar = (nzk) rzkVar;
        return rzk.p(0, nzkVar.v, length, bArr, nzkVar.u);
    }
}
