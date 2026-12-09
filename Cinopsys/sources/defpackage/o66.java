package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o66 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ Exception u;

    public /* synthetic */ o66(qe8 qe8Var, Exception exc, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = exc;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        Exception exc = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{exc.getMessage()}, 1, "Unable to start a network connection due to a network configuration issue: %s", sb);
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{exc.getLocalizedMessage()}, 1, "JSONException when building Offerings object. Message: %s", sb2);
        }
    }
}
