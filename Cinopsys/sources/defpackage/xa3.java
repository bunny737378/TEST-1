package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xa3 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 3;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ xa3(oh1 oh1Var, boolean z, Set set, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, int i) {
        this.w = oh1Var;
        this.t = z;
        this.x = set;
        this.u = gt5Var;
        this.y = gt5Var2;
        this.z = gt5Var3;
        this.A = et5Var;
        this.B = et5Var2;
        this.C = et5Var3;
        this.D = et5Var4;
        this.v = i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0173  */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean z;
        byte b = this.q;
        int i = this.v;
        woi woiVar = woi.a;
        Object obj3 = this.D;
        Object obj4 = this.C;
        Object obj5 = this.B;
        Object obj6 = this.A;
        Object obj7 = this.z;
        Object obj8 = this.y;
        Object obj9 = this.x;
        Object obj10 = this.w;
        switch (b) {
            case 0:
                z2h z2hVar = (z2h) obj10;
                eq7 eq7Var = (eq7) obj9;
                c9k c9kVar = (c9k) obj8;
                hc3 hc3Var = (hc3) obj7;
                c4h c4hVar = (c4h) obj6;
                ana anaVar = (ana) obj5;
                w04 w04Var = (w04) obj4;
                io1 io1Var = (io1) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    eb3 eb3Var = new eb3(eq7Var, z2hVar, c9kVar, hc3Var, this.u, c4hVar, anaVar, w04Var, io1Var, this.v);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, eb3Var);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    uu5Var.r(true);
                    c76 c76VarB = eq7Var.b();
                    c76 c76Var = c76.q;
                    boolean z2 = this.t;
                    if (c76VarB != c76Var && eq7Var.d() != null) {
                        dh7 dh7VarD = eq7Var.d();
                        dh7VarD.getClass();
                        z = dh7VarD.w() && z2;
                    }
                    yy1.A(z2hVar, z, uu5Var, 8);
                    if (eq7Var.b() == c76.u && z2) {
                        uu5Var.i0(-713478774);
                        yy1.C(z2hVar, uu5Var, 8);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-713401894);
                        uu5Var.r(false);
                    }
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                aab.v((t3c) obj10, (th9) obj9, this.t, (et5) obj8, this.u, (et5) obj7, (et5) obj6, (sr9) obj5, this.v, (et5) obj4, (cz2) obj3, (uu5) obj, nal.K(12582913));
                break;
            case 2:
                ((Integer) obj2).getClass();
                uuf.c((sr9) obj10, (hqc) obj9, this.t, this.u, (et5) obj8, (c3a) obj7, (c3a) obj6, (cz2) obj5, (cz2) obj4, (cz2) obj3, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                mhg.k((oh1) obj10, this.t, (Set) obj9, this.u, (gt5) obj8, (gt5) obj7, (et5) obj6, (et5) obj5, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ xa3(sr9 sr9Var, hqc hqcVar, boolean z, gt5 gt5Var, et5 et5Var, c3a c3aVar, c3a c3aVar2, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, int i) {
        this.w = sr9Var;
        this.x = hqcVar;
        this.t = z;
        this.u = gt5Var;
        this.y = et5Var;
        this.z = c3aVar;
        this.A = c3aVar2;
        this.B = cz2Var;
        this.C = cz2Var2;
        this.D = cz2Var3;
        this.v = i;
    }

    public /* synthetic */ xa3(t3c t3cVar, th9 th9Var, boolean z, et5 et5Var, gt5 gt5Var, et5 et5Var2, et5 et5Var3, sr9 sr9Var, int i, et5 et5Var4, cz2 cz2Var, int i2) {
        this.w = t3cVar;
        this.x = th9Var;
        this.t = z;
        this.y = et5Var;
        this.u = gt5Var;
        this.z = et5Var2;
        this.A = et5Var3;
        this.B = sr9Var;
        this.v = i;
        this.C = et5Var4;
        this.D = cz2Var;
    }

    public /* synthetic */ xa3(z2h z2hVar, eq7 eq7Var, boolean z, c9k c9kVar, hc3 hc3Var, gt5 gt5Var, c4h c4hVar, ana anaVar, w04 w04Var, io1 io1Var, int i) {
        this.w = z2hVar;
        this.x = eq7Var;
        this.t = z;
        this.y = c9kVar;
        this.z = hc3Var;
        this.u = gt5Var;
        this.A = c4hVar;
        this.B = anaVar;
        this.C = w04Var;
        this.D = io1Var;
        this.v = i;
    }
}
