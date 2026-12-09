package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qe2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ qe2(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                sh9 sh9Var = (sh9) obj;
                sh9Var.getClass();
                e4aVar.setValue(sh9Var);
                break;
            case 1:
                sh9 sh9Var2 = (sh9) obj;
                sh9Var2.getClass();
                e4aVar.setValue(sh9Var2);
                break;
            case 2:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                e4aVar.setValue(za8Var);
                break;
            case 3:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                e4aVar.setValue(Boolean.valueOf(!i53.e(dh7Var, true).j()));
                break;
            case 4:
                ((Float) obj).getClass();
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 5:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                e4aVar.setValue(qh9Var);
                break;
            case 6:
                qh9 qh9Var2 = (qh9) obj;
                qh9Var2.getClass();
                e4aVar.setValue(qh9Var2);
                break;
            default:
                qh9 qh9Var3 = (qh9) obj;
                qh9Var3.getClass();
                e4aVar.setValue(qh9Var3);
                break;
        }
        return woiVar;
    }
}
