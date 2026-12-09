package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class lu2 implements wt5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ Long B;
    public final /* synthetic */ tdb C;
    public final /* synthetic */ gt5 D;
    public final /* synthetic */ gt5 E;
    public final /* synthetic */ ut5 F;
    public final /* synthetic */ et5 G;
    public final /* synthetic */ gt5 H;
    public final /* synthetic */ gt5 I;
    public final /* synthetic */ gt5 J;
    public final /* synthetic */ gt5 K;
    public final /* synthetic */ gt5 L;
    public final /* synthetic */ gt5 M;
    public final /* synthetic */ e4a N;
    public final /* synthetic */ List q;
    public final /* synthetic */ tdb t;
    public final /* synthetic */ deb u;
    public final /* synthetic */ tdb v;
    public final /* synthetic */ deb w;
    public final /* synthetic */ String x;
    public final /* synthetic */ e4a y;
    public final /* synthetic */ boolean z;

    public lu2(List list, tdb tdbVar, deb debVar, tdb tdbVar2, deb debVar2, String str, e4a e4aVar, boolean z, Integer num, Long l, tdb tdbVar3, gt5 gt5Var, gt5 gt5Var2, ut5 ut5Var, et5 et5Var, gt5 gt5Var3, gt5 gt5Var4, gt5 gt5Var5, gt5 gt5Var6, gt5 gt5Var7, gt5 gt5Var8, e4a e4aVar2) {
        this.q = list;
        this.t = tdbVar;
        this.u = debVar;
        this.v = tdbVar2;
        this.w = debVar2;
        this.x = str;
        this.y = e4aVar;
        this.z = z;
        this.A = num;
        this.B = l;
        this.C = tdbVar3;
        this.D = gt5Var;
        this.E = gt5Var2;
        this.F = ut5Var;
        this.G = et5Var;
        this.H = gt5Var3;
        this.I = gt5Var4;
        this.J = gt5Var5;
        this.K = gt5Var6;
        this.L = gt5Var7;
        this.M = gt5Var8;
        this.N = e4aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x013f  */
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean z;
        w2j w2jVar;
        w2j w2jVar2;
        Integer num;
        v2 v2Var;
        Object ku2Var;
        rei reiVar;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            yth ythVar = (yth) this.q.get(iIntValue);
            uu5Var.i0(-603664590);
            long j = ythVar.a;
            Long lValueOf = Long.valueOf(j);
            tdb tdbVar = this.t;
            iyc iycVar = (iyc) tdbVar.get(lValueOf);
            boolean zContains = this.u.contains(Long.valueOf(j));
            Long lValueOf2 = Long.valueOf(j);
            tdb tdbVar2 = this.v;
            v2 v2Var2 = (v2) tdbVar2.get(lValueOf2);
            if (v2Var2 == null) {
                v2Var2 = dvf.t;
            }
            boolean zContains2 = this.w.contains(Long.valueOf(j));
            boolean zContains3 = ((Set) this.y.getValue()).contains(Long.valueOf(j));
            String str = this.x;
            if (str == null) {
                z = false;
            } else {
                oei oeiVar = ythVar.m;
                if (e77.i((oeiVar == null || (reiVar = oeiVar.h) == null) ? null : reiVar.a, str)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            sr9 sr9VarB = et9.b(rl7Var, true);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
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
            e4a e4aVar = this.N;
            boolean zContains4 = ((Set) e4aVar.getValue()).contains(Long.valueOf(j));
            if (z) {
                w2jVar2 = null;
            } else {
                gvh gvhVar = ythVar.l;
                if (gvhVar == null || (num = gvhVar.c) == null) {
                    w2jVar = null;
                } else {
                    int iIntValue3 = num.intValue();
                    Integer num2 = this.A;
                    if (num2 == null || num2.intValue() <= 0 || iIntValue3 <= 0) {
                        w2jVar = null;
                    } else {
                        int iIntValue4 = num2.intValue();
                        if (iIntValue3 > iIntValue4) {
                            iIntValue3 = iIntValue4;
                        }
                        w2jVar = new w2j(iIntValue3, num2.intValue());
                    }
                }
                w2jVar2 = w2jVar;
            }
            boolean zI = uu5Var.i(ythVar);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new zh(ythVar, e4aVar, (byte) 11);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            gt5 gt5Var = this.D;
            boolean zG = uu5Var.g(gt5Var) | uu5Var.i(ythVar);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new ju2(gt5Var, ythVar, (byte) 0);
                uu5Var.t0(objT2);
            }
            et5 et5Var2 = (et5) objT2;
            boolean zI2 = uu5Var.i(ythVar) | uu5Var.i(v2Var2) | uu5Var.h(zContains2) | uu5Var.g(this.I);
            Object objT3 = uu5Var.T();
            if (zI2 || objT3 == jy1Var) {
                v2Var = v2Var2;
                ku2Var = new ku2(ythVar, v2Var, zContains2, this.I, this.y, (byte) 0);
                uu5Var.t0(ku2Var);
            } else {
                v2Var = v2Var2;
                ku2Var = objT3;
            }
            et5 et5Var3 = (et5) ku2Var;
            gt5 gt5Var2 = this.J;
            boolean zG2 = uu5Var.g(gt5Var2) | uu5Var.i(ythVar);
            Object objT4 = uu5Var.T();
            if (zG2 || objT4 == jy1Var) {
                objT4 = new ju2(gt5Var2, ythVar, (byte) 1);
                uu5Var.t0(objT4);
            }
            et5 et5Var4 = (et5) objT4;
            gt5 gt5Var3 = this.K;
            boolean zG3 = uu5Var.g(gt5Var3) | uu5Var.i(ythVar);
            Object objT5 = uu5Var.T();
            if (zG3 || objT5 == jy1Var) {
                objT5 = new ju2(gt5Var3, ythVar, (byte) 2);
                uu5Var.t0(objT5);
            }
            et5 et5Var5 = (et5) objT5;
            gt5 gt5Var4 = this.L;
            boolean zG4 = uu5Var.g(gt5Var4) | uu5Var.i(ythVar);
            Object objT6 = uu5Var.T();
            if (zG4 || objT6 == jy1Var) {
                objT6 = new ju2(gt5Var4, ythVar, (byte) 3);
                uu5Var.t0(objT6);
            }
            cz1.l(ythVar, zContains4, this.z, z, w2jVar2, iycVar, this.B, this.C, zContains, v2Var, zContains2, zContains3, this.x, tdbVar, this.u, tdbVar2, this.w, et5Var, et5Var2, this.E, this.F, this.G, this.H, et5Var3, this.D, this.I, et5Var4, et5Var5, (et5) objT6, this.K, this.L, this.M, uu5Var, 0);
            uu5Var.r(true);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
