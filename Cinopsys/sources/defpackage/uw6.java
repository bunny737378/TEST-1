package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uw6 implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ uw6(int i, String str, List list, boolean z) {
        this.v = str;
        this.w = list;
        this.u = i;
        this.t = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        Object obj2 = this.v;
        boolean z = this.t;
        Object obj3 = this.w;
        byte b2 = 1;
        switch (b) {
            case 0:
                String str = (String) obj2;
                List list = (List) obj3;
                q0h q0hVar = (q0h) obj;
                h5h h5hVar = q0hVar.z;
                if (h5hVar != null) {
                    long j = h5hVar.a;
                    int i2 = (int) (j >> 32);
                    dq4.t(q0hVar, i2, (int) (j & 4294967295L), str);
                    if (str.length() > 0) {
                        q0hVar.e(i2, str.length() + i2, list);
                    }
                } else {
                    int iG = h5h.g(q0hVar.y);
                    dq4.t(q0hVar, iG, h5h.f(q0hVar.y), str);
                    if (str.length() > 0) {
                        q0hVar.e(iG, str.length() + iG, list);
                    }
                }
                int iG2 = h5h.g(q0hVar.y) + i;
                int length = i > 0 ? iG2 - 1 : iG2 - str.length();
                q0hVar.w = z;
                int iU = zsk.u(length, 0, q0hVar.u.length());
                q0hVar.g(ual.c(iU, iU));
                break;
            case 1:
                gt5 gt5Var = (gt5) obj3;
                boolean z2 = ((Float.intBitsToFloat((int) (((rma) obj).a >> 32)) > (((float) ((int) (((vjg) ((omb) obj2)).Q >> 32))) / 2.0f) ? 1 : (Float.intBitsToFloat((int) (((rma) obj).a >> 32)) == (((float) ((int) (((vjg) ((omb) obj2)).Q >> 32))) / 2.0f) ? 0 : -1)) < 0) != z;
                zk4 zk4Var = ktc.a;
                double d = i;
                if (z2) {
                    d -= 0.5d;
                    if (d < 1.0d) {
                        d = 1.0d;
                    }
                }
                gt5Var.j(Double.valueOf(d));
                break;
            default:
                List list2 = (List) obj3;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                byte b3 = 26;
                nk7Var.t0(list2.size(), new dbc(new pid(b2), list2, b3), null, new sac(list2, (byte) 21), new cz2(-1117249557, true, new tb(list2, (cz2) obj2, (byte) 8)));
                if (z) {
                    nk7.s0(nk7Var, null, new ss(i, b3), pyk.T, 5);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ uw6(omb ombVar, boolean z, gt5 gt5Var, int i) {
        this.v = ombVar;
        this.t = z;
        this.w = gt5Var;
        this.u = i;
    }

    public /* synthetic */ uw6(List list, boolean z, cz2 cz2Var, int i) {
        this.w = list;
        this.t = z;
        this.v = cz2Var;
        this.u = i;
    }
}
