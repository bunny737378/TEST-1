package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ds1 extends yqb {
    public static final ds1 c = new ds1(jt1.a);

    @Override // defpackage.l0
    public final int i(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.al2, defpackage.l0
    public final void k(h13 h13Var, int i, Object obj) {
        xr1 xr1Var = (xr1) obj;
        xr1Var.getClass();
        xr1Var.e(h13Var.n(this.b, i));
    }

    @Override // defpackage.yqb
    public final wqb n() {
        return new xr1();
    }

    @Override // defpackage.yqb
    public final void o(i13 i13Var, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        i13Var.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.r(this.b, i2, bArr[i2]);
        }
    }
}
