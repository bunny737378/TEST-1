package defpackage;

import android.content.res.Resources;
import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.feature.widget.MarkWatchedAction;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d9h implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ d9h(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                g9h.j((lke) obj4, (d17) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                h6e.w((ybh) obj4, (ml7) obj3, (uu5) obj, nal.K(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                h6e.x((ybh) obj4, (do7) obj3, (uu5) obj, nal.K(1));
                break;
            case 3:
                e4a e4aVar = (e4a) obj4;
                cz2 cz2Var = (cz2) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    Object objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new axe(e4aVar, (byte) 20);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarS = ayc.S(pr9Var, (gt5) objT);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarS);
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
            case 4:
                sbk sbkVar = (sbk) obj4;
                int i = ((m9) obj3).e;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    String quantityString = ((Resources) sbkVar.b.t).getQuantityString(R.plurals.achievement_unlock_more, i, Arrays.copyOf(new String[]{x7g.d(i)}, 1));
                    quantityString.getClass();
                    r4h.b(quantityString, leg.G0(pr9Var, 12.0f, 6.0f), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.n, uu5Var2, 1572912, 0, 131004);
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((bri) obj4).v((wqi) obj3, (uu5) obj, nal.K(1));
                break;
            case 6:
                wqi wqiVar = (wqi) obj4;
                l7k l7kVar = (l7k) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    a7e.p0(wqiVar.c, null, new s5h(l7kVar.b.d(-9191440634341228544L, -9173638170992967680L), new e6h(qt.D(13)), null, 124), 0, uu5Var3, 0, 10);
                }
                break;
            case 7:
                ((Integer) obj2).getClass();
                rqh.b((qti) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                qsh.b((snh) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                rqh.o((w2j) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                xuh.n((m7j) obj4, (cyf) obj3, (uu5) obj, nal.K(49));
                break;
            case 11:
                l7k l7kVar2 = (l7k) obj4;
                b8k b8kVar = (b8k) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    xuh.e(l7kVar2, new mid(MarkWatchedAction.class, dbg.h0((oe[]) Arrays.copyOf(new oe[]{new oe(MarkWatchedAction.a, b8kVar.a)}, 1))), uu5Var4, 8);
                }
                break;
            case 12:
                ((Integer) obj2).getClass();
                xuh.e((l7k) obj4, (mid) obj3, (uu5) obj, nal.K(9));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                a58 a58Var = (a58) obj4;
                k8k k8kVar = (k8k) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    a7e.p0(a58Var.d, null, xuh.A(k8kVar.d(-9191440634341228544L, -9173638170992967680L), 13, false), 0, uu5Var5, 0, 10);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                xuh.l((a8k) obj4, (l7k) obj3, (uu5) obj, nal.K(65));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ d9h(Object obj, Object obj2, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
