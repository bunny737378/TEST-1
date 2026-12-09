package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qld implements szi {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc0 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qld(gc0 gc0Var, Object obj, byte b) {
        this.a = b;
        this.b = gc0Var;
        this.c = obj;
    }

    @Override // defpackage.szi
    public final pzi c(kg2 kg2Var, x2a x2aVar) {
        byte b = this.a;
        Object obj = this.c;
        gc0 gc0Var = this.b;
        switch (b) {
            case 0:
                g31 g31Var = ((tld) gc0Var.d(r1d.a(tld.class)).b()).a;
                mmd mmdVar = (mmd) g31Var.a.getValue();
                ki6 ki6Var = (ki6) g31Var.b.getValue();
                mmdVar.getClass();
                ki6Var.getClass();
                xld xldVar = new xld((String) obj, mmdVar, ki6Var);
                as4.C(kg2Var, xldVar);
                return xldVar;
            default:
                rxe rxeVar = (rxe) gc0Var.d(r1d.a(rxe.class)).b();
                snc sncVar = (snc) obj;
                String str = sncVar.a;
                boolean z = sncVar.p;
                Boolean boolValueOf = Boolean.valueOf(z);
                if (!z) {
                    boolValueOf = null;
                }
                bze bzeVarA = rxeVar.a(new owe(str, boolValueOf, true));
                as4.C(kg2Var, bzeVarA);
                return bzeVarA;
        }
    }
}
