package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ms3 implements ut5 {
    public final /* synthetic */ byte q = 3;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ms3(mx6 mx6Var, mx6 mx6Var2, boolean z, boolean z2, t8g t8gVar, l8g l8gVar, sr9 sr9Var, int i) {
        this.w = mx6Var;
        this.x = mx6Var2;
        this.t = z;
        this.u = z2;
        this.v = t8gVar;
        this.z = l8gVar;
        this.y = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.y;
        Object obj4 = this.z;
        Object obj5 = this.v;
        Object obj6 = this.x;
        Object obj7 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                us3.m((String) obj7, (sr9) obj3, this.t, this.u, (et5) obj5, (String) obj6, (cr3) obj4, (uu5) obj, nal.K(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                yy1.q(this.t, (id9) obj7, this.u, (mf9) obj6, (t07) obj3, (gt5) obj4, (et5) obj5, (uu5) obj, nal.K(1572865));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ick.m((mx6) obj6, (String) obj7, this.t, (mx6) obj3, this.u, (gt5) obj4, (et5) obj5, (uu5) obj, nal.K(1572865));
                break;
            case 3:
                d18 d18Var = (d18) obj7;
                et5 et5Var = (et5) obj5;
                e28 e28Var = (e28) obj6;
                ut5 ut5Var = (ut5) obj3;
                et5 et5Var2 = (et5) obj4;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    boolean z = d18Var.S;
                    boolean z2 = d18Var.T;
                    int i = d18Var.U;
                    int i2 = d18Var.V;
                    boolean z3 = d18Var.X;
                    boolean z4 = d18Var.W;
                    sr9 sr9VarH0 = leg.H0(pr9.q, 12.0f, 0.0f, 2);
                    boolean zI = uu5Var.i(e28Var) | uu5Var.g(d18Var) | uu5Var.g(ut5Var);
                    Object objT = uu5Var.T();
                    if (zI || objT == a13.a) {
                        objT = new u01((Object) e28Var, (Object) d18Var, (Object) ut5Var, (byte) 25);
                        uu5Var.t0(objT);
                    }
                    uh7.l(z, z2, i, i2, this.t, this.u, z3, z4, et5Var, (et5) objT, et5Var2, sr9VarH0, uu5Var, 0);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                p7b.f(this.t, this.u, (wt7) obj7, (i1g) obj6, (gt5) obj3, (et5) obj5, (et5) obj4, (uu5) obj, nal.K(1572865));
                break;
            case 5:
                ((Integer) obj2).getClass();
                q7b.a((uc) obj6, (Integer) obj5, this.t, (String) obj7, this.u, (gt5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                syd.c(this.t, (Integer) obj7, this.u, (Integer) obj6, (v2) obj3, (nk8) obj5, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                a7e.u((oi4) obj7, this.t, this.u, (gt5) obj6, (et5) obj5, (et5) obj3, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            default:
                ((Integer) obj2).getClass();
                s6e.s((mx6) obj7, (mx6) obj6, this.t, this.u, (t8g) obj5, (l8g) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ms3(oi4 oi4Var, boolean z, boolean z2, gt5 gt5Var, et5 et5Var, et5 et5Var2, et5 et5Var3, int i) {
        this.w = oi4Var;
        this.t = z;
        this.u = z2;
        this.x = gt5Var;
        this.v = et5Var;
        this.y = et5Var2;
        this.z = et5Var3;
    }

    public /* synthetic */ ms3(uc ucVar, Integer num, boolean z, String str, boolean z2, gt5 gt5Var, sr9 sr9Var, int i) {
        this.x = ucVar;
        this.v = num;
        this.t = z;
        this.w = str;
        this.u = z2;
        this.z = gt5Var;
        this.y = sr9Var;
    }

    public /* synthetic */ ms3(mx6 mx6Var, String str, boolean z, mx6 mx6Var2, boolean z2, gt5 gt5Var, et5 et5Var, int i) {
        this.x = mx6Var;
        this.w = str;
        this.t = z;
        this.y = mx6Var2;
        this.u = z2;
        this.z = gt5Var;
        this.v = et5Var;
    }

    public /* synthetic */ ms3(d18 d18Var, boolean z, boolean z2, et5 et5Var, e28 e28Var, ut5 ut5Var, et5 et5Var2) {
        this.w = d18Var;
        this.t = z;
        this.u = z2;
        this.v = et5Var;
        this.x = e28Var;
        this.y = ut5Var;
        this.z = et5Var2;
    }

    public /* synthetic */ ms3(String str, sr9 sr9Var, boolean z, boolean z2, et5 et5Var, String str2, cr3 cr3Var, int i) {
        this.w = str;
        this.y = sr9Var;
        this.t = z;
        this.u = z2;
        this.v = et5Var;
        this.x = str2;
        this.z = cr3Var;
    }

    public /* synthetic */ ms3(boolean z, id9 id9Var, boolean z2, mf9 mf9Var, t07 t07Var, gt5 gt5Var, et5 et5Var, int i) {
        this.t = z;
        this.w = id9Var;
        this.u = z2;
        this.x = mf9Var;
        this.y = t07Var;
        this.z = gt5Var;
        this.v = et5Var;
    }

    public /* synthetic */ ms3(boolean z, Integer num, boolean z2, Integer num2, v2 v2Var, nk8 nk8Var, gt5 gt5Var, int i) {
        this.t = z;
        this.w = num;
        this.u = z2;
        this.x = num2;
        this.y = v2Var;
        this.v = nk8Var;
        this.z = gt5Var;
    }

    public /* synthetic */ ms3(boolean z, boolean z2, wt7 wt7Var, i1g i1gVar, gt5 gt5Var, et5 et5Var, et5 et5Var2, int i) {
        this.t = z;
        this.u = z2;
        this.w = wt7Var;
        this.x = i1gVar;
        this.y = gt5Var;
        this.v = et5Var;
        this.z = et5Var2;
    }
}
