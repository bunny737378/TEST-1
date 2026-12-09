package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pd2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m7a t;

    public /* synthetic */ pd2(m7a m7aVar, byte b) {
        this.q = b;
        this.t = m7aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        m7a m7aVar = this.t;
        switch (b) {
            case 0:
                fge fgeVar = (fge) obj;
                fgeVar.getClass();
                m7aVar.f(new ige(fgeVar.name(), null));
                break;
            case 1:
                String str = (String) obj;
                str.getClass();
                m7aVar.f(new dgg(str));
                break;
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                m7aVar.f(gk7.C(str2));
                break;
            default:
                uc2 uc2Var = (uc2) obj;
                uc2Var.getClass();
                m7aVar.f(uc2Var);
                break;
        }
        return woiVar;
    }
}
