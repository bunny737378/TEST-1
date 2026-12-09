package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ss6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ jw6 t;

    public /* synthetic */ ss6(jw6 jw6Var, byte b) {
        this.q = b;
        this.t = jw6Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        jw6 jw6Var = this.t;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) obj;
                ku1Var.getClass();
                return ku1Var.a(new ss6(jw6Var, (byte) 1));
            default:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                ts6.b(ph4Var, jw6Var, 0L, ysf.b(ph4Var.i()));
                return woi.a;
        }
    }
}
