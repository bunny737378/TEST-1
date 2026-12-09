package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ekc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ sjc u;

    public /* synthetic */ ekc(qe8 qe8Var, sjc sjcVar, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = sjcVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        sjc sjcVar = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{sjcVar.c}, 1, "Initial App User ID - %s", sb);
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{sjcVar.h.name()}, 1, "Purchases configured with response verification: %s", sb2);
        }
    }
}
