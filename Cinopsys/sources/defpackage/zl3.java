package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zl3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ boolean u;

    public /* synthetic */ zl3(qe8 qe8Var, boolean z, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = z;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                sb.append(z ? "CustomerInfo cache is stale, updating from network in background." : "CustomerInfo cache is stale, updating from network in foreground.");
                return sb.toString();
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{Boolean.valueOf(z)}, 1, "Checking if cache is stale AppInBackground %s", sb2);
        }
    }
}
