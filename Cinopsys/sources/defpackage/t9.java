package defpackage;

import android.app.Activity;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t9 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ t9(e4a e4aVar, h9d h9dVar, p93 p93Var, hc3 hc3Var, String str, cyf cyfVar) {
        this.q = (byte) 8;
        this.u = e4aVar;
        this.v = h9dVar;
        this.w = p93Var;
        this.x = hc3Var;
        this.t = str;
        this.y = cyfVar;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0716  */
    /* JADX WARN: Code duplicated, block: B:48:0x032d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        e4a e4aVar;
        et5 et5Var;
        ArrayList arrayListR0;
        nib nibVar;
        int i;
        float f;
        float f2;
        av7 av7VarC;
        k3b k3bVar;
        byte b = this.q;
        byte b2 = 3;
        byte b3 = 7;
        byte b4 = 8;
        byte b5 = 6;
        byte b6 = 0;
        woi woiVar = woi.a;
        Object obj2 = this.y;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.u;
        Object obj7 = this.t;
        switch (b) {
            case 0:
                String str = (String) obj6;
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                kb9 kb9Var = (kb9) obj2;
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.r(l8eVar, 5);
                j8e.j(l8eVar, (String) obj7);
                if (!((Boolean) ((d5g) obj3).getValue()).booleanValue()) {
                    str = str2;
                }
                j8e.u(l8eVar, str);
                j8e.e(l8eVar, str3, new o9(kb9Var, (byte) 0));
                j8e.l(l8eVar, bn1.N(new ei3(str3, new o9(kb9Var, (byte) 1))));
                return woiVar;
            case 1:
                nnb nnbVar = (nnb) obj6;
                nnbVar.I.addView(nnbVar, nnbVar.J);
                nnbVar.o((et5) obj5, (rnb) obj4, (String) obj7, (eh7) obj3, (w04) obj2);
                return new mu(nnbVar, (byte) 1);
            case 2:
                mx6 mx6Var = (mx6) obj6;
                dw6 dw6Var = (dw6) obj5;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                nk7Var.t0(((k0) mx6Var).b(), new g6(new rf0(dw6Var), mx6Var, b3), null, new h6(mx6Var, (byte) 4), new cz2(-1942245546, true, new ag0((List) mx6Var, (Object) dw6Var, obj7, obj4, obj3, obj2, (byte) 0)));
                return woiVar;
            case 3:
                String str4 = (String) obj7;
                mx6 mx6Var2 = (mx6) obj5;
                kf0 kf0Var = (kf0) obj4;
                String str5 = (String) obj6;
                e4a e4aVar2 = (e4a) obj3;
                tme tmeVar = (tme) obj2;
                nk7 nk7Var2 = (nk7) obj;
                nk7Var2.getClass();
                if (str4 != null) {
                    nk7.s0(nk7Var2, "default", null, new cz2(-1874969422, true, new tg0(str4, kf0Var, str5, e4aVar2, tmeVar)), 6);
                }
                nk7Var2.t0(((k0) mx6Var2).b(), new h6(new nz((byte) 11), mx6Var2, (byte) 5), null, new h6(mx6Var2, (byte) 6), new cz2(-1942245546, true, new bh0((List) mx6Var2, (Object) kf0Var, (Object) str5, (Object) e4aVar2, (Object) tmeVar, (byte) 0)));
                return woiVar;
            case 4:
                omb ombVar = (omb) obj7;
                v2 v2Var = (v2) obj5;
                e4a e4aVar3 = (e4a) obj4;
                e4a e4aVar4 = (e4a) obj3;
                e4a e4aVar5 = (e4a) obj2;
                rma rmaVar = (rma) obj;
                float f3 = (int) (((vjg) ombVar).Q >> 32);
                float[] fArr = ok0.b;
                float f4 = f3 / fArr[2];
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (rmaVar.a >> 32)) / f4) + fArr[0];
                float f5 = fArr[1];
                long j = rmaVar.a;
                float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (j & 4294967295L)) / f4) + f5;
                float fB = (((vjg) ombVar).b() * ok0.e) / f4;
                tdb tdbVar = ((uj0) obj6).c;
                Set set = sk0.a;
                tdbVar.getClass();
                String strC = sk0.c(fIntBitsToFloat, fIntBitsToFloat2, fB, new yj0(tdbVar, (byte) 1));
                if (strC == null && ((strC = qk0.a(fIntBitsToFloat, fIntBitsToFloat2, 0.0f)) == null || !tdbVar.containsKey(strC))) {
                    strC = null;
                }
                e4aVar3.setValue(strC != null ? new vhb(strC, j) : null);
                if (strC == null) {
                    e4aVar4.setValue(Boolean.TRUE);
                } else {
                    ListIterator listIterator = v2Var.listIterator(0);
                    int i2 = 0;
                    while (true) {
                        if (!listIterator.hasNext()) {
                            i2 = -1;
                        } else if (!e77.i(((pk0) listIterator.next()).a, strC)) {
                            i2++;
                        }
                    }
                    if (i2 >= 8) {
                        e4aVar5.setValue(Boolean.TRUE);
                    }
                }
                return woiVar;
            case 5:
                ki1 ki1Var = (ki1) obj6;
                ki1Var.v(null, new rh1(ki1Var, (p46) obj5, (k9d) obj4, (String) obj7, (Boolean) obj3, ((Boolean) obj).booleanValue(), (Activity) obj2));
                return woiVar;
            case 6:
                hyd hydVar = (hyd) obj7;
                ei7 ei7Var = (ei7) obj6;
                w04 w04Var = (w04) obj3;
                eh7 eh7Var = (eh7) obj2;
                ph4 ph4Var = (ph4) obj;
                ai2 ai2VarE0 = ph4Var.E0();
                ai2VarE0.h0((w04) obj5);
                ai2VarE0.i0((eh7) obj4);
                try {
                    hydVar.j(ei7Var);
                    return woiVar;
                } finally {
                    ai2 ai2VarE1 = ph4Var.E0();
                    ai2VarE1.h0(w04Var);
                    ai2VarE1.i0(eh7Var);
                }
            case 7:
                xqe xqeVar = (xqe) obj4;
                String str6 = (String) obj6;
                String str7 = (String) obj5;
                hc3 hc3Var = (hc3) obj2;
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.b(l8eVar2, (String) obj7, new ga((et5) obj3, (byte) 7));
                if (xqeVar.d() == yqe.u) {
                    l8eVar2.b(u7e.t, new k4(str6, new km1(hc3Var, xqeVar, (byte) 1)));
                } else if (xqeVar.e()) {
                    l8eVar2.b(u7e.u, new k4(str7, new km1(hc3Var, xqeVar, (byte) 2)));
                }
                return woiVar;
            case 8:
                e4a e4aVar6 = (e4a) obj6;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mx6 mx6Var3 = ((l93) e4aVar6.getValue()).a;
                mn7Var.u0(((k0) mx6Var3).b(), new nv1(new uz2((byte) 28), mx6Var3, (byte) 3), new nv1(mx6Var3, (byte) 4), new cz2(2039820996, true, new j93(mx6Var3, (h9d) obj5, e4aVar6, (p93) obj4, (hc3) obj3, (String) obj7, (cyf) obj2, (byte) 0)));
                return woiVar;
            case 9:
                qu7 qu7Var = (qu7) obj7;
                ju7 ju7Var = (ju7) obj6;
                float f6 = ju7Var.d;
                float f7 = ju7Var.e;
                dv7 dv7Var = (dv7) obj5;
                t5h t5hVar = dv7Var.c;
                t8g t8gVar = (t8g) obj4;
                et5 et5Var2 = (et5) obj3;
                e4a e4aVar7 = (e4a) obj2;
                ku1 ku1Var = (ku1) obj;
                ku1Var.getClass();
                int i3 = qu7Var.c;
                Collection collection = qu7Var.e;
                List listM0 = ze0.M0(new Integer[]{Integer.valueOf(i3), qu7Var.f});
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) listM0;
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj8 = arrayList2.get(i4);
                    i4++;
                    float f8 = f6;
                    int iIntValue = ((Number) obj8).intValue();
                    int i5 = size;
                    t5h t5hVarA = dv7Var.b;
                    if (iIntValue != i3) {
                        t5hVarA = t5h.a(t5hVarA, 0L, 0L, po5.x, null, 0L, null, 0L, null, null, 0, 16777211);
                    }
                    t5h t5hVar2 = t5hVarA;
                    String str8 = (String) ql2.N0(iIntValue, qu7Var.d);
                    if (str8 == null) {
                        k3bVar = null;
                    } else {
                        String str9 = str8.length() > 0 ? str8 : null;
                        if (str9 != null) {
                            k3bVar = new k3b(Integer.valueOf(iIntValue), c5h.a(dv7Var.a, str9, t5hVar2, false, 0, 0L, null, null, 2044));
                        } else {
                            k3bVar = null;
                        }
                    }
                    if (k3bVar != null) {
                        arrayList.add(k3bVar);
                    }
                    size = i5;
                    t5hVar = t5hVar;
                    f6 = f8;
                }
                float f9 = f6;
                t5h t5hVar3 = t5hVar;
                Map mapB0 = jk8.b0(arrayList);
                mx6 mx6Var4 = qu7Var.a;
                int i6 = qu7Var.b;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ku1Var.q.i() >> 32));
                List listO = bn1.O(Float.valueOf((f7 * 2.0f) + f9), Float.valueOf(((f7 * 2.0f) + f9) - f7));
                tu7 tu7Var = new tu7(fIntBitsToFloat3, f7, listO);
                int i7 = qu7Var.c;
                Integer num = qu7Var.f;
                yj0 yj0Var = new yj0(mapB0, (byte) 4);
                cv7 cv7Var = new cv7(ju7Var.b, ku1Var.b() * 2.0f, ku1Var.b() * 6.5f, ku1Var.b() * 4.0f);
                Float fV0 = ql2.V0(listO);
                b1d b1dVar = new b1d(0.0f, 0.0f, fIntBitsToFloat3, fV0 != null ? fV0.floatValue() : f7);
                Float f10 = (Float) ql2.M0(listO);
                av7 av7VarC2 = pu7.c(mx6Var4, i6, tu7Var, i7, num, yj0Var, cv7Var, b1dVar, f10 != null ? f10.floatValue() : f7);
                yj0 yj0Var2 = yj0Var;
                if (yj0Var2.j(Integer.valueOf(i7)) != null && !av7VarC2.b.containsKey(Integer.valueOf(i7))) {
                    Iterator it = ql2.G0(listO, 1).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            yj0 yj0Var3 = yj0Var2;
                            av7VarC = pu7.c(mx6Var4, i6, tu7Var, i7, num, yj0Var3, cv7Var, b1dVar, ((Number) it.next()).floatValue());
                            if (!av7VarC.b.containsKey(Integer.valueOf(i7))) {
                                yj0Var2 = yj0Var3;
                            }
                        } else {
                            av7VarC = null;
                        }
                    }
                    if (av7VarC != null) {
                        av7VarC2 = av7VarC;
                    }
                }
                eh7 layoutDirection = ku1Var.q.getLayoutDirection();
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (ku1Var.q.i() >> 32));
                layoutDirection.getClass();
                if (layoutDirection == eh7.q) {
                    e4aVar = e4aVar7;
                    et5Var = et5Var2;
                } else {
                    List list = av7VarC2.a;
                    ArrayList arrayList3 = new ArrayList(rl2.t0(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        long j2 = ((rma) it2.next()).a;
                        arrayList3 = arrayList3;
                        arrayList3.add(new rma((((long) Float.floatToRawIntBits(yy1.L(Float.intBitsToFloat((int) (j2 >> 32)), 0.0f, fIntBitsToFloat4, layoutDirection))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L)));
                    }
                    Map map = av7VarC2.b;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
                    Iterator it3 = map.entrySet().iterator();
                    while (it3.hasNext()) {
                        Map.Entry entry = (Map.Entry) it3.next();
                        Object key = entry.getKey();
                        b1d b1dVar2 = (b1d) entry.getValue();
                        Iterator it4 = it3;
                        float f11 = b1dVar2.a;
                        linkedHashMap.put(key, qgl.g((((long) Float.floatToRawIntBits(yy1.L(f11, b1dVar2.c - f11, fIntBitsToFloat4, layoutDirection))) << 32) | (((long) Float.floatToRawIntBits(b1dVar2.b)) & 4294967295L), b1dVar2.f()));
                        it3 = it4;
                        fIntBitsToFloat4 = fIntBitsToFloat4;
                        e4aVar7 = e4aVar7;
                        et5Var2 = et5Var2;
                    }
                    e4aVar = e4aVar7;
                    et5Var = et5Var2;
                    av7VarC2 = new av7(arrayList3, linkedHashMap, av7VarC2.c);
                }
                float f12 = av7VarC2.c;
                List list2 = av7VarC2.a;
                t5h t5hVarA2 = t5h.a(t5hVar3, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                ArrayList arrayList4 = new ArrayList(rl2.t0(collection, 10));
                int i8 = 0;
                for (Object obj9 : collection) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    String str10 = (String) obj9;
                    t5h t5hVar4 = i8 == i3 ? t5hVarA2 : t5hVar3;
                    String str11 = str10.length() > 0 ? str10 : null;
                    arrayList4.add(str11 != null ? c5h.a(dv7Var.a, str11, t5hVar4, false, 0, 0L, null, null, 2044) : null);
                    i8 = i9;
                }
                int iB = ((k0) collection).b();
                ArrayList arrayList5 = new ArrayList(iB);
                for (int i10 = 0; i10 < iB; i10++) {
                    arrayList5.add(Float.valueOf(((i10 + 0.5f) * Float.intBitsToFloat((int) (ku1Var.q.i() >> 32))) / qu7Var.b));
                }
                ArrayList arrayList6 = new ArrayList(rl2.t0(arrayList4, 10));
                int size2 = arrayList4.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj10 = arrayList4.get(i11);
                    i11++;
                    u4h u4hVar = (u4h) obj10;
                    arrayList6.add(u4hVar != null ? Float.valueOf((int) (u4hVar.c >> 32)) : null);
                }
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (ku1Var.q.i() >> 32));
                float fB2 = ku1Var.b() * 4.0f;
                Float f13 = (Float) ql2.N0(i3, arrayList6);
                if (f13 != null) {
                    float fFloatValue = f13.floatValue();
                    float fFloatValue2 = ((Number) arrayList5.get(i3)).floatValue() - (fFloatValue / 2.0f);
                    float f14 = fIntBitsToFloat5 - fFloatValue;
                    if (f14 < 0.0f) {
                        f14 = 0.0f;
                    }
                    float fT = zsk.t(fFloatValue2, 0.0f, f14);
                    ArrayList arrayList7 = new ArrayList(rl2.t0(arrayList6, 10));
                    int size3 = arrayList6.size();
                    int i12 = 0;
                    int i13 = 0;
                    while (i13 < size3) {
                        Object obj11 = arrayList6.get(i13);
                        int i14 = i13 + 1;
                        int i15 = i12 + 1;
                        if (i12 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        Float f15 = (Float) obj11;
                        if (f15 != null) {
                            float fFloatValue3 = f15.floatValue();
                            i = i14;
                            float f16 = fIntBitsToFloat5 - fFloatValue3;
                            f = fFloatValue;
                            f2 = fT;
                            float fT2 = zsk.t(((Number) arrayList5.get(i12)).floatValue() - (fFloatValue3 / 2.0f), 0.0f, f16 < 0.0f ? 0.0f : f16);
                            Float f17 = (i12 == i3 || (fT2 + fFloatValue3) + fB2 <= f2 || fT2 >= (f2 + f) + fB2) ? f15 : null;
                            arrayList7.add(f17);
                            i12 = i15;
                            fFloatValue = f;
                            i13 = i;
                            fT = f2;
                        } else {
                            i = i14;
                            f = fFloatValue;
                            f2 = fT;
                        }
                        arrayList7.add(f17);
                        i12 = i15;
                        fFloatValue = f;
                        i13 = i;
                        fT = f2;
                    }
                    arrayListR0 = yy1.r0(arrayList5, arrayList7, fIntBitsToFloat5, fB2);
                } else {
                    arrayListR0 = yy1.r0(arrayList5, arrayList6, fIntBitsToFloat5, fB2);
                }
                u47 u47VarE = bn1.E(arrayList4);
                ArrayList arrayList8 = new ArrayList();
                Iterator it5 = u47VarE.iterator();
                while (true) {
                    t47 t47Var = (t47) it5;
                    if (!t47Var.u) {
                        long j3 = t8gVar.e;
                        ew ewVarA = list2.isEmpty() ? hw.a() : h8e.U(list2);
                        ew ewVarA2 = hw.a();
                        if (list2.size() >= 2) {
                            ew.b(ewVarA2, h8e.U(list2));
                            ewVarA2.i(Float.intBitsToFloat((int) (((rma) ql2.S0(list2)).a >> 32)), f12);
                            ewVarA2.i(Float.intBitsToFloat((int) (((rma) ql2.K0(list2)).a >> 32)), f12);
                            ewVarA2.f();
                        }
                        return ku1Var.a(new mf(new ru7(av7VarC2, ewVarA, ewVarA2, new fv7(bn1.O(new wl2(wl2.c(0.22f, j3)), new wl2(wl2.c(0.0f, j3))), null, ((long) Float.floatToRawIntBits(f7)) & 4294967295L, ((long) Float.floatToRawIntBits(f12)) & 4294967295L), qu7Var, mapB0, arrayList8, (f7 * 2.0f) + f9, dv7Var.d, dv7Var.e), t8gVar, et5Var, e4aVar));
                    }
                    int iNextInt = t47Var.nextInt();
                    u4h u4hVar2 = (u4h) arrayList4.get(iNextInt);
                    if (u4hVar2 == null) {
                        nibVar = null;
                    } else {
                        Float f18 = (Float) arrayListR0.get(iNextInt);
                        Float fValueOf = f18 != null ? Float.valueOf(yy1.L(f18.floatValue(), (int) (u4hVar2.c >> 32), Float.intBitsToFloat((int) (ku1Var.q.i() >> 32)), ku1Var.q.getLayoutDirection())) : null;
                        if (fValueOf != null) {
                            nibVar = new nib(iNextInt, u4hVar2, fValueOf.floatValue(), iNextInt == i3 ? dv7Var.d : dv7Var.e);
                        } else {
                            nibVar = null;
                        }
                    }
                    if (nibVar != null) {
                        arrayList8.add(nibVar);
                    }
                }
                break;
            case 10:
                ej9 ej9Var = (ej9) obj7;
                et5 et5Var3 = (et5) obj6;
                li9 li9Var = (li9) obj5;
                s7g s7gVar = (s7g) obj4;
                do7 do7Var = (do7) obj3;
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                au6 au6Var = new au6((hc3) obj2, do7Var, (byte) 1);
                yd9 yd9Var = ej9Var.b;
                Collection collection2 = ej9Var.c;
                boolean z = ej9Var.a;
                int i16 = 0;
                pr9 pr9Var = pr9.q;
                if (z) {
                    mn7.t0(mn7Var2, "loading", new cz2(2106395690, true, new k08(pr9Var, d77.Q, b5)), 2);
                } else if (yd9Var != null) {
                    mn7.t0(mn7Var2, "error", new cz2(2106395690, true, new k08(pr9Var, new cz2(-646183126, true, new wi9(yd9Var, et5Var3)), b5)), 2);
                } else if (((k0) collection2).isEmpty()) {
                    mn7.t0(mn7Var2, "empty", new cz2(2106395690, true, new k08(pr9Var, new cz2(1065095241, true, new om5(ej9Var, (byte) 8)), b5)), 2);
                } else {
                    mn7.t0(mn7Var2, "reel", new cz2(-1406404884, true, new vh(ej9Var, do7Var, au6Var, s7gVar)), 2);
                    for (Object obj12 : collection2) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        kj9 kj9Var = (kj9) obj12;
                        mn7.t0(mn7Var2, "day_" + kj9Var.a.b, new cz2(2106395690, true, new k08(wpa.e(pr9Var, i17, s7gVar), new cz2(-1273945916, true, new xi9(kj9Var, ej9Var, li9Var)), b5)), 2);
                        i16 = i17;
                    }
                    mn7.t0(mn7Var2, "footer", d77.R, 2);
                }
                return woiVar;
            case 11:
                mn7 mn7Var3 = (mn7) obj;
                mn7Var3.getClass();
                mx6 mx6Var5 = ((pxa) obj7).n0;
                mn7Var3.u0(((k0) mx6Var5).b(), new gl5(new wva(b3), mx6Var5, (byte) 26), new w7a(mx6Var5, (byte) 4), new cz2(802480018, true, new ag0((List) mx6Var5, obj6, obj5, obj4, obj3, obj2, (byte) 4)));
                return woiVar;
            case 12:
                eu0 eu0Var = (eu0) obj6;
                ((j1d) obj7).q = eu0Var.a();
                ((txi) obj5).d();
                ((n1d) obj4).q = ((rma) eu0Var.e.d()).a;
                ((j1d) obj3).q = false;
                ((o1d) obj2).q = null;
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                List list3 = (List) obj7;
                mn7 mn7Var4 = (mn7) obj;
                mn7Var4.getClass();
                mn7Var4.u0(list3.size(), new uib(new nwb(b6), list3, b2), new w7a(list3, (byte) 9), new cz2(802480018, true, new ag0(list3, obj6, obj5, (ut5) obj4, (vt5) obj3, (qt5) obj2, (byte) 5)));
                return woiVar;
            case 14:
                List list4 = (List) obj7;
                mn7 mn7Var5 = (mn7) obj;
                mn7Var5.getClass();
                mn7Var5.u0(list4.size(), new uib(new nwb((byte) 13), list4, b4), new w7a(list4, (byte) 16), new cz2(802480018, true, new ag0(list4, obj6, obj5, obj4, obj3, obj2, (byte) 6)));
                return woiVar;
            case 15:
                vkc vkcVar = (vkc) obj7;
                List list5 = (List) obj;
                list5.getClass();
                vkcVar.c(new nkc(vkcVar, (Set) obj6, (Set) obj5, (List) obj4, list5, (Date) obj3, (j27) obj2, (byte) 0));
                return woiVar;
            default:
                List list6 = (List) obj7;
                mn7 mn7Var6 = (mn7) obj;
                mn7Var6.getClass();
                mn7Var6.u0(list6.size(), new dbc(new ysc((byte) 25), list6, (byte) 25), new sac(list6, (byte) 20), new cz2(802480018, true, new ag0(list6, obj6, obj5, obj4, obj3, obj2, (byte) 8)));
                return woiVar;
        }
    }

    public /* synthetic */ t9(mx6 mx6Var, dw6 dw6Var, String str, l76 l76Var, mg0 mg0Var, vt5 vt5Var) {
        this.q = (byte) 2;
        this.u = mx6Var;
        this.v = dw6Var;
        this.t = str;
        this.w = l76Var;
        this.x = mg0Var;
        this.y = vt5Var;
    }

    public /* synthetic */ t9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
    }

    public /* synthetic */ t9(Object obj, Object obj2, Object obj3, String str, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = str;
        this.x = obj4;
        this.y = obj5;
    }

    public /* synthetic */ t9(String str, mx6 mx6Var, kf0 kf0Var, String str2, e4a e4aVar, tme tmeVar) {
        this.q = (byte) 3;
        this.t = str;
        this.v = mx6Var;
        this.w = kf0Var;
        this.u = str2;
        this.x = e4aVar;
        this.y = tmeVar;
    }

    public /* synthetic */ t9(String str, xqe xqeVar, String str2, String str3, et5 et5Var, hc3 hc3Var) {
        this.q = (byte) 7;
        this.t = str;
        this.w = xqeVar;
        this.u = str2;
        this.v = str3;
        this.x = et5Var;
        this.y = hc3Var;
    }
}
