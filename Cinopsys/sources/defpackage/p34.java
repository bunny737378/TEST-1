package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p34 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ q8g t;

    public /* synthetic */ p34(q8g q8gVar, byte b) {
        this.q = b;
        this.t = q8gVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        final q8g q8gVar = this.t;
        switch (b) {
            case 0:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                final x44 x44Var = q8gVar.a;
                ecb ecbVarC = x44Var.c();
                final byte b2 = 0;
                final byte b3 = 1;
                c44.m(mn7Var, q8gVar, i9g.t, new cz2(-1146101482, true, new s34(ecbVarC, q8gVar, b2)));
                c44.m(mn7Var, q8gVar, i9g.u, new cz2(-772985345, true, new s34(ecbVarC, q8gVar, b3)));
                final byte b4 = 2;
                c44.m(mn7Var, q8gVar, i9g.v, new cz2(1712078366, true, new s34(ecbVarC, q8gVar, b4)));
                final byte b5 = 3;
                c44.m(mn7Var, q8gVar, i9g.w, new cz2(-97825219, true, new s34(ecbVarC, q8gVar, b5)));
                ecb ecbVarC2 = x44Var.c();
                c44.m(mn7Var, q8gVar, i9g.x, new cz2(-38844498, true, new s34(q8gVar, ecbVarC2)));
                c44.m(mn7Var, q8gVar, i9g.y, new cz2(-62764187, true, new s34(ecbVarC2, q8gVar, (byte) 8)));
                c44.m(mn7Var, q8gVar, i9g.z, new cz2(1867466662, true, new s34(ecbVarC2, q8gVar, (byte) 9)));
                c44.m(mn7Var, q8gVar, i9g.A, new cz2(-497269785, true, new s34(ecbVarC2, q8gVar, (byte) 10)));
                c44.m(mn7Var, q8gVar, i9g.B, new cz2(1432961064, true, new s34(ecbVarC2, q8gVar, (byte) 11)));
                c44.m(mn7Var, q8gVar, i9g.C, new cz2(-718926398, true, new wt5() { // from class: u34
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.wt5
                    public final Object n(Object obj2, Object obj3, Object obj4, Object obj5) {
                        quc qucVar;
                        k3b k3bVar;
                        mx6 mx6Var;
                        byte b6 = b2;
                        zu5 zu5Var = zu5.u;
                        zu5 zu5Var2 = zu5.t;
                        woi woiVar2 = woi.a;
                        int i = 0;
                        boolean z = true;
                        q8g q8gVar2 = q8gVar;
                        switch (b6) {
                            case 0:
                                dab dabVar = q8gVar2.j;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var = (uu5) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 129) != 128)) {
                                    uu5Var.b0();
                                } else {
                                    x44 x44Var2 = q8gVar2.a;
                                    mx6 mx6VarB0 = h6e.B0(dabVar, x44Var2.c().e, zu5Var2);
                                    mx6 mx6VarB1 = h6e.B0(dabVar, x44Var2.c().f, zu5Var);
                                    boolean z2 = q8gVar2.a() instanceof v9h;
                                    h3j h3jVar = x44Var2.c().a;
                                    s6e.s(mx6VarB0, mx6VarB1, z2, h3jVar.c > h3jVar.b, q8gVar2.d, q8gVar2.f, null, uu5Var, 0);
                                }
                                break;
                            case 1:
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var2 = (uu5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                                    uu5Var2.b0();
                                    break;
                                } else {
                                    x44 x44Var3 = q8gVar2.a;
                                    dab dabVarR0 = hz1.r0(x44Var3);
                                    y9h y9hVar = x44Var3.b().a;
                                    boolean z3 = y9hVar instanceof v9h;
                                    List listO = bn1.O(new k3b(x44Var3.c().e, zu5Var2), new k3b(x44Var3.c().f, zu5Var));
                                    if (listO.isEmpty()) {
                                        z = false;
                                    } else {
                                        Iterator it = listO.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                k3bVar = (k3b) it.next();
                                                mx6Var = (mx6) k3bVar.q;
                                            } else {
                                                z = false;
                                            }
                                        } while (((k0) h6e.B0(dabVarR0, mx6Var, (zu5) k3bVar.t)).b() >= ((k0) mx6Var).b());
                                    }
                                    ecb ecbVarC3 = x44Var3.c();
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it2 = i9g.M.iterator();
                                    while (true) {
                                        boolean zHasNext = it2.hasNext();
                                        i9g i9gVar = i9g.C;
                                        if (!zHasNext) {
                                            ArrayList arrayList2 = new ArrayList();
                                            int size = arrayList.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj6 = arrayList.get(i2);
                                                i2++;
                                                if (((i9g) obj6) != i9g.F || (qucVar = x44Var3.c().G) == null || qucVar.b >= 10) {
                                                    arrayList2.add(obj6);
                                                }
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int size2 = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size2) {
                                                Object obj7 = arrayList2.get(i3);
                                                i3++;
                                                if (((i9g) obj7) != i9g.G || !c6e.g0(x44Var3.c()) || c6e.l0(x44Var3.c(), z3)) {
                                                    arrayList3.add(obj7);
                                                }
                                            }
                                            ArrayList arrayList4 = new ArrayList();
                                            int size3 = arrayList3.size();
                                            while (i < size3) {
                                                Object obj8 = arrayList3.get(i);
                                                i++;
                                                Integer numN = c44.n((i9g) obj8, y9hVar);
                                                if (numN != null) {
                                                    arrayList4.add(numN);
                                                }
                                            }
                                            Integer numN2 = c44.n(i9gVar, y9hVar);
                                            if (!z) {
                                                numN2 = null;
                                            }
                                            d8g.d(ayc.h0(ql2.f1(bn1.P(numN2), arrayList4)), q8gVar2.d, q8gVar2.e, q8gVar2.f.e, null, uu5Var2, 0);
                                            break;
                                        } else {
                                            Object next = it2.next();
                                            i9g i9gVar2 = (i9g) next;
                                            if (i9gVar2 != i9g.t && i9gVar2 != i9g.v && i9gVar2 != i9g.w && i9gVar2 != i9gVar && i9gVar2 != i9g.D && c6e.k0(ecbVarC3, i9gVar2, z3)) {
                                                arrayList.add(next);
                                            }
                                        }
                                    }
                                }
                                break;
                            case 2:
                                et5 et5Var = (et5) obj2;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var3 = (uu5) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                et5Var.getClass();
                                if ((iIntValue3 & 6) == 0) {
                                    iIntValue3 |= uu5Var3.i(et5Var) ? 4 : 2;
                                }
                                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 131) != 130)) {
                                    uu5Var3.b0();
                                } else {
                                    z6e.B(q8gVar2.a.c(), q8gVar2.a() instanceof v9h, q8gVar2.d, q8gVar2.e, et5Var, null, uu5Var3, (iIntValue3 << 12) & 57344);
                                }
                                break;
                            default:
                                et5 et5Var2 = (et5) obj2;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var4 = (uu5) obj4;
                                int iIntValue4 = ((Integer) obj5).intValue();
                                et5Var2.getClass();
                                if ((iIntValue4 & 6) == 0) {
                                    iIntValue4 |= uu5Var4.i(et5Var2) ? 4 : 2;
                                }
                                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 131) != 130)) {
                                    uu5Var4.b0();
                                } else {
                                    quc qucVar2 = q8gVar2.a.c().G;
                                    if (qucVar2 != null) {
                                        uu5Var4.i0(677629228);
                                        z6e.n(qucVar2, q8gVar2.d, q8gVar2.e, et5Var2, null, uu5Var4, (iIntValue4 << 9) & 7168);
                                        uu5Var4.r(false);
                                    } else {
                                        uu5Var4.i0(677629227);
                                        uu5Var4.r(false);
                                    }
                                }
                                break;
                        }
                        return woiVar2;
                    }
                }));
                c44.m(mn7Var, q8gVar, i9g.D, new cz2(-2037228039, true, new wt5() { // from class: u34
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.wt5
                    public final Object n(Object obj2, Object obj3, Object obj4, Object obj5) {
                        quc qucVar;
                        k3b k3bVar;
                        mx6 mx6Var;
                        byte b6 = b3;
                        zu5 zu5Var = zu5.u;
                        zu5 zu5Var2 = zu5.t;
                        woi woiVar2 = woi.a;
                        int i = 0;
                        boolean z = true;
                        q8g q8gVar2 = q8gVar;
                        switch (b6) {
                            case 0:
                                dab dabVar = q8gVar2.j;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var = (uu5) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 129) != 128)) {
                                    uu5Var.b0();
                                } else {
                                    x44 x44Var2 = q8gVar2.a;
                                    mx6 mx6VarB0 = h6e.B0(dabVar, x44Var2.c().e, zu5Var2);
                                    mx6 mx6VarB1 = h6e.B0(dabVar, x44Var2.c().f, zu5Var);
                                    boolean z2 = q8gVar2.a() instanceof v9h;
                                    h3j h3jVar = x44Var2.c().a;
                                    s6e.s(mx6VarB0, mx6VarB1, z2, h3jVar.c > h3jVar.b, q8gVar2.d, q8gVar2.f, null, uu5Var, 0);
                                }
                                break;
                            case 1:
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var2 = (uu5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                                    uu5Var2.b0();
                                    break;
                                } else {
                                    x44 x44Var3 = q8gVar2.a;
                                    dab dabVarR0 = hz1.r0(x44Var3);
                                    y9h y9hVar = x44Var3.b().a;
                                    boolean z3 = y9hVar instanceof v9h;
                                    List listO = bn1.O(new k3b(x44Var3.c().e, zu5Var2), new k3b(x44Var3.c().f, zu5Var));
                                    if (listO.isEmpty()) {
                                        z = false;
                                    } else {
                                        Iterator it = listO.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                k3bVar = (k3b) it.next();
                                                mx6Var = (mx6) k3bVar.q;
                                            } else {
                                                z = false;
                                            }
                                        } while (((k0) h6e.B0(dabVarR0, mx6Var, (zu5) k3bVar.t)).b() >= ((k0) mx6Var).b());
                                    }
                                    ecb ecbVarC3 = x44Var3.c();
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it2 = i9g.M.iterator();
                                    while (true) {
                                        boolean zHasNext = it2.hasNext();
                                        i9g i9gVar = i9g.C;
                                        if (!zHasNext) {
                                            ArrayList arrayList2 = new ArrayList();
                                            int size = arrayList.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj6 = arrayList.get(i2);
                                                i2++;
                                                if (((i9g) obj6) != i9g.F || (qucVar = x44Var3.c().G) == null || qucVar.b >= 10) {
                                                    arrayList2.add(obj6);
                                                }
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int size2 = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size2) {
                                                Object obj7 = arrayList2.get(i3);
                                                i3++;
                                                if (((i9g) obj7) != i9g.G || !c6e.g0(x44Var3.c()) || c6e.l0(x44Var3.c(), z3)) {
                                                    arrayList3.add(obj7);
                                                }
                                            }
                                            ArrayList arrayList4 = new ArrayList();
                                            int size3 = arrayList3.size();
                                            while (i < size3) {
                                                Object obj8 = arrayList3.get(i);
                                                i++;
                                                Integer numN = c44.n((i9g) obj8, y9hVar);
                                                if (numN != null) {
                                                    arrayList4.add(numN);
                                                }
                                            }
                                            Integer numN2 = c44.n(i9gVar, y9hVar);
                                            if (!z) {
                                                numN2 = null;
                                            }
                                            d8g.d(ayc.h0(ql2.f1(bn1.P(numN2), arrayList4)), q8gVar2.d, q8gVar2.e, q8gVar2.f.e, null, uu5Var2, 0);
                                            break;
                                        } else {
                                            Object next = it2.next();
                                            i9g i9gVar2 = (i9g) next;
                                            if (i9gVar2 != i9g.t && i9gVar2 != i9g.v && i9gVar2 != i9g.w && i9gVar2 != i9gVar && i9gVar2 != i9g.D && c6e.k0(ecbVarC3, i9gVar2, z3)) {
                                                arrayList.add(next);
                                            }
                                        }
                                    }
                                }
                                break;
                            case 2:
                                et5 et5Var = (et5) obj2;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var3 = (uu5) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                et5Var.getClass();
                                if ((iIntValue3 & 6) == 0) {
                                    iIntValue3 |= uu5Var3.i(et5Var) ? 4 : 2;
                                }
                                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 131) != 130)) {
                                    uu5Var3.b0();
                                } else {
                                    z6e.B(q8gVar2.a.c(), q8gVar2.a() instanceof v9h, q8gVar2.d, q8gVar2.e, et5Var, null, uu5Var3, (iIntValue3 << 12) & 57344);
                                }
                                break;
                            default:
                                et5 et5Var2 = (et5) obj2;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var4 = (uu5) obj4;
                                int iIntValue4 = ((Integer) obj5).intValue();
                                et5Var2.getClass();
                                if ((iIntValue4 & 6) == 0) {
                                    iIntValue4 |= uu5Var4.i(et5Var2) ? 4 : 2;
                                }
                                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 131) != 130)) {
                                    uu5Var4.b0();
                                } else {
                                    quc qucVar2 = q8gVar2.a.c().G;
                                    if (qucVar2 != null) {
                                        uu5Var4.i0(677629228);
                                        z6e.n(qucVar2, q8gVar2.d, q8gVar2.e, et5Var2, null, uu5Var4, (iIntValue4 << 9) & 7168);
                                        uu5Var4.r(false);
                                    } else {
                                        uu5Var4.i0(677629227);
                                        uu5Var4.r(false);
                                    }
                                }
                                break;
                        }
                        return woiVar2;
                    }
                }));
                c44.m(mn7Var, q8gVar, i9g.E, new cz2(-1421151801, true, new s34(x44Var.c(), q8gVar, (byte) 4)));
                c44.m(mn7Var, q8gVar, i9g.F, new cz2(1768411481, true, new wt5() { // from class: u34
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.wt5
                    public final Object n(Object obj2, Object obj3, Object obj4, Object obj5) {
                        quc qucVar;
                        k3b k3bVar;
                        mx6 mx6Var;
                        byte b6 = b5;
                        zu5 zu5Var = zu5.u;
                        zu5 zu5Var2 = zu5.t;
                        woi woiVar2 = woi.a;
                        int i = 0;
                        boolean z = true;
                        q8g q8gVar2 = q8gVar;
                        switch (b6) {
                            case 0:
                                dab dabVar = q8gVar2.j;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var = (uu5) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 129) != 128)) {
                                    uu5Var.b0();
                                } else {
                                    x44 x44Var2 = q8gVar2.a;
                                    mx6 mx6VarB0 = h6e.B0(dabVar, x44Var2.c().e, zu5Var2);
                                    mx6 mx6VarB1 = h6e.B0(dabVar, x44Var2.c().f, zu5Var);
                                    boolean z2 = q8gVar2.a() instanceof v9h;
                                    h3j h3jVar = x44Var2.c().a;
                                    s6e.s(mx6VarB0, mx6VarB1, z2, h3jVar.c > h3jVar.b, q8gVar2.d, q8gVar2.f, null, uu5Var, 0);
                                }
                                break;
                            case 1:
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var2 = (uu5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                                    uu5Var2.b0();
                                    break;
                                } else {
                                    x44 x44Var3 = q8gVar2.a;
                                    dab dabVarR0 = hz1.r0(x44Var3);
                                    y9h y9hVar = x44Var3.b().a;
                                    boolean z3 = y9hVar instanceof v9h;
                                    List listO = bn1.O(new k3b(x44Var3.c().e, zu5Var2), new k3b(x44Var3.c().f, zu5Var));
                                    if (listO.isEmpty()) {
                                        z = false;
                                    } else {
                                        Iterator it = listO.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                k3bVar = (k3b) it.next();
                                                mx6Var = (mx6) k3bVar.q;
                                            } else {
                                                z = false;
                                            }
                                        } while (((k0) h6e.B0(dabVarR0, mx6Var, (zu5) k3bVar.t)).b() >= ((k0) mx6Var).b());
                                    }
                                    ecb ecbVarC3 = x44Var3.c();
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it2 = i9g.M.iterator();
                                    while (true) {
                                        boolean zHasNext = it2.hasNext();
                                        i9g i9gVar = i9g.C;
                                        if (!zHasNext) {
                                            ArrayList arrayList2 = new ArrayList();
                                            int size = arrayList.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj6 = arrayList.get(i2);
                                                i2++;
                                                if (((i9g) obj6) != i9g.F || (qucVar = x44Var3.c().G) == null || qucVar.b >= 10) {
                                                    arrayList2.add(obj6);
                                                }
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int size2 = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size2) {
                                                Object obj7 = arrayList2.get(i3);
                                                i3++;
                                                if (((i9g) obj7) != i9g.G || !c6e.g0(x44Var3.c()) || c6e.l0(x44Var3.c(), z3)) {
                                                    arrayList3.add(obj7);
                                                }
                                            }
                                            ArrayList arrayList4 = new ArrayList();
                                            int size3 = arrayList3.size();
                                            while (i < size3) {
                                                Object obj8 = arrayList3.get(i);
                                                i++;
                                                Integer numN = c44.n((i9g) obj8, y9hVar);
                                                if (numN != null) {
                                                    arrayList4.add(numN);
                                                }
                                            }
                                            Integer numN2 = c44.n(i9gVar, y9hVar);
                                            if (!z) {
                                                numN2 = null;
                                            }
                                            d8g.d(ayc.h0(ql2.f1(bn1.P(numN2), arrayList4)), q8gVar2.d, q8gVar2.e, q8gVar2.f.e, null, uu5Var2, 0);
                                            break;
                                        } else {
                                            Object next = it2.next();
                                            i9g i9gVar2 = (i9g) next;
                                            if (i9gVar2 != i9g.t && i9gVar2 != i9g.v && i9gVar2 != i9g.w && i9gVar2 != i9gVar && i9gVar2 != i9g.D && c6e.k0(ecbVarC3, i9gVar2, z3)) {
                                                arrayList.add(next);
                                            }
                                        }
                                    }
                                }
                                break;
                            case 2:
                                et5 et5Var = (et5) obj2;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var3 = (uu5) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                et5Var.getClass();
                                if ((iIntValue3 & 6) == 0) {
                                    iIntValue3 |= uu5Var3.i(et5Var) ? 4 : 2;
                                }
                                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 131) != 130)) {
                                    uu5Var3.b0();
                                } else {
                                    z6e.B(q8gVar2.a.c(), q8gVar2.a() instanceof v9h, q8gVar2.d, q8gVar2.e, et5Var, null, uu5Var3, (iIntValue3 << 12) & 57344);
                                }
                                break;
                            default:
                                et5 et5Var2 = (et5) obj2;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var4 = (uu5) obj4;
                                int iIntValue4 = ((Integer) obj5).intValue();
                                et5Var2.getClass();
                                if ((iIntValue4 & 6) == 0) {
                                    iIntValue4 |= uu5Var4.i(et5Var2) ? 4 : 2;
                                }
                                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 131) != 130)) {
                                    uu5Var4.b0();
                                } else {
                                    quc qucVar2 = q8gVar2.a.c().G;
                                    if (qucVar2 != null) {
                                        uu5Var4.i0(677629228);
                                        z6e.n(qucVar2, q8gVar2.d, q8gVar2.e, et5Var2, null, uu5Var4, (iIntValue4 << 9) & 7168);
                                        uu5Var4.r(false);
                                    } else {
                                        uu5Var4.i0(677629227);
                                        uu5Var4.r(false);
                                    }
                                }
                                break;
                        }
                        return woiVar2;
                    }
                }));
                c44.m(mn7Var, q8gVar, i9g.G, new cz2(-1264733992, true, new wt5() { // from class: u34
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.wt5
                    public final Object n(Object obj2, Object obj3, Object obj4, Object obj5) {
                        quc qucVar;
                        k3b k3bVar;
                        mx6 mx6Var;
                        byte b6 = b4;
                        zu5 zu5Var = zu5.u;
                        zu5 zu5Var2 = zu5.t;
                        woi woiVar2 = woi.a;
                        int i = 0;
                        boolean z = true;
                        q8g q8gVar2 = q8gVar;
                        switch (b6) {
                            case 0:
                                dab dabVar = q8gVar2.j;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var = (uu5) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 129) != 128)) {
                                    uu5Var.b0();
                                } else {
                                    x44 x44Var2 = q8gVar2.a;
                                    mx6 mx6VarB0 = h6e.B0(dabVar, x44Var2.c().e, zu5Var2);
                                    mx6 mx6VarB1 = h6e.B0(dabVar, x44Var2.c().f, zu5Var);
                                    boolean z2 = q8gVar2.a() instanceof v9h;
                                    h3j h3jVar = x44Var2.c().a;
                                    s6e.s(mx6VarB0, mx6VarB1, z2, h3jVar.c > h3jVar.b, q8gVar2.d, q8gVar2.f, null, uu5Var, 0);
                                }
                                break;
                            case 1:
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var2 = (uu5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                                    uu5Var2.b0();
                                    break;
                                } else {
                                    x44 x44Var3 = q8gVar2.a;
                                    dab dabVarR0 = hz1.r0(x44Var3);
                                    y9h y9hVar = x44Var3.b().a;
                                    boolean z3 = y9hVar instanceof v9h;
                                    List listO = bn1.O(new k3b(x44Var3.c().e, zu5Var2), new k3b(x44Var3.c().f, zu5Var));
                                    if (listO.isEmpty()) {
                                        z = false;
                                    } else {
                                        Iterator it = listO.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                k3bVar = (k3b) it.next();
                                                mx6Var = (mx6) k3bVar.q;
                                            } else {
                                                z = false;
                                            }
                                        } while (((k0) h6e.B0(dabVarR0, mx6Var, (zu5) k3bVar.t)).b() >= ((k0) mx6Var).b());
                                    }
                                    ecb ecbVarC3 = x44Var3.c();
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it2 = i9g.M.iterator();
                                    while (true) {
                                        boolean zHasNext = it2.hasNext();
                                        i9g i9gVar = i9g.C;
                                        if (!zHasNext) {
                                            ArrayList arrayList2 = new ArrayList();
                                            int size = arrayList.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj6 = arrayList.get(i2);
                                                i2++;
                                                if (((i9g) obj6) != i9g.F || (qucVar = x44Var3.c().G) == null || qucVar.b >= 10) {
                                                    arrayList2.add(obj6);
                                                }
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int size2 = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size2) {
                                                Object obj7 = arrayList2.get(i3);
                                                i3++;
                                                if (((i9g) obj7) != i9g.G || !c6e.g0(x44Var3.c()) || c6e.l0(x44Var3.c(), z3)) {
                                                    arrayList3.add(obj7);
                                                }
                                            }
                                            ArrayList arrayList4 = new ArrayList();
                                            int size3 = arrayList3.size();
                                            while (i < size3) {
                                                Object obj8 = arrayList3.get(i);
                                                i++;
                                                Integer numN = c44.n((i9g) obj8, y9hVar);
                                                if (numN != null) {
                                                    arrayList4.add(numN);
                                                }
                                            }
                                            Integer numN2 = c44.n(i9gVar, y9hVar);
                                            if (!z) {
                                                numN2 = null;
                                            }
                                            d8g.d(ayc.h0(ql2.f1(bn1.P(numN2), arrayList4)), q8gVar2.d, q8gVar2.e, q8gVar2.f.e, null, uu5Var2, 0);
                                            break;
                                        } else {
                                            Object next = it2.next();
                                            i9g i9gVar2 = (i9g) next;
                                            if (i9gVar2 != i9g.t && i9gVar2 != i9g.v && i9gVar2 != i9g.w && i9gVar2 != i9gVar && i9gVar2 != i9g.D && c6e.k0(ecbVarC3, i9gVar2, z3)) {
                                                arrayList.add(next);
                                            }
                                        }
                                    }
                                }
                                break;
                            case 2:
                                et5 et5Var = (et5) obj2;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var3 = (uu5) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                et5Var.getClass();
                                if ((iIntValue3 & 6) == 0) {
                                    iIntValue3 |= uu5Var3.i(et5Var) ? 4 : 2;
                                }
                                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 131) != 130)) {
                                    uu5Var3.b0();
                                } else {
                                    z6e.B(q8gVar2.a.c(), q8gVar2.a() instanceof v9h, q8gVar2.d, q8gVar2.e, et5Var, null, uu5Var3, (iIntValue3 << 12) & 57344);
                                }
                                break;
                            default:
                                et5 et5Var2 = (et5) obj2;
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var4 = (uu5) obj4;
                                int iIntValue4 = ((Integer) obj5).intValue();
                                et5Var2.getClass();
                                if ((iIntValue4 & 6) == 0) {
                                    iIntValue4 |= uu5Var4.i(et5Var2) ? 4 : 2;
                                }
                                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 131) != 130)) {
                                    uu5Var4.b0();
                                } else {
                                    quc qucVar2 = q8gVar2.a.c().G;
                                    if (qucVar2 != null) {
                                        uu5Var4.i0(677629228);
                                        z6e.n(qucVar2, q8gVar2.d, q8gVar2.e, et5Var2, null, uu5Var4, (iIntValue4 << 9) & 7168);
                                        uu5Var4.r(false);
                                    } else {
                                        uu5Var4.i0(677629227);
                                        uu5Var4.r(false);
                                    }
                                }
                                break;
                        }
                        return woiVar2;
                    }
                }));
                final ecb ecbVarC3 = x44Var.c();
                c44.m(mn7Var, q8gVar, i9g.H, new cz2(234200792, true, new wt5() { // from class: v34
                    @Override // defpackage.wt5
                    public final Object n(Object obj2, Object obj3, Object obj4, Object obj5) {
                        byte b6 = b3;
                        woi woiVar2 = woi.a;
                        q8g q8gVar2 = q8gVar;
                        x44 x44Var2 = x44Var;
                        ecb ecbVar = ecbVarC3;
                        switch (b6) {
                            case 0:
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var = (uu5) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 129) != 128)) {
                                    uu5Var.b0();
                                } else {
                                    s6e.q(ecbVar.r, new n15(x44Var2.t, x44Var2.u, x44Var2.v), q8gVar2.g, q8gVar2.d, q8gVar2.f, null, uu5Var, 0);
                                }
                                break;
                            default:
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var2 = (uu5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                                    uu5Var2.b0();
                                } else {
                                    s6e.g(ecbVar.o, ecbVar.p, ecbVar.q, new n15(x44Var2.k, x44Var2.l, x44Var2.m), new n15(x44Var2.n, x44Var2.o, x44Var2.p), new n15(x44Var2.q, x44Var2.r, x44Var2.s), x44Var2.g, !(q8gVar2.a() instanceof v9h), q8gVar2.g, q8gVar2.d, q8gVar2.f, null, q8gVar2.a(), uu5Var2, 0);
                                }
                                break;
                        }
                        return woiVar2;
                    }
                }));
                final ecb ecbVarC4 = x44Var.c();
                c44.m(mn7Var, q8gVar, i9g.I, new cz2(718750511, true, new s34(ecbVarC4, q8gVar, (byte) 5)));
                c44.m(mn7Var, q8gVar, i9g.J, new cz2(-793234138, true, new wt5() { // from class: v34
                    @Override // defpackage.wt5
                    public final Object n(Object obj2, Object obj3, Object obj4, Object obj5) {
                        byte b6 = b2;
                        woi woiVar2 = woi.a;
                        q8g q8gVar2 = q8gVar;
                        x44 x44Var2 = x44Var;
                        ecb ecbVar = ecbVarC4;
                        switch (b6) {
                            case 0:
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var = (uu5) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 129) != 128)) {
                                    uu5Var.b0();
                                } else {
                                    s6e.q(ecbVar.r, new n15(x44Var2.t, x44Var2.u, x44Var2.v), q8gVar2.g, q8gVar2.d, q8gVar2.f, null, uu5Var, 0);
                                }
                                break;
                            default:
                                ((Boolean) obj3).getClass();
                                uu5 uu5Var2 = (uu5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                ((et5) obj2).getClass();
                                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                                    uu5Var2.b0();
                                } else {
                                    s6e.g(ecbVar.o, ecbVar.p, ecbVar.q, new n15(x44Var2.k, x44Var2.l, x44Var2.m), new n15(x44Var2.n, x44Var2.o, x44Var2.p), new n15(x44Var2.q, x44Var2.r, x44Var2.s), x44Var2.g, !(q8gVar2.a() instanceof v9h), q8gVar2.g, q8gVar2.d, q8gVar2.f, null, q8gVar2.a(), uu5Var2, 0);
                                }
                                break;
                        }
                        return woiVar2;
                    }
                }));
                c44.m(mn7Var, q8gVar, i9g.K, new cz2(-1267260121, true, new s34(ecbVarC4, q8gVar, (byte) 6)));
                break;
            default:
                y9h y9hVar = (y9h) obj;
                y9hVar.getClass();
                q8gVar.g.j(new d34(y9hVar));
                break;
        }
        return woiVar;
    }
}
