package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ i u;

    public /* synthetic */ j(qe8 qe8Var, i iVar, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = iVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        i iVar = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                sb.append("Device appears to be offline; not failing over from " + iVar.a.b.a + '.');
                return sb.toString();
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                sb2.append("API source " + iVar.a.b.a + " is healthy despite the request failing; not failing over.");
                return sb2.toString();
        }
    }
}
