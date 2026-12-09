package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class t54 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ Set u;

    public /* synthetic */ t54(qe8 qe8Var, Set set, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = set;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        Set set = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{set}, 1, "Tokens already posted: %s", sb);
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{ql2.R0(set, null, null, null, null, 63)}, 1, "Requesting Amazon products with identifiers: %s", sb2);
        }
    }
}
