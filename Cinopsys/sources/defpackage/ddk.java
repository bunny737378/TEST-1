package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ddk implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ String u;

    public /* synthetic */ ddk(byte b, long j, String str) {
        this.q = b;
        this.t = j;
        this.u = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        byte b = this.q;
        String str = this.u;
        long j = this.t;
        bjd bjdVar = (bjd) obj;
        switch (b) {
            case 0:
                bjdVar.getClass();
                jjd jjdVarF0 = bjdVar.f0("UPDATE workspec SET schedule_requested_at=? WHERE id=?");
                try {
                    jjdVarF0.e(1, j);
                    jjdVarF0.A(2, str);
                    jjdVarF0.Z();
                    return Integer.valueOf(zsk.J(bjdVar));
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjdVar.getClass();
                jjd jjdVarF1 = bjdVar.f0("UPDATE workspec SET last_enqueue_time=? WHERE id=?");
                try {
                    jjdVarF1.e(1, j);
                    jjdVarF1.A(2, str);
                    jjdVarF1.Z();
                    return woi.a;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
