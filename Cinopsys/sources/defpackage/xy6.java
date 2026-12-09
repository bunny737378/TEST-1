package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xy6 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fz6 t;

    public /* synthetic */ xy6(fz6 fz6Var, byte b) {
        this.q = b;
        this.t = fz6Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        fz6 fz6Var = this.t;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                fz6Var.o.n(null, new ctg(cng.y, (nlg) null, (String) null, iIntValue, iIntValue2, (String) null, 102));
                break;
            default:
                fz6Var.o.n(null, new ctg(cng.z, (nlg) null, (String) null, iIntValue, iIntValue2, (String) null, 102));
                break;
        }
        return woiVar;
    }
}
