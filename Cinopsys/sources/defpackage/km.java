package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class km implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sr9 t;
    public final /* synthetic */ cz2 u;

    public /* synthetic */ km(sr9 sr9Var, cz2 cz2Var) {
        this.q = (byte) 0;
        this.t = sr9Var;
        this.u = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        sr9 sr9Var = this.t;
        woi woiVar = woi.a;
        cz2 cz2Var = this.u;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    String strA = bv3.A(R.string.m3c_dialog, uu5Var);
                    sr9 sr9VarS = ttf.s(this.t, 280.0f, 0.0f, 560.0f, 0.0f, 10);
                    boolean zG = uu5Var.g(strA);
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        objT = new u6(strA, (byte) 2);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarK = sr9VarS.K(a8e.b(pr9.q, false, (gt5) objT));
                    wa9 wa9VarC = tn1.c(xe8.u, true);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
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
                    fk2.t(0, cz2Var, uu5Var, true);
                }
                break;
            case 1:
                num.getClass();
                hoe.j(sr9Var, cz2Var, uu5Var, nal.K(49));
                break;
            case 2:
                num.getClass();
                lt4.h(sr9Var, cz2Var, uu5Var, nal.K(49));
                break;
            case 3:
                num.getClass();
                uqe.a(sr9Var, cz2Var, uu5Var, nal.K(1));
                break;
            default:
                num.getClass();
                c6e.L(sr9Var, cz2Var, uu5Var, nal.K(49));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ km(sr9 sr9Var, cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = sr9Var;
        this.u = cz2Var;
    }
}
