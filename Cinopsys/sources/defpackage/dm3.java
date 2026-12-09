package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dm3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;

    public /* synthetic */ dm3(qe8 qe8Var, String str, String str2, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = str;
        this.v = str2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        String str = this.v;
        String str2 = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{str2, str}, 2, "Not sending CustomerInfo to listener: it belongs to a previous user (%s), current user is %s.", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{str2, str}, 2, "Saving token %s with hash %s", sb2);
            default:
                StringBuilder sb3 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb3.append(' ');
                return tb2.r(new Object[]{str2, str}, 2, "Successfully aliased old user ID %s to current user ID %s.", sb3);
        }
    }
}
