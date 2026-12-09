package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lm implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ lm(v2 v2Var, tdb tdbVar, tdb tdbVar2, int i, sr9 sr9Var, int i2) {
        this.q = (byte) 13;
        this.t = v2Var;
        this.w = tdbVar;
        this.x = tdbVar2;
        this.v = i;
        this.u = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        List list;
        List list2;
        List list3;
        byte b = this.q;
        int i = this.v;
        Object obj3 = this.w;
        Object obj4 = this.u;
        Object obj5 = this.t;
        woi woiVar = woi.a;
        Object obj6 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                pm.d((et5) obj5, (sr9) obj4, (v64) obj3, (cz2) obj6, (uu5) obj, nal.K(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                rpe.s((Map) obj3, (gt5) obj6, (et5) obj5, (sr9) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                k2g.n((lke) obj5, (String) obj4, (d17) obj3, (uub) obj6, (uu5) obj, nal.K(i | 1));
                break;
            case 3:
                p4 p4Var = (p4) obj4;
                m1d m1dVar = (m1d) obj3;
                Context context = (Context) obj6;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    p4Var.c(v76.R(obj5, new vf2(p4Var, m1dVar, context, this.v, null), uu5Var, 0).getValue(), uu5Var);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                yy1.h((mx6) obj5, (Integer) obj3, (gt5) obj6, (sr9) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 5:
                ((Integer) obj2).intValue();
                cz1.r((nu2) obj4, (et5) obj5, (gt5) obj3, (gt5) obj6, (uu5) obj, nal.K(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                ((cz2) obj6).f(this.t, this.u, this.w, (uu5) obj, nal.K(i) | 1);
                break;
            case 7:
                ((Integer) obj2).getClass();
                c44.a((x44) obj5, (gt5) obj3, (l8g) obj6, (sr9) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                cs4.r((et5) obj5, (ea6) obj3, (et5) obj6, (sr9) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                zr4.o((Integer) obj5, (Integer) obj4, (Double) obj3, (wv0) obj6, (uu5) obj, nal.K(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                aab.P((String) obj3, (Boolean) obj6, (et5) obj5, (sr9) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                n7b.v((snc) obj5, (qmc) obj3, (sr9) obj4, (List) obj6, (uu5) obj, nal.K(i | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                vbb.B((ltc) obj3, (et5) obj5, (ut5) obj6, (sr9) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                syd.i((v2) obj5, (tdb) obj3, (tdb) obj6, this.v, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 14:
                wt5 wt5Var = (wt5) obj3;
                String str = (String) obj6;
                Integer num = (Integer) obj;
                int iIntValue2 = num.intValue();
                ((gt5) obj5).j(new vvd(((Integer) obj2).intValue()));
                zfh zfhVar = (zfh) ((tdb) obj4).get(num);
                List list4 = mp4.q;
                if (zfhVar == null || (list = zfhVar.a) == null) {
                    list = list4;
                }
                if (zfhVar == null || (list2 = zfhVar.b) == null) {
                    list2 = list4;
                }
                if (zfhVar != null && (list3 = zfhVar.c) != null) {
                    list4 = list3;
                }
                wt5Var.n(list, list2, list4, lra.p(str, " - ", lt4.x(i, iIntValue2)));
                break;
            case 15:
                ((Integer) obj2).getClass();
                h7e.v((txf) obj3, (et5) obj5, (sr9) obj4, (cz2) obj6, (uu5) obj, nal.K(i | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                h9g.a((ff0) obj5, (t8g) obj3, (sr9) obj4, (cz2) obj6, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                vwg.a((ued) obj5, (sr9) obj4, (gt5) obj3, (gt5) obj6, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ lm(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.w = obj3;
        this.x = obj4;
        this.v = i;
    }

    public /* synthetic */ lm(nu2 nu2Var, et5 et5Var, gt5 gt5Var, gt5 gt5Var2, int i) {
        this.q = (byte) 5;
        this.u = nu2Var;
        this.t = et5Var;
        this.w = gt5Var;
        this.x = gt5Var2;
        this.v = i;
    }

    public /* synthetic */ lm(cz2 cz2Var, Object obj, Object obj2, Object obj3, int i) {
        this.q = (byte) 6;
        this.x = cz2Var;
        this.t = obj;
        this.u = obj2;
        this.w = obj3;
        this.v = i;
    }

    public /* synthetic */ lm(ltc ltcVar, et5 et5Var, ut5 ut5Var, sr9 sr9Var, int i) {
        this.q = (byte) 12;
        this.w = ltcVar;
        this.t = et5Var;
        this.x = ut5Var;
        this.u = sr9Var;
        this.v = i;
    }

    public /* synthetic */ lm(txf txfVar, et5 et5Var, sr9 sr9Var, cz2 cz2Var, int i) {
        this.q = (byte) 15;
        this.w = txfVar;
        this.t = et5Var;
        this.u = sr9Var;
        this.x = cz2Var;
        this.v = i;
    }

    public /* synthetic */ lm(Object obj, Object obj2, et5 et5Var, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.w = obj;
        this.x = obj2;
        this.t = et5Var;
        this.u = sr9Var;
        this.v = i;
    }

    public /* synthetic */ lm(Object obj, Object obj2, sr9 sr9Var, Object obj3, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.w = obj2;
        this.u = sr9Var;
        this.x = obj3;
        this.v = i;
    }

    public /* synthetic */ lm(Object obj, Object obj2, Object obj3, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.w = obj2;
        this.x = obj3;
        this.u = sr9Var;
        this.v = i;
    }
}
