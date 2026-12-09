package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j76 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m1d t;
    public final /* synthetic */ m1d u;

    public /* synthetic */ j76(m1d m1dVar, m1d m1dVar2, byte b) {
        this.q = b;
        this.t = m1dVar;
        this.u = m1dVar2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        m1d m1dVar = this.u;
        m1d m1dVar2 = this.t;
        ol8 ol8Var = (ol8) obj;
        switch (b) {
            case 0:
                if (m1dVar2.q == -1) {
                    m1dVar2.q = ol8Var.b().q;
                }
                m1dVar.q = ol8Var.b().t + 1;
                break;
            default:
                if (m1dVar2.q == -1) {
                    m1dVar2.q = ol8Var.b().q;
                }
                m1dVar.q = ol8Var.b().t + 1;
                break;
        }
        return "";
    }
}
