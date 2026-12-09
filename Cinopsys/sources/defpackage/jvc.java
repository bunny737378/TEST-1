package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jvc implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ Integer u;

    public /* synthetic */ jvc(gt5 gt5Var, Integer num, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = num;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Integer num = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                Integer num2 = (Integer) obj;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    if (num != null && iIntValue == num.intValue()) {
                        num2 = null;
                    }
                } else {
                    num2 = null;
                }
                gt5Var.j(num2);
                break;
            default:
                String str = (String) obj;
                str.getClass();
                gt5Var.j(new dwd(num.intValue(), str));
                break;
        }
        return woiVar;
    }
}
