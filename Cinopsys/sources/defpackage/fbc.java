package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fbc implements wt5 {
    public final /* synthetic */ List q;
    public final /* synthetic */ lcc t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ boolean w;

    public fbc(List list, lcc lccVar, gt5 gt5Var, gt5 gt5Var2, boolean z) {
        this.q = list;
        this.t = lccVar;
        this.u = gt5Var;
        this.v = gt5Var2;
        this.w = z;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            m0f m0fVar = (m0f) this.q.get(iIntValue);
            uu5Var.i0(-53235474);
            lcc lccVar = this.t;
            boolean zContains = lccVar.W0.contains(m0fVar.a);
            wv0 wv0Var = lccVar.z0;
            sr9 sr9VarB = et9.b(rl7Var, true);
            List list = (List) lccVar.m1.get(m0fVar.b);
            if (list == null) {
                list = mp4.q;
            }
            List list2 = list;
            gt5 gt5Var = this.u;
            boolean zG = uu5Var.g(gt5Var) | uu5Var.g(m0fVar);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new uac(gt5Var, m0fVar, (byte) 4);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            gt5 gt5Var2 = this.v;
            boolean zG2 = uu5Var.g(gt5Var2) | uu5Var.g(m0fVar);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == jy1Var) {
                objT2 = new uac(gt5Var2, m0fVar, (byte) 5);
                uu5Var.t0(objT2);
            }
            s6e.j(m0fVar, et5Var, sr9VarB, (et5) objT2, zContains, null, wv0Var, this.w, list2, uu5Var, 0, 32);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
