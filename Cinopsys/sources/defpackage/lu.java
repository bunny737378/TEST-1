package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lu implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ lu(int i, t8g t8gVar, sr9 sr9Var, et5 et5Var, int i2) {
        this.q = (byte) 25;
        this.u = i;
        this.w = t8gVar;
        this.t = sr9Var;
        this.v = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.u;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        Object obj4 = this.v;
        Object obj5 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                h8e.h((et5) obj4, (v64) obj5, (cz2) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                k2g.m((cna) obj4, (um) obj5, (cz2) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                wpa.b((gt5) obj4, (sr9) obj5, (mh) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                u6e.l((String) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                d81.b((qb1) obj4, (qq7) obj5, (sbk) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                o7g.x((sr9) obj4, (zk4) obj5, (cz2) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                sq2.b(nal.K(i | 1), (et5) obj4, (et5) obj5, (uu5) obj, (sr9) obj3);
                break;
            case 7:
                ((Integer) obj2).getClass();
                ca3.a((y93) obj4, (sr9) obj5, (cz2) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                us3.f((sr9) obj4, this.u, (gt5) obj5, (cr3) obj3, (uu5) obj, nal.K(7));
                break;
            case 9:
                ((Integer) obj2).intValue();
                oy3.c((f0h) obj5, (qzg) obj3, (et5) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                sy1.c((String) obj4, (gt5) obj5, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                cs4.k((w35) obj4, this.u, (sr9) obj5, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                zr4.q((String) obj4, (ArrayList) obj5, this.u, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                cz2 cz2Var = (cz2) obj3;
                ued uedVar = (ued) obj4;
                List list = (List) obj5;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    cz2Var.n(uedVar, list.get(i), uu5Var, 0);
                }
                break;
            case 14:
                ((Integer) obj2).getClass();
                m26.a((ea6) obj4, (yqd) obj5, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                a18.b((et5) obj4, (ea6) obj5, (cz2) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                wj7.i((ued) obj4, (String) obj5, (gv2) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 17:
                ((Integer) obj2).intValue();
                vbb.W((b5g) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                h9c.J((w48) obj4, (gt5) obj5, (gt5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                h9c.m((List) obj4, this.u, (gt5) obj5, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                hyc.e((p7i) obj4, (iyc) obj5, this.u, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                n7b.D(nal.K(i | 1), (cz2) obj3, (uu5) obj, (sr9) obj4, (String) obj5);
                break;
            case 22:
                ((Integer) obj2).getClass();
                n7b.E((jpd) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 23:
                Integer num = (Integer) obj;
                num.intValue();
                ((gt5) obj4).j(new vvd(((Integer) obj2).intValue()));
                ((vt5) obj5).g((String) obj3, Integer.valueOf(i), num);
                break;
            case 24:
                ((Integer) obj2).intValue();
                a7e.b((i4) obj4, (wv0) obj5, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                d8g.f(this.u, (t8g) obj5, (sr9) obj3, (et5) obj4, (uu5) obj, nal.K(385));
                break;
            case 26:
                ((Integer) obj2).getClass();
                a7e.J((mgb) obj4, (l8g) obj5, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 27:
                ((Integer) obj2).getClass();
                oah.j((rah) obj4, (sr9) obj5, (aah) obj3, this.u, (uu5) obj, nal.K(1));
                break;
            default:
                ((Integer) obj2).getClass();
                rqh.l(this.u, (xhi) obj5, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ lu(byte b, int i, int i2, Object obj, Object obj2, Object obj3) {
        this.q = b;
        this.v = obj;
        this.u = i;
        this.w = obj2;
        this.t = obj3;
    }

    public /* synthetic */ lu(int i, xhi xhiVar, et5 et5Var, et5 et5Var2, int i2) {
        this.q = (byte) 28;
        this.u = i;
        this.w = xhiVar;
        this.v = et5Var;
        this.t = et5Var2;
    }

    public /* synthetic */ lu(cz2 cz2Var, ued uedVar, List list, int i) {
        this.q = (byte) 13;
        this.t = cz2Var;
        this.v = uedVar;
        this.w = list;
        this.u = i;
    }

    public /* synthetic */ lu(f0h f0hVar, qzg qzgVar, et5 et5Var, int i) {
        this.q = (byte) 9;
        this.w = f0hVar;
        this.t = qzgVar;
        this.v = et5Var;
        this.u = i;
    }

    public /* synthetic */ lu(rah rahVar, sr9 sr9Var, aah aahVar, int i, int i2) {
        this.q = (byte) 27;
        this.v = rahVar;
        this.w = sr9Var;
        this.t = aahVar;
        this.u = i;
    }

    public /* synthetic */ lu(Object obj, et5 et5Var, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.w = obj;
        this.v = et5Var;
        this.t = sr9Var;
        this.u = i;
    }

    public /* synthetic */ lu(Object obj, Serializable serializable, int i, Object obj2, int i2, byte b) {
        this.q = b;
        this.v = obj;
        this.w = serializable;
        this.u = i;
        this.t = obj2;
    }

    public /* synthetic */ lu(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.t = obj3;
        this.u = i;
    }
}
