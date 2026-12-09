package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class flg implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ float u;

    public /* synthetic */ flg(boolean z, float f, byte b) {
        this.q = b;
        this.t = z;
        this.u = f;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        float f = this.u;
        boolean z = this.t;
        switch (b) {
            case 0:
                cf4 cf4Var = (cf4) obj;
                return new cf4(z ? cf4Var.q : 0.0f + (f - cf4Var.q));
            default:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                if (z) {
                    f = -f;
                }
                xcdVar.m(f);
                return woi.a;
        }
    }
}
