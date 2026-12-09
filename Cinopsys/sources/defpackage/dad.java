package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dad extends ead {
    public final /* synthetic */ xh9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ byte[] d;

    public dad(int i, xh9 xh9Var, byte[] bArr) {
        this.b = xh9Var;
        this.c = i;
        this.d = bArr;
    }

    @Override // defpackage.ead
    public final long a() {
        return this.c;
    }

    @Override // defpackage.ead
    public final xh9 b() {
        return this.b;
    }

    @Override // defpackage.ead
    public final void e(vp1 vp1Var) {
        vp1Var.H(this.c, this.d);
    }
}
