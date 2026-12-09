package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u9c implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lcc t;

    public /* synthetic */ u9c(lcc lccVar, byte b) {
        this.q = b;
        this.t = lccVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    @Override // defpackage.et5
    public final Object b() {
        List listG0;
        List listG1;
        byte b = this.q;
        final ?? r1 = 0;
        int i = 0;
        final byte b2 = 1;
        mp4 mp4Var = mp4.q;
        Object objF1 = null;
        final lcc lccVar = this.t;
        switch (b) {
            case 0:
                lccVar.getClass();
                deb debVar = lccVar.b1;
                deb debVar2 = lccVar.V0;
                mx6 mx6Var = lccVar.d;
                if (mx6Var == null) {
                    return null;
                }
                t3c t3cVar = lccVar.L0;
                boolean z = lccVar.a;
                String str = t3cVar.c;
                deb debVar3 = t3cVar.h;
                List list = mx6Var;
                if (!xcg.X0(str)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : mx6Var) {
                        if (xcg.K0(((l1f) obj).c, str, true)) {
                            arrayList.add(obj);
                        }
                    }
                    list = arrayList;
                }
                List listG = qsh.g(list, t3cVar.a, t3cVar.b, z);
                if (!t3cVar.g.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listG) {
                        Integer num = ((l1f) obj2).b;
                        if (num != null && lccVar.t1.contains(num)) {
                            arrayList2.add(obj2);
                        }
                    }
                    listG = arrayList2;
                }
                if (!debVar3.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : listG) {
                        List list2 = ((l1f) obj3).q;
                        if (!list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (debVar3.contains((String) it.next())) {
                                    arrayList3.add(obj3);
                                }
                                break;
                            }
                        }
                    }
                    listG = arrayList3;
                }
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : listG) {
                    if (debVar2.contains(((l1f) obj4).a)) {
                        arrayList4.add(obj4);
                    } else {
                        arrayList5.add(obj4);
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                int size = arrayList5.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj5 = arrayList5.get(i2);
                    i2++;
                    l1f l1fVar = (l1f) obj5;
                    if (!debVar.contains(l1fVar.a) || debVar2.contains(l1fVar.a)) {
                        arrayList7.add(obj5);
                    } else {
                        arrayList6.add(obj5);
                    }
                }
                ?? F1 = ql2.f1(ql2.f1(arrayList4, arrayList7), arrayList6);
                if (t3cVar.e) {
                    ArrayList arrayList8 = new ArrayList();
                    int size2 = F1.size();
                    while (i < size2) {
                        Object obj6 = F1.get(i);
                        i++;
                        if (debVar.contains(((l1f) obj6).a)) {
                            arrayList8.add(obj6);
                        }
                    }
                    return new h7j(arrayList8, mp4Var);
                }
                ArrayList arrayList9 = new ArrayList();
                int size3 = F1.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj7 = F1.get(i3);
                    i3++;
                    l1f l1fVar2 = (l1f) obj7;
                    if (debVar2.contains(l1fVar2.a) || !debVar.contains(l1fVar2.a)) {
                        arrayList9.add(obj7);
                    }
                }
                ArrayList arrayList10 = new ArrayList();
                int size4 = F1.size();
                while (r1 < size4) {
                    Object obj8 = F1.get(r1);
                    r1++;
                    l1f l1fVar3 = (l1f) obj8;
                    if (debVar.contains(l1fVar3.a) && !debVar2.contains(l1fVar3.a)) {
                        arrayList10.add(obj8);
                    }
                }
                return new h7j(arrayList10, arrayList9);
            case 1:
                lccVar.getClass();
                mx6 mx6Var2 = lccVar.f;
                if (mx6Var2 != null) {
                    t3c t3cVar2 = lccVar.M0;
                    List listS = dbb.s(mx6Var2, t3cVar2, lccVar.a);
                    deb debVar4 = t3cVar2.h;
                    if (t3cVar2.d) {
                        gu3 gu3Var = gu3.a;
                        String strB = gu3.B();
                        ArrayList arrayList11 = new ArrayList();
                        for (Object obj9 : listS) {
                            String str2 = ((m0f) obj9).j;
                            if (str2 != null && !xcg.X0(str2) && str2.compareTo(strB) < 0) {
                                arrayList11.add(obj9);
                            }
                        }
                        listS = arrayList11;
                    }
                    if (!t3cVar2.g.isEmpty()) {
                        ArrayList arrayList12 = new ArrayList();
                        for (Object obj10 : listS) {
                            Integer num2 = ((m0f) obj10).b;
                            if (num2 != null && lccVar.t1.contains(num2)) {
                                arrayList12.add(obj10);
                            }
                        }
                        listS = arrayList12;
                    }
                    if (!debVar4.isEmpty()) {
                        ArrayList arrayList13 = new ArrayList();
                        for (Object obj11 : listS) {
                            List list3 = ((m0f) obj11).s;
                            if (list3 == null || !list3.isEmpty()) {
                                Iterator it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    if (debVar4.contains((String) it2.next())) {
                                        arrayList13.add(obj11);
                                    }
                                    break;
                                }
                            }
                        }
                        listS = arrayList13;
                    }
                    ArrayList arrayList14 = new ArrayList();
                    ArrayList arrayList15 = new ArrayList();
                    for (Object obj12 : listS) {
                        if (lccVar.W0.contains(((m0f) obj12).a)) {
                            arrayList14.add(obj12);
                        } else {
                            arrayList15.add(obj12);
                        }
                    }
                    objF1 = ql2.f1(arrayList14, arrayList15);
                }
                return objF1 != null ? objF1 : mp4Var;
            case 2:
                lccVar.getClass();
                mx6 mx6Var3 = lccVar.i;
                if (mx6Var3 != null) {
                    t3c t3cVar3 = lccVar.N0;
                    List listS2 = dbb.s(mx6Var3, t3cVar3, lccVar.a);
                    deb debVar5 = t3cVar3.f;
                    deb debVar6 = t3cVar3.h;
                    if (!t3cVar3.g.isEmpty()) {
                        ArrayList arrayList16 = new ArrayList();
                        for (Object obj13 : listS2) {
                            Integer num3 = ((m0f) obj13).b;
                            if (num3 != null && lccVar.t1.contains(num3)) {
                                arrayList16.add(obj13);
                            }
                        }
                        listS2 = arrayList16;
                    }
                    if (!debVar6.isEmpty()) {
                        ArrayList arrayList17 = new ArrayList();
                        for (Object obj14 : listS2) {
                            List list4 = ((m0f) obj14).s;
                            if (list4 == null || !list4.isEmpty()) {
                                Iterator it3 = list4.iterator();
                                while (it3.hasNext()) {
                                    if (debVar6.contains((String) it3.next())) {
                                        arrayList17.add(obj14);
                                    }
                                    break;
                                }
                            }
                        }
                        listS2 = arrayList17;
                    }
                    if (lccVar.I0 && !debVar5.isEmpty()) {
                        ArrayList arrayList18 = new ArrayList();
                        for (Object obj15 : listS2) {
                            String strK = ncc.k(((m0f) obj15).A);
                            if (strK == null || !debVar5.contains(strK)) {
                                arrayList18.add(obj15);
                            }
                        }
                        listS2 = arrayList18;
                    }
                    ArrayList arrayList19 = new ArrayList();
                    ArrayList arrayList20 = new ArrayList();
                    for (Object obj16 : listS2) {
                        if (lccVar.X0.contains(((m0f) obj16).a)) {
                            arrayList19.add(obj16);
                        } else {
                            arrayList20.add(obj16);
                        }
                    }
                    objF1 = ql2.f1(arrayList19, arrayList20);
                }
                return objF1 != null ? objF1 : mp4Var;
            case 3:
                lccVar.getClass();
                v2 v2Var = lccVar.s;
                if (v2Var != null) {
                    return dbb.b0(v2Var, lccVar.w, new jac((byte) 25));
                }
                return null;
            case 4:
                lccVar.getClass();
                ik4 ik4Var = lccVar.M;
                mx6 mx6Var4 = lccVar.F;
                if (mx6Var4 != null) {
                    String str3 = ik4Var.c;
                    List list5 = mx6Var4;
                    if (!xcg.X0(str3)) {
                        ArrayList arrayList21 = new ArrayList();
                        for (Object obj17 : mx6Var4) {
                            if (xcg.K0(((pk4) obj17).c, str3, true)) {
                                arrayList21.add(obj17);
                            }
                        }
                        list5 = arrayList21;
                    }
                    listG0 = dbb.g0(list5, ik4Var, new gt5() { // from class: zec
                        @Override // defpackage.gt5
                        public final Object j(Object obj18) {
                            byte b3 = r1;
                            lcc lccVar2 = lccVar;
                            switch (b3) {
                                case 0:
                                    pk4 pk4Var = (pk4) obj18;
                                    pk4Var.getClass();
                                    return ul8.X(pk4Var.c, lccVar2.a);
                                case 1:
                                    lk4 lk4Var = (lk4) obj18;
                                    lk4Var.getClass();
                                    return ul8.X(lk4Var.c, lccVar2.a);
                                default:
                                    jk4 jk4Var = (jk4) obj18;
                                    jk4Var.getClass();
                                    return ul8.X(jk4Var.c, lccVar2.a);
                            }
                        }
                    }, new jac((byte) 21));
                } else {
                    listG0 = null;
                }
                if (listG0 != null) {
                    return ayc.k0(listG0);
                }
                return null;
            case 5:
                lccVar.getClass();
                ik4 ik4Var2 = lccVar.M;
                mx6 mx6Var5 = lccVar.G;
                if (mx6Var5 != null) {
                    String str4 = ik4Var2.c;
                    List list6 = mx6Var5;
                    if (!xcg.X0(str4)) {
                        ArrayList arrayList22 = new ArrayList();
                        for (Object obj18 : mx6Var5) {
                            if (xcg.K0(((lk4) obj18).c, str4, true)) {
                                arrayList22.add(obj18);
                            }
                        }
                        list6 = arrayList22;
                    }
                    listG1 = dbb.g0(list6, ik4Var2, new gt5() { // from class: zec
                        @Override // defpackage.gt5
                        public final Object j(Object obj19) {
                            byte b3 = b2;
                            lcc lccVar2 = lccVar;
                            switch (b3) {
                                case 0:
                                    pk4 pk4Var = (pk4) obj19;
                                    pk4Var.getClass();
                                    return ul8.X(pk4Var.c, lccVar2.a);
                                case 1:
                                    lk4 lk4Var = (lk4) obj19;
                                    lk4Var.getClass();
                                    return ul8.X(lk4Var.c, lccVar2.a);
                                default:
                                    jk4 jk4Var = (jk4) obj19;
                                    jk4Var.getClass();
                                    return ul8.X(jk4Var.c, lccVar2.a);
                            }
                        }
                    }, new jac((byte) 22));
                } else {
                    listG1 = null;
                }
                if (listG1 != null) {
                    return ayc.k0(listG1);
                }
                return null;
            case 6:
                lccVar.getClass();
                mx6 mx6Var6 = lccVar.b;
                if (mx6Var6 != null) {
                    t3c t3cVar4 = lccVar.J0;
                    List listR = dbb.r(mx6Var6, t3cVar4, lccVar.a);
                    deb debVar7 = t3cVar4.h;
                    if (!t3cVar4.g.isEmpty()) {
                        ArrayList arrayList23 = new ArrayList();
                        for (Object obj19 : listR) {
                            Integer num4 = ((q0a) obj19).b;
                            if (num4 != null && lccVar.u1.contains(num4)) {
                                arrayList23.add(obj19);
                            }
                        }
                        listR = arrayList23;
                    }
                    if (!debVar7.isEmpty()) {
                        ArrayList arrayList24 = new ArrayList();
                        for (Object obj20 : listR) {
                            List list7 = ((q0a) obj20).q;
                            if (list7 == null || !list7.isEmpty()) {
                                Iterator it4 = list7.iterator();
                                while (it4.hasNext()) {
                                    if (debVar7.contains((String) it4.next())) {
                                        arrayList24.add(obj20);
                                    }
                                    break;
                                }
                            }
                        }
                        listR = arrayList24;
                    }
                    ArrayList arrayList25 = new ArrayList();
                    ArrayList arrayList26 = new ArrayList();
                    for (Object obj21 : listR) {
                        if (lccVar.T0.contains(((q0a) obj21).a)) {
                            arrayList25.add(obj21);
                        } else {
                            arrayList26.add(obj21);
                        }
                    }
                    objF1 = ql2.f1(arrayList25, arrayList26);
                }
                return objF1 != null ? objF1 : mp4Var;
            case 7:
                lccVar.getClass();
                mx6 mx6Var7 = lccVar.c;
                if (mx6Var7 != null) {
                    t3c t3cVar5 = lccVar.K0;
                    List listR2 = dbb.r(mx6Var7, t3cVar5, lccVar.a);
                    deb debVar8 = t3cVar5.h;
                    if (t3cVar5.d) {
                        gu3 gu3Var2 = gu3.a;
                        String strM = gu3.M();
                        ArrayList arrayList27 = new ArrayList();
                        for (Object obj22 : listR2) {
                            String str5 = ((q0a) obj22).i;
                            if (str5 != null && !xcg.X0(str5) && str5.compareTo(strM) <= 0) {
                                arrayList27.add(obj22);
                            }
                        }
                        listR2 = arrayList27;
                    }
                    if (!t3cVar5.g.isEmpty()) {
                        ArrayList arrayList28 = new ArrayList();
                        for (Object obj23 : listR2) {
                            Integer num5 = ((q0a) obj23).b;
                            if (num5 != null && lccVar.u1.contains(num5)) {
                                arrayList28.add(obj23);
                            }
                        }
                        listR2 = arrayList28;
                    }
                    if (!debVar8.isEmpty()) {
                        ArrayList arrayList29 = new ArrayList();
                        for (Object obj24 : listR2) {
                            List list8 = ((q0a) obj24).q;
                            if (list8 == null || !list8.isEmpty()) {
                                Iterator it5 = list8.iterator();
                                while (it5.hasNext()) {
                                    if (debVar8.contains((String) it5.next())) {
                                        arrayList29.add(obj24);
                                    }
                                    break;
                                }
                            }
                        }
                        listR2 = arrayList29;
                    }
                    ArrayList arrayList30 = new ArrayList();
                    ArrayList arrayList31 = new ArrayList();
                    for (Object obj25 : listR2) {
                        if (lccVar.U0.contains(((q0a) obj25).a)) {
                            arrayList30.add(obj25);
                        } else {
                            arrayList31.add(obj25);
                        }
                    }
                    objF1 = ql2.f1(arrayList30, arrayList31);
                }
                return objF1 != null ? objF1 : mp4Var;
            case 8:
                lccVar.getClass();
                v2 v2Var2 = lccVar.n;
                if (v2Var2 != null) {
                    return dbb.b0(v2Var2, lccVar.q, new jac((byte) 23));
                }
                return null;
            default:
                lccVar.getClass();
                ik4 ik4Var3 = lccVar.L;
                mx6 mx6Var8 = lccVar.E;
                if (mx6Var8 != null) {
                    String str6 = ik4Var3.c;
                    List list9 = mx6Var8;
                    if (!xcg.X0(str6)) {
                        ArrayList arrayList32 = new ArrayList();
                        for (Object obj26 : mx6Var8) {
                            if (xcg.K0(((jk4) obj26).c, str6, true)) {
                                arrayList32.add(obj26);
                            }
                        }
                        list9 = arrayList32;
                    }
                    final byte b3 = 2;
                    objF1 = dbb.g0(list9, ik4Var3, new gt5() { // from class: zec
                        @Override // defpackage.gt5
                        public final Object j(Object obj110) {
                            byte b4 = b3;
                            lcc lccVar2 = lccVar;
                            switch (b4) {
                                case 0:
                                    pk4 pk4Var = (pk4) obj110;
                                    pk4Var.getClass();
                                    return ul8.X(pk4Var.c, lccVar2.a);
                                case 1:
                                    lk4 lk4Var = (lk4) obj110;
                                    lk4Var.getClass();
                                    return ul8.X(lk4Var.c, lccVar2.a);
                                default:
                                    jk4 jk4Var = (jk4) obj110;
                                    jk4Var.getClass();
                                    return ul8.X(jk4Var.c, lccVar2.a);
                            }
                        }
                    }, new jac((byte) 24));
                }
                return objF1 != null ? objF1 : mp4Var;
        }
    }
}
