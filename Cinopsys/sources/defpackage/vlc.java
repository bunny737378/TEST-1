package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vlc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ jtb u;

    public /* synthetic */ vlc(qe8 qe8Var, jtb jtbVar, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = jtbVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        jtb jtbVar = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{jtbVar.c, jtbVar}, 2, "%s - %s", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{jtbVar.c}, 1, "Error finding a price for %s.", sb2);
            default:
                StringBuilder sb3 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb3.append(' ');
                return tb2.r(new Object[]{jtbVar.c}, 1, "Error finding a price for %s.", sb3);
        }
    }
}
