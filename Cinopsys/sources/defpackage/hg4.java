package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hg4 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ut5 t;

    public /* synthetic */ hg4(ut5 ut5Var, byte b) {
        this.q = b;
        this.t = ut5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        ut5 ut5Var = this.t;
        switch (b) {
            case 0:
                jmb jmbVar = (jmb) obj;
                ut5Var.p(jmbVar, new rma(q7b.d0(jmbVar, false)));
                jmbVar.a();
                break;
            case 1:
                jmb jmbVar2 = (jmb) obj;
                ut5Var.p(jmbVar2, Float.valueOf(Float.intBitsToFloat((int) (q7b.d0(jmbVar2, false) >> 32))));
                jmbVar2.a();
                break;
            default:
                fqc fqcVar = (fqc) obj;
                fqcVar.getClass();
                ut5Var.p(fqcVar.b, fqcVar.c);
                break;
        }
        return woiVar;
    }
}
