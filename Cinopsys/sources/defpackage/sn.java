package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class sn implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ ntb v;

    public /* synthetic */ sn(qe8 qe8Var, String str, ntb ntbVar, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = str;
        this.v = ntbVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        ntb ntbVar = this.v;
        String str = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{str, ntbVar.name()}, 2, "Querying Purchase with %s and type %s", sb);
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{str, ntbVar.name()}, 2, "Querying Purchase with %s and type %s", sb2);
        }
    }
}
