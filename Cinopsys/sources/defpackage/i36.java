package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i36 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ byte[] t;

    public /* synthetic */ i36(byte[] bArr, byte b) {
        this.q = b;
        this.t = bArr;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        byte[] bArr = this.t;
        switch (b) {
            case 0:
                dp1 dp1Var = new dp1();
                bArr.getClass();
                dp1Var.write(bArr, 0, bArr.length);
                return dp1Var;
            default:
                return new bcd(bArr);
        }
    }
}
