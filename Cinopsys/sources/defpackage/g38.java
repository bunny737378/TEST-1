package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class g38 {
    public final wv0 a;
    public final nma b;
    public final zi8 c;
    public final ya8 d;
    public final ob8 e;
    public final jt7 f;
    public final am5 g;
    public final utg h;
    public final qb9 i;
    public final bug j;
    public final gw0 k;
    public final mt7 l;
    public final zi8 m;
    public final ha7 n;
    public final ef8 o;
    public final p28 p;
    public final c83 q;
    public final p28 r;
    public final c83 s;

    public g38(wv0 wv0Var, nma nmaVar, zi8 zi8Var, ya8 ya8Var, ob8 ob8Var, jt7 jt7Var, am5 am5Var, utg utgVar, qb9 qb9Var, bug bugVar, gw0 gw0Var, mt7 mt7Var, zi8 zi8Var2, ha7 ha7Var) {
        wv0Var.getClass();
        nmaVar.getClass();
        ya8Var.getClass();
        ob8Var.getClass();
        jt7Var.getClass();
        am5Var.getClass();
        utgVar.getClass();
        qb9Var.getClass();
        bugVar.getClass();
        gw0Var.getClass();
        mt7Var.getClass();
        ha7Var.getClass();
        this.a = wv0Var;
        this.b = nmaVar;
        this.c = zi8Var;
        this.d = ya8Var;
        this.e = ob8Var;
        this.f = jt7Var;
        this.g = am5Var;
        this.h = utgVar;
        this.i = qb9Var;
        this.j = bugVar;
        this.k = gw0Var;
        this.l = mt7Var;
        this.m = zi8Var2;
        this.n = ha7Var;
        this.o = new ef8("ListDetailsRepo");
        tgd tgdVar = jt7Var.a;
        int i = 2;
        ja3 ja3Var = null;
        this.p = new p28(jn4.D(tgdVar, new String[]{"liked_lists"}, new mu4(i, ja3Var, (byte) 25)), (byte) 0);
        byte b = 1;
        this.q = jn4.D(tgdVar, new String[]{"liked_lists"}, new ht7(jt7Var, ja3Var, b));
        tgd tgdVar2 = am5Var.a;
        this.r = new p28(jn4.D(tgdVar2, new String[]{"followed_lists"}, new mu4(i, ja3Var, (byte) 14)), (byte) 2);
        this.s = jn4.D(tgdVar2, new String[]{"followed_lists"}, new zl5(am5Var, ja3Var, b));
    }

    public static k3b q(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((pz7) obj).b == wh9.t) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((pz7) obj2).a);
        }
        List listY1 = ql2.y1(ql2.C1(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((pz7) obj3).b == wh9.u) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj4 = arrayList3.get(i);
            i++;
            arrayList4.add(((pz7) obj4).a);
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((pz7) it.next()).u;
            if (str != null) {
                arrayList5.add(str);
            }
        }
        return new k3b(listY1, ql2.y1(ql2.C1(ql2.f1(arrayList4, arrayList5))));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0070  */
    /* JADX WARN: Code duplicated, block: B:48:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x007b A[PHI: r5
      0x007b: PHI (r5v18 java.lang.Integer) = (r5v17 java.lang.Integer), (r5v20 java.lang.Integer) binds: [B:47:0x0075, B:49:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x007e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0092  */
    public static pz7 u(pz7 pz7Var, Map map, Map map2) {
        rb9 rb9Var;
        String str;
        String str2;
        String str3;
        String str4;
        Integer num;
        Integer num2;
        String str5;
        String str6;
        wh9 wh9Var = pz7Var.b;
        String str7 = pz7Var.a;
        int iOrdinal = wh9Var.ordinal();
        if (iOrdinal != 0) {
            rb9Var = iOrdinal != 1 ? null : (rb9) map2.get(str7);
        } else {
            rb9Var = (rb9) map.get(str7);
        }
        Object obj = pz7Var.u;
        rb9 rb9Var2 = obj != null ? (rb9) map2.get(obj) : null;
        if (rb9Var != null) {
            str = rb9Var.g;
            if (str != null) {
                if (xcg.X0(str)) {
                    str = null;
                }
                if (str == null) {
                }
            }
            String str8 = str;
            if (rb9Var != null || (str2 = rb9Var.i) == null) {
                str2 = pz7Var.h;
            }
            String str9 = str2;
            if (rb9Var != null || (str3 = rb9Var.m) == null) {
                if (rb9Var2 != null) {
                    str3 = rb9Var2.m;
                } else {
                    str3 = null;
                }
                if (str3 == null) {
                    str3 = pz7Var.f;
                }
            }
            String str10 = str3;
            if (rb9Var != null || (str4 = rb9Var.n) == null) {
                if (rb9Var2 != null) {
                    str4 = rb9Var2.n;
                } else {
                    str4 = null;
                }
                if (str4 == null) {
                    str4 = pz7Var.g;
                }
            }
            String str11 = str4;
            num = pz7Var.m;
            if (num != null) {
                num2 = num;
            } else if (rb9Var != null) {
                num = rb9Var.o;
                num2 = num;
            } else {
                num2 = null;
            }
            if (rb9Var2 != null || (str6 = rb9Var2.g) == null) {
                str5 = pz7Var.w;
            } else {
                str5 = xcg.X0(str6) ? null : str6;
                if (str5 == null) {
                    str5 = pz7Var.w;
                }
            }
            String str12 = str5;
            wh9 wh9Var2 = pz7Var.b;
            boolean z = pz7Var.c;
            Integer num3 = pz7Var.e;
            Double d = pz7Var.i;
            String str13 = pz7Var.j;
            Long l = pz7Var.k;
            String str14 = pz7Var.l;
            vth vthVar = pz7Var.n;
            String str15 = pz7Var.o;
            Integer num4 = pz7Var.p;
            String str16 = pz7Var.q;
            Integer num5 = pz7Var.r;
            Integer num6 = pz7Var.s;
            Integer num7 = pz7Var.t;
            String str17 = pz7Var.u;
            Integer num8 = pz7Var.v;
            str7.getClass();
            wh9Var2.getClass();
            str8.getClass();
            return new pz7(str7, wh9Var2, z, str8, num3, str10, str11, str9, d, str13, l, str14, num2, vthVar, str15, num4, str16, num5, num6, num7, str17, num8, str12);
        }
        if (rb9Var2 == null) {
            return pz7Var;
        }
        str = pz7Var.d;
        String str18 = str;
        if (rb9Var != null) {
            str2 = pz7Var.h;
        } else {
            str2 = pz7Var.h;
        }
        String str19 = str2;
        if (rb9Var != null) {
            if (rb9Var2 != null) {
                str3 = rb9Var2.m;
            } else {
                str3 = null;
            }
            if (str3 == null) {
                str3 = pz7Var.f;
            }
        } else {
            if (rb9Var2 != null) {
                str3 = rb9Var2.m;
            } else {
                str3 = null;
            }
            if (str3 == null) {
                str3 = pz7Var.f;
            }
        }
        String str110 = str3;
        if (rb9Var != null) {
            if (rb9Var2 != null) {
                str4 = rb9Var2.n;
            } else {
                str4 = null;
            }
            if (str4 == null) {
                str4 = pz7Var.g;
            }
        } else {
            if (rb9Var2 != null) {
                str4 = rb9Var2.n;
            } else {
                str4 = null;
            }
            if (str4 == null) {
                str4 = pz7Var.g;
            }
        }
        String str111 = str4;
        num = pz7Var.m;
        if (num != null) {
            num2 = num;
        } else if (rb9Var != null) {
            num = rb9Var.o;
            num2 = num;
        } else {
            num2 = null;
        }
        if (rb9Var2 != null) {
            str5 = pz7Var.w;
        } else {
            str5 = pz7Var.w;
        }
        String str112 = str5;
        wh9 wh9Var3 = pz7Var.b;
        boolean z2 = pz7Var.c;
        Integer num9 = pz7Var.e;
        Double d2 = pz7Var.i;
        String str113 = pz7Var.j;
        Long l2 = pz7Var.k;
        String str114 = pz7Var.l;
        vth vthVar2 = pz7Var.n;
        String str115 = pz7Var.o;
        Integer num10 = pz7Var.p;
        String str116 = pz7Var.q;
        Integer num11 = pz7Var.r;
        Integer num12 = pz7Var.s;
        Integer num13 = pz7Var.t;
        String str117 = pz7Var.u;
        Integer num14 = pz7Var.v;
        str7.getClass();
        wh9Var3.getClass();
        str18.getClass();
        return new pz7(str7, wh9Var3, z2, str18, num9, str110, str111, str19, d2, str113, l2, str114, num2, vthVar2, str115, num10, str116, num11, num12, num13, str117, num14, str112);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a6 A[LOOP:0: B:34:0x00a0->B:36:0x00a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, la3 la3Var) {
        f28 f28Var;
        List list2;
        List list3;
        Map map;
        List list4;
        Map map2;
        ArrayList arrayList;
        Iterator it;
        if (la3Var instanceof f28) {
            f28Var = (f28) la3Var;
            int i = f28Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                f28Var.A = i - Integer.MIN_VALUE;
            } else {
                f28Var = new f28(this, la3Var);
            }
        } else {
            f28Var = new f28(this, la3Var);
        }
        Object obj = f28Var.y;
        int i2 = f28Var.A;
        Serializable serializable = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            k3b k3bVarQ = q(list);
            List list5 = (List) k3bVarQ.q;
            List list6 = (List) k3bVarQ.t;
            if (list5.isEmpty() && list6.isEmpty()) {
                return list;
            }
            wh9 wh9Var = wh9.t;
            f28Var.v = list;
            f28Var.w = list6;
            f28Var.A = 1;
            Serializable serializableC = c(list5, wh9Var, f28Var);
            if (serializableC != serializable) {
                list2 = list;
                list3 = list6;
                obj = serializableC;
            }
            return serializable;
        }
        if (i2 == 1) {
            list3 = f28Var.w;
            list2 = f28Var.v;
            d26.N(obj);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = f28Var.x;
            list4 = f28Var.v;
            d26.N(obj);
        }
        map2 = (Map) obj;
        if (!map.isEmpty() && map2.isEmpty()) {
            return list4;
        }
        arrayList = new ArrayList(rl2.t0(list4, 10));
        it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(u((pz7) it.next(), map, map2));
        }
        return arrayList;
        Map map3 = (Map) obj;
        wh9 wh9Var2 = wh9.u;
        f28Var.v = list2;
        f28Var.w = null;
        f28Var.x = map3;
        f28Var.A = 2;
        Serializable serializableC2 = c(list3, wh9Var2, f28Var);
        if (serializableC2 != serializable) {
            obj = serializableC2;
            map = map3;
            list4 = list2;
            map2 = (Map) obj;
            if (!map.isEmpty()) {
            }
            arrayList = new ArrayList(rl2.t0(list4, 10));
            it = list4.iterator();
            while (it.hasNext()) {
                arrayList.add(u((pz7) it.next(), map, map2));
            }
            return arrayList;
        }
        return serializable;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c8 A[Catch: Exception -> 0x0106, TRY_LEAVE, TryCatch #0 {Exception -> 0x0106, blocks: (B:13:0x0032, B:18:0x0042, B:38:0x00c8, B:21:0x004d, B:27:0x006a, B:32:0x0094, B:24:0x0056), top: B:45:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(dt7 dt7Var, la3 la3Var) {
        g28 g28Var;
        String str;
        dt7 dt7Var2;
        int i;
        String str2;
        bug bugVar;
        wv0 wv0Var;
        vtg vtgVar;
        dt7 dt7Var3 = dt7Var;
        if (la3Var instanceof g28) {
            g28Var = (g28) la3Var;
            int i2 = g28Var.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g28Var.A = i2 - Integer.MIN_VALUE;
            } else {
                g28Var = new g28(this, la3Var);
            }
        } else {
            g28Var = new g28(this, la3Var);
        }
        Object obj = g28Var.y;
        int i3 = g28Var.A;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        try {
            if (i3 == 0) {
                d26.N(obj);
                String str3 = dt7Var3.a;
                utg utgVar = this.h;
                rmg rmgVar = rmg.R;
                g28Var.v = dt7Var3;
                g28Var.w = str3;
                g28Var.A = 1;
                Object objF = utgVar.f(g28Var, rmgVar, str3);
                if (objF != jc3Var) {
                    str = str3;
                    obj = objF;
                }
                return jc3Var;
            }
            if (i3 == 1) {
                String str4 = g28Var.w;
                dt7 dt7Var4 = g28Var.v;
                d26.N(obj);
                str = str4;
                dt7Var3 = dt7Var4;
            } else {
                if (i3 != 2) {
                    if (i3 == 3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = g28Var.x;
                String str5 = g28Var.w;
                dt7Var2 = g28Var.v;
                d26.N(obj);
                str2 = str5;
            }
            if (i == 0) {
                bugVar = this.j;
                wv0Var = this.a;
                vtgVar = new vtg(rmg.Q, wh9.y, str2, null, null, null, null, null, null, 0L, null, null, null, dt7Var2.b, false, 196593);
                g28Var.v = null;
                g28Var.w = null;
                g28Var.x = i;
                g28Var.A = 3;
                if (bugVar.b(wv0Var, vtgVar, g28Var) == jc3Var) {
                    return jc3Var;
                }
            }
            return woiVar;
            int iIntValue = ((Number) obj).intValue();
            am5 am5Var = this.g;
            String str6 = dt7Var3.b;
            String str7 = dt7Var3.c;
            String str8 = dt7Var3.d;
            String str9 = dt7Var3.f;
            String str10 = dt7Var3.g;
            int i4 = dt7Var3.h;
            gu3 gu3Var = gu3.a;
            String strB = gu3.B();
            ArrayList arrayList = dt7Var3.i;
            bm5 bm5Var = new bm5(str, str6, str7, str8, str9, str10, i4, strB, null, arrayList.isEmpty() ? null : arrayList, 0, null, null);
            g28Var.v = dt7Var3;
            g28Var.w = str;
            g28Var.x = iIntValue;
            g28Var.A = 2;
            Object objM0 = leg.M0(g28Var, new xg3((byte) 15, null, am5Var, bm5Var), am5Var.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                dt7Var2 = dt7Var3;
                i = iIntValue;
                str2 = str;
                if (i == 0) {
                    bugVar = this.j;
                    wv0Var = this.a;
                    vtgVar = new vtg(rmg.Q, wh9.y, str2, null, null, null, null, null, null, 0L, null, null, null, dt7Var2.b, false, 196593);
                    g28Var.v = null;
                    g28Var.w = null;
                    g28Var.x = i;
                    g28Var.A = 3;
                    if (bugVar.b(wv0Var, vtgVar, g28Var) == jc3Var) {
                    }
                }
                return woiVar;
            }
            return jc3Var;
        } catch (Exception e) {
            leg.g0(this.o.a, "Error following list", e);
            return new acd(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:25:0x007d A[LOOP:0: B:23:0x0077->B:25:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006d -> B:12:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable c(java.util.List r8, defpackage.wh9 r9, defpackage.la3 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.h28
            if (r0 == 0) goto L13
            r0 = r10
            h28 r0 = (defpackage.h28) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            h28 r0 = new h28
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.z
            int r1 = r0.B
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L32
            java.util.Iterator r8 = r0.y
            zi8 r9 = r0.x
            zi8 r1 = r0.w
            wh9 r3 = r0.v
            defpackage.d26.N(r10)
            r6 = r0
            r0 = r9
            r9 = r3
        L2f:
            r3 = r1
            r1 = r6
            goto L71
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L39:
            defpackage.d26.N(r10)
            zi8 r10 = new zi8
            r10.<init>()
            r1 = 900(0x384, float:1.261E-42)
            java.util.ArrayList r8 = defpackage.ql2.D0(r8, r1)
            java.util.Iterator r8 = r8.iterator()
            r1 = r10
        L4c:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L8d
            java.lang.Object r3 = r8.next()
            java.util.List r3 = (java.util.List) r3
            r0.v = r9
            r0.w = r1
            r0.x = r10
            r0.y = r8
            r0.B = r2
            qb9 r4 = r7.i
            java.lang.Object r3 = r4.b(r3, r9, r0)
            jc3 r4 = defpackage.jc3.q
            if (r3 != r4) goto L6d
            return r4
        L6d:
            r6 = r0
            r0 = r10
            r10 = r3
            goto L2f
        L71:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L77:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L89
            java.lang.Object r4 = r10.next()
            rb9 r4 = (defpackage.rb9) r4
            java.lang.String r5 = r4.b
            r0.put(r5, r4)
            goto L77
        L89:
            r10 = r0
            r0 = r1
            r1 = r3
            goto L4c
        L8d:
            r1.getClass()
            zi8 r7 = r1.b()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g38.c(java.util.List, wh9, la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, la3 la3Var) {
        i28 i28Var;
        if (la3Var instanceof i28) {
            i28Var = (i28) la3Var;
            int i = i28Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                i28Var.y = i - Integer.MIN_VALUE;
            } else {
                i28Var = new i28(this, la3Var);
            }
        } else {
            i28Var = new i28(this, la3Var);
        }
        Object objO = i28Var.w;
        int i2 = i28Var.y;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objO);
            i28Var.v = str;
            i28Var.y = 1;
            objO = o();
            if (objO != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objO);
                return ((dcd) objO).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = i28Var.v;
        d26.N(objO);
        i28Var.v = null;
        i28Var.y = 2;
        Object objC = ((u4d) objO).c(str, i28Var);
        return objC == obj ? obj : objC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, la3 la3Var) {
        j28 j28Var;
        if (la3Var instanceof j28) {
            j28Var = (j28) la3Var;
            int i = j28Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                j28Var.y = i - Integer.MIN_VALUE;
            } else {
                j28Var = new j28(this, la3Var);
            }
        } else {
            j28Var = new j28(this, la3Var);
        }
        Object objO = j28Var.w;
        int i2 = j28Var.y;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objO);
            j28Var.v = str;
            j28Var.y = 1;
            objO = o();
            if (objO != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objO);
                return ((dcd) objO).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = j28Var.v;
        d26.N(objO);
        j28Var.v = null;
        j28Var.y = 2;
        Object objD = ((u4d) objO).d(str, j28Var);
        return objD == obj ? obj : objD;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0093 A[Catch: all -> 0x00bc, TRY_ENTER, TryCatch #0 {all -> 0x00bc, blocks: (B:15:0x0030, B:33:0x00af, B:29:0x0093), top: B:39:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object f(String str, int i, String str2, String str3, String str4, la3 la3Var) {
        k28 k28Var;
        String str5;
        String str6;
        String str7;
        String str8;
        int i2;
        Object objB;
        int i3;
        m48 m48Var;
        Object objA;
        m48 m48Var2;
        if (la3Var instanceof k28) {
            k28Var = (k28) la3Var;
            int i4 = k28Var.D;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                k28Var.D = i4 - Integer.MIN_VALUE;
            } else {
                k28Var = new k28(this, la3Var);
            }
        } else {
            k28Var = new k28(this, la3Var);
        }
        k28 k28Var2 = k28Var;
        Object obj = k28Var2.B;
        int i5 = k28Var2.D;
        Object obj2 = jc3.q;
        try {
            if (i5 == 0) {
                d26.N(obj);
                k28Var2.v = str;
                k28Var2.w = str2;
                k28Var2.x = str3;
                k28Var2.y = str4;
                k28Var2.A = i;
                k28Var2.D = 1;
                u4d u4dVarO = o();
                if (u4dVarO != obj2) {
                    str5 = str2;
                    str6 = str3;
                    obj = u4dVarO;
                    str7 = str4;
                    str8 = str;
                    i2 = i;
                }
                return obj2;
            }
            if (i5 == 1) {
                int i6 = k28Var2.A;
                String str9 = k28Var2.y;
                String str10 = k28Var2.x;
                String str11 = k28Var2.w;
                String str12 = k28Var2.v;
                d26.N(obj);
                str7 = str9;
                str6 = str10;
                str8 = str12;
                str5 = str11;
                i2 = i6;
            } else {
                if (i5 == 2) {
                    i3 = k28Var2.A;
                    d26.N(obj);
                    objB = ((dcd) obj).q;
                    if (!(objB instanceof acd)) {
                        return objB;
                    }
                    m48Var = (m48) objB;
                    List list = m48Var.a;
                    k28Var2.v = null;
                    k28Var2.w = null;
                    k28Var2.x = null;
                    k28Var2.y = null;
                    k28Var2.z = m48Var;
                    k28Var2.A = i3;
                    k28Var2.D = 3;
                    objA = a(list, k28Var2);
                    if (objA != obj2) {
                        obj = objA;
                        m48Var2 = m48Var;
                    }
                    return obj2;
                }
                if (i5 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m48Var2 = k28Var2.z;
                d26.N(obj);
            }
            List list2 = (List) obj;
            b3b b3bVar = m48Var2.b;
            list2.getClass();
            return new m48(list2, b3bVar);
            k28Var2.v = null;
            k28Var2.w = null;
            k28Var2.x = null;
            k28Var2.y = null;
            k28Var2.A = i2;
            k28Var2.D = 2;
            objB = ((u4d) obj).b(str8, i2, str5, str6, str7, k28Var2);
            if (objB != obj2) {
                i3 = i2;
                if (!(objB instanceof acd)) {
                    return objB;
                }
                m48Var = (m48) objB;
                List list3 = m48Var.a;
                k28Var2.v = null;
                k28Var2.w = null;
                k28Var2.x = null;
                k28Var2.y = null;
                k28Var2.z = m48Var;
                k28Var2.A = i3;
                k28Var2.D = 3;
                objA = a(list3, k28Var2);
                if (objA != obj2) {
                    obj = objA;
                    m48Var2 = m48Var;
                    List list4 = (List) obj;
                    b3b b3bVar2 = m48Var2.b;
                    list4.getClass();
                    return new m48(list4, b3bVar2);
                }
            }
            return obj2;
        } catch (Throwable th) {
            return new acd(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, la3 la3Var) {
        l28 l28Var;
        if (la3Var instanceof l28) {
            l28Var = (l28) la3Var;
            int i = l28Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                l28Var.x = i - Integer.MIN_VALUE;
            } else {
                l28Var = new l28(this, la3Var);
            }
        } else {
            l28Var = new l28(this, la3Var);
        }
        Object objC = l28Var.v;
        int i2 = l28Var.x;
        if (i2 == 0) {
            d26.N(objC);
            l28Var.x = 1;
            objC = this.d.c(str, l28Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objC);
        }
        return Boolean.valueOf(objC != null);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cf A[Catch: Exception -> 0x013e, TryCatch #0 {Exception -> 0x013e, blocks: (B:14:0x0034, B:49:0x013b, B:19:0x0045, B:38:0x00c7, B:40:0x00cf, B:41:0x00db, B:44:0x00f2, B:46:0x00fb, B:22:0x0050, B:28:0x006d, B:33:0x0099, B:25:0x0059), top: B:54:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0138, code lost:
    
        if (r6.b(r7, r25, r3) == r11) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.dt7 r44, defpackage.la3 r45) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g38.h(dt7, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0085  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:28:0x012a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0135  */
    /* JADX WARN: Code duplicated, block: B:32:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Iterator, m1d] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.Iterator, m1d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x012a -> B:29:0x0131). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x013f -> B:34:0x0145). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x018a -> B:42:0x018d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(java.lang.String r31, java.lang.String r32, java.util.ArrayList r33, defpackage.la3 r34) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g38.i(java.lang.String, java.lang.String, java.util.ArrayList, la3):java.lang.Object");
    }

    public final rg5 j(List list, wh9 wh9Var) {
        if (list.isEmpty()) {
            return new ba0(np4.q, (byte) 7);
        }
        ArrayList arrayListD0 = ql2.D0(list, 900);
        ArrayList arrayList = new ArrayList(rl2.t0(arrayListD0, 10));
        int size = arrayListD0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListD0.get(i);
            i++;
            arrayList.add(this.i.e((List) obj, wh9Var));
        }
        return new g87((rg5[]) ql2.y1(arrayList).toArray(new rg5[0]), (byte) 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, la3 la3Var) {
        x28 x28Var;
        Set set;
        Set set2;
        String str2;
        if (la3Var instanceof x28) {
            x28Var = (x28) la3Var;
            int i = x28Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                x28Var.y = i - Integer.MIN_VALUE;
            } else {
                x28Var = new x28(this, la3Var);
            }
        } else {
            x28Var = new x28(this, la3Var);
        }
        Object obj = x28Var.w;
        int i2 = x28Var.y;
        if (i2 == 0) {
            d26.N(obj);
            int iOrdinal = this.a.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 3) {
                    set = ab8.b;
                }
                return null;
            }
            set = ab8.a;
            x28Var.v = set;
            x28Var.y = 1;
            Object objD = this.d.d(str, x28Var);
            jc3 jc3Var = jc3.q;
            if (objD == jc3Var) {
                return jc3Var;
            }
            Set set3 = set;
            obj = objD;
            set2 = set3;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set2 = x28Var.v;
            d26.N(obj);
        }
        za8 za8Var = (za8) obj;
        if (za8Var == null || (str2 = za8Var.c) == null || !ql2.E0(set2, za8Var.r)) {
            return null;
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(la3 la3Var) {
        y28 y28Var;
        if (la3Var instanceof y28) {
            y28Var = (y28) la3Var;
            int i = y28Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                y28Var.x = i - Integer.MIN_VALUE;
            } else {
                y28Var = new y28(this, la3Var);
            }
        } else {
            y28Var = new y28(this, la3Var);
        }
        Object objO = y28Var.v;
        int i2 = y28Var.x;
        if (i2 == 0) {
            d26.N(objO);
            y28Var.x = 1;
            objO = o();
            Object obj = jc3.q;
            if (objO == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objO);
        }
        return ((u4d) objO).a();
    }

    public final boolean m() {
        bug bugVar = this.j;
        bugVar.getClass();
        wv0 wv0Var = this.a;
        wv0Var.getClass();
        if (!bugVar.c.b(wv0Var)) {
            return false;
        }
        Set set = gw0.b;
        return this.k.f(wv0Var, rmg.I, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(long j, la3 la3Var) {
        z28 z28Var;
        w58 w58Var;
        if (la3Var instanceof z28) {
            z28Var = (z28) la3Var;
            int i = z28Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                z28Var.x = i - Integer.MIN_VALUE;
            } else {
                z28Var = new z28(this, la3Var);
            }
        } else {
            z28Var = new z28(this, la3Var);
        }
        Object objA = z28Var.v;
        int i2 = z28Var.x;
        if (i2 == 0) {
            d26.N(objA);
            bug bugVar = this.j;
            bugVar.getClass();
            wv0 wv0Var = this.a;
            wv0Var.getClass();
            if (bugVar.c.b(wv0Var) && (w58Var = (w58) this.m.get(wv0Var)) != null) {
                z28Var.x = 1;
                objA = w58Var.a(j, z28Var);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objA);
        boolean z = ((Boolean) objA).booleanValue();
        return Boolean.valueOf(z);
    }

    public final u4d o() {
        zi8 zi8Var = this.c;
        wv0 wv0Var = this.a;
        u4d u4dVar = (u4d) zi8Var.get(wv0Var);
        if (u4dVar != null) {
            return u4dVar;
        }
        qp3.i("No RemoteListDetailSource for backend ", wv0Var);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x0109 A[Catch: Exception -> 0x01eb, LOOP:0: B:64:0x0103->B:66:0x0109, LOOP_END, TryCatch #0 {Exception -> 0x01eb, blocks: (B:17:0x0044, B:22:0x0055, B:76:0x016c, B:25:0x0061, B:72:0x0149, B:74:0x014f, B:28:0x006f, B:63:0x00f2, B:64:0x0103, B:66:0x0109, B:67:0x011c, B:31:0x007a, B:37:0x0098, B:39:0x009c, B:44:0x00a5, B:46:0x00ab, B:48:0x00b9, B:53:0x00c2, B:55:0x00c8, B:57:0x00cc, B:80:0x01b8, B:34:0x0086), top: B:85:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0142  */
    /* JADX WARN: Code duplicated, block: B:71:0x0145  */
    /* JADX WARN: Code duplicated, block: B:74:0x014f A[Catch: Exception -> 0x01eb, TryCatch #0 {Exception -> 0x01eb, blocks: (B:17:0x0044, B:22:0x0055, B:76:0x016c, B:25:0x0061, B:72:0x0149, B:74:0x014f, B:28:0x006f, B:63:0x00f2, B:64:0x0103, B:66:0x0109, B:67:0x011c, B:31:0x007a, B:37:0x0098, B:39:0x009c, B:44:0x00a5, B:46:0x00ab, B:48:0x00b9, B:53:0x00c2, B:55:0x00c8, B:57:0x00cc, B:80:0x01b8, B:34:0x0086), top: B:85:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x016c A[Catch: Exception -> 0x01eb, PHI: r2 r4 r6 r8
      0x016c: PHI (r2v9 boolean) = (r2v8 boolean), (r2v15 boolean) binds: [B:75:0x016a, B:23:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x016c: PHI (r4v13 wv0) = (r4v12 wv0), (r4v16 wv0) binds: [B:75:0x016a, B:23:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x016c: PHI (r6v14 java.lang.String) = (r6v13 java.lang.String), (r6v22 java.lang.String) binds: [B:75:0x016a, B:23:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x016c: PHI (r8v11 ??) = (r8v16 ??), (r8v14 ??) binds: [B:75:0x016a, B:23:0x0058] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x01eb, blocks: (B:17:0x0044, B:22:0x0055, B:76:0x016c, B:25:0x0061, B:72:0x0149, B:74:0x014f, B:28:0x006f, B:63:0x00f2, B:64:0x0103, B:66:0x0109, B:67:0x011c, B:31:0x007a, B:37:0x0098, B:39:0x009c, B:44:0x00a5, B:46:0x00ab, B:48:0x00b9, B:53:0x00c2, B:55:0x00c8, B:57:0x00cc, B:80:0x01b8, B:34:0x0086), top: B:85:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Type inference failed for: r8v10, types: [ja3, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.String, java.util.List, wv0] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final Object p(la3 la3Var, String str, List list) {
        a38 a38Var;
        List<pz7> list2;
        Object objD;
        String str2;
        wv0 wv0Var;
        boolean z;
        boolean z2;
        wv0 wv0Var2;
        boolean z3;
        String str3;
        List list3;
        ArrayList arrayList;
        String str4;
        ?? r8;
        Object objL0;
        wv0 wv0Var3;
        boolean z4;
        String str5;
        Object objM0;
        ?? r9;
        String str6 = this.o.a;
        if (la3Var instanceof a38) {
            a38Var = (a38) la3Var;
            int i = a38Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                a38Var.B = i - Integer.MIN_VALUE;
            } else {
                a38Var = new a38(this, la3Var);
            }
        } else {
            a38Var = new a38(this, la3Var);
        }
        Object obj = a38Var.z;
        int i2 = a38Var.B;
        bug bugVar = this.j;
        wv0 wv0Var4 = this.a;
        jc3 jc3Var = jc3.q;
        ya8 ya8Var = this.d;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(obj);
                a38Var.v = str;
                list2 = list;
                a38Var.w = list2;
                a38Var.x = wv0Var4;
                a38Var.B = 1;
                objD = ya8Var.d(str, a38Var);
                if (objD != jc3Var) {
                    str2 = str;
                    wv0Var = wv0Var4;
                }
            }
            if (i2 == 1) {
                wv0Var = a38Var.x;
                List list4 = a38Var.w;
                str2 = a38Var.v;
                d26.N(obj);
                objD = obj;
                list2 = list4;
            } else {
                if (i2 == 2) {
                    z3 = a38Var.y;
                    wv0Var2 = a38Var.x;
                    list3 = a38Var.w;
                    str3 = a38Var.v;
                    d26.N(obj);
                    list2 = list3;
                    str2 = str3;
                    z = z3;
                    wv0Var = wv0Var2;
                    ob8 ob8Var = this.e;
                    arrayList = new ArrayList(rl2.t0(list2, 10));
                    for (pz7 pz7Var : list2) {
                        arrayList.add(new k3b(pz7Var.b, pz7Var.a));
                    }
                    a38Var.v = str2;
                    a38Var.w = null;
                    a38Var.x = wv0Var;
                    a38Var.y = z;
                    a38Var.B = 3;
                    tgd tgdVar = ob8Var.a;
                    str4 = str2;
                    hr hrVar = new hr(ob8Var, str4, arrayList, ja3Var, (byte) 1);
                    r8 = 0;
                    objL0 = leg.L0(a38Var, hrVar, tgdVar);
                    if (objL0 != jc3Var) {
                        objL0 = woiVar;
                    }
                    if (objL0 != jc3Var) {
                        wv0Var3 = wv0Var;
                        z4 = z;
                        str5 = str4;
                        if (m()) {
                            utg utgVar = this.h;
                            a38Var.v = str5;
                            a38Var.w = r8;
                            a38Var.x = wv0Var3;
                            a38Var.y = z4;
                            a38Var.B = 4;
                            objM0 = leg.M0(a38Var, new bu4(str5, r8, (byte) 6), utgVar.a, false, true);
                            r9 = r8;
                            if (objM0 != jc3Var) {
                            }
                        }
                    }
                }
                if (i2 == 3) {
                    z4 = a38Var.y;
                    wv0Var3 = a38Var.x;
                    str5 = a38Var.v;
                    d26.N(obj);
                    r8 = 0;
                    if (m()) {
                        utg utgVar2 = this.h;
                        a38Var.v = str5;
                        a38Var.w = r8;
                        a38Var.x = wv0Var3;
                        a38Var.y = z4;
                        a38Var.B = 4;
                        objM0 = leg.M0(a38Var, new bu4(str5, r8, (byte) 6), utgVar2.a, false, true);
                        r9 = r8;
                        if (objM0 != jc3Var) {
                        }
                    }
                }
                if (i2 != 4) {
                    if (i2 == 5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z4 = a38Var.y;
                wv0Var3 = a38Var.x;
                str5 = a38Var.v;
                d26.N(obj);
                r9 = 0;
            }
            vtg vtgVar = new vtg(rmg.I, wh9.y, "0", null, null, this.n.c(d7d.Companion.serializer(), new d7d(str5)), null, null, null, 0L, null, null, null, null, false, 262065);
            a38Var.v = r9;
            a38Var.w = r9;
            a38Var.x = r9;
            a38Var.y = z4;
            a38Var.B = 5;
            return bugVar.b(wv0Var3, vtgVar, a38Var) == jc3Var ? jc3Var : woiVar;
            za8 za8Var = (za8) objD;
            z = za8Var != null && za8Var.p;
            if (!z) {
                if (m()) {
                    z2 = true;
                } else {
                    bugVar.getClass();
                    wv0Var4.getClass();
                    if (!bugVar.c.b(wv0Var4) || wv0Var4 == wv0.w) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    if (m() || wv0Var != wv0.w) {
                        ob8 ob8Var2 = this.e;
                        arrayList = new ArrayList(rl2.t0(list2, 10));
                        while (r1.hasNext()) {
                            arrayList.add(new k3b(pz7Var.b, pz7Var.a));
                        }
                        a38Var.v = str2;
                        a38Var.w = null;
                        a38Var.x = wv0Var;
                        a38Var.y = z;
                        a38Var.B = 3;
                        tgd tgdVar2 = ob8Var2.a;
                        str4 = str2;
                        hr hrVar2 = new hr(ob8Var2, str4, arrayList, ja3Var, (byte) 1);
                        r8 = 0;
                        objL0 = leg.L0(a38Var, hrVar2, tgdVar2);
                        if (objL0 != jc3Var) {
                            objL0 = woiVar;
                        }
                        if (objL0 != jc3Var) {
                            wv0Var3 = wv0Var;
                            z4 = z;
                            str5 = str4;
                            if (m()) {
                                utg utgVar3 = this.h;
                                a38Var.v = str5;
                                a38Var.w = r8;
                                a38Var.x = wv0Var3;
                                a38Var.y = z4;
                                a38Var.B = 4;
                                objM0 = leg.M0(a38Var, new bu4(str5, r8, (byte) 6), utgVar3.a, false, true);
                                r9 = r8;
                                if (objM0 != jc3Var) {
                                    vtg vtgVar2 = new vtg(rmg.I, wh9.y, "0", null, null, this.n.c(d7d.Companion.serializer(), new d7d(str5)), null, null, null, 0L, null, null, null, null, false, 262065);
                                    a38Var.v = r9;
                                    a38Var.w = r9;
                                    a38Var.x = r9;
                                    a38Var.y = z4;
                                    a38Var.B = 5;
                                    if (bugVar.b(wv0Var3, vtgVar2, a38Var) == jc3Var) {
                                    }
                                }
                            }
                        }
                    } else {
                        a38Var.v = str2;
                        a38Var.w = list2;
                        a38Var.x = wv0Var;
                        a38Var.y = z;
                        a38Var.B = 2;
                        Object objM1 = leg.M0(a38Var, new pu4(str2, ja3Var, (byte) 26), ya8Var.a, false, true);
                        if (objM1 != jc3Var) {
                            objM1 = woiVar;
                        }
                        if (objM1 != jc3Var) {
                            wv0Var2 = wv0Var;
                            z3 = z;
                            str3 = str2;
                            list3 = list2;
                            list2 = list3;
                            str2 = str3;
                            z = z3;
                            wv0Var = wv0Var2;
                            ob8 ob8Var3 = this.e;
                            arrayList = new ArrayList(rl2.t0(list2, 10));
                            while (r1.hasNext()) {
                                arrayList.add(new k3b(pz7Var.b, pz7Var.a));
                            }
                            a38Var.v = str2;
                            a38Var.w = null;
                            a38Var.x = wv0Var;
                            a38Var.y = z;
                            a38Var.B = 3;
                            tgd tgdVar3 = ob8Var3.a;
                            str4 = str2;
                            hr hrVar3 = new hr(ob8Var3, str4, arrayList, ja3Var, (byte) 1);
                            r8 = 0;
                            objL0 = leg.L0(a38Var, hrVar3, tgdVar3);
                            if (objL0 != jc3Var) {
                                objL0 = woiVar;
                            }
                            if (objL0 != jc3Var) {
                                wv0Var3 = wv0Var;
                                z4 = z;
                                str5 = str4;
                                if (m()) {
                                    utg utgVar4 = this.h;
                                    a38Var.v = str5;
                                    a38Var.w = r8;
                                    a38Var.x = wv0Var3;
                                    a38Var.y = z4;
                                    a38Var.B = 4;
                                    objM0 = leg.M0(a38Var, new bu4(str5, r8, (byte) 6), utgVar4.a, false, true);
                                    r9 = r8;
                                    if (objM0 != jc3Var) {
                                        vtg vtgVar3 = new vtg(rmg.I, wh9.y, "0", null, null, this.n.c(d7d.Companion.serializer(), new d7d(str5)), null, null, null, 0L, null, null, null, null, false, 262065);
                                        a38Var.v = r9;
                                        a38Var.w = r9;
                                        a38Var.x = r9;
                                        a38Var.y = z4;
                                        a38Var.B = 5;
                                        if (bugVar.b(wv0Var3, vtgVar3, a38Var) == jc3Var) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            leg.X0(str6, null, "Reorder refused for list " + str2 + " on " + wv0Var + " (dynamic=" + z + ")", false);
            return new acd(new UnsupportedOperationException("Reorder is not available for this list"));
        } catch (Exception e) {
            leg.g0(str6, "Error reordering list items", e);
            return new acd(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[Catch: Exception -> 0x00b5, TRY_LEAVE, TryCatch #0 {Exception -> 0x00b5, blocks: (B:13:0x0032, B:18:0x0041, B:32:0x0080, B:21:0x0048, B:26:0x005d, B:24:0x004f), top: B:39:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object r(String str, la3 la3Var) {
        d38 d38Var;
        String str2;
        int i;
        bug bugVar;
        wv0 wv0Var;
        vtg vtgVar;
        String str3 = str;
        if (la3Var instanceof d38) {
            d38Var = (d38) la3Var;
            int i2 = d38Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d38Var.z = i2 - Integer.MIN_VALUE;
            } else {
                d38Var = new d38(this, la3Var);
            }
        } else {
            d38Var = new d38(this, la3Var);
        }
        Object objF = d38Var.x;
        int i3 = d38Var.z;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        byte b = 2;
        jc3 jc3Var = jc3.q;
        try {
            if (i3 == 0) {
                d26.N(objF);
                utg utgVar = this.h;
                rmg rmgVar = rmg.Q;
                d38Var.v = str3;
                d38Var.z = 1;
                objF = utgVar.f(d38Var, rmgVar, str3);
                if (objF != jc3Var) {
                }
                return jc3Var;
            }
            if (i3 == 1) {
                str3 = d38Var.v;
                d26.N(objF);
            } else if (i3 == 2) {
                i = d38Var.w;
                String str4 = d38Var.v;
                d26.N(objF);
                str2 = str4;
                if (i == 0) {
                    bugVar = this.j;
                    wv0Var = this.a;
                    vtgVar = new vtg(rmg.R, wh9.y, str2, null, null, null, null, null, null, 0L, null, null, null, null, false, 262129);
                    d38Var.v = null;
                    d38Var.w = i;
                    d38Var.z = 3;
                    if (bugVar.b(wv0Var, vtgVar, d38Var) == jc3Var) {
                        return jc3Var;
                    }
                }
            } else {
                if (i3 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objF);
            }
            return woiVar;
            int iIntValue = ((Number) objF).intValue();
            am5 am5Var = this.g;
            d38Var.v = str3;
            d38Var.w = iIntValue;
            d38Var.z = 2;
            Object objM0 = leg.M0(d38Var, new pu4(str3, ja3Var, b), am5Var.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                str2 = str3;
                i = iIntValue;
                if (i == 0) {
                    bugVar = this.j;
                    wv0Var = this.a;
                    vtgVar = new vtg(rmg.R, wh9.y, str2, null, null, null, null, null, null, 0L, null, null, null, null, false, 262129);
                    d38Var.v = null;
                    d38Var.w = i;
                    d38Var.z = 3;
                    if (bugVar.b(wv0Var, vtgVar, d38Var) == jc3Var) {
                    }
                }
                return woiVar;
            }
            return jc3Var;
        } catch (Exception e) {
            leg.g0(this.o.a, "Error unfollowing list", e);
            return new acd(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object s(String str, la3 la3Var) {
        e38 e38Var;
        String str2;
        String str3;
        int iIntValue;
        Object objM0;
        String str4;
        int i;
        String str5;
        n5g n5gVar;
        Object value;
        bug bugVar;
        wv0 wv0Var;
        vtg vtgVar;
        String str6 = str;
        if (la3Var instanceof e38) {
            e38Var = (e38) la3Var;
            int i2 = e38Var.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e38Var.A = i2 - Integer.MIN_VALUE;
            } else {
                e38Var = new e38(this, la3Var);
            }
        } else {
            e38Var = new e38(this, la3Var);
        }
        Object objM1 = e38Var.y;
        int i3 = e38Var.A;
        woi woiVar = woi.a;
        jt7 jt7Var = this.f;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            if (i3 == 0) {
                d26.N(objM1);
                e38Var.v = str6;
                e38Var.A = 1;
                objM1 = leg.M0(e38Var, new iw1((byte) 13, ja3Var, (Object) str6, (Object) jt7Var), jt7Var.a, true, false);
                if (objM1 != jc3Var) {
                }
                return jc3Var;
            }
            if (i3 == 1) {
                str6 = e38Var.v;
                d26.N(objM1);
            } else {
                if (i3 == 2) {
                    String str7 = e38Var.w;
                    String str8 = e38Var.v;
                    d26.N(objM1);
                    str3 = str7;
                    str6 = str8;
                    iIntValue = ((Number) objM1).intValue();
                    e38Var.v = str6;
                    e38Var.w = str3;
                    e38Var.x = iIntValue;
                    e38Var.A = 3;
                    objM0 = leg.M0(e38Var, new pu4(str6, ja3Var, (byte) 18), jt7Var.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = woiVar;
                    }
                    if (objM0 != jc3Var) {
                        str4 = str6;
                        i = iIntValue;
                    }
                    return jc3Var;
                }
                if (i3 != 3) {
                    if (i3 == 4) {
                        d26.N(objM1);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = e38Var.x;
                str3 = e38Var.w;
                str4 = e38Var.v;
                d26.N(objM1);
            }
            str5 = str3;
            mt7 mt7Var = this.l;
            mt7Var.getClass();
            str4.getClass();
            n5gVar = mt7Var.a;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, ((tdb) value).e(str4)));
            if (i == 0 && !edg.E0(str4, "official:", false)) {
                bugVar = this.j;
                wv0Var = this.a;
                vtgVar = new vtg(rmg.P, wh9.y, str4, null, null, null, null, null, null, 0L, null, null, null, str5, false, 196593);
                e38Var.v = str4;
                e38Var.w = null;
                e38Var.x = i;
                e38Var.A = 4;
                if (bugVar.b(wv0Var, vtgVar, e38Var) == jc3Var) {
                    return jc3Var;
                }
            }
            return woiVar;
            lt7 lt7Var = (lt7) objM1;
            if (lt7Var == null || (str2 = lt7Var.b) == null) {
                return new acd(new Exception("List not found in local database"));
            }
            utg utgVar = this.h;
            rmg rmgVar = rmg.O;
            e38Var.v = str6;
            e38Var.w = str2;
            e38Var.A = 2;
            Object objF = utgVar.f(e38Var, rmgVar, str6);
            if (objF != jc3Var) {
                str3 = str2;
                objM1 = objF;
                iIntValue = ((Number) objM1).intValue();
                e38Var.v = str6;
                e38Var.w = str3;
                e38Var.x = iIntValue;
                e38Var.A = 3;
                objM0 = leg.M0(e38Var, new pu4(str6, ja3Var, (byte) 18), jt7Var.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                if (objM0 != jc3Var) {
                    str4 = str6;
                    i = iIntValue;
                    str5 = str3;
                    mt7 mt7Var2 = this.l;
                    mt7Var2.getClass();
                    str4.getClass();
                    n5gVar = mt7Var2.a;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, ((tdb) value).e(str4)));
                    if (i == 0) {
                        bugVar = this.j;
                        wv0Var = this.a;
                        vtgVar = new vtg(rmg.P, wh9.y, str4, null, null, null, null, null, null, 0L, null, null, null, str5, false, 196593);
                        e38Var.v = str4;
                        e38Var.w = null;
                        e38Var.x = i;
                        e38Var.A = 4;
                        if (bugVar.b(wv0Var, vtgVar, e38Var) == jc3Var) {
                        }
                    }
                    return woiVar;
                }
            }
            return jc3Var;
        } catch (Exception e) {
            leg.g0(this.o.a, "Error unliking list", e);
            return new acd(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(la3 la3Var, String str, List list) {
        f38 f38Var;
        Object value;
        if (la3Var instanceof f38) {
            f38Var = (f38) la3Var;
            int i = f38Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f38Var.z = i - Integer.MIN_VALUE;
            } else {
                f38Var = new f38(this, la3Var);
            }
        } else {
            f38Var = new f38(this, la3Var);
        }
        Object objM0 = f38Var.x;
        int i2 = f38Var.z;
        jt7 jt7Var = this.f;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            f38Var.v = str;
            f38Var.w = list;
            f38Var.z = 1;
            objM0 = leg.M0(f38Var, new pu4(str, ja3Var, (byte) 19), jt7Var.a, true, false);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objM0);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        list = f38Var.w;
        str = f38Var.v;
        d26.N(objM0);
        if (((Boolean) objM0).booleanValue()) {
            List listQ1 = ql2.q1(list, 10);
            ArrayList arrayList = new ArrayList();
            Iterator it = listQ1.iterator();
            while (it.hasNext()) {
                String str2 = ((pz7) it.next()).f;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            if (!arrayList.isEmpty()) {
                mt7 mt7Var = this.l;
                mt7Var.getClass();
                str.getClass();
                n5g n5gVar = mt7Var.a;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, ((tdb) value).i(str, ayc.h0(arrayList))));
                f38Var.v = null;
                f38Var.w = null;
                f38Var.z = 2;
                if (jt7Var.e(f38Var, str, arrayList) == jc3Var) {
                    return jc3Var;
                }
            }
        }
        return woiVar;
    }
}
