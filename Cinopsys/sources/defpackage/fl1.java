package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fl1 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ fl1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
        this.z = obj7;
        this.A = obj8;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.w;
        Object obj8 = this.v;
        Object obj9 = this.u;
        Object obj10 = this.t;
        switch (b) {
            case 0:
                b1d b1dVar = (b1d) obj9;
                l1d l1dVar = (l1d) obj8;
                o1d o1dVar = (o1d) obj7;
                ew ewVar = (ew) obj6;
                ew ewVar2 = (ew) obj5;
                ghd ghdVar = (ghd) obj4;
                xo1 xo1Var = (xo1) obj3;
                ph4 ph4Var = (ph4) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                ((il1) obj10).getClass();
                if (!b1dVar.j()) {
                    if (fFloatValue < 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    float fMin = Math.min((float) Math.ceil(fFloatValue), (float) Math.ceil(b1dVar.e() / 2.0f));
                    if (fMin < 0.0f) {
                        fMin = 0.0f;
                    }
                    boolean z = 2.0f * fMin > b1dVar.e();
                    if (l1dVar.q != fMin) {
                        ewVar.l();
                        ew.d(ewVar, ghdVar);
                        if (!z) {
                            ewVar2.l();
                            ew.d(ewVar2, new ghd(ghdVar.a + fMin, ghdVar.b + fMin, ghdVar.c - fMin, ghdVar.d - fMin, u6e.m0(fMin, ghdVar.e), u6e.m0(fMin, ghdVar.f), u6e.m0(fMin, ghdVar.g), u6e.m0(fMin, ghdVar.h)));
                            ewVar.k(ewVar, ewVar2, 0);
                        }
                        o1dVar.q = ewVar;
                        l1dVar.q = fMin;
                    }
                    Object obj11 = o1dVar.q;
                    obj11.getClass();
                    ph4.z0(ph4Var, (ew) obj11, xo1Var, 0.0f, null, 0, 60);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                tq3.a((Long) obj10, (gt5) obj9, (vv1) obj8, (u47) obj7, (lr3) obj6, (er3) obj5, (cr3) obj4, (ck5) obj3, (uu5) obj, nal.K(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                kr3.a((et5) obj10, (cz2) obj9, (sr9) obj8, (cz2) obj7, (fje) obj6, (cr3) obj5, (v64) obj4, (cz2) obj3, (uu5) obj, nal.K(100666423));
                break;
            case 3:
                ((Integer) obj2).getClass();
                jz1.k((lhe) obj10, (et5) obj9, (et5) obj8, (et5) obj7, (et5) obj6, (et5) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(12582913));
                break;
            case 4:
                ((Integer) obj2).getClass();
                gq4.o((et5) obj10, (gt5) obj9, (gt5) obj8, (wt5) obj7, (vt5) obj6, (xt5) obj5, (gt5) obj4, (zs5) obj3, (uu5) obj, nal.K(1));
                break;
            case 5:
                yz yzVar = (yz) obj10;
                ea6 ea6Var = (ea6) obj9;
                em1 em1Var = (em1) obj8;
                List list = (List) obj7;
                yz yzVar2 = (yz) obj6;
                e4a e4aVar = (e4a) obj5;
                e4a e4aVar2 = (e4a) obj4;
                e4a e4aVar3 = (e4a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    boolean zI = uu5Var.i(yzVar);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (zI || objT == jy1Var) {
                        objT = new gb0(yzVar, (byte) 7);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarZ = ick.Z(sr9VarD, (gt5) objT);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarZ);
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
                    yn1 yn1Var = yn1.a;
                    qt.a(v76.w(n86.l(yn1Var.b(pr9Var), ea6Var, 0.0f, uu5Var), ((pl8) uu5Var.k(sl8.a)).a.H, qt.e), null, ul8.N(564775157, new nb(list, yzVar2, (byte) 28), uu5Var), uu5Var, 3072, 6);
                    sm1 sm1Var = (sm1) e4aVar.getValue();
                    Object objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new j15(e4aVar2, e4aVar, (byte) 2);
                        uu5Var.t0(objT2);
                    }
                    gt5 gt5Var = (gt5) objT2;
                    Object objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = new j15(e4aVar2, e4aVar3, (byte) 3);
                        uu5Var.t0(objT3);
                    }
                    dm1.a(sm1Var, gt5Var, em1Var, ea6Var, null, null, false, (gt5) objT3, null, (sh9) e4aVar3.getValue(), null, null, null, null, null, null, 0.0f, yn1Var.a(pr9Var, xe8.B), uu5Var, 12586416, 1572864, 64880);
                    uu5Var.r(true);
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                vbb.q((et5) obj10, (ut5) obj9, (ut5) obj8, (gt5) obj7, (gt5) obj6, (igb) obj5, (qnc) obj4, (fj3) obj3, (uu5) obj, nal.K(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                vbb.p((bgb) obj10, (do7) obj9, (ea6) obj8, (gt5) obj7, (gt5) obj6, (gt5) obj5, (gt5) obj4, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                vbb.s((teb) obj10, (String) obj9, (String) obj8, (String) obj7, (String) obj6, (Integer) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            default:
                ((Integer) obj2).getClass();
                vbb.N((dwg) obj10, (ut5) obj9, (ut5) obj8, (gt5) obj7, (ut5) obj6, (gt5) obj5, (ooe) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ fl1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
        this.z = obj7;
        this.A = obj8;
    }
}
