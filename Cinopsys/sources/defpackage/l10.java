package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l10 implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ l10(mx6 mx6Var, g75 g75Var, k3b k3bVar, boolean z, f75 f75Var, gt5 gt5Var, boolean z2, ea6 ea6Var, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var2, gt5 gt5Var3) {
        this.v = mx6Var;
        this.w = g75Var;
        this.x = k3bVar;
        this.t = z;
        this.y = f75Var;
        this.z = gt5Var;
        this.u = z2;
        this.A = ea6Var;
        this.B = ut5Var;
        this.C = ut5Var2;
        this.D = gt5Var2;
        this.E = gt5Var3;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0117  */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b;
        zm1 zm1Var;
        uu5 uu5Var;
        boolean z;
        uu5 uu5Var2;
        k9g k9gVar;
        wu3 wu3Var;
        byte b2 = this.q;
        jy1 jy1Var = a13.a;
        boolean z2 = this.t;
        woi woiVar = woi.a;
        Object obj4 = this.v;
        Object obj5 = this.E;
        Object obj6 = this.D;
        Object obj7 = this.C;
        Object obj8 = this.B;
        Object obj9 = this.A;
        Object obj10 = this.z;
        Object obj11 = this.y;
        Object obj12 = this.x;
        Object obj13 = this.w;
        byte b3 = 1;
        switch (b2) {
            case 0:
                et5 et5Var = (et5) obj4;
                c30 c30Var = (c30) obj11;
                c3a c3aVar = (c3a) obj9;
                zm1 zm1Var2 = (zm1) obj7;
                et5 et5Var2 = (et5) obj13;
                String strL = (String) obj6;
                et5 et5Var3 = (et5) obj12;
                c30 c30Var2 = (c30) obj10;
                c3a c3aVar2 = (c3a) obj8;
                Float f = (Float) obj5;
                yhd yhdVar = (yhd) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yhdVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var3.g(yhdVar) ? 4 : 2;
                }
                int i = iIntValue;
                if (!uu5Var3.Y(i & 1, (i & 19) != 18)) {
                    uu5Var3.b0();
                } else {
                    String strD0 = ual.d0(z2 ? R.string.badge_caught_up : R.string.watching, uu5Var3);
                    sr9 sr9VarB = yhdVar.b(1.0f - m20.w(uu5Var3), pr9.q, true);
                    boolean zG = uu5Var3.g(c30Var);
                    Object objT = uu5Var3.T();
                    if (zG || objT == jy1Var) {
                        b = 0;
                        objT = new t10(c30Var, (byte) 0);
                        uu5Var3.t0(objT);
                    } else {
                        b = 0;
                    }
                    m20.k(et5Var, strD0, sr9VarB, null, true, false, (et5) objT, c3aVar, null, null, ul8.N(-493289500, new u10(b, z2), uu5Var3), uu5Var3, 12607488, 808);
                    float fW = m20.w(uu5Var3);
                    boolean zI = uu5Var3.i(zm1Var2);
                    Object objT2 = uu5Var3.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new yh(0, zm1Var2, zm1.class, "trigger", "trigger()V", 0, (byte) 5);
                        zm1Var = zm1Var2;
                        uu5Var3.t0(objT2);
                    } else {
                        zm1Var = zm1Var2;
                    }
                    et5 et5VarV = m20.v(this.u, (et5) ((fu5) objT2), et5Var2, uu5Var3);
                    String strD1 = ual.d0(R.string.mark_as_watched, uu5Var3);
                    if (strL == null) {
                        strL = cg5.l(uu5Var3, -1670531880, R.string.mark_as_watched, uu5Var3, false);
                    } else {
                        uu5Var3.i0(-1670532748);
                        uu5Var3.r(false);
                    }
                    String str = strL;
                    boolean zI2 = uu5Var3.i(zm1Var) | uu5Var3.g(c30Var2);
                    Object objT3 = uu5Var3.T();
                    if (zI2 || objT3 == jy1Var) {
                        objT3 = new v10(zm1Var, c30Var2, (byte) 0);
                        uu5Var3.t0(objT3);
                    }
                    m20.m(yhdVar, strD1, et5VarV, null, et5Var3, fW, str, false, false, (et5) objT3, c3aVar2, f, d77.i, uu5Var3, i & 14, 390, 196);
                }
                break;
            case 1:
                mx6 mx6Var = (mx6) obj4;
                g75 g75Var = (g75) obj13;
                k3b k3bVar = (k3b) obj12;
                f75 f75Var = (f75) obj11;
                gt5 gt5Var = (gt5) obj10;
                ea6 ea6Var = (ea6) obj9;
                ut5 ut5Var = (ut5) obj8;
                ut5 ut5Var2 = (ut5) obj7;
                gt5 gt5Var2 = (gt5) obj6;
                gt5 gt5Var3 = (gt5) obj5;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var4.h(zBooleanValue) ? 4 : 2;
                }
                if (!uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var4.b0();
                } else if (!zBooleanValue) {
                    uu5Var4.i0(-2114031445);
                    if (mx6Var != null) {
                        uu5Var4.i0(-1110439127);
                        Object[] objArr = {g75Var, k3bVar};
                        pq6 pq6Var = ml7.u;
                        Object objT4 = uu5Var4.T();
                        if (objT4 == jy1Var) {
                            objT4 = new ee4((byte) 16);
                            uu5Var4.t0(objT4);
                        }
                        ml7 ml7Var = (ml7) bf3.Y(objArr, pq6Var, (et5) objT4, uu5Var4, 384);
                        Object[] objArr2 = new Object[0];
                        boolean zH = uu5Var4.h(z2) | uu5Var4.g(f75Var);
                        Object objT5 = uu5Var4.T();
                        if (zH || objT5 == jy1Var) {
                            objT5 = new se1(z2, f75Var, (byte) 3);
                            uu5Var4.t0(objT5);
                        }
                        et5 et5Var4 = (et5) objT5;
                        boolean zG2 = uu5Var4.g(gt5Var);
                        Object objT6 = uu5Var4.T();
                        if (zG2 || objT6 == jy1Var) {
                            objT6 = new hu2(gt5Var, (byte) 9);
                            uu5Var4.t0(objT6);
                        }
                        v76.f(ml7Var, 12, objArr2, et5Var4, (et5) objT6, uu5Var4, 48, 0);
                        uu5Var = uu5Var4;
                        boolean zG3 = uu5Var.g(gt5Var);
                        Object objT7 = uu5Var.T();
                        if (zG3 || objT7 == jy1Var) {
                            objT7 = new u65(gt5Var, b3);
                            uu5Var.t0(objT7);
                        }
                        cs4.d(mx6Var, g75Var, this.u, ml7Var, ea6Var, (gt5) objT7, ut5Var, ut5Var2, gt5Var2, gt5Var3, null, uu5Var, 0);
                        z = false;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var4;
                        if ((f75Var != null ? f75Var.c : null) != null) {
                            uu5Var.i0(-2113992595);
                            yd9 yd9Var = f75Var.c;
                            boolean zG4 = uu5Var.g(gt5Var) | uu5Var.e(g75Var.ordinal());
                            Object objT8 = uu5Var.T();
                            if (zG4 || objT8 == jy1Var) {
                                objT8 = new m12(gt5Var, g75Var, (byte) 26);
                                uu5Var.t0(objT8);
                            }
                            dr4.c(yd9Var, (et5) objT8, null, null, false, null, null, uu5Var, 196608, 220);
                            z = false;
                            uu5Var.r(false);
                        } else {
                            z = false;
                            uu5Var.i0(-2113986319);
                            cs4.f(null, 0.0f, uu5Var, 0, 3);
                            uu5Var.r(false);
                        }
                    }
                    uu5Var.r(z);
                } else {
                    uu5Var4.i0(-2114033871);
                    cs4.f(null, 0.0f, uu5Var4, 0, 3);
                    uu5Var4.r(false);
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) obj13;
                y9h y9hVar = (y9h) obj12;
                t8g t8gVar = (t8g) obj11;
                eh ehVar = (eh) obj10;
                zd9 zd9Var = (zd9) obj9;
                gt5 gt5Var4 = (gt5) obj8;
                eh ehVar2 = ((ecb) obj7).C;
                ea8 ea8Var = (ea8) obj6;
                k9g k9gVar2 = (k9g) obj5;
                et5 et5Var5 = (et5) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var5.b0();
                } else {
                    boolean zIsEmpty = arrayList.isEmpty();
                    boolean z3 = this.t;
                    if (zIsEmpty) {
                        uu5Var2 = uu5Var5;
                        if (ehVar == null || ehVar2 == null || (z3 && ehVar2.f == null)) {
                            k9gVar = k9gVar2;
                            uu5Var2.i0(1031308809);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(1031211748);
                            h6e.a(ehVar, y9hVar, ea8Var, gt5Var4, t8gVar, k9gVar2, et5Var5, uu5Var2, 0);
                            t8gVar = t8gVar;
                            k9gVar = k9gVar2;
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var5.i0(1031031855);
                        o7g.m(arrayList, y9hVar, t8gVar, (ehVar == null || (wu3Var = ehVar.a.e) == null) ? null : wu3Var.a, zd9Var, gt5Var4, uu5Var5, 0);
                        uu5Var2 = uu5Var5;
                        uu5Var2.r(false);
                        k9gVar = k9gVar2;
                    }
                    if (ehVar == null) {
                        uu5Var2.i0(1031548873);
                        uu5Var2.r(false);
                    } else if ((ehVar2 != null ? ehVar2.a.a : 0) <= 0) {
                        uu5Var2.i0(1031548873);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1031367244);
                        List listT0 = c6e.t0(ehVar.a);
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) listT0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj14 = arrayList3.get(i2);
                            i2++;
                            if (obj14 instanceof red) {
                                arrayList2.add(obj14);
                            }
                        }
                        h6e.v(arrayList2, z3, t8gVar, k9gVar, this.u, uu5Var2, 0);
                        uu5Var2.r(false);
                    }
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ l10(ArrayList arrayList, y9h y9hVar, t8g t8gVar, eh ehVar, zd9 zd9Var, gt5 gt5Var, ecb ecbVar, boolean z, ea8 ea8Var, k9g k9gVar, et5 et5Var, boolean z2) {
        this.w = arrayList;
        this.x = y9hVar;
        this.y = t8gVar;
        this.z = ehVar;
        this.A = zd9Var;
        this.B = gt5Var;
        this.C = ecbVar;
        this.t = z;
        this.D = ea8Var;
        this.E = k9gVar;
        this.v = et5Var;
        this.u = z2;
    }

    public /* synthetic */ l10(boolean z, et5 et5Var, c30 c30Var, c3a c3aVar, boolean z2, zm1 zm1Var, et5 et5Var2, String str, et5 et5Var3, c30 c30Var2, c3a c3aVar2, Float f) {
        this.t = z;
        this.v = et5Var;
        this.y = c30Var;
        this.A = c3aVar;
        this.u = z2;
        this.C = zm1Var;
        this.w = et5Var2;
        this.D = str;
        this.x = et5Var3;
        this.z = c30Var2;
        this.B = c3aVar2;
        this.E = f;
    }
}
