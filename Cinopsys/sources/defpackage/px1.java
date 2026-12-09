package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class px1 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;

    public /* synthetic */ px1(Object obj, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        int i = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                u80 u80Var = (u80) ((z8a) obj).t;
                if (u80Var != null) {
                    u80Var.l(i);
                }
                break;
            default:
                ((xhk) obj).j(i);
                break;
        }
    }
}
