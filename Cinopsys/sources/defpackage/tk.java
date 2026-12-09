package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tk implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;

    public /* synthetic */ tk(int i, byte b) {
        this.q = b;
        this.t = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        int i = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    r4h.b(ual.e0(R.string.settings_widget_opacity_stop_value, new Object[]{Integer.valueOf(i)}, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    r4h.b(bjb.j(i, "/10"), leg.G0(pr9Var, 8.0f, 4.0f), ((hc2) uu5Var2.k(p6h.g)).i, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.o, uu5Var2, 1572912, 0, 131000);
                }
                break;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    r4h.b(ual.d0(i, uu5Var3), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var3, 0, 0, 262142);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                qw4.h(i, nal.K(1), (uu5) obj);
                break;
            case 4:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    sr9 sr9VarH0 = leg.H0(ttf.v(pr9Var, a18.b, 0.0f, 2), 8.0f, 0.0f, 2);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarH0);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(ci7.l0);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, wa9VarC);
                    tl8.P(akd.x, uu5Var4, scbVarM);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF0);
                    r4h.b(String.valueOf(i), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var4.k(sl8.a)).b.n, uu5Var4, 1572864, 3072, 122814);
                    uu5Var4.r(true);
                }
                break;
            case 5:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    r4h.b(ual.e0(R.string.needs_attention_season_short, new Object[]{Integer.valueOf(i)}, uu5Var5), leg.G0(pr9Var, 16.0f, 8.0f), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var5.k(sl8.a)).b.m, uu5Var5, 1572912, 0, 131004);
                }
                break;
            case 6:
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var6.b0();
                } else {
                    r4h.b(ual.d0(i, uu5Var6), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var6, 0, 0, 262142);
                }
                break;
            case 7:
                ((Integer) obj2).getClass();
                rqh.j(i, nal.K(1), (uu5) obj);
                break;
            default:
                ((Integer) obj2).getClass();
                rqh.j(i, nal.K(1), (uu5) obj);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ tk(int i, int i2, byte b) {
        this.q = b;
        this.t = i;
    }
}
