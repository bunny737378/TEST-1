package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ri8 implements qnb {
    public final z93 q;
    public a57 t;
    public eh7 u;
    public a57 v;
    public r47 w;

    public ri8(z93 z93Var) {
        this.q = z93Var;
    }

    @Override // defpackage.qnb
    public final long d(long j, long j2, w47 w47Var, eh7 eh7Var) {
        r47 r47Var = this.w;
        if (r47Var != null) {
            a57 a57Var = this.t;
            if ((a57Var == null ? false : a57.b(a57Var.a, j)) && this.u == eh7Var) {
                a57 a57Var2 = this.v;
                if (a57Var2 != null ? a57.b(a57Var2.a, j2) : false) {
                    return r47Var.a;
                }
            }
        }
        long jD = this.q.d(j, j2, w47Var, eh7Var);
        this.t = new a57(j);
        this.u = eh7Var;
        this.v = new a57(j2);
        this.w = new r47(jD);
        return jD;
    }
}
