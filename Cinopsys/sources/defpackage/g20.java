package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g20 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ g20(String str, String str2, zz zzVar, int i) {
        this.q = (byte) 0;
        this.u = str;
        this.v = str2;
        this.w = zzVar;
        this.t = i;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        Object obj4;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        Object obj5 = a13.a;
        woi woiVar = woi.a;
        Object obj6 = this.w;
        int i = this.t;
        Object obj7 = this.v;
        Object obj8 = this.u;
        switch (b) {
            case 0:
                String str = (String) obj8;
                String str2 = (String) obj7;
                zz zzVar = (zz) obj6;
                vx4 vx4Var = (vx4) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                vx4Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.e(vx4Var.ordinal()) ? 4 : 2;
                }
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    int iOrdinal = vx4Var.ordinal();
                    pr9 pr9Var = pr9.q;
                    if (iOrdinal == 0) {
                        uu5Var.i0(2091596242);
                        r4c.a(ttf.p(pr9Var, 22.0f), ((pl8) uu5Var.k(sl8.a)).a.a, 2.0f, 0L, 0, 0.0f, uu5Var, 390, 56);
                        uu5Var.r(false);
                    } else if (iOrdinal == 1) {
                        uu5Var.i0(1730057636);
                        rs6.a(yy1.d0(), str2, ttf.p(pr9Var, 24.0f), ((wl2) zzVar.getValue()).a, uu5Var, 0, 0);
                        uu5Var.r(false);
                    } else if (iOrdinal == 2) {
                        uu5Var.i0(1730047396);
                        rs6.a(ez1.u(), str, ttf.p(pr9Var, 24.0f), ((wl2) zzVar.getValue()).a, uu5Var, 0, 0);
                        uu5Var.r(false);
                    } else {
                        if (iOrdinal != 3) {
                            throw q8k.g(1730039138, uu5Var, false);
                        }
                        uu5Var.i0(1730069097);
                        sr9 sr9VarW = v76.w(dtk.g(ttf.p(pr9Var, 24.0f), khd.a), ((wl2) zzVar.getValue()).a, qt.e);
                        boolean zG = uu5Var.g(str);
                        Object objT = uu5Var.T();
                        if (zG || objT == obj5) {
                            objT = new u6(str, (byte) 4);
                            uu5Var.t0(objT);
                        }
                        sr9 sr9VarB = a8e.b(sr9VarW, false, (gt5) objT);
                        wa9 wa9VarC = tn1.c(xe8.y, false);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, wa9VarC);
                        tl8.P(akd.x, uu5Var, scbVarM);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF0);
                        k3b k3bVar = i >= 100 ? new k3b("99", "+") : new k3b(String.valueOf(i), "x");
                        String str3 = (String) k3bVar.q;
                        String str4 = (String) k3bVar.t;
                        z30 z30Var = new z30();
                        int i2 = z30Var.i(new f2g(0L, qt.D(11), po5.A, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65529));
                        try {
                            z30Var.d(str3);
                            z30Var.g(i2);
                            int i3 = z30Var.i(new f2g(wl2.c(0.7f, -4294967296L), qt.D(8), po5.z, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65528));
                            try {
                                z30Var.d(str4);
                                z30Var.g(i3);
                                r4h.c(z30Var.j(), null, -4294967296L, 0L, null, 0L, null, qt.D(11), 0, false, 1, 0, null, null, null, uu5Var, 384, 24624, 505850);
                                uu5Var.r(true);
                                uu5Var.r(false);
                            } catch (Throwable th) {
                                z30Var.g(i3);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            z30Var.g(i2);
                            throw th2;
                        }
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                i9g i9gVar = (i9g) obj8;
                q8g q8gVar = (q8g) obj7;
                cz2 cz2Var = (cz2) obj6;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Object objT2 = uu5Var2.T();
                    if (objT2 == obj5) {
                        objT2 = Boolean.valueOf(!q8gVar.c.c.contains(i9gVar.q));
                        uu5Var2.t0(objT2);
                    }
                    Object obj9 = (Boolean) objT2;
                    obj9.getClass();
                    String str5 = i9gVar.q;
                    s7g s7gVar = q8gVar.c;
                    s7gVar.getClass();
                    uu5Var2.i0(72695241);
                    if (((Boolean) uu5Var2.k(e37.a)).booleanValue()) {
                        uu5Var2.i0(1000523916);
                        Object objT3 = uu5Var2.T();
                        if (objT3 == obj5) {
                            objT3 = new rq1((byte) 10);
                            uu5Var2.t0(objT3);
                        }
                        obj4 = (et5) objT3;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1000536409);
                        uu5Var2.r(false);
                        boolean zG2 = uu5Var2.g(str5);
                        Object objT4 = uu5Var2.T();
                        if (zG2 || objT4 == obj5) {
                            objT4 = bf3.a(s7gVar.c.contains(str5) ? 1.0f : 0.0f);
                            uu5Var2.t0(objT4);
                        }
                        yz yzVar = (yz) objT4;
                        boolean zI = uu5Var2.i(yzVar) | uu5Var2.g(s7gVar) | uu5Var2.g(str5);
                        Object objT5 = uu5Var2.T();
                        if (zI || objT5 == obj5) {
                            Object l6Var = new l6((Object) yzVar, (Object) s7gVar, (Object) str5, (ja3) null, (byte) 8);
                            uu5Var2.t0(l6Var);
                            objT5 = l6Var;
                        }
                        jn4.h((ut5) objT5, uu5Var2, str5);
                        boolean zG3 = uu5Var2.g(yzVar);
                        Object objT6 = uu5Var2.T();
                        if (zG3 || objT6 == obj5) {
                            objT6 = new r9(yzVar, (byte) 6);
                            uu5Var2.t0(objT6);
                        }
                        obj4 = (et5) objT6;
                    }
                    uu5Var2.r(false);
                    float f = c44.b;
                    sr9 sr9VarE = wpa.e(leg.J0(pr9.q, f, f, f, 0.0f, 8), i, q8gVar.c);
                    wa9 wa9VarC2 = tn1.c(xe8.u, false);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarE);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC2);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    cz2Var.n(obj4, obj9, uu5Var2, 48);
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                et5 et5Var = (et5) obj8;
                et5 et5Var2 = (et5) obj7;
                et5 et5Var3 = (et5) obj6;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ick.g(et5Var, null, false, null, null, null, dok.g0, uu5Var3, 1572864, 62);
                    ick.g(et5Var2, null, i > 0, null, null, null, dok.h0, uu5Var3, 1572864, 58);
                    ick.g(et5Var3, null, i > 0, null, null, null, dok.i0, uu5Var3, 1572864, 58);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            default:
                ArrayList arrayList = (ArrayList) obj8;
                ArrayList arrayList2 = (ArrayList) obj7;
                ArrayList arrayList3 = (ArrayList) obj6;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    Iterator it = bn1.E(arrayList).iterator();
                    while (true) {
                        t47 t47Var = (t47) it;
                        if (t47Var.u) {
                            int iNextInt = t47Var.nextInt();
                            o7g.D((String) arrayList2.get(iNextInt), x7g.g(((pr7) arrayList.get(iNextInt)).b / i), ((wl2) arrayList3.get(iNextInt)).a, null, uu5Var4, 0, 8);
                        }
                    }
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ g20(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = i;
        this.w = obj3;
    }
}
