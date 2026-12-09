package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class woc implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ bpc t;

    public /* synthetic */ woc(bpc bpcVar, byte b) {
        this.q = b;
        this.t = bpcVar;
    }

    private final Object a(ja3 ja3Var, Object obj) {
        Object value;
        tdb tdbVar = (tdb) obj;
        n5g n5gVar = this.t.n;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, rnc.a((rnc) value, false, false, null, null, null, tdbVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -33, 4095)));
        return woi.a;
    }

    private final Object b(ja3 ja3Var, Object obj) {
        Object value;
        tdb tdbVar = (tdb) obj;
        n5g n5gVar = this.t.n;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, rnc.a((rnc) value, false, false, null, null, null, null, tdbVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -65, 4095)));
        return woi.a;
    }

    private final Object c(ja3 ja3Var, Object obj) {
        Object value;
        tdb tdbVar = (tdb) obj;
        n5g n5gVar = this.t.n;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, rnc.a((rnc) value, false, false, null, null, null, null, null, tdbVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -129, 4095)));
        return woi.a;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        Object value8;
        Object value9;
        Object value10;
        Object value11;
        Object value12;
        rnc rncVar;
        LinkedHashMap linkedHashMap;
        Object value13;
        rnc rncVar2;
        LinkedHashMap linkedHashMap2;
        Object value14;
        rnc rncVar3;
        LinkedHashMap linkedHashMap3;
        Object value15;
        rnc rncVar4;
        LinkedHashMap linkedHashMap4;
        Object value16;
        Object value17;
        Object value18;
        Object value19;
        Object value20;
        Object value21;
        Object value22;
        byte b = this.q;
        woi woiVar = woi.a;
        bpc bpcVar = this.t;
        switch (b) {
            case 0:
                List list = (List) obj;
                n5g n5gVar = bpcVar.n;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, rnc.a((rnc) value, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, list, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -134217729, 4095)));
                return woiVar;
            case 1:
                k3b k3bVar = (k3b) obj;
                wv0 wv0Var = (wv0) k3bVar.q;
                boolean zBooleanValue = ((Boolean) k3bVar.t).booleanValue();
                gw0 gw0Var = bpcVar.m;
                n5g n5gVar2 = bpcVar.n;
                while (true) {
                    Object value23 = n5gVar2.getValue();
                    rnc rncVar5 = (rnc) value23;
                    Set set = gw0.b;
                    boolean zB = gw0Var.b(wv0Var, ty1.z, null);
                    boolean zB2 = gw0Var.b(wv0Var, ty1.T, null);
                    List list2 = cpc.a;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        if (gw0Var.b(wv0Var, ty1.H, (wh9) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                    deb debVarM0 = ayc.m0(arrayList);
                    boolean zG = gw0Var.g(wv0Var, zBooleanValue);
                    boolean zB3 = gw0Var.b(wv0Var, ty1.u, null);
                    ty1 ty1Var = ty1.l0;
                    boolean z = gw0Var.b(wv0Var, ty1Var, null) && !yy1.q0(wv0Var);
                    wh9 wh9Var = wh9.t;
                    ty1 ty1Var2 = ty1.Y;
                    boolean zB4 = gw0Var.b(wv0Var, ty1Var2, wh9Var);
                    boolean zB5 = gw0Var.b(wv0Var, ty1Var2, wh9.u);
                    wh9 wh9Var2 = wh9.v;
                    ty1 ty1Var3 = ty1.B;
                    boolean zB6 = gw0Var.b(wv0Var, ty1Var3, wh9Var2);
                    wh9 wh9Var3 = wh9.w;
                    wv0 wv0Var2 = wv0Var;
                    if (n5gVar2.i(value23, rnc.a(rncVar5, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, wv0Var2, zB, zB2, debVarM0, zG, zB3, z, zB4, zB5, zB6, gw0Var.b(wv0Var, ty1Var3, wh9Var3), gw0Var.b(wv0Var, ty1Var2, wh9Var2), gw0Var.b(wv0Var, ty1Var2, wh9Var3), gw0Var.b(wv0Var, ty1.W, wh9Var2), gw0Var.b(wv0Var, ty1Var, wh9Var2), gw0Var.b(wv0Var, ty1Var, wh9Var3), 268435455, 0))) {
                        return woiVar;
                    }
                    wv0Var = wv0Var2;
                }
                break;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                n5g n5gVar3 = bpcVar.n;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, rnc.a((rnc) value2, zBooleanValue2, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -2, 4095)));
                return woiVar;
            case 3:
                deb debVar = (deb) obj;
                n5g n5gVar4 = bpcVar.n;
                do {
                    value3 = n5gVar4.getValue();
                } while (!n5gVar4.i(value3, rnc.a((rnc) value3, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, debVar, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -262145, 4095)));
                return woiVar;
            case 4:
                deb debVar2 = (deb) obj;
                n5g n5gVar5 = bpcVar.n;
                do {
                    value4 = n5gVar5.getValue();
                } while (!n5gVar5.i(value4, rnc.a((rnc) value4, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, debVar2, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -524289, 4095)));
                return woiVar;
            case 5:
                deb debVar3 = (deb) obj;
                n5g n5gVar6 = bpcVar.n;
                do {
                    value5 = n5gVar6.getValue();
                } while (!n5gVar6.i(value5, rnc.a((rnc) value5, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, debVar3, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -4194305, 4095)));
                return woiVar;
            case 6:
                deb debVar4 = (deb) obj;
                n5g n5gVar7 = bpcVar.n;
                do {
                    value6 = n5gVar7.getValue();
                } while (!n5gVar7.i(value6, rnc.a((rnc) value6, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, debVar4, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -8388609, 4095)));
                return woiVar;
            case 7:
                String str = (String) obj;
                n5g n5gVar8 = bpcVar.n;
                do {
                    value7 = n5gVar8.getValue();
                } while (!n5gVar8.i(value7, rnc.a((rnc) value7, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -131073, 4095)));
                return woiVar;
            case 8:
                deb debVar5 = (deb) obj;
                n5g n5gVar9 = bpcVar.n;
                do {
                    value8 = n5gVar9.getValue();
                } while (!n5gVar9.i(value8, rnc.a((rnc) value8, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, debVar5, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -1048577, 4095)));
                return woiVar;
            case 9:
                deb debVar6 = (deb) obj;
                n5g n5gVar10 = bpcVar.n;
                do {
                    value9 = n5gVar10.getValue();
                } while (!n5gVar10.i(value9, rnc.a((rnc) value9, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, debVar6, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -2097153, 4095)));
                return woiVar;
            case 10:
                List list3 = (List) obj;
                n5g n5gVar11 = bpcVar.n;
                do {
                    value10 = n5gVar11.getValue();
                } while (!n5gVar11.i(value10, rnc.a((rnc) value10, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, ayc.m0(list3), null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -32769, 4095)));
                return woiVar;
            case 11:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                n5g n5gVar12 = bpcVar.n;
                do {
                    value11 = n5gVar12.getValue();
                } while (!n5gVar12.i(value11, rnc.a((rnc) value11, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, zBooleanValue3, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -33554433, 4095)));
                return woiVar;
            case 12:
                List<eu9> list4 = (List) obj;
                n5g n5gVar13 = bpcVar.n;
                do {
                    value12 = n5gVar13.getValue();
                    rncVar = (rnc) value12;
                    int iQ = kk8.Q(rl2.t0(list4, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iQ);
                    for (eu9 eu9Var : list4) {
                        linkedHashMap.put(eu9Var.a, new Integer(eu9Var.b));
                    }
                } while (!n5gVar13.i(value12, rnc.a(rncVar, false, false, null, null, null, null, null, null, null, ayc.l0(linkedHashMap), null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -513, 4095)));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                List<gu9> list5 = (List) obj;
                n5g n5gVar14 = bpcVar.n;
                do {
                    value13 = n5gVar14.getValue();
                    rncVar2 = (rnc) value13;
                    int iQ2 = kk8.Q(rl2.t0(list5, 10));
                    if (iQ2 < 16) {
                        iQ2 = 16;
                    }
                    linkedHashMap2 = new LinkedHashMap(iQ2);
                    for (gu9 gu9Var : list5) {
                        linkedHashMap2.put(gu9Var.a, gu9Var.b);
                    }
                } while (!n5gVar14.i(value13, rnc.a(rncVar2, false, false, null, null, null, null, null, null, null, null, null, ayc.l0(linkedHashMap2), null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -2049, 4095)));
                return woiVar;
            case 14:
                List<bse> list6 = (List) obj;
                n5g n5gVar15 = bpcVar.n;
                do {
                    value14 = n5gVar15.getValue();
                    rncVar3 = (rnc) value14;
                    int iQ3 = kk8.Q(rl2.t0(list6, 10));
                    if (iQ3 < 16) {
                        iQ3 = 16;
                    }
                    linkedHashMap3 = new LinkedHashMap(iQ3);
                    for (bse bseVar : list6) {
                        linkedHashMap3.put(bseVar.a, new Integer(bseVar.b));
                    }
                } while (!n5gVar15.i(value14, rnc.a(rncVar3, false, false, null, null, null, null, null, null, null, null, ayc.l0(linkedHashMap3), null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -1025, 4095)));
                return woiVar;
            case 15:
                List<dse> list7 = (List) obj;
                n5g n5gVar16 = bpcVar.n;
                do {
                    value15 = n5gVar16.getValue();
                    rncVar4 = (rnc) value15;
                    int iQ4 = kk8.Q(rl2.t0(list7, 10));
                    if (iQ4 < 16) {
                        iQ4 = 16;
                    }
                    linkedHashMap4 = new LinkedHashMap(iQ4);
                    for (dse dseVar : list7) {
                        linkedHashMap4.put(dseVar.a, dseVar.b);
                    }
                } while (!n5gVar16.i(value15, rnc.a(rncVar4, false, false, null, null, null, null, null, null, null, null, null, null, ayc.l0(linkedHashMap4), null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -4097, 4095)));
                return woiVar;
            case 16:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                n5g n5gVar17 = bpcVar.n;
                do {
                    value16 = n5gVar17.getValue();
                } while (!n5gVar17.i(value16, rnc.a((rnc) value16, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, zBooleanValue4, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -67108865, 4095)));
                return woiVar;
            case 17:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                n5g n5gVar18 = bpcVar.n;
                do {
                    value17 = n5gVar18.getValue();
                } while (!n5gVar18.i(value17, rnc.a((rnc) value17, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, zBooleanValue5, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -16777217, 4095)));
                return woiVar;
            case 18:
                ws3 ws3Var = (ws3) obj;
                n5g n5gVar19 = bpcVar.n;
                do {
                    value18 = n5gVar19.getValue();
                } while (!n5gVar19.i(value18, rnc.a((rnc) value18, false, false, ws3Var, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -5, 4095)));
                return woiVar;
            case 19:
                boolean zBooleanValue6 = ((Boolean) obj).booleanValue();
                n5g n5gVar20 = bpcVar.n;
                do {
                    value19 = n5gVar20.getValue();
                } while (!n5gVar20.i(value19, rnc.a((rnc) value19, false, zBooleanValue6, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -3, 4095)));
                return woiVar;
            case 20:
                tdb tdbVar = (tdb) obj;
                n5g n5gVar21 = bpcVar.n;
                do {
                    value20 = n5gVar21.getValue();
                } while (!n5gVar21.i(value20, rnc.a((rnc) value20, false, false, null, tdbVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -9, 4095)));
                return woiVar;
            case 21:
                tdb tdbVar2 = (tdb) obj;
                n5g n5gVar22 = bpcVar.n;
                do {
                    value21 = n5gVar22.getValue();
                } while (!n5gVar22.i(value21, rnc.a((rnc) value21, false, false, null, null, tdbVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -17, 4095)));
                return woiVar;
            case 22:
                return a(ja3Var, obj);
            case 23:
                return b(ja3Var, obj);
            case 24:
                return c(ja3Var, obj);
            default:
                tdb tdbVar3 = (tdb) obj;
                n5g n5gVar23 = bpcVar.n;
                do {
                    value22 = n5gVar23.getValue();
                } while (!n5gVar23.i(value22, rnc.a((rnc) value22, false, false, null, null, null, null, null, null, tdbVar3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, -257, 4095)));
                return woiVar;
        }
    }
}
