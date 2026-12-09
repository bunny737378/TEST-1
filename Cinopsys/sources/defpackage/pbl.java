package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pbl implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sbl t;
    public final /* synthetic */ String u;

    public /* synthetic */ pbl(sbl sblVar, String str, byte b) {
        this.q = b;
        this.t = sblVar;
        this.u = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        byte b = this.q;
        sbl sblVar = this.t;
        switch (b) {
            case 0:
                ebl eblVar = sblVar.B;
                eblVar.P();
                String str = this.u;
                if (eblVar.b0(str).c == g2l.w) {
                    sblVar.d().F.b("[sgtm] bundling and queuing sgtm events on retrieving. appId", str);
                    int iH0 = sblVar.g0().h0(str, z0l.r0);
                    for (int i = 0; i < iH0 && sblVar.H(str, 0L); i++) {
                    }
                    sblVar.e().getClass();
                    sblVar.s(str, System.currentTimeMillis());
                }
                break;
            default:
                wzk wzkVar = sblVar.u;
                sbl.W(wzkVar);
                wzkVar.K0(1L, 0L, this.u, "event_dropped_count", "event_cardinality_exceeded");
                break;
        }
    }
}
