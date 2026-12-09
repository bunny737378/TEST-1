package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ct0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ ct0(byte b, et5 et5Var, gt5 gt5Var, e4a e4aVar) {
        this.q = b;
        this.t = et5Var;
        this.u = gt5Var;
        this.v = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        e4a e4aVar = this.v;
        gt5 gt5Var = this.u;
        et5 et5Var = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    gjg.a(ttf.d(pr9Var, 1.0f), null, -72057594037927936L, 0L, 0.0f, 0.0f, null, ul8.N(281234092, new ct0(b2, et5Var, gt5Var, e4aVar), uu5Var), uu5Var, 12583302, 122);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    Bitmap bitmap = (Bitmap) e4aVar.getValue();
                    if (bitmap != null) {
                        uu5Var2.i0(-1236165135);
                        o7g.k(bitmap, et5Var, gt5Var, uu5Var2, 0);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-1236296234);
                        sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                        wa9 wa9VarC = tn1.c(xe8.y, false);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(ci7.l0);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(akd.y, uu5Var2, wa9VarC);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        r4c.a(null, -4294967296L, 0.0f, 0L, 0, 0.0f, uu5Var2, 48, 61);
                        uu5Var2.r(true);
                        uu5Var2.r(false);
                    }
                }
                break;
        }
        return woiVar;
    }
}
