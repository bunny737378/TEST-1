package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class we8 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ ujc u;

    public /* synthetic */ we8(qe8 qe8Var, ujc ujcVar, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = ujcVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ujc ujcVar = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62) + ' ' + ujcVar.toString();
            default:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{ujcVar}, 1, "Error fetching offerings - %s", sb);
        }
    }
}
