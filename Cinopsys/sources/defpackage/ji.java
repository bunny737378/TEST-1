package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class ji extends ojg implements ut5 {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public final /* synthetic */ byte w;
    public Object x;
    public byte y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(mn9 mn9Var, ip9 ip9Var, wv0 wv0Var, String str, dp9 dp9Var, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.z = mn9Var;
        this.A = ip9Var;
        this.B = wv0Var;
        this.x = str;
        this.C = dp9Var;
        this.D = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
    
        if (r0 == r10) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object A(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji.A(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
    
        if (r12.c(r11) == r8) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d7, code lost:
    
        if (r12.c(r11) != r8) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d9, code lost:
    
        r11 = r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji.B(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [ja3, java.lang.Object, ji] */
    /* JADX WARN: Type inference failed for: r8v1, types: [p8e] */
    /* JADX WARN: Type inference failed for: r8v3 */
    private final Object C(Object obj) throws Throwable {
        q8e q8eVar;
        gt5 gt5Var;
        f1i f1iVar;
        Exception e;
        q8e q8eVar2;
        byte b = this.y;
        jc3 jc3Var = jc3.q;
        try {
            try {
                if (b == 0) {
                    d26.N(obj);
                    q8eVar = (q8e) this.B;
                    gt5 gt5Var2 = (gt5) this.C;
                    f1i f1iVar2 = (f1i) this.x;
                    this.z = q8eVar;
                    this.D = gt5Var2;
                    this.A = f1iVar2;
                    this.y = (byte) 1;
                    if (q8eVar.a(this) != jc3Var) {
                        gt5Var = gt5Var2;
                        f1iVar = f1iVar2;
                    }
                    return jc3Var;
                }
                if (b == 1) {
                    f1iVar = (f1i) this.A;
                    gt5Var = (gt5) this.D;
                    q8e q8eVar3 = (q8e) this.z;
                    d26.N(obj);
                    q8eVar = q8eVar3;
                } else {
                    if (b != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f1iVar = (f1i) this.D;
                    q8eVar2 = (q8e) this.z;
                    try {
                        d26.N(obj);
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Exception e3) {
                        e = e3;
                        leg.X0(f1iVar.p.a, null, "Metadata refresh item failed: " + e.getMessage(), false);
                    }
                }
                q8eVar2.d();
                return woi.a;
                this.z = q8eVar;
                this.D = f1iVar;
                this.A = null;
                this.y = (byte) 2;
                if (gt5Var.j(this) != jc3Var) {
                    q8eVar2 = q8eVar;
                    q8eVar2.d();
                    return woi.a;
                }
                return jc3Var;
            } catch (CancellationException e4) {
                throw e4;
            } catch (Exception e5) {
                q8e q8eVar4 = q8eVar;
                e = e5;
                q8eVar2 = q8eVar4;
                leg.X0(f1iVar.p.a, null, "Metadata refresh item failed: " + e.getMessage(), false);
            } catch (Throwable th) {
                q8e q8eVar5 = q8eVar;
                th = th;
                this = q8eVar5;
                this.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:102:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0163  */
    /* JADX WARN: Code duplicated, block: B:83:0x0177  */
    /* JADX WARN: Code duplicated, block: B:86:0x0182  */
    /* JADX WARN: Code duplicated, block: B:89:0x018d  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x01c0  */
    private final Object z(Object obj) {
        z3e z3eVar;
        Map map;
        Object objH;
        Integer num;
        Integer num2;
        Object acdVar;
        Throwable thA;
        Map map2;
        Map map3;
        Object objG;
        Object acdVar2;
        Throwable thA2;
        Map map4;
        boolean zIsEmpty;
        woi woiVar;
        ArrayList arrayList;
        mx6 mx6VarH0;
        Object value;
        String str;
        String str2;
        boolean z;
        String str3;
        Object obj2;
        rb9 rb9Var;
        String str4;
        String str5;
        List<String> list = (List) this.x;
        ArrayList arrayList2 = (ArrayList) this.B;
        z3e z3eVar2 = (z3e) this.C;
        ef8 ef8Var = z3eVar2.t;
        cd9 cd9Var = z3eVar2.d;
        n5g n5gVar = z3eVar2.J;
        hc3 hc3Var = (hc3) this.D;
        byte b = this.y;
        Object obj3 = np4.q;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            mx6 mx6Var = ((p2e) n5gVar.getValue()).h;
            int iQ = kk8.Q(rl2.t0(mx6Var, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
            for (Object obj4 : mx6Var) {
                linkedHashMap.put(((rvb) obj4).a, obj4);
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj5 = arrayList2.get(i);
                i++;
                String str6 = (String) obj5;
                rvb rvbVar = (rvb) linkedHashMap.get(str6);
                k3b k3bVar = (rvbVar == null || (num2 = rvbVar.i) == null) ? null : new k3b(str6, new Integer(num2.intValue()));
                if (k3bVar != null) {
                    arrayList3.add(k3bVar);
                }
                z3eVar2 = z3eVar2;
            }
            z3eVar = z3eVar2;
            Map mapB0 = jk8.b0(arrayList3);
            if (mapB0.isEmpty()) {
                mapB0 = null;
            }
            ArrayList arrayList4 = new ArrayList();
            for (String str7 : list) {
                rvb rvbVar2 = (rvb) linkedHashMap.get(str7);
                k3b k3bVar2 = (rvbVar2 == null || (num = rvbVar2.i) == null) ? null : new k3b(str7, new Integer(num.intValue()));
                if (k3bVar2 != null) {
                    arrayList4.add(k3bVar2);
                }
            }
            Map mapB1 = jk8.b0(arrayList4);
            if (mapB1.isEmpty()) {
                mapB1 = null;
            }
            try {
                this.D = hc3Var;
                this.z = mapB1;
                this.A = null;
                this.y = (byte) 1;
                objH = cd9Var.h(arrayList2, mapB0, this);
                if (objH != jc3Var) {
                    map = mapB1;
                    acdVar = (Map) objH;
                    thA = dcd.a(acdVar);
                    if (thA != null) {
                        leg.g0(ef8Var.a, "Failed to fetch missing show info", thA);
                    }
                    if (acdVar instanceof acd) {
                        acdVar = obj3;
                    }
                    map2 = (Map) acdVar;
                    this.D = null;
                    this.z = null;
                    this.A = map2;
                    this.y = (byte) 2;
                    objG = cd9Var.g(list, map, this);
                    if (objG != jc3Var) {
                        map3 = map2;
                        acdVar2 = (Map) objG;
                    }
                }
            } catch (Throwable th) {
                th = th;
                map = mapB1;
                acdVar = new acd(th);
                thA = dcd.a(acdVar);
                if (thA != null) {
                    leg.g0(ef8Var.a, "Failed to fetch missing show info", thA);
                }
                if (acdVar instanceof acd) {
                    acdVar = obj3;
                }
                map2 = (Map) acdVar;
                this.D = null;
                this.z = null;
                this.A = map2;
                this.y = (byte) 2;
                objG = cd9Var.g(list, map, this);
                if (objG != jc3Var) {
                    map3 = map2;
                    acdVar2 = (Map) objG;
                    thA2 = dcd.a(acdVar2);
                    if (thA2 != null) {
                        leg.g0(ef8Var.a, "Failed to fetch missing movie info", thA2);
                    }
                    if (!(acdVar2 instanceof acd)) {
                        obj3 = acdVar2;
                    }
                    map4 = (Map) obj3;
                    zIsEmpty = map3.isEmpty();
                    woiVar = woi.a;
                    if (!zIsEmpty) {
                    }
                    mx6<rvb> mx6Var2 = ((p2e) n5gVar.getValue()).h;
                    arrayList = new ArrayList(rl2.t0(mx6Var2, 10));
                    for (rvb rvbVarA : mx6Var2) {
                        str = rvbVarA.d;
                        str2 = rvbVarA.e;
                        if (str != null) {
                            z = rvbVarA.l;
                            str3 = rvbVarA.a;
                            if (z) {
                                obj2 = map3.get(str3);
                            } else {
                                obj2 = map4.get(str3);
                            }
                            rb9Var = (rb9) obj2;
                            if (rb9Var != null) {
                                str4 = rvbVarA.d;
                                if (str4 == null) {
                                    str4 = rb9Var.m;
                                }
                                String str8 = str4;
                                if (str2 == null) {
                                    str2 = rb9Var.n;
                                }
                                String str9 = str2;
                                str5 = rb9Var.i;
                                if (str5 == null) {
                                    str5 = rvbVarA.f;
                                }
                                rvbVarA = rvb.a(rvbVarA, null, str8, str9, str5, 65479);
                            }
                        } else {
                            z = rvbVarA.l;
                            str3 = rvbVarA.a;
                            if (z) {
                                obj2 = map3.get(str3);
                            } else {
                                obj2 = map4.get(str3);
                            }
                            rb9Var = (rb9) obj2;
                            if (rb9Var != null) {
                                str4 = rvbVarA.d;
                                if (str4 == null) {
                                    str4 = rb9Var.m;
                                }
                                String str10 = str4;
                                if (str2 == null) {
                                    str2 = rb9Var.n;
                                }
                                String str11 = str2;
                                str5 = rb9Var.i;
                                if (str5 == null) {
                                    str5 = rvbVarA.f;
                                }
                                rvbVarA = rvb.a(rvbVarA, null, str10, str11, str5, 65479);
                            }
                        }
                        arrayList.add(rvbVarA);
                    }
                    mx6VarH0 = ayc.h0(arrayList);
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, mx6VarH0, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -257, 16383)));
                    z3eVar.D();
                    return woiVar;
                }
                return jc3Var;
            }
            return jc3Var;
        }
        if (b == 1) {
            map = (Map) this.z;
            try {
                d26.N(obj);
                objH = obj;
                z3eVar = z3eVar2;
                try {
                    acdVar = (Map) objH;
                } catch (Throwable th2) {
                    th = th2;
                    acdVar = new acd(th);
                }
            } catch (Throwable th3) {
                th = th3;
                z3eVar = z3eVar2;
                acdVar = new acd(th);
                thA = dcd.a(acdVar);
                if (thA != null) {
                    leg.g0(ef8Var.a, "Failed to fetch missing show info", thA);
                }
                if (acdVar instanceof acd) {
                    acdVar = obj3;
                }
                map2 = (Map) acdVar;
                this.D = null;
                this.z = null;
                this.A = map2;
                this.y = (byte) 2;
                objG = cd9Var.g(list, map, this);
                if (objG != jc3Var) {
                    map3 = map2;
                    acdVar2 = (Map) objG;
                    thA2 = dcd.a(acdVar2);
                    if (thA2 != null) {
                        leg.g0(ef8Var.a, "Failed to fetch missing movie info", thA2);
                    }
                    if (!(acdVar2 instanceof acd)) {
                        obj3 = acdVar2;
                    }
                    map4 = (Map) obj3;
                    zIsEmpty = map3.isEmpty();
                    woiVar = woi.a;
                    if (!zIsEmpty) {
                    }
                    mx6<rvb> mx6Var3 = ((p2e) n5gVar.getValue()).h;
                    arrayList = new ArrayList(rl2.t0(mx6Var3, 10));
                    while (r0.hasNext()) {
                        str = rvbVarA.d;
                        str2 = rvbVarA.e;
                        if (str != null) {
                            z = rvbVarA.l;
                            str3 = rvbVarA.a;
                            if (z) {
                                obj2 = map3.get(str3);
                            } else {
                                obj2 = map4.get(str3);
                            }
                            rb9Var = (rb9) obj2;
                            if (rb9Var != null) {
                                str4 = rvbVarA.d;
                                if (str4 == null) {
                                    str4 = rb9Var.m;
                                }
                                String str12 = str4;
                                if (str2 == null) {
                                    str2 = rb9Var.n;
                                }
                                String str13 = str2;
                                str5 = rb9Var.i;
                                if (str5 == null) {
                                    str5 = rvbVarA.f;
                                }
                                rvbVarA = rvb.a(rvbVarA, null, str12, str13, str5, 65479);
                            }
                        } else {
                            z = rvbVarA.l;
                            str3 = rvbVarA.a;
                            if (z) {
                                obj2 = map3.get(str3);
                            } else {
                                obj2 = map4.get(str3);
                            }
                            rb9Var = (rb9) obj2;
                            if (rb9Var != null) {
                                str4 = rvbVarA.d;
                                if (str4 == null) {
                                    str4 = rb9Var.m;
                                }
                                String str14 = str4;
                                if (str2 == null) {
                                    str2 = rb9Var.n;
                                }
                                String str15 = str2;
                                str5 = rb9Var.i;
                                if (str5 == null) {
                                    str5 = rvbVarA.f;
                                }
                                rvbVarA = rvb.a(rvbVarA, null, str14, str15, str5, 65479);
                            }
                        }
                        arrayList.add(rvbVarA);
                    }
                    mx6VarH0 = ayc.h0(arrayList);
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, mx6VarH0, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -257, 16383)));
                    z3eVar.D();
                    return woiVar;
                }
                return jc3Var;
            }
            thA = dcd.a(acdVar);
            if (thA != null) {
                leg.g0(ef8Var.a, "Failed to fetch missing show info", thA);
            }
            if (acdVar instanceof acd) {
                acdVar = obj3;
            }
            map2 = (Map) acdVar;
            try {
                this.D = null;
                this.z = null;
                this.A = map2;
                this.y = (byte) 2;
                objG = cd9Var.g(list, map, this);
                if (objG != jc3Var) {
                    map3 = map2;
                    acdVar2 = (Map) objG;
                }
                return jc3Var;
            } catch (Throwable th4) {
                th = th4;
                map3 = map2;
                acdVar2 = new acd(th);
                thA2 = dcd.a(acdVar2);
                if (thA2 != null) {
                    leg.g0(ef8Var.a, "Failed to fetch missing movie info", thA2);
                }
                if (!(acdVar2 instanceof acd)) {
                    obj3 = acdVar2;
                }
                map4 = (Map) obj3;
                zIsEmpty = map3.isEmpty();
                woiVar = woi.a;
                if (!zIsEmpty) {
                }
                mx6<rvb> mx6Var4 = ((p2e) n5gVar.getValue()).h;
                arrayList = new ArrayList(rl2.t0(mx6Var4, 10));
                while (r0.hasNext()) {
                    str = rvbVarA.d;
                    str2 = rvbVarA.e;
                    if (str != null) {
                        z = rvbVarA.l;
                        str3 = rvbVarA.a;
                        if (z) {
                            obj2 = map3.get(str3);
                        } else {
                            obj2 = map4.get(str3);
                        }
                        rb9Var = (rb9) obj2;
                        if (rb9Var != null) {
                            str4 = rvbVarA.d;
                            if (str4 == null) {
                                str4 = rb9Var.m;
                            }
                            String str16 = str4;
                            if (str2 == null) {
                                str2 = rb9Var.n;
                            }
                            String str17 = str2;
                            str5 = rb9Var.i;
                            if (str5 == null) {
                                str5 = rvbVarA.f;
                            }
                            rvbVarA = rvb.a(rvbVarA, null, str16, str17, str5, 65479);
                        }
                    } else {
                        z = rvbVarA.l;
                        str3 = rvbVarA.a;
                        if (z) {
                            obj2 = map3.get(str3);
                        } else {
                            obj2 = map4.get(str3);
                        }
                        rb9Var = (rb9) obj2;
                        if (rb9Var != null) {
                            str4 = rvbVarA.d;
                            if (str4 == null) {
                                str4 = rb9Var.m;
                            }
                            String str18 = str4;
                            if (str2 == null) {
                                str2 = rb9Var.n;
                            }
                            String str19 = str2;
                            str5 = rb9Var.i;
                            if (str5 == null) {
                                str5 = rvbVarA.f;
                            }
                            rvbVarA = rvb.a(rvbVarA, null, str18, str19, str5, 65479);
                        }
                    }
                    arrayList.add(rvbVarA);
                }
                mx6VarH0 = ayc.h0(arrayList);
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, mx6VarH0, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -257, 16383)));
                z3eVar.D();
                return woiVar;
            }
        }
        if (b != 2) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        map3 = (Map) this.A;
        try {
            d26.N(obj);
            objG = obj;
            z3eVar = z3eVar2;
            try {
                acdVar2 = (Map) objG;
            } catch (Throwable th5) {
                th = th5;
                acdVar2 = new acd(th);
            }
        } catch (Throwable th6) {
            th = th6;
            z3eVar = z3eVar2;
            acdVar2 = new acd(th);
            thA2 = dcd.a(acdVar2);
            if (thA2 != null) {
                leg.g0(ef8Var.a, "Failed to fetch missing movie info", thA2);
            }
            if (!(acdVar2 instanceof acd)) {
                obj3 = acdVar2;
            }
            map4 = (Map) obj3;
            zIsEmpty = map3.isEmpty();
            woiVar = woi.a;
            if (!zIsEmpty) {
            }
            mx6<rvb> mx6Var5 = ((p2e) n5gVar.getValue()).h;
            arrayList = new ArrayList(rl2.t0(mx6Var5, 10));
            while (r0.hasNext()) {
                str = rvbVarA.d;
                str2 = rvbVarA.e;
                if (str != null) {
                    z = rvbVarA.l;
                    str3 = rvbVarA.a;
                    if (z) {
                        obj2 = map3.get(str3);
                    } else {
                        obj2 = map4.get(str3);
                    }
                    rb9Var = (rb9) obj2;
                    if (rb9Var != null) {
                        str4 = rvbVarA.d;
                        if (str4 == null) {
                            str4 = rb9Var.m;
                        }
                        String str110 = str4;
                        if (str2 == null) {
                            str2 = rb9Var.n;
                        }
                        String str111 = str2;
                        str5 = rb9Var.i;
                        if (str5 == null) {
                            str5 = rvbVarA.f;
                        }
                        rvbVarA = rvb.a(rvbVarA, null, str110, str111, str5, 65479);
                    }
                } else {
                    z = rvbVarA.l;
                    str3 = rvbVarA.a;
                    if (z) {
                        obj2 = map3.get(str3);
                    } else {
                        obj2 = map4.get(str3);
                    }
                    rb9Var = (rb9) obj2;
                    if (rb9Var != null) {
                        str4 = rvbVarA.d;
                        if (str4 == null) {
                            str4 = rb9Var.m;
                        }
                        String str112 = str4;
                        if (str2 == null) {
                            str2 = rb9Var.n;
                        }
                        String str113 = str2;
                        str5 = rb9Var.i;
                        if (str5 == null) {
                            str5 = rvbVarA.f;
                        }
                        rvbVarA = rvb.a(rvbVarA, null, str112, str113, str5, 65479);
                    }
                }
                arrayList.add(rvbVarA);
            }
            mx6VarH0 = ayc.h0(arrayList);
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, mx6VarH0, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -257, 16383)));
            z3eVar.D();
            return woiVar;
        }
        thA2 = dcd.a(acdVar2);
        if (thA2 != null) {
            leg.g0(ef8Var.a, "Failed to fetch missing movie info", thA2);
        }
        if (!(acdVar2 instanceof acd)) {
            obj3 = acdVar2;
        }
        map4 = (Map) obj3;
        zIsEmpty = map3.isEmpty();
        woiVar = woi.a;
        if (!zIsEmpty && map4.isEmpty()) {
            return woiVar;
        }
        mx6<rvb> mx6Var6 = ((p2e) n5gVar.getValue()).h;
        arrayList = new ArrayList(rl2.t0(mx6Var6, 10));
        while (r0.hasNext()) {
            str = rvbVarA.d;
            str2 = rvbVarA.e;
            if (str != null || str2 == null) {
                z = rvbVarA.l;
                str3 = rvbVarA.a;
                if (z) {
                    obj2 = map3.get(str3);
                } else {
                    obj2 = map4.get(str3);
                }
                rb9Var = (rb9) obj2;
                if (rb9Var != null) {
                    str4 = rvbVarA.d;
                    if (str4 == null) {
                        str4 = rb9Var.m;
                    }
                    String str114 = str4;
                    if (str2 == null) {
                        str2 = rb9Var.n;
                    }
                    String str115 = str2;
                    str5 = rb9Var.i;
                    if (str5 == null) {
                        str5 = rvbVarA.f;
                    }
                    rvbVarA = rvb.a(rvbVarA, null, str114, str115, str5, 65479);
                }
            }
            arrayList.add(rvbVarA);
        }
        mx6VarH0 = ayc.h0(arrayList);
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, mx6VarH0, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -257, 16383)));
        z3eVar.D();
        return woiVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((ji) v((ja3) obj2, (maa) obj)).x(woiVar);
            case 7:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((ji) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new ji((String) this.x, (li) this.A, ja3Var);
            case 1:
                return new ji((q8e) this.B, (ut5) this.C, (String) this.D, ja3Var);
            case 2:
                ji jiVar = new ji((em1) this.z, (yz) this.A, (yz) this.B, (e4a) this.C, (e4a) this.x, ja3Var);
                jiVar.D = obj;
                return jiVar;
            case 3:
                return new ji((mn9) this.z, (ip9) this.A, (wv0) this.B, (String) this.x, (dp9) this.C, (String) this.D, ja3Var);
            case 4:
                return new ji((q8e) this.C, (e2a) this.D, (c2a) this.x, ja3Var);
            case 5:
                ji jiVar2 = new ji((wib) this.A, (l8a) this.x, ja3Var);
                jiVar2.D = obj;
                return jiVar2;
            case 6:
                ji jiVar3 = new ji((o1d) this.A, (t9a) this.B, (o1d) this.C, (daa) this.x, ja3Var);
                jiVar3.D = obj;
                return jiVar3;
            case 7:
                return new ji((byte) 7, ja3Var, this.D, this.x);
            case 8:
                return new ji((byte) 8, ja3Var, this.D, this.x);
            case 9:
                ji jiVar4 = new ji((z3e) this.C, (ArrayList) this.B, (List) this.x, ja3Var);
                jiVar4.D = obj;
                return jiVar4;
            case 10:
                return new ji((r13) this.A, (rc0) this.B, (Context) this.C, (p0d) this.D, (rbh) this.x, ja3Var);
            case 11:
                ji jiVar5 = new ji((cme) this.B, (String) this.x, (kb0) this.C, ja3Var);
                jiVar5.D = obj;
                return jiVar5;
            case 12:
                return new ji((xwf) this.B, (String) this.C, ja3Var);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new ji((q8e) this.B, (gt5) this.C, (f1i) this.x, ja3Var);
            default:
                return new ji((byte) 14, ja3Var, this.D, this.x);
        }
    }

    /* JADX WARN: Code duplicated, block: B:389:0x0943  */
    /* JADX WARN: Code duplicated, block: B:392:0x095d  */
    /* JADX WARN: Code duplicated, block: B:395:0x096a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v143 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r10v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r14v11, types: [oqi] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v16, types: [oqi] */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v17, types: [ut5] */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v42, types: [mp4] */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59, types: [t4a] */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66, types: [t4a] */
    /* JADX WARN: Type inference failed for: r4v67, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v89 */
    /* JADX WARN: Type inference failed for: r4v90 */
    /* JADX WARN: Type inference failed for: r4v91 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x05af -> B:229:0x05ec). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:227:0x05e7 -> B:228:0x05e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00db -> B:33:0x00dd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:392:0x095d -> B:393:0x0962). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0214 -> B:71:0x018f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 2600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(em1 em1Var, yz yzVar, yz yzVar2, e4a e4aVar, e4a e4aVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.z = em1Var;
        this.A = yzVar;
        this.B = yzVar2;
        this.C = e4aVar;
        this.x = e4aVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(r13 r13Var, rc0 rc0Var, Context context, p0d p0dVar, rbh rbhVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 10;
        this.A = r13Var;
        this.B = rc0Var;
        this.C = context;
        this.D = p0dVar;
        this.x = rbhVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.D = obj;
        this.x = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(wib wibVar, l8a l8aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 5;
        this.A = wibVar;
        this.x = l8aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(o1d o1dVar, t9a t9aVar, o1d o1dVar2, daa daaVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 6;
        this.A = o1dVar;
        this.B = t9aVar;
        this.C = o1dVar2;
        this.x = daaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(z3e z3eVar, ArrayList arrayList, List list, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 9;
        this.C = z3eVar;
        this.B = arrayList;
        this.x = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(q8e q8eVar, gt5 gt5Var, f1i f1iVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 13;
        this.B = q8eVar;
        this.C = gt5Var;
        this.x = f1iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(q8e q8eVar, ut5 ut5Var, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.B = q8eVar;
        this.C = ut5Var;
        this.D = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(q8e q8eVar, e2a e2aVar, c2a c2aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.C = q8eVar;
        this.D = e2aVar;
        this.x = c2aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(cme cmeVar, String str, kb0 kb0Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 11;
        this.B = cmeVar;
        this.x = str;
        this.C = kb0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(xwf xwfVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 12;
        this.B = xwfVar;
        this.C = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(String str, li liVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.x = str;
        this.A = liVar;
    }
}
