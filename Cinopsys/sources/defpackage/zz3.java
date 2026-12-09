package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zz3 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ b04 t;
    public final /* synthetic */ Runnable u;
    public final /* synthetic */ ehd v;

    public /* synthetic */ zz3(b04 b04Var, Runnable runnable, ehd ehdVar, byte b) {
        this.q = b;
        this.t = b04Var;
        this.u = runnable;
        this.v = ehdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        final ehd ehdVar = this.v;
        final Runnable runnable = this.u;
        b04 b04Var = this.t;
        switch (b) {
            case 0:
                final byte b2 = 0;
                b04Var.q.execute(new Runnable() { // from class: wz3
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        byte b3 = b2;
                        ehd ehdVar2 = ehdVar;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((d04) ehdVar2.q).l(e);
                                    throw e;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((d04) ehdVar2.q).l(e2);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                b04Var.q.execute(new xh1(runnable, ehdVar, (byte) 9));
                break;
            default:
                final byte b3 = 1;
                b04Var.q.execute(new Runnable() { // from class: wz3
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        byte b4 = b3;
                        ehd ehdVar2 = ehdVar;
                        Runnable runnable2 = runnable;
                        switch (b4) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((d04) ehdVar2.q).l(e);
                                    throw e;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((d04) ehdVar2.q).l(e2);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
