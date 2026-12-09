package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ii1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ String u;

    public /* synthetic */ ii1(qe8 qe8Var, String str, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = str;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        String str = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{str}, 1, "Querying purchase history for type %s", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{str}, 1, "Identifying App User ID: %s", sb2);
            default:
                StringBuilder sb3 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb3.append(' ');
                return tb2.r(new Object[]{str}, 1, "Deleting old synced subscriber attributes that don't belong to %s", sb3);
        }
    }
}
