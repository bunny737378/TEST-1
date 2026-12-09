package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class s21 implements wt5 {
    public final /* synthetic */ List q;
    public final /* synthetic */ float t;
    public final /* synthetic */ String u;
    public final /* synthetic */ float v;
    public final /* synthetic */ String w;
    public final /* synthetic */ gt5 x;

    public s21(List list, float f, String str, float f2, String str2, gt5 gt5Var) {
        this.q = list;
        this.t = f;
        this.u = str;
        this.v = f2;
        this.w = str2;
        this.x = gt5Var;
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
            hf0 hf0Var = (hf0) this.q.get(iIntValue);
            uu5Var.i0(1827918503);
            sr9 sr9VarT = ttf.t(pr9.q, this.t);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarT);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            String str = this.u + " " + (iIntValue + 1);
            boolean zI = e77.i(hf0Var.b, this.w);
            gt5 gt5Var = this.x;
            boolean zG = uu5Var.g(gt5Var) | uu5Var.g(hf0Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new zh(gt5Var, hf0Var, (byte) 2);
                uu5Var.t0(objT);
            }
            o7g.w(hf0Var, str, this.v, false, zI, (et5) objT, uu5Var, 3072);
            uu5Var.r(true);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
