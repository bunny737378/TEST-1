package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kne extends fu5 implements gt5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kne(byte b) {
        super(1, zvj.a, zvj.class, "favourite", "favourite(Ljava/util/List;)Lcom/cinopsys/movieshows/data/sync/WetrakrBuilt;", 0);
        this.z = b;
        switch (b) {
            case 25:
                super(1, zvj.a, zvj.class, "favourite", "favourite(Ljava/util/List;)Lcom/cinopsys/movieshows/data/sync/WetrakrBuilt;", 0);
                break;
            case 26:
                super(1, zvj.a, zvj.class, "watchedAdd", "watchedAdd(Ljava/util/List;)Lcom/cinopsys/movieshows/data/sync/WetrakrBuilt;", 0);
                break;
            case 27:
                super(1, zvj.a, zvj.class, "watchedRemove", "watchedRemove(Ljava/util/List;)Lcom/cinopsys/movieshows/data/sync/WetrakrBuilt;", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        nd7 nd7VarO;
        Integer numA;
        boolean zF;
        byte b = this.z;
        byte b2 = 4;
        byte b3 = 10;
        boolean z = false;
        int i = 0;
        z = false;
        boolean z2 = false;
        z = false;
        z = false;
        z = false;
        byte b4 = 1;
        byte b5 = 3;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                tme tmeVar = (tme) obj2;
                tmeVar.getClass();
                tmeVar.l(new mje(null, null, null, null, null, bool, null, null, 223), new q21((byte) 13, zBooleanValue));
                return woiVar;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                tme tmeVar2 = (tme) obj2;
                tmeVar2.getClass();
                tmeVar2.l(new mje(null, null, null, null, null, null, bool2, null, 191), new q21((byte) 14, zBooleanValue2));
                return woiVar;
            case 2:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue3 = bool3.booleanValue();
                tme tmeVar3 = (tme) obj2;
                tmeVar3.getClass();
                tmeVar3.l(new mje(null, null, null, null, null, null, null, bool3, 127), new q21((byte) 11, zBooleanValue3));
                return woiVar;
            case 3:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                tme tmeVar4 = (tme) obj2;
                tmeVar4.getClass();
                tmeVar4.l(null, new q21((byte) 16, zBooleanValue4));
                return woiVar;
            case 4:
                String str = (String) obj;
                str.getClass();
                uw4 uw4Var = (uw4) obj2;
                uw4Var.getClass();
                i53.A(e9e.r(uw4Var), null, null, new tw4(uw4Var, str, ja3Var, z ? (byte) 1 : (byte) 0), 3);
                return woiVar;
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                uw4 uw4Var2 = (uw4) obj2;
                uw4Var2.getClass();
                i53.A(e9e.r(uw4Var2), null, null, new tw4(uw4Var2, str2, ja3Var, b4), 3);
                return woiVar;
            case 6:
                lwe lweVar = (lwe) obj;
                lweVar.getClass();
                ((bze) obj2).V(lweVar);
                return woiVar;
            case 7:
                lwe lweVar2 = (lwe) obj;
                lweVar2.getClass();
                ((bze) obj2).V(lweVar2);
                return woiVar;
            case 8:
                vtg vtgVar = (vtg) obj;
                vtgVar.getClass();
                return ((qef) obj2).p(vtgVar);
            case 9:
                v9g v9gVar = (v9g) obj;
                v9gVar.getClass();
                hwf hwfVar = (hwf) obj2;
                hwfVar.getClass();
                i53.A(e9e.r(hwfVar), null, null, new lb1((Object) v9gVar, (Object) hwfVar, !((bwf) hwfVar.f.getValue()).q.contains(v9gVar), (ja3) null, (byte) 12), 3);
                return woiVar;
            case 10:
                String str3 = (String) obj;
                str3.getClass();
                ((sxf) obj2).getClass();
                return sxf.c(str3);
            case 11:
                String str4 = (String) obj;
                str4.getClass();
                ((sxf) obj2).getClass();
                return sxf.c(str4);
            case 12:
                zzf zzfVar = (zzf) obj;
                zzfVar.getClass();
                ((t0g) obj2).g(zzfVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                p3g p3gVar = (p3g) obj;
                p3gVar.getClass();
                u3g u3gVar = (u3g) obj2;
                u3gVar.getClass();
                i53.A(e9e.r(u3gVar), null, null, new epc(b3, ja3Var, p3gVar, u3gVar), 3);
                return woiVar;
            case 14:
                String str5 = (String) obj;
                str5.getClass();
                ((dcg) obj2).e(str5);
                return woiVar;
            case 15:
                wv0 wv0Var = (wv0) obj;
                wv0Var.getClass();
                kie kieVar = (kie) obj2;
                kieVar.getClass();
                i53.A(kieVar.Y, null, null, new sbe(b2, ja3Var, kieVar, wv0Var), 3);
                return woiVar;
            case 16:
                long j = ((rma) obj).a;
                uzg uzgVar = (uzg) obj2;
                uzgVar.getClass();
                c0h c0hVar = (c0h) bki.p(uzgVar, d0h.a);
                if (c0hVar != null) {
                    i53.A(uzgVar.h1(), null, null, new d0(uzgVar, j, c0hVar, new tzg(uzgVar, j), (ja3) null), 3);
                }
                return woiVar;
            case 17:
                ((nzg) obj2).b.b((gt5) obj);
                return woiVar;
            case 18:
                KeyEvent keyEvent = ((od7) obj).a;
                x1h x1hVar = (x1h) obj2;
                g5h g5hVar = x1hVar.f;
                boolean z3 = x1hVar.d;
                dv2 dv2Var = (!h6e.n0(keyEvent) || (numA = x1hVar.i.a(keyEvent)) == null) ? null : new dv2(new StringBuilder().appendCodePoint(numA.intValue()).toString(), 1);
                if (dv2Var != null) {
                    if (z3) {
                        x1hVar.a(bn1.N(dv2Var));
                        g5hVar.a = null;
                        z = true;
                    }
                } else if (gq4.X(keyEvent) == 2 && (nd7VarO = pyk.l0.o(keyEvent)) != null && (!nd7VarO.q || z3)) {
                    j1d j1dVar = new j1d();
                    j1dVar.q = true;
                    dng dngVar = new dng(nd7VarO, x1hVar, j1dVar, b5);
                    c4h c4hVar = x1hVar.c;
                    m2h m2hVar = new m2h(c4hVar, x1hVar.g, x1hVar.a.e(), g5hVar);
                    dngVar.j(m2hVar);
                    boolean zC = h5h.c(m2hVar.f, c4hVar.b);
                    b40 b40Var = m2hVar.g;
                    if (!zC || !e77.i(b40Var, c4hVar.a)) {
                        x1hVar.j.j(c4h.a(c4hVar, b40Var, m2hVar.f, 4));
                    }
                    x1hVar.h.e = true;
                    z = j1dVar.q;
                }
                return Boolean.valueOf(z);
            case 19:
                return (Integer) ((nfc) obj2).a(obj);
            case 20:
                String str6 = (String) obj;
                str6.getClass();
                ((fui) obj2).f(str6);
                return woiVar;
            case 21:
                vtg vtgVar2 = (vtg) obj;
                vtgVar2.getClass();
                rnj rnjVar = (rnj) obj2;
                rnjVar.getClass();
                z38 z38VarG = rnjVar.g(vtgVar2);
                if (z38VarG != null) {
                    return z38VarG.b();
                }
                return null;
            case 22:
                vtg vtgVar3 = (vtg) obj;
                vtgVar3.getClass();
                ((zvj) obj2).getClass();
                return zvj.d(vtgVar3);
            case 23:
                vtg vtgVar4 = (vtg) obj;
                vtgVar4.getClass();
                ((zvj) obj2).getClass();
                return zvj.d(vtgVar4);
            case 24:
                List list = (List) obj;
                list.getClass();
                ((zvj) obj2).getClass();
                return zvj.a(list);
            case 25:
                List list2 = (List) obj;
                list2.getClass();
                ((zvj) obj2).getClass();
                return zvj.a(list2);
            case 26:
                List list3 = (List) obj;
                list3.getClass();
                ((zvj) obj2).getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list3) {
                    vtg vtgVar5 = (vtg) obj3;
                    if (vtgVar5.c != wh9.t || edg.J0(vtgVar5.d) == null) {
                        zvj zvjVar = zvj.a;
                        if (zvj.f(vtgVar5)) {
                        }
                    }
                    arrayList.add(obj3);
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((vtg) obj4).c == wh9.t) {
                        arrayList2.add(obj4);
                    }
                }
                ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj5 = arrayList2.get(i3);
                    i3++;
                    vtg vtgVar6 = (vtg) obj5;
                    long j2 = Long.parseLong(vtgVar6.d);
                    arrayList3.add(e77.i(vtgVar6.j, "unknown") ? new v6k(Long.valueOf(j2), "watched", null, null, null, null, null, 244) : new v6k(Long.valueOf(j2), "watched", vtgVar6.j, null, null, null, null, 248));
                }
                ArrayList arrayList4 = new ArrayList();
                int size3 = arrayList.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj6 = arrayList.get(i4);
                    i4++;
                    if (((vtg) obj6).c == wh9.w) {
                        arrayList4.add(obj6);
                    }
                }
                ArrayList arrayListS = zvj.s(arrayList4, new r8g((byte) 23));
                ArrayList arrayList5 = arrayList3.isEmpty() ? null : arrayList3;
                if (!arrayList.isEmpty()) {
                    int size4 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        Object obj7 = arrayList.get(i5);
                        i5++;
                        if (((vtg) obj7).r) {
                            z2 = true;
                        }
                    }
                }
                return zvj.c(new o6k(arrayList5, arrayListS, (ArrayList) null, (ArrayList) null, (ArrayList) null, Boolean.valueOf(z2), 28), arrayList, ql2.e1(list3, ql2.D1(arrayList)));
            default:
                List list4 = (List) obj;
                list4.getClass();
                ((zvj) obj2).getClass();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj8 : list4) {
                    vtg vtgVar7 = (vtg) obj8;
                    wh9 wh9Var = vtgVar7.c;
                    String str7 = vtgVar7.d;
                    int iOrdinal = wh9Var.ordinal();
                    if (iOrdinal != 0 && iOrdinal != 1) {
                        zvj zvjVar2 = zvj.a;
                        if (iOrdinal != 2) {
                            zF = zvj.f(vtgVar7);
                        } else if (edg.J0(str7) == null || vtgVar7.e == null) {
                            zF = false;
                        } else {
                            zF = true;
                        }
                    } else if (edg.J0(str7) != null) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                    if (zF) {
                        arrayList6.add(obj8);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                int size5 = arrayList6.size();
                int i6 = 0;
                while (i6 < size5) {
                    Object obj9 = arrayList6.get(i6);
                    i6++;
                    if (((vtg) obj9).c == wh9.u) {
                        arrayList7.add(obj9);
                    }
                }
                ArrayList arrayList8 = new ArrayList(rl2.t0(arrayList7, 10));
                int size6 = arrayList7.size();
                int i7 = 0;
                while (i7 < size6) {
                    Object obj10 = arrayList7.get(i7);
                    i7++;
                    arrayList8.add(Long.valueOf(Long.parseLong(((vtg) obj10).d)));
                }
                Set setD1 = ql2.D1(arrayList8);
                ArrayList arrayList9 = new ArrayList();
                int size7 = arrayList6.size();
                int i8 = 0;
                while (i8 < size7) {
                    Object obj11 = arrayList6.get(i8);
                    i8++;
                    if (((vtg) obj11).c == wh9.t) {
                        arrayList9.add(obj11);
                    }
                }
                ArrayList arrayList10 = new ArrayList(rl2.t0(arrayList9, 10));
                int size8 = arrayList9.size();
                int i9 = 0;
                while (i9 < size8) {
                    Object obj12 = arrayList9.get(i9);
                    i9++;
                    arrayList10.add(new v6k(Long.valueOf(Long.parseLong(((vtg) obj12).d)), "watched", null, null, null, null, null, 252));
                }
                ArrayList arrayList11 = new ArrayList();
                int size9 = arrayList6.size();
                int i10 = 0;
                while (i10 < size9) {
                    Object obj13 = arrayList6.get(i10);
                    i10++;
                    wh9 wh9Var2 = ((vtg) obj13).c;
                    if (wh9Var2 == wh9.v || wh9Var2 == wh9.w) {
                        arrayList11.add(obj13);
                    }
                }
                ArrayList arrayList12 = new ArrayList();
                int size10 = arrayList11.size();
                while (i < size10) {
                    Object obj14 = arrayList11.get(i);
                    i++;
                    if (!setD1.contains(Long.valueOf(Long.parseLong(((vtg) obj14).d)))) {
                        arrayList12.add(obj14);
                    }
                }
                Set set = setD1;
                ArrayList arrayList13 = new ArrayList(rl2.t0(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList13.add(new v6k(Long.valueOf(((Number) it.next()).longValue()), "watched", null, null, null, null, null, 252));
                }
                Iterable iterableS = zvj.s(arrayList12, new r8g((byte) 24));
                if (iterableS == null) {
                    iterableS = mp4.q;
                }
                ArrayList arrayListF1 = ql2.f1(arrayList13, iterableS);
                return zvj.c(new o6k(arrayList10.isEmpty() ? null : arrayList10, arrayListF1.isEmpty() ? null : arrayListF1, (ArrayList) null, (ArrayList) null, (ArrayList) null, (Boolean) null, 60), arrayList6, ql2.e1(list4, ql2.D1(arrayList6)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kne(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kne(bze bzeVar) {
        super(1, bzeVar, bze.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/detail/show/ShowDetailAction;)V", 0);
        this.z = (byte) 7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kne(qef qefVar) {
        super(1, qefVar, qef.class, "listLocalIdOf", "listLocalIdOf(Lcom/cinopsys/movieshows/core/database/entity/SyncQueueEntity;)Ljava/lang/String;", 0);
        this.z = (byte) 8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kne(Object obj) {
        super(1, obj, rnj.class, "listLocalIdOf", "listLocalIdOf(Lcom/cinopsys/movieshows/core/database/entity/SyncQueueEntity;)Ljava/lang/String;", 0);
        this.z = (byte) 21;
    }
}
