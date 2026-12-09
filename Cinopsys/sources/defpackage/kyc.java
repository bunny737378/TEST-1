package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kyc extends s03 {
    public final /* synthetic */ byte b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kyc(Object obj, byte b) {
        super((byte) 0);
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.s03
    public final int g(nu5 nu5Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                yuf yufVar = (yuf) obj;
                return yufVar.i(yufVar.a.b(v7h.J(nu5Var)));
            default:
                cvf cvfVar = (cvf) obj;
                return cvfVar.s(cvfVar.c(v7h.J(nu5Var)));
        }
    }

    @Override // defpackage.s03
    public final wu5 m(nu5 nu5Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                zuf zufVar = ((yuf) obj).a;
                zufVar.q(zufVar.b(v7h.J(nu5Var)));
                break;
            default:
                cvf cvfVar = (cvf) obj;
                cvfVar.Q(cvfVar.c(v7h.J(nu5Var)));
                break;
        }
        return null;
    }
}
