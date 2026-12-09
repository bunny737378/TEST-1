package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class tn implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ ujc u;

    public /* synthetic */ tn(qe8 qe8Var, ujc ujcVar, byte b) {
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
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{ujcVar}, 1, "There was an error fetching receipt information: %s", sb);
            case 1:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62) + ' ' + ujcVar.toString();
            case 2:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62) + ' ' + ujcVar.toString();
            case 3:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62) + ' ' + ujcVar.toString();
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{ujcVar}, 1, "Error syncing purchases. Error: %s", sb2);
        }
    }
}
