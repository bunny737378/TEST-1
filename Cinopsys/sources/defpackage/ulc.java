package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ulc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ slc u;

    public /* synthetic */ ulc(qe8 qe8Var, slc slcVar, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = slcVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        slc slcVar = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                List list = slcVar.a;
                list.getClass();
                return tb2.r(new Object[]{ql2.R0(list, null, null, null, tw.M, 31)}, 1, "Retrieved productDetailsList: %s", sb);
            default:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                List list2 = slcVar.b;
                list2.getClass();
                return tb2.r(new Object[]{ql2.R0(list2, null, null, null, tw.N, 31)}, 1, "Missing productDetails: %s", sb2);
        }
    }
}
