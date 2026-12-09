package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lnk extends mnk {
    public final byte[] u;
    public final int v;
    public final int w;

    public lnk(byte[] bArr, int i, int i2) {
        onk.q(i, i + i2, bArr.length);
        this.u = bArr;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.onk
    public final byte b(int i) {
        return this.u[this.v + i];
    }

    @Override // defpackage.onk
    public final int d() {
        return this.w;
    }

    @Override // defpackage.onk
    public final mnk e(int i, int i2) {
        int iQ = onk.q(i, i2, this.w);
        if (iQ == 0) {
            return onk.t;
        }
        return new lnk(this.u, this.v + i, iQ);
    }

    @Override // defpackage.onk
    public final void f(int i, byte[] bArr) {
        System.arraycopy(this.u, this.v, bArr, 0, i);
    }

    @Override // defpackage.onk
    public final void i(znk znkVar) {
        znkVar.C(this.u, this.v, this.w);
    }

    @Override // defpackage.onk
    public final boolean k(onk onkVar) {
        boolean z = onkVar instanceof nnk;
        if (!z && !(onkVar instanceof lnk)) {
            return onkVar.k(this);
        }
        int iD = onkVar.d();
        int i = this.w;
        if (i > iD) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i).length());
            sb.append("Length too large: ");
            sb.append(i);
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i > onkVar.d()) {
            int iD2 = onkVar.d();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 27 + String.valueOf(iD2).length());
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(iD2);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.u;
        int i2 = this.v;
        if (z) {
            return onk.r(i2, 0, i, bArr, ((nnk) onkVar).u);
        }
        if (!(onkVar instanceof lnk)) {
            return onkVar.e(0, i).equals(e(i2, i + i2));
        }
        lnk lnkVar = (lnk) onkVar;
        return onk.r(i2, lnkVar.v, i, bArr, lnkVar.u);
    }

    @Override // defpackage.onk
    public final int l(int i, int i2) {
        return qok.a(i, this.u, this.v, i2);
    }

    public final /* synthetic */ byte[] s() {
        return this.u;
    }

    public final /* synthetic */ int t() {
        return this.v;
    }
}
