package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class se2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;

    public /* synthetic */ se2(gt5 gt5Var, byte b) {
        this.q = b;
        this.t = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                gt5Var.j(new xti(str, (String) obj2));
                return woiVar;
            case 1:
                c1e c1eVar = (c1e) obj;
                c1eVar.getClass();
                gt5Var.j(new oyb(c1eVar, (String) obj2, (String) null, (wh9) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 508));
                return woiVar;
            case 2:
                long jLongValue = ((Long) obj).longValue();
                iyc iycVar = (iyc) obj2;
                iycVar.getClass();
                gt5Var.j(new zs2(jLongValue, iycVar));
                return woiVar;
            case 3:
                ((Integer) obj).getClass();
                return gt5Var.j(obj2);
            case 4:
                ((Integer) obj2).getClass();
                return (x56) gt5Var.j((fl7) obj);
            default:
                gt5Var.j(new pwd(((Double) obj2).doubleValue(), ((Integer) obj).intValue()));
                return woiVar;
        }
    }
}
