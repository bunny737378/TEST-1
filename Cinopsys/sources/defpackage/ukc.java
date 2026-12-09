package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ukc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ wag u;
    public final /* synthetic */ ujc v;

    public /* synthetic */ ukc(qe8 qe8Var, wag wagVar, ujc ujcVar, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = wagVar;
        this.v = ujcVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ujc ujcVar = this.v;
        wag wagVar = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{wagVar, ujcVar}, 2, "Error restoring purchase: %s. Error: %s", sb);
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{wagVar, ujcVar}, 2, "Error syncing purchases %s. Error: %s", sb2);
        }
    }
}
