package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ra1 implements ut5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ Object t;
    public final /* synthetic */ float u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ra1(ze zeVar, et5 et5Var, et5 et5Var2, et5 et5Var3, float f, e4a e4aVar, zz zzVar) {
        this.v = zeVar;
        this.t = et5Var;
        this.w = et5Var2;
        this.x = et5Var3;
        this.u = f;
        this.y = e4aVar;
        this.z = zzVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        Object obj4 = this.z;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.w;
        Object obj8 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hb1.c((nb1) obj8, (z71) obj7, (jb1) obj6, (kb9) obj5, this.u, (ck5) obj4, (et5) obj3, (uu5) obj, nal.K(196609));
                break;
            case 1:
                ze zeVar = (ze) obj8;
                et5 et5Var = (et5) obj3;
                et5 et5Var2 = (et5) obj7;
                et5 et5Var3 = (et5) obj6;
                e4a e4aVar = (e4a) obj5;
                zz zzVar = (zz) obj4;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                    float fT = zsk.t((((Number) zzVar.getValue()).floatValue() - 0.5f) / 0.5f, 0.0f, 1.0f);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = new rd(e4aVar, (byte) 23);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var4 = (et5) objT;
                    boolean zG = uu5Var.g(et5Var);
                    Object objT2 = uu5Var.T();
                    if (zG || objT2 == jy1Var) {
                        objT2 = new pa0(et5Var, e4aVar, (byte) 8);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var5 = (et5) objT2;
                    Object objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = new rd(e4aVar, (byte) 24);
                        uu5Var.t0(objT3);
                    }
                    sr9 sr9VarH = dtk.h(leg.F0(pr9.q, 8.0f));
                    float f = o62.a;
                    sr9VarH.getClass();
                    tl8.a(zeVar, zBooleanValue, fT, et5Var4, et5Var5, (et5) objT3, et5Var2, et5Var3, qt.J(sr9VarH, new d72(f, this.u)), uu5Var, 199680);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                lt4.q((mx6) obj8, (do7) obj7, this.u, (sx6) obj6, (gt5) obj5, (ut5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            default:
                ((Integer) obj2).getClass();
                yfa.b((mx6) obj8, (wh9) obj7, (do7) obj6, this.u, (gt5) obj5, (gt5) obj4, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ra1(nb1 nb1Var, z71 z71Var, jb1 jb1Var, kb9 kb9Var, float f, ck5 ck5Var, et5 et5Var, int i) {
        this.v = nb1Var;
        this.w = z71Var;
        this.x = jb1Var;
        this.y = kb9Var;
        this.u = f;
        this.z = ck5Var;
        this.t = et5Var;
    }

    public /* synthetic */ ra1(mx6 mx6Var, do7 do7Var, float f, sx6 sx6Var, gt5 gt5Var, ut5 ut5Var, sr9 sr9Var, int i) {
        this.v = mx6Var;
        this.w = do7Var;
        this.u = f;
        this.x = sx6Var;
        this.y = gt5Var;
        this.z = ut5Var;
        this.t = sr9Var;
    }

    public /* synthetic */ ra1(mx6 mx6Var, wh9 wh9Var, do7 do7Var, float f, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, int i) {
        this.v = mx6Var;
        this.w = wh9Var;
        this.x = do7Var;
        this.u = f;
        this.y = gt5Var;
        this.z = gt5Var2;
        this.t = gt5Var3;
    }
}
