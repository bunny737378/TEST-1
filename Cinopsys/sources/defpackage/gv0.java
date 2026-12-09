package defpackage;

import android.os.Bundle;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gv0 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ gv0(v4a v4aVar, u4a u4aVar) {
        this.q = (byte) 5;
        this.t = v4aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        ds7 ds7Var;
        byte b = this.q;
        jy1 jy1Var = a13.a;
        final byte b2 = 2;
        byte b3 = 4;
        final byte b4 = 1;
        woi woiVar = woi.a;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                e4a e4aVar = (e4a) obj4;
                final v5a v5aVar = (v5a) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(v5aVar) ? 4 : 2;
                }
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    List list = (List) e4aVar.getValue();
                    b4 = (iIntValue & 14) != 4 ? (byte) 0 : (byte) 1;
                    Object objT = uu5Var.T();
                    if (b4 != 0 || objT == jy1Var) {
                        objT = new d2(v5aVar, b2);
                        uu5Var.t0(objT);
                    }
                    gt5 gt5Var = (gt5) objT;
                    if (list instanceof RandomAccess) {
                        int size = list.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                ds7Var = ds7.u;
                            } else if (((Boolean) gt5Var.j(list.get(i))).booleanValue()) {
                                ds7Var = ds7.w;
                            } else {
                                i++;
                            }
                        }
                    } else {
                        if (list == null || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((Boolean) gt5Var.j(it.next())).booleanValue()) {
                                        ds7Var = ds7.w;
                                    }
                                }
                            }
                        }
                        ds7Var = ds7.u;
                    }
                    ggc ggcVarA = ua8.a.a(bn1.U(ds7Var, uu5Var));
                    final byte b5 = false ? (byte) 1 : (byte) 0;
                    ick.c(ggcVarA, ul8.N(-1713684244, new ut5() { // from class: hv0
                        @Override // defpackage.ut5
                        public final Object p(Object obj5, Object obj6) {
                            byte b6 = b5;
                            woi woiVar2 = woi.a;
                            v5a v5aVar2 = v5aVar;
                            uu5 uu5Var2 = (uu5) obj5;
                            int iIntValue2 = ((Integer) obj6).intValue();
                            switch (b6) {
                                case 0:
                                    if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        uu5Var2.b0();
                                    } else {
                                        v5aVar2.a(0, uu5Var2);
                                    }
                                    break;
                                case 1:
                                    if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        uu5Var2.b0();
                                    } else {
                                        v5aVar2.a(0, uu5Var2);
                                    }
                                    break;
                                case 2:
                                    if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        uu5Var2.b0();
                                    } else {
                                        v5aVar2.a(0, uu5Var2);
                                    }
                                    break;
                                default:
                                    if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        uu5Var2.b0();
                                    } else {
                                        v5aVar2.a(0, uu5Var2);
                                    }
                                    break;
                            }
                            return woiVar2;
                        }
                    }, uu5Var), uu5Var, 56);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                return new qa0(obj3, (rp1) obj4, (k6e) obj, b3);
            case 2:
                ((pn6) obj4).j((Throwable) obj);
                return woiVar;
            case 3:
                et5 et5Var = (et5) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ick.g(et5Var, ttf.p(pr9.q, 40.0f), false, null, null, null, zsk.b, uu5Var2, 1572864, 60);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 4:
                st9 st9Var = (st9) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? uu5Var3.g(obj) : uu5Var3.i(obj) ? (byte) 4 : (byte) 2;
                }
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    uu5Var3.J(st9Var, uu5Var3.m(), obj, false);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 5:
                v4a v4aVar = (v4a) obj4;
                v4a.A.set(v4aVar, null);
                v4aVar.g(null);
                return woiVar;
            case 6:
                ekd ekdVar = (ekd) obj4;
                final v5a v5aVar2 = (v5a) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= uu5Var4.g(v5aVar2) ? (byte) 4 : (byte) 2;
                }
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    ekdVar.b(v5aVar2.b, ul8.N(121262920, new ut5() { // from class: hv0
                        @Override // defpackage.ut5
                        public final Object p(Object obj5, Object obj6) {
                            byte b6 = b4;
                            woi woiVar2 = woi.a;
                            v5a v5aVar3 = v5aVar2;
                            uu5 uu5Var5 = (uu5) obj5;
                            int iIntValue5 = ((Integer) obj6).intValue();
                            switch (b6) {
                                case 0:
                                    if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                        uu5Var5.b0();
                                    } else {
                                        v5aVar3.a(0, uu5Var5);
                                    }
                                    break;
                                case 1:
                                    if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                        uu5Var5.b0();
                                    } else {
                                        v5aVar3.a(0, uu5Var5);
                                    }
                                    break;
                                case 2:
                                    if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                        uu5Var5.b0();
                                    } else {
                                        v5aVar3.a(0, uu5Var5);
                                    }
                                    break;
                                default:
                                    if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                        uu5Var5.b0();
                                    } else {
                                        v5aVar3.a(0, uu5Var5);
                                    }
                                    break;
                            }
                            return woiVar2;
                        }
                    }, uu5Var4), uu5Var4, 48);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 7:
                mzf mzfVar = (mzf) obj4;
                final v5a v5aVar3 = (v5a) obj;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= uu5Var5.g(v5aVar3) ? 4 : 2;
                }
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    Object obj5 = v5aVar3.b;
                    if (((Set) uu5Var5.k(kod.a)).contains(obj5)) {
                        uu5Var5.i0(1576267665);
                        uu5Var5.r(false);
                    } else {
                        uu5Var5.i0(1574916499);
                        uu5Var5.f0(1159182959, obj5);
                        Object objT2 = uu5Var5.T();
                        if (objT2 == jy1Var) {
                            Object obj6 = mzfVar.get(obj5);
                            if (obj6 == null) {
                                cz2 cz2Var = new cz2(1032736913, true, new gv0(new st9(dtk.v), b3));
                                mzfVar.put(obj5, cz2Var);
                                obj6 = cz2Var;
                            }
                            objT2 = (vt5) obj6;
                            uu5Var5.t0(objT2);
                        }
                        ((vt5) objT2).g(ul8.N(-804085656, new ut5() { // from class: hv0
                            @Override // defpackage.ut5
                            public final Object p(Object obj7, Object obj8) {
                                byte b6 = b2;
                                woi woiVar2 = woi.a;
                                v5a v5aVar4 = v5aVar3;
                                uu5 uu5Var6 = (uu5) obj7;
                                int iIntValue6 = ((Integer) obj8).intValue();
                                switch (b6) {
                                    case 0:
                                        if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                                            uu5Var6.b0();
                                        } else {
                                            v5aVar4.a(0, uu5Var6);
                                        }
                                        break;
                                    case 1:
                                        if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                                            uu5Var6.b0();
                                        } else {
                                            v5aVar4.a(0, uu5Var6);
                                        }
                                        break;
                                    case 2:
                                        if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                                            uu5Var6.b0();
                                        } else {
                                            v5aVar4.a(0, uu5Var6);
                                        }
                                        break;
                                    default:
                                        if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                                            uu5Var6.b0();
                                        } else {
                                            v5aVar4.a(0, uu5Var6);
                                        }
                                        break;
                                }
                                return woiVar2;
                            }
                        }, uu5Var5), uu5Var5, 54);
                        uu5Var5.r(false);
                        uu5Var5.r(false);
                    }
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 8:
                ((p8e) obj4).d();
                return woiVar;
            default:
                c0j c0jVar = (c0j) obj4;
                final v5a v5aVar4 = (v5a) obj;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= uu5Var6.g(v5aVar4) ? (byte) 4 : (byte) 2;
                }
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    Object obj7 = v5aVar4.b;
                    cnd cndVar = (cnd) uu5Var6.k(yc8.a);
                    boolean zG = uu5Var6.g(c0jVar) | uu5Var6.g(obj7) | uu5Var6.g(cndVar);
                    Object objT3 = uu5Var6.T();
                    if (zG || objT3 == jy1Var) {
                        Bundle bundle = c0jVar.c;
                        vg3 vg3Var = c0jVar.d;
                        szi sziVar = c0jVar.e;
                        bundle.getClass();
                        vg3Var.getClass();
                        sziVar.getClass();
                        y3a y3aVar = c0jVar.a().b;
                        Object objG = y3aVar.g(obj7);
                        if (objG == null) {
                            objG = new a0j(obj7);
                            y3aVar.m(obj7, objG);
                        }
                        uzi uziVar = ((a0j) objG).b;
                        if (cndVar == null) {
                            objT3 = new xzi(uziVar, sziVar, vg3Var, bundle);
                        } else {
                            pq6 pq6VarF = cndVar.f();
                            ss7 ss7VarH = cndVar.h();
                            pq6VarF.getClass();
                            ss7VarH.getClass();
                            objT3 = new yzi(pq6VarF, uziVar, ss7VarH, sziVar, vg3Var, bundle);
                        }
                        uu5Var6.t0(objT3);
                    }
                    wzi wziVar = (wzi) objT3;
                    boolean zI = uu5Var6.i(c0jVar) | uu5Var6.i(obj7);
                    Object objT4 = uu5Var6.T();
                    Object obj8 = objT4;
                    if (zI || objT4 == jy1Var) {
                        i2b i2bVar = new i2b(c0jVar, obj7, (byte) 6);
                        uu5Var6.t0(i2bVar);
                        obj8 = i2bVar;
                    }
                    jn4.c(wziVar, (gt5) obj8, uu5Var6);
                    final byte b6 = 3;
                    ick.c(jd8.a.a(wziVar), ul8.N(1108866301, new ut5() { // from class: hv0
                        @Override // defpackage.ut5
                        public final Object p(Object obj9, Object obj10) {
                            byte b7 = b6;
                            woi woiVar2 = woi.a;
                            v5a v5aVar5 = v5aVar4;
                            uu5 uu5Var7 = (uu5) obj9;
                            int iIntValue7 = ((Integer) obj10).intValue();
                            switch (b7) {
                                case 0:
                                    if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                                        uu5Var7.b0();
                                    } else {
                                        v5aVar5.a(0, uu5Var7);
                                    }
                                    break;
                                case 1:
                                    if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                                        uu5Var7.b0();
                                    } else {
                                        v5aVar5.a(0, uu5Var7);
                                    }
                                    break;
                                case 2:
                                    if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                                        uu5Var7.b0();
                                    } else {
                                        v5aVar5.a(0, uu5Var7);
                                    }
                                    break;
                                default:
                                    if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                                        uu5Var7.b0();
                                    } else {
                                        v5aVar5.a(0, uu5Var7);
                                    }
                                    break;
                            }
                            return woiVar2;
                        }
                    }, uu5Var6), uu5Var6, 56);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ gv0(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
