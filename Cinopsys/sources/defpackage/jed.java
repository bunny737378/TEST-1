package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jed implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ned t;

    public /* synthetic */ jed(ned nedVar, byte b) {
        this.q = b;
        this.t = nedVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        double dS;
        byte b = this.q;
        ned nedVar = this.t;
        Double d = (Double) obj;
        switch (b) {
            case 0:
                dS = zsk.s(nedVar.k.c(d.doubleValue()), nedVar.e, nedVar.f);
                break;
            default:
                dS = nedVar.n.c(zsk.s(d.doubleValue(), nedVar.e, nedVar.f));
                break;
        }
        return Double.valueOf(dS);
    }
}
