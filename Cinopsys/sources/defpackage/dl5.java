package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dl5 implements wt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ ws4 t;
    public final /* synthetic */ ArrayList u;
    public final /* synthetic */ float v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ e4a x;
    public final /* synthetic */ pzi y;

    public /* synthetic */ dl5(ws4 ws4Var, ArrayList arrayList, float f, gt5 gt5Var, t0g t0gVar, e4a e4aVar) {
        this.t = ws4Var;
        this.u = arrayList;
        this.v = f;
        this.w = gt5Var;
        this.y = t0gVar;
        this.x = e4aVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        uu5 uu5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        e4a e4aVar = this.x;
        pzi pziVar = this.y;
        ArrayList arrayList = this.u;
        ws4 ws4Var = this.t;
        switch (b) {
            case 0:
                ml5 ml5Var = (ml5) pziVar;
                int iIntValue = ((Integer) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var2.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    uu5Var2.b0();
                } else if (((jl5) e4aVar.getValue()).a) {
                    uu5Var2.i0(-1985103521);
                    sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var2, 0, 63);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                } else if (((jl5) e4aVar.getValue()).f != null && ((jl5) e4aVar.getValue()).b.isEmpty() && ((jl5) e4aVar.getValue()).c.isEmpty()) {
                    uu5Var2.i0(-1984716424);
                    String str = ((jl5) e4aVar.getValue()).f;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = str;
                    boolean zI = uu5Var2.i(ml5Var);
                    Object objT = uu5Var2.T();
                    if (zI || objT == jy1Var) {
                        objT = new ok5(ml5Var, (byte) 1);
                        uu5Var2.t0(objT);
                    }
                    dr4.b(0, 28, (et5) objT, uu5Var2, null, str2);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1984397868);
                    int iOrdinal = ((il5) ws4Var.get(iIntValue)).ordinal();
                    float f = this.v;
                    gt5 gt5Var = this.w;
                    if (iOrdinal == 0) {
                        uu5Var2.i0(490178243);
                        mx6 mx6Var = ((jl5) e4aVar.getValue()).b;
                        do7 do7Var = (do7) arrayList.get(iIntValue);
                        sx6 sx6Var = ((jl5) e4aVar.getValue()).d;
                        boolean zI2 = uu5Var2.i(ml5Var);
                        Object objT2 = uu5Var2.T();
                        if (zI2 || objT2 == jy1Var) {
                            objT2 = new cl5(ml5Var, (byte) 1);
                            uu5Var2.t0(objT2);
                        }
                        gt5 gt5Var2 = (gt5) objT2;
                        boolean zI3 = uu5Var2.i(ml5Var);
                        Object objT3 = uu5Var2.T();
                        if (zI3 || objT3 == jy1Var) {
                            objT3 = new cl5(ml5Var, (byte) 2);
                            uu5Var2.t0(objT3);
                        }
                        lt4.o(mx6Var, do7Var, f, sx6Var, gt5Var, gt5Var2, (gt5) objT3, null, uu5Var2, 0);
                        uu5Var2.r(false);
                    } else {
                        if (iOrdinal != 1) {
                            throw q8k.g(490176494, uu5Var2, false);
                        }
                        uu5Var2.i0(490198571);
                        mx6 mx6Var2 = ((jl5) e4aVar.getValue()).c;
                        do7 do7Var2 = (do7) arrayList.get(iIntValue);
                        sx6 sx6Var2 = ((jl5) e4aVar.getValue()).d;
                        boolean zI4 = uu5Var2.i(ml5Var);
                        Object objT4 = uu5Var2.T();
                        if (zI4 || objT4 == jy1Var) {
                            objT4 = new f6(ml5Var, (byte) 29);
                            uu5Var2.t0(objT4);
                        }
                        lt4.q(mx6Var2, do7Var2, f, sx6Var2, gt5Var, (ut5) objT4, null, uu5Var2, 0);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(false);
                }
                return woiVar;
            default:
                t0g t0gVar = (t0g) pziVar;
                int iIntValue3 = ((Integer) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= uu5Var3.e(iIntValue3) ? 32 : 16;
                }
                if (uu5Var3.Y(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    j0g j0gVar = (j0g) e4aVar.getValue();
                    i0g i0gVar = (i0g) ws4Var.get(iIntValue3);
                    do7 do7Var3 = (do7) arrayList.get(iIntValue3);
                    boolean zI5 = uu5Var3.i(t0gVar);
                    Object objT5 = uu5Var3.T();
                    if (zI5 || objT5 == jy1Var) {
                        uu5Var = uu5Var3;
                        kne kneVar = new kne(1, t0gVar, t0g.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/profile/social/SocialListAction;)V", 0, (byte) 12);
                        uu5Var.t0(kneVar);
                        objT5 = kneVar;
                    } else {
                        uu5Var = uu5Var3;
                    }
                    h6e.N(j0gVar, i0gVar, do7Var3, this.v, this.w, (gt5) ((fu5) objT5), uu5Var, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ dl5(ml5 ml5Var, ws4 ws4Var, ArrayList arrayList, float f, gt5 gt5Var, e4a e4aVar) {
        this.y = ml5Var;
        this.t = ws4Var;
        this.u = arrayList;
        this.v = f;
        this.w = gt5Var;
        this.x = e4aVar;
    }
}
