package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zvf implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ zvf(z2a z2aVar, boolean z, go goVar, boolean z2, ck5 ck5Var, ck5 ck5Var2, boolean z3, sj5 sj5Var, boolean z4, ck5 ck5Var3, ck5 ck5Var4) {
        this.x = z2aVar;
        this.t = z;
        this.y = goVar;
        this.u = z2;
        this.z = ck5Var;
        this.A = ck5Var2;
        this.v = z3;
        this.B = sj5Var;
        this.w = z4;
        this.C = ck5Var3;
        this.D = ck5Var4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        final ck5 ck5Var;
        boolean z;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.D;
        Object obj4 = this.C;
        Object obj5 = this.B;
        Object obj6 = this.A;
        Object obj7 = this.z;
        Object obj8 = this.y;
        Object obj9 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                h6e.F(this.t, (String) obj9, (String) obj8, this.u, this.v, this.w, (et5) obj7, (et5) obj6, (et5) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(819462145));
                return woiVar;
            default:
                final z2a z2aVar = (z2a) obj9;
                go goVar = (go) obj8;
                ck5 ck5Var2 = (ck5) obj7;
                final ck5 ck5Var3 = (ck5) obj6;
                sj5 sj5Var = (sj5) obj5;
                final ck5 ck5Var4 = (ck5) obj4;
                final ck5 ck5Var5 = (ck5) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                    return woiVar;
                }
                uu5Var.i0(1866274136);
                int i = z2aVar.b;
                final int i2 = 0;
                while (true) {
                    sr9 sr9VarD = pr9.q;
                    boolean z2 = this.v;
                    boolean z3 = this.w;
                    if (i2 >= i) {
                        woi woiVar2 = woiVar;
                        ck5 ck5Var6 = ck5Var2;
                        ck5 ck5Var7 = ck5Var4;
                        ck5 ck5Var8 = ck5Var3;
                        ck5 ck5Var9 = ck5Var5;
                        uu5Var.r(false);
                        if (!this.t) {
                            uu5Var.i0(2024928041);
                            uu5Var.r(false);
                            return woiVar2;
                        }
                        uu5Var.i0(2022552449);
                        oah.a(v76.w(ttf.p(f81.m(sr9VarD, hh7.t), 256.0f), 0L, khd.a), 0.26953125f, ul8.N(-1385767514, new ol1(ck5Var9, ck5Var7, goVar, z2, sj5Var, z3, ck5Var8, ck5Var6), uu5Var), uu5Var, 384);
                        uu5Var.r(false);
                        return woiVar2;
                    }
                    boolean z4 = goVar.q.q;
                    final boolean z5 = this.u;
                    int iC = (!z4 || z5) ? z2aVar.c(i2) : z2aVar.c(i2) % 12;
                    boolean zE = uu5Var.e(i2);
                    woi woiVar3 = woiVar;
                    Object objT = uu5Var.T();
                    int i3 = i;
                    jy1 jy1Var = a13.a;
                    if (zE || objT == jy1Var) {
                        objT = new r0f(i2, (byte) 4);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarK = a8e.b(sr9VarD, false, (gt5) objT).K(i2 == 0 ? d77.d(sr9VarD, ck5Var2) : sr9VarD);
                    if (i2 == z2aVar.b - 1) {
                        sr9VarD = d77.d(sr9VarD, ck5Var3);
                    }
                    sr9 sr9VarK2 = sr9VarK.K(sr9VarD);
                    boolean zE2 = uu5Var.e(i2) | uu5Var.i(goVar) | uu5Var.h(z5) | uu5Var.i(z2aVar);
                    Object objT2 = uu5Var.T();
                    if (zE2 || objT2 == jy1Var) {
                        ck5Var = ck5Var2;
                        final go goVar2 = goVar;
                        z = z3;
                        gt5 gt5Var = new gt5() { // from class: jah
                            @Override // defpackage.gt5
                            public final Object j(Object obj10) {
                                vj5 vj5Var = (vj5) obj10;
                                int i4 = i2;
                                go goVar3 = goVar2;
                                boolean z6 = z5;
                                if (i4 == 0) {
                                    vj5Var.a((!goVar3.q.q || z6) ? ck5Var3 : ck5Var4);
                                }
                                if (i4 == z2aVar.b - 1) {
                                    vj5Var.b((!goVar3.q.q || z6) ? ck5Var : ck5Var5);
                                }
                                return woi.a;
                            }
                        };
                        goVar = goVar2;
                        uu5Var.t0(gt5Var);
                        objT2 = gt5Var;
                    } else {
                        ck5Var = ck5Var2;
                        z = z3;
                    }
                    go goVar3 = goVar;
                    oah.d(f81.g(sr9VarK2, (gt5) objT2), goVar3, iC, z2, sj5Var, z, uu5Var, 0);
                    goVar = goVar3;
                    i2++;
                    i = i3;
                    ck5Var3 = ck5Var3;
                    ck5Var2 = ck5Var;
                    woiVar = woiVar3;
                    ck5Var5 = ck5Var5;
                    ck5Var4 = ck5Var4;
                }
                break;
        }
    }

    public /* synthetic */ zvf(boolean z, String str, String str2, boolean z2, boolean z3, boolean z4, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, sr9 sr9Var, int i) {
        this.t = z;
        this.x = str;
        this.y = str2;
        this.u = z2;
        this.v = z3;
        this.w = z4;
        this.z = et5Var;
        this.A = et5Var2;
        this.B = et5Var3;
        this.C = et5Var4;
        this.D = sr9Var;
    }
}
