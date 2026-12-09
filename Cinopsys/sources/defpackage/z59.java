package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z59 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m69 t;

    public /* synthetic */ z59(m69 m69Var, byte b) {
        this.q = b;
        this.t = m69Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        m69 m69Var = this.t;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                m69Var.m(new ctg(cng.C, (nlg) null, (String) null, iIntValue, iIntValue2, (String) null, 102));
                break;
            default:
                m69Var.m(new ctg(cng.A, (nlg) null, "structure", iIntValue, iIntValue2, (String) null, 98));
                break;
        }
        return woiVar;
    }
}
