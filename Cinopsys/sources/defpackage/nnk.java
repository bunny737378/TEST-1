package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class nnk extends mnk {
    public final byte[] u;

    public nnk(byte[] bArr) {
        bArr.getClass();
        this.u = bArr;
    }

    @Override // defpackage.onk
    public final byte b(int i) {
        return this.u[i];
    }

    @Override // defpackage.onk
    public final int d() {
        return this.u.length;
    }

    @Override // defpackage.onk
    public final mnk e(int i, int i2) {
        byte[] bArr = this.u;
        int iQ = onk.q(0, i2, bArr.length);
        return iQ == 0 ? onk.t : new lnk(bArr, 0, iQ);
    }

    @Override // defpackage.onk
    public final void f(int i, byte[] bArr) {
        System.arraycopy(this.u, 0, bArr, 0, i);
    }

    @Override // defpackage.onk
    public final void i(znk znkVar) {
        byte[] bArr = this.u;
        znkVar.C(bArr, 0, bArr.length);
    }

    @Override // defpackage.onk
    public final boolean k(onk onkVar) {
        boolean z = onkVar instanceof nnk;
        byte[] bArr = this.u;
        if (z) {
            return Arrays.equals(bArr, ((nnk) onkVar).u);
        }
        boolean z2 = onkVar instanceof lnk;
        if (!z2) {
            return onkVar.k(this);
        }
        int iD = onkVar.d();
        int length = bArr.length;
        if (length > iD) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb.append("Length too large: ");
            sb.append(length);
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length <= onkVar.d()) {
            if (z) {
                return onk.r(0, 0, length, bArr, ((nnk) onkVar).u);
            }
            if (!z2) {
                return onkVar.e(0, length).equals(e(0, length));
            }
            lnk lnkVar = (lnk) onkVar;
            return onk.r(0, lnkVar.t(), length, bArr, lnkVar.s());
        }
        int iD2 = onkVar.d();
        StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(iD2).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(length);
        sb2.append(", ");
        sb2.append(iD2);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // defpackage.onk
    public final int l(int i, int i2) {
        return qok.a(i, this.u, 0, i2);
    }
}
