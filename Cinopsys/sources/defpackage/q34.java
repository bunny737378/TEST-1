package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q34 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ do7 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ q34(x44 x44Var, gt5 gt5Var, l8g l8gVar, do7 do7Var, ea6 ea6Var, s7g s7gVar, float f, et5 et5Var, int i) {
        this.w = x44Var;
        this.v = gt5Var;
        this.x = l8gVar;
        this.t = do7Var;
        this.y = ea6Var;
        this.z = s7gVar;
        this.u = f;
        this.A = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.z;
        Object obj5 = this.v;
        Object obj6 = this.A;
        Object obj7 = this.w;
        Object obj8 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                c44.h((x44) obj7, (gt5) obj5, (l8g) obj3, this.t, (ea6) obj8, (s7g) obj4, this.u, (et5) obj6, (uu5) obj, nal.K(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                lt4.o((mx6) obj7, this.t, this.u, (sx6) obj3, (gt5) obj5, (gt5) obj8, (gt5) obj4, (sr9) obj6, (uu5) obj, nal.K(1));
                break;
            default:
                ea6 ea6Var = (ea6) obj8;
                ej9 ej9Var = (ej9) obj7;
                et5 et5Var = (et5) obj6;
                li9 li9Var = (li9) obj5;
                s7g s7gVar = (s7g) obj4;
                hc3 hc3Var = (hc3) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    sr9 sr9VarB = d26.B(ttf.d(pr9.q, 1.0f), ea6Var, 0.0f, 6);
                    s1b s1bVarM = leg.M(0.0f, this.u, 0.0f, 32.0f, 5);
                    boolean zG = uu5Var.g(ej9Var) | uu5Var.g(et5Var) | uu5Var.g(li9Var) | uu5Var.g(s7gVar);
                    do7 do7Var = this.t;
                    boolean zG2 = zG | uu5Var.g(do7Var) | uu5Var.i(hc3Var);
                    Object objT = uu5Var.T();
                    if (zG2 || objT == a13.a) {
                        t9 t9Var = new t9((Object) ej9Var, (Object) et5Var, (Object) li9Var, (Object) s7gVar, (Object) do7Var, (Object) hc3Var, (byte) 10);
                        uu5Var.t0(t9Var);
                        objT = t9Var;
                    }
                    gk7.b(sr9VarB, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT, uu5Var, 0, 0, 1016);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ q34(ea6 ea6Var, float f, do7 do7Var, ej9 ej9Var, et5 et5Var, li9 li9Var, s7g s7gVar, hc3 hc3Var) {
        this.y = ea6Var;
        this.u = f;
        this.t = do7Var;
        this.w = ej9Var;
        this.A = et5Var;
        this.v = li9Var;
        this.z = s7gVar;
        this.x = hc3Var;
    }

    public /* synthetic */ q34(mx6 mx6Var, do7 do7Var, float f, sx6 sx6Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, sr9 sr9Var, int i) {
        this.w = mx6Var;
        this.t = do7Var;
        this.u = f;
        this.x = sx6Var;
        this.v = gt5Var;
        this.y = gt5Var2;
        this.z = gt5Var3;
        this.A = sr9Var;
    }
}
