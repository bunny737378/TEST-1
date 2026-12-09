package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qf1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ qf1(nx4 nx4Var, boolean z, tdb tdbVar, tdb tdbVar2, gt5 gt5Var, int i, gt5 gt5Var2) {
        this.q = (byte) 10;
        this.t = nx4Var;
        this.v = z;
        this.w = tdbVar;
        this.y = tdbVar2;
        this.u = gt5Var;
        this.x = i;
        this.z = gt5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        et5 et5Var;
        byte b = this.q;
        int i = this.x;
        woi woiVar = woi.a;
        Object obj3 = this.z;
        Object obj4 = this.u;
        Object obj5 = this.y;
        Object obj6 = this.w;
        Object obj7 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                u6e.d((jqh) obj7, (cz2) obj6, (lqh) obj4, (sr9) obj3, this.v, (cz2) obj5, (uu5) obj, nal.K(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                u6e.v((jqh) obj7, (lqh) obj4, (hc3) obj5, this.v, (e4a) obj3, (cz2) obj6, (uu5) obj, nal.K(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                u6e.i((String) obj7, (String) obj6, (et5) obj5, this.v, (sr9) obj3, (String) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ca3.c((String) obj7, this.v, (y93) obj6, (sr9) obj3, (vt5) obj5, (et5) obj4, (uu5) obj, nal.K(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                gq4.y((zwh) obj7, this.v, (Double) obj6, (et5) obj5, (ut5) obj4, (gt5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ick.r((et5) obj7, (sr9) obj3, this.v, (fje) obj5, (yr6) obj4, (cz2) obj6, (uu5) obj, nal.K(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                n7b.e((String) obj7, (ev6) obj6, (String) obj5, this.v, (eu0) obj4, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                lyb.b((List) obj7, (ut5) obj6, (ut5) obj5, (sr9) obj3, (gt5) obj4, this.v, (uu5) obj, nal.K(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                q7b.n((Double) obj7, (Double) obj6, this.v, (String) obj5, (wv0) obj4, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                fcb.o((xtc) obj7, (wv0) obj6, this.x, this.v, (gt5) obj5, (sr9) obj3, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 10:
                nx4 nx4Var = (nx4) obj7;
                int i2 = nx4Var.a;
                tdb tdbVar = (tdb) obj6;
                tdb tdbVar2 = (tdb) obj5;
                gt5 gt5Var = (gt5) obj4;
                gt5 gt5Var2 = (gt5) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    Integer num = (Integer) tdbVar.get(Integer.valueOf(i2));
                    int iIntValue2 = num != null ? num.intValue() : 0;
                    Double d = (Double) tdbVar2.get(Integer.valueOf(i2));
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.e(i);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (zG || objT == jy1Var) {
                        objT = new pf(gt5Var, i, (byte) 16);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    boolean zG2 = uu5Var.g(gt5Var) | uu5Var.i(nx4Var);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new qxd(gt5Var, nx4Var, (byte) 0);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var3 = (et5) objT2;
                    boolean zG3 = uu5Var.g(gt5Var) | uu5Var.i(nx4Var);
                    Object objT3 = uu5Var.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new qxd(gt5Var, nx4Var, (byte) 1);
                        uu5Var.t0(objT3);
                    }
                    et5 et5Var4 = (et5) objT3;
                    if (gt5Var2 == null) {
                        uu5Var.i0(1653271480);
                        uu5Var.r(false);
                        et5Var = null;
                    } else {
                        uu5Var.i0(1653271481);
                        boolean zG4 = uu5Var.g(gt5Var2) | uu5Var.i(nx4Var);
                        Object objT4 = uu5Var.T();
                        if (zG4 || objT4 == jy1Var) {
                            objT4 = new qxd(gt5Var2, nx4Var, (byte) 2);
                            uu5Var.t0(objT4);
                        }
                        et5Var = (et5) objT4;
                        uu5Var.r(false);
                    }
                    syd.b(nx4Var, this.v, iIntValue2, d, et5Var2, et5Var3, et5Var4, et5Var, uu5Var, 0);
                }
                break;
            case 11:
                ((Integer) obj2).getClass();
                z6e.g(this.v, (List) obj7, (t8g) obj6, (k9g) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                z6e.B((ecb) obj7, this.v, (t8g) obj6, (k9g) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ qf1(et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, yr6 yr6Var, cz2 cz2Var, int i) {
        this.q = (byte) 5;
        this.t = et5Var;
        this.z = sr9Var;
        this.v = z;
        this.y = fjeVar;
        this.u = yr6Var;
        this.w = cz2Var;
        this.x = i;
    }

    public /* synthetic */ qf1(xtc xtcVar, wv0 wv0Var, int i, boolean z, gt5 gt5Var, sr9 sr9Var, sr9 sr9Var2, int i2) {
        this.q = (byte) 9;
        this.t = xtcVar;
        this.w = wv0Var;
        this.x = i;
        this.v = z;
        this.y = gt5Var;
        this.z = sr9Var;
        this.u = sr9Var2;
    }

    public /* synthetic */ qf1(jqh jqhVar, cz2 cz2Var, lqh lqhVar, sr9 sr9Var, boolean z, cz2 cz2Var2, int i) {
        this.q = (byte) 0;
        this.t = jqhVar;
        this.w = cz2Var;
        this.u = lqhVar;
        this.z = sr9Var;
        this.v = z;
        this.y = cz2Var2;
        this.x = i;
    }

    public /* synthetic */ qf1(jqh jqhVar, lqh lqhVar, hc3 hc3Var, boolean z, e4a e4aVar, cz2 cz2Var, int i) {
        this.q = (byte) 1;
        this.t = jqhVar;
        this.u = lqhVar;
        this.y = hc3Var;
        this.v = z;
        this.z = e4aVar;
        this.w = cz2Var;
        this.x = i;
    }

    public /* synthetic */ qf1(Double d, Double d2, boolean z, String str, wv0 wv0Var, sr9 sr9Var, int i) {
        this.q = (byte) 8;
        this.t = d;
        this.w = d2;
        this.v = z;
        this.y = str;
        this.u = wv0Var;
        this.z = sr9Var;
        this.x = i;
    }

    public /* synthetic */ qf1(Object obj, boolean z, Object obj2, Object obj3, qt5 qt5Var, Object obj4, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.v = z;
        this.w = obj2;
        this.y = obj3;
        this.u = qt5Var;
        this.z = obj4;
        this.x = i;
    }

    public /* synthetic */ qf1(String str, ev6 ev6Var, String str2, boolean z, eu0 eu0Var, sr9 sr9Var, int i) {
        this.q = (byte) 6;
        this.t = str;
        this.w = ev6Var;
        this.y = str2;
        this.v = z;
        this.u = eu0Var;
        this.z = sr9Var;
        this.x = i;
    }

    public /* synthetic */ qf1(String str, String str2, et5 et5Var, boolean z, sr9 sr9Var, String str3, int i) {
        this.q = (byte) 2;
        this.t = str;
        this.w = str2;
        this.y = et5Var;
        this.v = z;
        this.z = sr9Var;
        this.u = str3;
        this.x = i;
    }

    public /* synthetic */ qf1(String str, boolean z, y93 y93Var, sr9 sr9Var, vt5 vt5Var, et5 et5Var, int i) {
        this.q = (byte) 3;
        this.t = str;
        this.v = z;
        this.w = y93Var;
        this.z = sr9Var;
        this.y = vt5Var;
        this.u = et5Var;
        this.x = i;
    }

    public /* synthetic */ qf1(List list, ut5 ut5Var, ut5 ut5Var2, sr9 sr9Var, gt5 gt5Var, boolean z, int i) {
        this.q = (byte) 7;
        this.t = list;
        this.w = ut5Var;
        this.y = ut5Var2;
        this.z = sr9Var;
        this.u = gt5Var;
        this.v = z;
        this.x = i;
    }

    public /* synthetic */ qf1(boolean z, List list, t8g t8gVar, k9g k9gVar, et5 et5Var, sr9 sr9Var, int i) {
        this.q = (byte) 11;
        this.v = z;
        this.t = list;
        this.w = t8gVar;
        this.y = k9gVar;
        this.u = et5Var;
        this.z = sr9Var;
        this.x = i;
    }
}
