package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cd2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ a6a t;
    public final /* synthetic */ m7a u;

    public /* synthetic */ cd2(byte b, a6a a6aVar, m7a m7aVar) {
        this.q = b;
        this.t = a6aVar;
        this.u = m7aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        m7a m7aVar = this.u;
        a6a a6aVar = this.t;
        qh9 qh9Var = (qh9) obj;
        switch (b) {
            case 0:
                qh9Var.getClass();
                boolean z = qh9Var.i;
                a6aVar.c(qh9Var, false);
                wh9 wh9Var = qh9Var.b;
                wh9 wh9Var2 = wh9.u;
                String str = qh9Var.a;
                m7aVar.f(wh9Var == wh9Var2 ? new owe(4, Boolean.valueOf(z), str) : new tx9(str, Boolean.valueOf(z)));
                break;
            default:
                qh9Var.getClass();
                boolean z2 = qh9Var.i;
                a6aVar.c(qh9Var, false);
                wh9 wh9Var3 = qh9Var.b;
                wh9 wh9Var4 = wh9.t;
                String str2 = qh9Var.a;
                m7aVar.f(wh9Var3 == wh9Var4 ? new tx9(str2, Boolean.valueOf(z2)) : new owe(4, Boolean.valueOf(z2), str2));
                break;
        }
        return woiVar;
    }
}
