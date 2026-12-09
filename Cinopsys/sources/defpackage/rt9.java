package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rt9 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ nrd t;

    public /* synthetic */ rt9(nrd nrdVar, z93 z93Var, byte b) {
        this.q = b;
        this.t = nrdVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        boolean zD = false;
        nrd nrdVar = this.t;
        mqd mqdVar = (mqd) obj;
        switch (b) {
            case 0:
                float fE = nrdVar.e(z93.b(mqdVar.a));
                if (fE < 0.0f) {
                    zD = nrdVar.a.c();
                } else if (fE > 0.0f) {
                    zD = nrdVar.a.d();
                }
                break;
            default:
                float fE2 = nrdVar.e(z93.b(mqdVar.a));
                if (fE2 < 0.0f) {
                    zD = nrdVar.a.c();
                } else if (fE2 > 0.0f) {
                    zD = nrdVar.a.d();
                }
                break;
        }
        return Boolean.valueOf(zD);
    }
}
