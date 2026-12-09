package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class tkc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ wag u;

    public /* synthetic */ tkc(qe8 qe8Var, wag wagVar, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = wagVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        wag wagVar = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{wagVar}, 1, "Purchase %s restored", sb);
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{wagVar}, 1, "Purchase %s synced", sb2);
        }
    }
}
