package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vy9 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ v2 u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ gt5 w;

    public /* synthetic */ vy9(v2 v2Var, boolean z, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.u = v2Var;
        this.t = z;
        this.v = gt5Var;
        this.w = gt5Var2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        jy1 jy1Var = a13.a;
        final gt5 gt5Var = this.w;
        final gt5 gt5Var2 = this.v;
        final v2 v2Var = this.u;
        boolean z = this.t;
        woi woiVar = woi.a;
        boolean z2 = false;
        final byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    xg7.v(this.u, this.t, this.v, this.w, uu5Var, 0);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    Boolean boolValueOf = Boolean.valueOf(z);
                    Object objT = uu5Var2.T();
                    if (objT == jy1Var) {
                        objT = new md9((byte) 20);
                        uu5Var2.t0(objT);
                    }
                    final byte b3 = z2 ? (byte) 1 : (byte) 0;
                    rn3.b(boolValueOf, null, (gt5) objT, null, "relatedMoviesTransition", null, ul8.N(-871503636, new wt5() { // from class: iz9
                        @Override // defpackage.wt5
                        public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                            byte b4 = b3;
                            woi woiVar2 = woi.a;
                            jy1 jy1Var2 = a13.a;
                            final gt5 gt5Var3 = gt5Var;
                            final gt5 gt5Var4 = gt5Var2;
                            final v2 v2Var2 = v2Var;
                            final byte b5 = 1;
                            final byte b6 = 0;
                            switch (b4) {
                                case 0:
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    uu5 uu5Var3 = (uu5) obj6;
                                    int iIntValue3 = ((Integer) obj7).intValue();
                                    ((m00) obj4).getClass();
                                    if ((iIntValue3 & 48) == 0) {
                                        iIntValue3 |= uu5Var3.h(zBooleanValue) ? 32 : 16;
                                    }
                                    if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                        uu5Var3.b0();
                                    } else if (!zBooleanValue) {
                                        uu5Var3.i0(112846109);
                                        ee0 ee0Var = new ee0(12.0f, true, new ds());
                                        boolean zI = uu5Var3.i(v2Var2) | uu5Var3.g(gt5Var4) | uu5Var3.g(gt5Var3);
                                        Object objT2 = uu5Var3.T();
                                        if (zI || objT2 == jy1Var2) {
                                            objT2 = new gt5() { // from class: xx9
                                                @Override // defpackage.gt5
                                                public final Object j(Object obj8) {
                                                    byte b7 = b6;
                                                    woi woiVar3 = woi.a;
                                                    gt5 gt5Var5 = gt5Var3;
                                                    gt5 gt5Var6 = gt5Var4;
                                                    v2 v2Var3 = v2Var2;
                                                    byte b8 = 1;
                                                    mn7 mn7Var = (mn7) obj8;
                                                    switch (b7) {
                                                        case 0:
                                                            mn7Var.getClass();
                                                            HashSet hashSet = new HashSet();
                                                            ArrayList arrayList = new ArrayList();
                                                            for (Object obj9 : v2Var3) {
                                                                if (hashSet.add(((qh9) obj9).a)) {
                                                                    arrayList.add(obj9);
                                                                }
                                                            }
                                                            List listQ1 = ql2.q1(arrayList, 10);
                                                            mn7Var.u0(listQ1.size(), new gl5(new md9((byte) 18), listQ1, (byte) 18), new h6(listQ1, (byte) 28), new cz2(802480018, true, new lr7(listQ1, gt5Var6, gt5Var5, b8)));
                                                            break;
                                                        default:
                                                            mn7Var.getClass();
                                                            HashSet hashSet2 = new HashSet();
                                                            ArrayList arrayList2 = new ArrayList();
                                                            for (Object obj10 : v2Var3) {
                                                                if (hashSet2.add(((qh9) obj10).a)) {
                                                                    arrayList2.add(obj10);
                                                                }
                                                            }
                                                            List listQ2 = ql2.q1(arrayList2, 10);
                                                            mn7Var.u0(listQ2.size(), new pyd(new rne((byte) 10), listQ2, (byte) 7), new jne(listQ2, (byte) 1), new cz2(802480018, true, new lr7(listQ2, gt5Var6, gt5Var5, (byte) 3)));
                                                            break;
                                                    }
                                                    return woiVar3;
                                                }
                                            };
                                            uu5Var3.t0(objT2);
                                        }
                                        gk7.d(null, null, null, ee0Var, null, null, false, null, null, (gt5) objT2, uu5Var3, 24576, 0, 1007);
                                        uu5Var3.r(false);
                                    } else {
                                        uu5Var3.i0(112531366);
                                        ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                                        Object objT3 = uu5Var3.T();
                                        if (objT3 == jy1Var2) {
                                            objT3 = new md9((byte) 16);
                                            uu5Var3.t0(objT3);
                                        }
                                        gk7.d(null, null, null, ee0Var2, null, null, false, null, null, (gt5) objT3, uu5Var3, 12607488, 6, 879);
                                        uu5Var3.r(false);
                                    }
                                    break;
                                default:
                                    boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                                    uu5 uu5Var4 = (uu5) obj6;
                                    int iIntValue4 = ((Integer) obj7).intValue();
                                    ((m00) obj4).getClass();
                                    if ((iIntValue4 & 48) == 0) {
                                        iIntValue4 |= uu5Var4.h(zBooleanValue2) ? 32 : 16;
                                    }
                                    if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                                        uu5Var4.b0();
                                    } else if (!zBooleanValue2) {
                                        uu5Var4.i0(-1189010172);
                                        ee0 ee0Var3 = new ee0(12.0f, true, new ds());
                                        boolean zI2 = uu5Var4.i(v2Var2) | uu5Var4.g(gt5Var4) | uu5Var4.g(gt5Var3);
                                        Object objT4 = uu5Var4.T();
                                        if (zI2 || objT4 == jy1Var2) {
                                            objT4 = new gt5() { // from class: xx9
                                                @Override // defpackage.gt5
                                                public final Object j(Object obj8) {
                                                    byte b7 = b5;
                                                    woi woiVar3 = woi.a;
                                                    gt5 gt5Var5 = gt5Var3;
                                                    gt5 gt5Var6 = gt5Var4;
                                                    v2 v2Var3 = v2Var2;
                                                    byte b8 = 1;
                                                    mn7 mn7Var = (mn7) obj8;
                                                    switch (b7) {
                                                        case 0:
                                                            mn7Var.getClass();
                                                            HashSet hashSet = new HashSet();
                                                            ArrayList arrayList = new ArrayList();
                                                            for (Object obj9 : v2Var3) {
                                                                if (hashSet.add(((qh9) obj9).a)) {
                                                                    arrayList.add(obj9);
                                                                }
                                                            }
                                                            List listQ1 = ql2.q1(arrayList, 10);
                                                            mn7Var.u0(listQ1.size(), new gl5(new md9((byte) 18), listQ1, (byte) 18), new h6(listQ1, (byte) 28), new cz2(802480018, true, new lr7(listQ1, gt5Var6, gt5Var5, b8)));
                                                            break;
                                                        default:
                                                            mn7Var.getClass();
                                                            HashSet hashSet2 = new HashSet();
                                                            ArrayList arrayList2 = new ArrayList();
                                                            for (Object obj10 : v2Var3) {
                                                                if (hashSet2.add(((qh9) obj10).a)) {
                                                                    arrayList2.add(obj10);
                                                                }
                                                            }
                                                            List listQ2 = ql2.q1(arrayList2, 10);
                                                            mn7Var.u0(listQ2.size(), new pyd(new rne((byte) 10), listQ2, (byte) 7), new jne(listQ2, (byte) 1), new cz2(802480018, true, new lr7(listQ2, gt5Var6, gt5Var5, (byte) 3)));
                                                            break;
                                                    }
                                                    return woiVar3;
                                                }
                                            };
                                            uu5Var4.t0(objT4);
                                        }
                                        gk7.d(null, null, null, ee0Var3, null, null, false, null, null, (gt5) objT4, uu5Var4, 24576, 0, 1007);
                                        uu5Var4.r(false);
                                    } else {
                                        uu5Var4.i0(-1189324636);
                                        ee0 ee0Var4 = new ee0(12.0f, true, new ds());
                                        Object objT5 = uu5Var4.T();
                                        if (objT5 == jy1Var2) {
                                            objT5 = new rne((byte) 7);
                                            uu5Var4.t0(objT5);
                                        }
                                        gk7.d(null, null, null, ee0Var4, null, null, false, null, null, (gt5) objT5, uu5Var4, 12607488, 6, 879);
                                        uu5Var4.r(false);
                                    }
                                    break;
                            }
                            return woiVar2;
                        }
                    }, uu5Var2), uu5Var2, 1597824, 42);
                }
                break;
            case 2:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    Object objT2 = uu5Var3.T();
                    if (objT2 == jy1Var) {
                        objT2 = new rne((byte) 6);
                        uu5Var3.t0(objT2);
                    }
                    rn3.b(boolValueOf2, null, (gt5) objT2, null, "relatedShowsTransition", null, ul8.N(-1514112850, new wt5() { // from class: iz9
                        @Override // defpackage.wt5
                        public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                            byte b4 = b2;
                            woi woiVar2 = woi.a;
                            jy1 jy1Var2 = a13.a;
                            final gt5 gt5Var3 = gt5Var;
                            final gt5 gt5Var4 = gt5Var2;
                            final v2 v2Var2 = v2Var;
                            final byte b5 = 1;
                            final byte b6 = 0;
                            switch (b4) {
                                case 0:
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    uu5 uu5Var4 = (uu5) obj6;
                                    int iIntValue4 = ((Integer) obj7).intValue();
                                    ((m00) obj4).getClass();
                                    if ((iIntValue4 & 48) == 0) {
                                        iIntValue4 |= uu5Var4.h(zBooleanValue) ? 32 : 16;
                                    }
                                    if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                                        uu5Var4.b0();
                                    } else if (!zBooleanValue) {
                                        uu5Var4.i0(112846109);
                                        ee0 ee0Var = new ee0(12.0f, true, new ds());
                                        boolean zI = uu5Var4.i(v2Var2) | uu5Var4.g(gt5Var4) | uu5Var4.g(gt5Var3);
                                        Object objT3 = uu5Var4.T();
                                        if (zI || objT3 == jy1Var2) {
                                            objT3 = new gt5() { // from class: xx9
                                                @Override // defpackage.gt5
                                                public final Object j(Object obj8) {
                                                    byte b7 = b6;
                                                    woi woiVar3 = woi.a;
                                                    gt5 gt5Var5 = gt5Var3;
                                                    gt5 gt5Var6 = gt5Var4;
                                                    v2 v2Var3 = v2Var2;
                                                    byte b8 = 1;
                                                    mn7 mn7Var = (mn7) obj8;
                                                    switch (b7) {
                                                        case 0:
                                                            mn7Var.getClass();
                                                            HashSet hashSet = new HashSet();
                                                            ArrayList arrayList = new ArrayList();
                                                            for (Object obj9 : v2Var3) {
                                                                if (hashSet.add(((qh9) obj9).a)) {
                                                                    arrayList.add(obj9);
                                                                }
                                                            }
                                                            List listQ1 = ql2.q1(arrayList, 10);
                                                            mn7Var.u0(listQ1.size(), new gl5(new md9((byte) 18), listQ1, (byte) 18), new h6(listQ1, (byte) 28), new cz2(802480018, true, new lr7(listQ1, gt5Var6, gt5Var5, b8)));
                                                            break;
                                                        default:
                                                            mn7Var.getClass();
                                                            HashSet hashSet2 = new HashSet();
                                                            ArrayList arrayList2 = new ArrayList();
                                                            for (Object obj10 : v2Var3) {
                                                                if (hashSet2.add(((qh9) obj10).a)) {
                                                                    arrayList2.add(obj10);
                                                                }
                                                            }
                                                            List listQ2 = ql2.q1(arrayList2, 10);
                                                            mn7Var.u0(listQ2.size(), new pyd(new rne((byte) 10), listQ2, (byte) 7), new jne(listQ2, (byte) 1), new cz2(802480018, true, new lr7(listQ2, gt5Var6, gt5Var5, (byte) 3)));
                                                            break;
                                                    }
                                                    return woiVar3;
                                                }
                                            };
                                            uu5Var4.t0(objT3);
                                        }
                                        gk7.d(null, null, null, ee0Var, null, null, false, null, null, (gt5) objT3, uu5Var4, 24576, 0, 1007);
                                        uu5Var4.r(false);
                                    } else {
                                        uu5Var4.i0(112531366);
                                        ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                                        Object objT4 = uu5Var4.T();
                                        if (objT4 == jy1Var2) {
                                            objT4 = new md9((byte) 16);
                                            uu5Var4.t0(objT4);
                                        }
                                        gk7.d(null, null, null, ee0Var2, null, null, false, null, null, (gt5) objT4, uu5Var4, 12607488, 6, 879);
                                        uu5Var4.r(false);
                                    }
                                    break;
                                default:
                                    boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                                    uu5 uu5Var5 = (uu5) obj6;
                                    int iIntValue5 = ((Integer) obj7).intValue();
                                    ((m00) obj4).getClass();
                                    if ((iIntValue5 & 48) == 0) {
                                        iIntValue5 |= uu5Var5.h(zBooleanValue2) ? 32 : 16;
                                    }
                                    if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 145) != 144)) {
                                        uu5Var5.b0();
                                    } else if (!zBooleanValue2) {
                                        uu5Var5.i0(-1189010172);
                                        ee0 ee0Var3 = new ee0(12.0f, true, new ds());
                                        boolean zI2 = uu5Var5.i(v2Var2) | uu5Var5.g(gt5Var4) | uu5Var5.g(gt5Var3);
                                        Object objT5 = uu5Var5.T();
                                        if (zI2 || objT5 == jy1Var2) {
                                            objT5 = new gt5() { // from class: xx9
                                                @Override // defpackage.gt5
                                                public final Object j(Object obj8) {
                                                    byte b7 = b5;
                                                    woi woiVar3 = woi.a;
                                                    gt5 gt5Var5 = gt5Var3;
                                                    gt5 gt5Var6 = gt5Var4;
                                                    v2 v2Var3 = v2Var2;
                                                    byte b8 = 1;
                                                    mn7 mn7Var = (mn7) obj8;
                                                    switch (b7) {
                                                        case 0:
                                                            mn7Var.getClass();
                                                            HashSet hashSet = new HashSet();
                                                            ArrayList arrayList = new ArrayList();
                                                            for (Object obj9 : v2Var3) {
                                                                if (hashSet.add(((qh9) obj9).a)) {
                                                                    arrayList.add(obj9);
                                                                }
                                                            }
                                                            List listQ1 = ql2.q1(arrayList, 10);
                                                            mn7Var.u0(listQ1.size(), new gl5(new md9((byte) 18), listQ1, (byte) 18), new h6(listQ1, (byte) 28), new cz2(802480018, true, new lr7(listQ1, gt5Var6, gt5Var5, b8)));
                                                            break;
                                                        default:
                                                            mn7Var.getClass();
                                                            HashSet hashSet2 = new HashSet();
                                                            ArrayList arrayList2 = new ArrayList();
                                                            for (Object obj10 : v2Var3) {
                                                                if (hashSet2.add(((qh9) obj10).a)) {
                                                                    arrayList2.add(obj10);
                                                                }
                                                            }
                                                            List listQ2 = ql2.q1(arrayList2, 10);
                                                            mn7Var.u0(listQ2.size(), new pyd(new rne((byte) 10), listQ2, (byte) 7), new jne(listQ2, (byte) 1), new cz2(802480018, true, new lr7(listQ2, gt5Var6, gt5Var5, (byte) 3)));
                                                            break;
                                                    }
                                                    return woiVar3;
                                                }
                                            };
                                            uu5Var5.t0(objT5);
                                        }
                                        gk7.d(null, null, null, ee0Var3, null, null, false, null, null, (gt5) objT5, uu5Var5, 24576, 0, 1007);
                                        uu5Var5.r(false);
                                    } else {
                                        uu5Var5.i0(-1189324636);
                                        ee0 ee0Var4 = new ee0(12.0f, true, new ds());
                                        Object objT6 = uu5Var5.T();
                                        if (objT6 == jy1Var2) {
                                            objT6 = new rne((byte) 7);
                                            uu5Var5.t0(objT6);
                                        }
                                        gk7.d(null, null, null, ee0Var4, null, null, false, null, null, (gt5) objT6, uu5Var5, 12607488, 6, 879);
                                        uu5Var5.r(false);
                                    }
                                    break;
                            }
                            return woiVar2;
                        }
                    }, uu5Var3), uu5Var3, 1597824, 42);
                }
                break;
            default:
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    uu5Var4.b0();
                } else {
                    c6e.e(this.u, this.t, this.v, this.w, uu5Var4, 0);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ vy9(boolean z, v2 v2Var, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = z;
        this.u = v2Var;
        this.v = gt5Var;
        this.w = gt5Var2;
    }
}
