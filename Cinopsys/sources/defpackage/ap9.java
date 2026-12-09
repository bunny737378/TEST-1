package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ap9 {
    public static final Set x = ze0.f1(new wv0[]{wv0.v, wv0.x, wv0.w});
    public final wv0 a;
    public final Map b;
    public final mv9 c;
    public final ate d;
    public final sc6 e;
    public final wu4 f;
    public final rud g;
    public final lxc h;
    public final x7j i;
    public final w6j j;
    public final q0e k;
    public final k9f l;
    public final nv4 m;
    public final v2j n;
    public final ll2 o;
    public final k65 p;
    public final vd6 q;
    public final ok2 r;
    public final m45 s;
    public final gw0 t;
    public final kfa u;
    public final aea v;
    public final t4f w;

    public ap9(wv0 wv0Var, Map map, mv9 mv9Var, ate ateVar, sc6 sc6Var, wu4 wu4Var, rud rudVar, lxc lxcVar, x7j x7jVar, w6j w6jVar, q0e q0eVar, k9f k9fVar, nv4 nv4Var, v2j v2jVar, ll2 ll2Var, k65 k65Var, vd6 vd6Var, ok2 ok2Var, m45 m45Var, gw0 gw0Var, kfa kfaVar, aea aeaVar, t4f t4fVar) {
        wv0Var.getClass();
        map.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        sc6Var.getClass();
        wu4Var.getClass();
        rudVar.getClass();
        lxcVar.getClass();
        x7jVar.getClass();
        w6jVar.getClass();
        q0eVar.getClass();
        k9fVar.getClass();
        nv4Var.getClass();
        v2jVar.getClass();
        ll2Var.getClass();
        k65Var.getClass();
        vd6Var.getClass();
        ok2Var.getClass();
        m45Var.getClass();
        gw0Var.getClass();
        kfaVar.getClass();
        aeaVar.getClass();
        t4fVar.getClass();
        this.a = wv0Var;
        this.b = map;
        this.c = mv9Var;
        this.d = ateVar;
        this.e = sc6Var;
        this.f = wu4Var;
        this.g = rudVar;
        this.h = lxcVar;
        this.i = x7jVar;
        this.j = w6jVar;
        this.k = q0eVar;
        this.l = k9fVar;
        this.m = nv4Var;
        this.n = v2jVar;
        this.o = ll2Var;
        this.p = k65Var;
        this.q = vd6Var;
        this.r = ok2Var;
        this.s = m45Var;
        this.t = gw0Var;
        this.u = kfaVar;
        this.v = aeaVar;
        this.w = t4fVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006f -> B:24:0x0072). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Enum a(java.util.List r6, defpackage.vt5 r7, defpackage.la3 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof defpackage.xn9
            if (r0 == 0) goto L13
            r0 = r8
            xn9 r0 = (defpackage.xn9) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            xn9 r0 = new xn9
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r5 = r0.z
            int r8 = r0.B
            r1 = 1
            if (r8 == 0) goto L34
            if (r8 != r1) goto L2d
            java.util.ArrayList r6 = r0.y
            java.util.Iterator r7 = r0.x
            java.util.ArrayList r8 = r0.w
            vt5 r2 = r0.v
            defpackage.d26.N(r5)
            goto L72
        L2d:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L34:
            defpackage.d26.N(r5)
            if (r6 != 0) goto L3b
            mp4 r6 = defpackage.mp4.q
        L3b:
            java.util.ArrayList r5 = new java.util.ArrayList
            r8 = 10
            int r8 = defpackage.rl2.t0(r6, r8)
            r5.<init>(r8)
            java.util.Iterator r6 = r6.iterator()
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L4e:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L7a
            java.lang.Object r8 = r7.next()
            kt4 r8 = (defpackage.kt4) r8
            java.lang.Object r2 = r8.f
            r0.v = r5
            r0.w = r6
            r0.x = r7
            r0.y = r6
            r0.B = r1
            java.lang.Object r8 = r5.g(r2, r8, r0)
            jc3 r2 = defpackage.jc3.q
            if (r8 != r2) goto L6f
            return r2
        L6f:
            r2 = r5
            r5 = r8
            r8 = r6
        L72:
            vn9 r5 = (defpackage.vn9) r5
            r6.add(r5)
            r6 = r8
            r5 = r2
            goto L4e
        L7a:
            java.util.List r6 = (java.util.List) r6
            vn9 r5 = defpackage.vn9.q
            boolean r7 = r6.contains(r5)
            if (r7 == 0) goto L85
            return r5
        L85:
            vn9 r5 = defpackage.vn9.t
            boolean r6 = r6.contains(r5)
            if (r6 == 0) goto L8e
            return r5
        L8e:
            vn9 r5 = defpackage.vn9.u
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.a(java.util.List, vt5, la3):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r11 != r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r11 != null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ym9 r9, defpackage.cmh r10, defpackage.la3 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.yn9
            if (r0 == 0) goto L13
            r0 = r11
            yn9 r0 = (defpackage.yn9) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            yn9 r0 = new yn9
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.y
            int r1 = r0.A
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2f
            int r8 = r0.x
            ym9 r9 = r0.v
            defpackage.d26.N(r11)
            goto L76
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r4
        L35:
            cmh r10 = r0.w
            ym9 r9 = r0.v
            defpackage.d26.N(r11)
            goto L5c
        L3d:
            defpackage.d26.N(r11)
            java.lang.Integer r11 = r9.p
            if (r11 != 0) goto L60
            int r11 = r9.d
            java.lang.Integer r1 = r9.k
            if (r1 == 0) goto Lc0
            int r1 = r1.intValue()
            r0.v = r9
            r0.w = r10
            r0.A = r3
            q0e r3 = r8.k
            java.lang.Object r11 = r3.h(r11, r1, r0)
            if (r11 == r5) goto L72
        L5c:
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 == 0) goto Lc0
        L60:
            int r11 = r11.intValue()
            r0.v = r9
            r0.w = r4
            r0.x = r11
            r0.A = r2
            java.lang.Object r8 = r8.y(r9, r10, r0)
            if (r8 != r5) goto L73
        L72:
            return r5
        L73:
            r7 = r11
            r11 = r8
            r8 = r7
        L76:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r10 = r11.iterator()
        L7c:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto Lb3
            java.lang.Object r11 = r10.next()
            r0 = r11
            p8i r0 = (defpackage.p8i) r0
            yyh r1 = r0.b
            java.lang.Integer r1 = r1.d
            int r0 = r0.a
            int r2 = r9.d
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r8)
            java.lang.Integer r5 = r9.k
            int r3 = r3.intValue()
            if (r1 == 0) goto L7c
            int r6 = r1.intValue()
            if (r6 == r3) goto Lb4
            int r1 = r1.intValue()
            if (r1 != r2) goto L7c
            if (r5 == 0) goto L7c
            int r1 = r5.intValue()
            if (r0 != r1) goto L7c
            goto Lb4
        Lb3:
            r11 = r4
        Lb4:
            p8i r11 = (defpackage.p8i) r11
            if (r11 == 0) goto Lc0
            int r8 = r11.a
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r8)
            return r9
        Lc0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.b(ym9, cmh, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:41:0x0120  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0120 -> B:23:0x0091). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.ym9 r21, defpackage.tn9 r22, defpackage.it7 r23, defpackage.ut5 r24, defpackage.la3 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.c(ym9, tn9, it7, ut5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0097, code lost:
    
        if (r9 > 0) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.la3 r10, defpackage.ym9 r11, java.lang.String r12) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.bo9
            if (r0 == 0) goto L13
            r0 = r10
            bo9 r0 = (defpackage.bo9) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            bo9 r0 = new bo9
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.w
            int r1 = r0.y
            sc6 r2 = r9.e
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            jc3 r8 = defpackage.jc3.q
            if (r1 == 0) goto L45
            if (r1 == r6) goto L3f
            if (r1 == r5) goto L3b
            if (r1 == r4) goto L35
            if (r1 == r3) goto L3b
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r7
        L35:
            java.lang.String r12 = r0.v
            defpackage.d26.N(r10)
            goto L81
        L3b:
            defpackage.d26.N(r10)
            return r10
        L3f:
            java.lang.String r12 = r0.v
            defpackage.d26.N(r10)
            goto L58
        L45:
            defpackage.d26.N(r10)
            boolean r10 = r11.c
            if (r10 == 0) goto L75
            r0.v = r12
            r0.y = r6
            mv9 r9 = r9.c
            java.lang.Object r10 = r9.e(r12, r0)
            if (r10 == r8) goto Laa
        L58:
            n0a r10 = (defpackage.n0a) r10
            if (r10 == 0) goto L5f
            d3j r9 = r10.h
            goto L60
        L5f:
            r9 = r7
        L60:
            if (r9 == 0) goto L66
            d3j r10 = defpackage.d3j.q
            if (r9 != r10) goto L99
        L66:
            wh9 r9 = defpackage.wh9.t
            r0.v = r7
            r0.y = r5
            de6 r10 = defpackage.de6.t
            java.lang.Object r9 = defpackage.sc6.i(r2, r10, r9, r12, r0)
            if (r9 == r8) goto Laa
            return r9
        L75:
            r0.v = r12
            r0.y = r4
            ate r9 = r9.d
            java.lang.Object r10 = r9.k(r12, r0)
            if (r10 == r8) goto Laa
        L81:
            cze r10 = (defpackage.cze) r10
            if (r10 == 0) goto L9c
            boolean r9 = r10.n
            if (r9 != 0) goto L99
            int r9 = r10.C
            if (r9 > 0) goto L99
            java.lang.Integer r9 = r10.s
            if (r9 == 0) goto L96
            int r9 = r9.intValue()
            goto L97
        L96:
            r9 = 0
        L97:
            if (r9 <= 0) goto L9c
        L99:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L9c:
            wh9 r9 = defpackage.wh9.u
            r0.v = r7
            r0.y = r3
            de6 r10 = defpackage.de6.v
            java.lang.Object r9 = defpackage.sc6.i(r2, r10, r9, r12, r0)
            if (r9 != r8) goto Lab
        Laa:
            return r8
        Lab:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.d(la3, ym9, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v9, types: [zi8] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object, java.util.Collection] */
    public final Object e(ym9 ym9Var, List list, cn9 cn9Var, la3 la3Var) {
        co9 co9Var;
        Integer num;
        Integer num2;
        sv4 sv4Var;
        Object obj;
        cn9 cn9Var2;
        List list2;
        Object obj2;
        ?? arrayList;
        Object obj3;
        Object next;
        ym9 ym9Var2 = ym9Var;
        if (la3Var instanceof co9) {
            co9Var = (co9) la3Var;
            int i = co9Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                co9Var.B = i - Integer.MIN_VALUE;
            } else {
                co9Var = new co9(this, la3Var);
            }
        } else {
            co9Var = new co9(this, la3Var);
        }
        Object obj4 = co9Var.z;
        int i2 = co9Var.B;
        Object obj5 = null;
        if (i2 == 0) {
            d26.N(obj4);
            if (cn9Var != null) {
                num = cn9Var.c;
                num2 = cn9Var.d;
            } else {
                num = null;
                num2 = null;
            }
            if (num != null && num2 != null && ym9Var2.s.size() == 1) {
                for (Object obj6 : list) {
                    Object obj7 = ((kt4) obj6).f;
                    if (e77.i(((wn9) obj7).a, cn9Var.a)) {
                        wn9 wn9Var = (wn9) obj7;
                        if (wn9Var.b == num.intValue() && wn9Var.c == num2.intValue()) {
                            obj5 = obj6;
                            break;
                        }
                    }
                }
                kt4 kt4Var = (kt4) obj5;
                if (kt4Var == null) {
                    return np4.q;
                }
                Map mapSingletonMap = Collections.singletonMap(ql2.k1(ym9Var2.s), bn1.N(kt4Var));
                mapSingletonMap.getClass();
                return mapSingletonMap;
            }
            sv4Var = sv4.a;
            int i3 = ym9Var2.d;
            List list3 = ym9Var2.s;
            wv0 wv0Var = ym9Var2.b;
            co9Var.v = ym9Var2;
            co9Var.w = list;
            co9Var.x = cn9Var;
            co9Var.y = sv4Var;
            co9Var.B = 1;
            Object objA = this.m.a(i3, list3, wv0Var, co9Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
            obj = objA;
            cn9Var2 = cn9Var;
            list2 = list;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sv4 sv4Var2 = co9Var.y;
            cn9 cn9Var3 = co9Var.x;
            list2 = co9Var.w;
            ym9 ym9Var3 = co9Var.v;
            d26.N(obj4);
            sv4Var = sv4Var2;
            cn9Var2 = cn9Var3;
            ym9Var2 = ym9Var3;
            obj = obj4;
        }
        sv4Var.getClass();
        ArrayList arrayListC = sv4.c((List) obj, list2);
        ?? zi8Var = new zi8();
        int i4 = 0;
        for (Object obj8 : ym9Var2.s) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                ?? r21 = obj5;
                bn1.b0();
                throw r21;
            }
            rm9 rm9Var = (rm9) obj8;
            List list4 = rm9Var.g;
            if (list4 != null) {
                boolean zIsEmpty = list4.isEmpty();
                ?? r11 = list4;
                if (zIsEmpty) {
                    r11 = obj5;
                }
                if (r11 != 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (pn9 pn9Var : r11) {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj3 = obj5;
                                next = obj3;
                                break;
                            }
                            next = it.next();
                            wn9 wn9Var2 = (wn9) ((kt4) next).f;
                            obj3 = obj5;
                            if (wn9Var2.b == pn9Var.a && wn9Var2.c == pn9Var.b && (cn9Var2 == null || !cn9Var2.b || e77.i(wn9Var2.a, cn9Var2.a))) {
                                break;
                            }
                            obj5 = obj3;
                        }
                        kt4 kt4Var2 = (kt4) next;
                        if (kt4Var2 != null) {
                            arrayList2.add(kt4Var2);
                        }
                        obj5 = obj3;
                    }
                    obj2 = obj5;
                    HashSet hashSet = new HashSet();
                    arrayList = new ArrayList();
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj9 = arrayList2.get(i6);
                        i6++;
                        if (hashSet.add((wn9) ((kt4) obj9).f)) {
                            arrayList.add(obj9);
                        }
                    }
                } else {
                    obj2 = obj5;
                    arrayList = (List) arrayListC.get(i4);
                }
            } else {
                obj2 = obj5;
                arrayList = (List) arrayListC.get(i4);
            }
            if (!arrayList.isEmpty()) {
                zi8Var.put(rm9Var, arrayList);
            }
            obj5 = obj2;
            i4 = i5;
        }
        return zi8Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(ym9 ym9Var, cmh cmhVar, cn9 cn9Var, la3 la3Var) {
        do9 do9Var;
        rm9 rm9VarC;
        ym9 ym9VarB;
        cn9 cn9Var2;
        Object objX;
        rm9 rm9Var;
        List list;
        ap9 ap9Var = this;
        if (la3Var instanceof do9) {
            do9Var = (do9) la3Var;
            int i = do9Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                do9Var.B = i - Integer.MIN_VALUE;
            } else {
                do9Var = new do9(ap9Var, la3Var);
            }
        } else {
            do9Var = new do9(ap9Var, la3Var);
        }
        Object obj = do9Var.z;
        int i2 = do9Var.B;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            rm9VarC = ym9Var.c();
            if (rm9VarC != null) {
                ym9VarB = ym9.b(ym9Var, null, false, null, null, null, null, null, null, null, false, bn1.N(rm9VarC), false, null, 8126463);
                cn9Var2 = cn9Var;
                do9Var.v = cn9Var2;
                do9Var.w = rm9VarC;
                do9Var.x = ap9Var;
                do9Var.y = ym9VarB;
                do9Var.B = 1;
                objX = ap9Var.x(ym9VarB, cmhVar, do9Var);
                if (objX != jc3Var) {
                }
                return jc3Var;
            }
            return null;
        }
        if (i2 == 1) {
            ym9 ym9Var2 = do9Var.y;
            ap9 ap9Var2 = do9Var.x;
            rm9 rm9Var2 = do9Var.w;
            cn9Var2 = do9Var.v;
            d26.N(obj);
            ym9VarB = ym9Var2;
            ap9Var = ap9Var2;
            objX = obj;
            rm9VarC = rm9Var2;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rm9Var = do9Var.w;
            d26.N(obj);
        }
        list = (List) ((Map) obj).get(rm9Var);
        if (list != null) {
            return (kt4) ql2.M0(list);
        }
        return null;
        do9Var.v = null;
        do9Var.w = rm9VarC;
        do9Var.x = null;
        do9Var.y = null;
        do9Var.B = 2;
        Object objE = ap9Var.e(ym9VarB, (List) objX, cn9Var2, do9Var);
        if (objE != jc3Var) {
            rm9 rm9Var3 = rm9VarC;
            obj = objE;
            rm9Var = rm9Var3;
            list = (List) ((Map) obj).get(rm9Var);
            if (list != null) {
                return (kt4) ql2.M0(list);
            }
            return null;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x0119  */
    /* JADX WARN: Code duplicated, block: B:69:0x011d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0126  */
    /* JADX WARN: Code duplicated, block: B:74:0x012a  */
    /* JADX WARN: Code duplicated, block: B:76:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0140  */
    /* JADX WARN: Code duplicated, block: B:79:0x0147  */
    /* JADX WARN: Code duplicated, block: B:81:0x0159 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x015c  */
    /* JADX WARN: Code duplicated, block: B:87:0x017e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x017f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object g(ym9 ym9Var, tn9 tn9Var, cn9 cn9Var, it7 it7Var, la3 la3Var) {
        eo9 eo9Var;
        tn9 tn9Var2;
        it7 it7Var2;
        Object objW;
        ym9 ym9Var2;
        cn9 cn9Var2;
        fmh cmhVar;
        it7 it7Var3;
        boolean zI;
        un9 un9Var;
        cmh cmhVar2;
        boolean z;
        bn9 bn9Var;
        cn9 cn9Var3;
        cmh cmhVar3;
        Object objT;
        it7 it7Var4;
        Object objK;
        Object objL;
        boolean z2;
        bn9 bn9Var2;
        cn9 cn9Var4 = cn9Var;
        if (la3Var instanceof eo9) {
            eo9Var = (eo9) la3Var;
            int i = eo9Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                eo9Var.B = i - Integer.MIN_VALUE;
            } else {
                eo9Var = new eo9(this, la3Var);
            }
        } else {
            eo9Var = new eo9(this, la3Var);
        }
        eo9 eo9Var2 = eo9Var;
        Object obj = eo9Var2.z;
        int i2 = eo9Var2.B;
        Object obj2 = jc3.q;
        switch (i2) {
            case 0:
                d26.N(obj);
                if (cn9Var4 != null && cn9Var4.b && this.a == wv0.v && !ym9Var.c && ym9Var.a == bn9.v && ym9Var.k == null && ym9Var.l == null) {
                    String str = cn9Var4.a;
                    eo9Var2.v = null;
                    eo9Var2.w = null;
                    eo9Var2.x = null;
                    eo9Var2.y = null;
                    eo9Var2.B = 1;
                    Object objT2 = i53.T(oca.t, new fo9(this, str, ym9Var, (ja3) null), eo9Var2);
                    if (objT2 != obj2) {
                        return objT2;
                    }
                } else if (cn9Var4 != null) {
                    ym9Var2 = ym9Var;
                    cn9Var2 = cn9Var4;
                    cmhVar = new cmh(cn9Var4.a, cn9Var4.b);
                    tn9Var2 = tn9Var;
                    it7Var3 = it7Var;
                    if (e77.i(cmhVar, dmh.a)) {
                        return new kn9(un9.u);
                    }
                    zI = e77.i(cmhVar, emh.a);
                    un9Var = un9.t;
                    if (zI) {
                        return new kn9(un9Var);
                    }
                    if (cmhVar instanceof bmh) {
                        z2 = ym9Var2.c;
                        bn9Var2 = ym9Var2.a;
                        if (!z2) {
                            if (bn9Var2 != bn9.t || bn9Var2 == bn9.u) {
                                cmhVar2 = new cmh(((bmh) cmhVar).a, true);
                            } else if (bn9Var2 == bn9.v && ym9Var2.k == null && ym9Var2.l == null) {
                                String str2 = ((bmh) cmhVar).a;
                                eo9Var2.v = null;
                                eo9Var2.w = null;
                                eo9Var2.x = null;
                                eo9Var2.y = null;
                                eo9Var2.B = 3;
                                Object objT3 = i53.T(oca.t, new fo9(this, str2, ym9Var2, (ja3) null), eo9Var2);
                                if (objT3 != obj2) {
                                    return objT3;
                                }
                            }
                        }
                        return new kn9(un9Var);
                    }
                    if (!(cmhVar instanceof cmh)) {
                        qp3.c();
                        return null;
                    }
                    cmhVar2 = (cmh) cmhVar;
                    z = ym9Var2.c;
                    bn9Var = ym9Var2.a;
                    if (!z) {
                        cn9Var3 = cn9Var2;
                        cmhVar3 = cmhVar2;
                    } else if (bn9Var == bn9.t) {
                        eo9Var2.v = null;
                        eo9Var2.w = null;
                        eo9Var2.x = null;
                        eo9Var2.y = null;
                        eo9Var2.B = 4;
                        cn9 cn9Var5 = cn9Var2;
                        objL = l(ym9Var2, cmhVar2, tn9Var2, it7Var3, cn9Var5, eo9Var2);
                        if (objL != obj2) {
                            return objL;
                        }
                    } else {
                        cn9Var3 = cn9Var2;
                        it7Var4 = it7Var3;
                        cmhVar3 = cmhVar2;
                        if (bn9Var == bn9.u) {
                            eo9Var2.v = null;
                            eo9Var2.w = null;
                            eo9Var2.x = null;
                            eo9Var2.y = null;
                            eo9Var2.B = 5;
                            objK = k(ym9Var2, cmhVar3, tn9Var2, it7Var4, cn9Var3, eo9Var2);
                            if (objK != obj2) {
                                return objK;
                            }
                        }
                    }
                    oca ocaVar = oca.t;
                    ii iiVar = new ii(ym9Var2, this, cmhVar3, cn9Var3, null, (byte) 11);
                    eo9Var2.v = null;
                    eo9Var2.w = null;
                    eo9Var2.x = null;
                    eo9Var2.y = null;
                    eo9Var2.B = 6;
                    objT = i53.T(ocaVar, iiVar, eo9Var2);
                    if (objT == obj2) {
                        return objT;
                    }
                } else {
                    eo9Var2.v = ym9Var;
                    tn9Var2 = tn9Var;
                    eo9Var2.w = tn9Var2;
                    eo9Var2.x = cn9Var4;
                    it7Var2 = it7Var;
                    eo9Var2.y = it7Var2;
                    eo9Var2.B = 2;
                    objW = w(ym9Var, eo9Var2);
                    if (objW != obj2) {
                        ym9Var2 = ym9Var;
                        cmhVar = (fmh) objW;
                        it7 it7Var5 = it7Var2;
                        cn9Var2 = cn9Var4;
                        it7Var3 = it7Var5;
                        if (e77.i(cmhVar, dmh.a)) {
                            return new kn9(un9.u);
                        }
                        zI = e77.i(cmhVar, emh.a);
                        un9Var = un9.t;
                        if (zI) {
                            return new kn9(un9Var);
                        }
                        if (cmhVar instanceof bmh) {
                            z2 = ym9Var2.c;
                            bn9Var2 = ym9Var2.a;
                            if (!z2) {
                                if (bn9Var2 != bn9.t) {
                                }
                                cmhVar2 = new cmh(((bmh) cmhVar).a, true);
                            }
                            return new kn9(un9Var);
                        }
                        if (!(cmhVar instanceof cmh)) {
                            qp3.c();
                            return null;
                        }
                        cmhVar2 = (cmh) cmhVar;
                        z = ym9Var2.c;
                        bn9Var = ym9Var2.a;
                        if (!z) {
                            cn9Var3 = cn9Var2;
                            cmhVar3 = cmhVar2;
                        } else if (bn9Var == bn9.t) {
                            eo9Var2.v = null;
                            eo9Var2.w = null;
                            eo9Var2.x = null;
                            eo9Var2.y = null;
                            eo9Var2.B = 4;
                            cn9 cn9Var6 = cn9Var2;
                            objL = l(ym9Var2, cmhVar2, tn9Var2, it7Var3, cn9Var6, eo9Var2);
                            if (objL != obj2) {
                                return objL;
                            }
                        } else {
                            cn9Var3 = cn9Var2;
                            it7Var4 = it7Var3;
                            cmhVar3 = cmhVar2;
                            if (bn9Var == bn9.u) {
                                eo9Var2.v = null;
                                eo9Var2.w = null;
                                eo9Var2.x = null;
                                eo9Var2.y = null;
                                eo9Var2.B = 5;
                                objK = k(ym9Var2, cmhVar3, tn9Var2, it7Var4, cn9Var3, eo9Var2);
                                if (objK != obj2) {
                                    return objK;
                                }
                            }
                        }
                        oca ocaVar2 = oca.t;
                        ii iiVar2 = new ii(ym9Var2, this, cmhVar3, cn9Var3, null, (byte) 11);
                        eo9Var2.v = null;
                        eo9Var2.w = null;
                        eo9Var2.x = null;
                        eo9Var2.y = null;
                        eo9Var2.B = 6;
                        objT = i53.T(ocaVar2, iiVar2, eo9Var2);
                        if (objT == obj2) {
                            return objT;
                        }
                    }
                }
                return obj2;
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
                d26.N(obj);
                return obj;
            case 2:
                it7 it7Var6 = eo9Var2.y;
                cn9Var4 = eo9Var2.x;
                tn9 tn9Var3 = eo9Var2.w;
                ym9 ym9Var3 = eo9Var2.v;
                d26.N(obj);
                it7Var2 = it7Var6;
                ym9Var2 = ym9Var3;
                objW = obj;
                tn9Var2 = tn9Var3;
                cmhVar = (fmh) objW;
                it7 it7Var7 = it7Var2;
                cn9Var2 = cn9Var4;
                it7Var3 = it7Var7;
                if (e77.i(cmhVar, dmh.a)) {
                    return new kn9(un9.u);
                }
                zI = e77.i(cmhVar, emh.a);
                un9Var = un9.t;
                if (zI) {
                    return new kn9(un9Var);
                }
                if (cmhVar instanceof bmh) {
                    z2 = ym9Var2.c;
                    bn9Var2 = ym9Var2.a;
                    if (!z2) {
                        if (bn9Var2 != bn9.t) {
                        }
                        cmhVar2 = new cmh(((bmh) cmhVar).a, true);
                        break;
                    }
                    return new kn9(un9Var);
                }
                if (!(cmhVar instanceof cmh)) {
                    qp3.c();
                    return null;
                }
                cmhVar2 = (cmh) cmhVar;
                z = ym9Var2.c;
                bn9Var = ym9Var2.a;
                if (!z) {
                    if (bn9Var == bn9.t) {
                        eo9Var2.v = null;
                        eo9Var2.w = null;
                        eo9Var2.x = null;
                        eo9Var2.y = null;
                        eo9Var2.B = 4;
                        cn9 cn9Var7 = cn9Var2;
                        objL = l(ym9Var2, cmhVar2, tn9Var2, it7Var3, cn9Var7, eo9Var2);
                        if (objL != obj2) {
                            return objL;
                        }
                    } else {
                        cn9Var3 = cn9Var2;
                        it7Var4 = it7Var3;
                        cmhVar3 = cmhVar2;
                        if (bn9Var == bn9.u) {
                            eo9Var2.v = null;
                            eo9Var2.w = null;
                            eo9Var2.x = null;
                            eo9Var2.y = null;
                            eo9Var2.B = 5;
                            objK = k(ym9Var2, cmhVar3, tn9Var2, it7Var4, cn9Var3, eo9Var2);
                            if (objK != obj2) {
                                return objK;
                            }
                        }
                    }
                    return obj2;
                }
                cn9Var3 = cn9Var2;
                cmhVar3 = cmhVar2;
                oca ocaVar3 = oca.t;
                ii iiVar3 = new ii(ym9Var2, this, cmhVar3, cn9Var3, null, (byte) 11);
                eo9Var2.v = null;
                eo9Var2.w = null;
                eo9Var2.x = null;
                eo9Var2.y = null;
                eo9Var2.B = 6;
                objT = i53.T(ocaVar3, iiVar3, eo9Var2);
                if (objT == obj2) {
                    return obj2;
                }
                return objT;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c6, code lost:
    
        if (defpackage.ll2.b(r4, r5, r6, r7, r0, r1, null, null, null, r13, 224) == r15) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.ym9 r18, defpackage.cmh r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.h(ym9, cmh, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee A[PHI: r2 r3
      0x00ee: PHI (r2v5 java.lang.String) = 
      (r2v2 java.lang.String)
      (r2v6 java.lang.String)
      (r2v6 java.lang.String)
      (r2v6 java.lang.String)
      (r2v6 java.lang.String)
     binds: [B:36:0x00b8, B:40:0x00d0, B:42:0x00d4, B:44:0x00d8, B:49:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r3v10 boolean) = (r3v8 boolean), (r3v11 boolean), (r3v11 boolean), (r3v11 boolean), (r3v11 boolean) binds: [B:36:0x00b8, B:40:0x00d0, B:42:0x00d4, B:44:0x00d8, B:49:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0106  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x010e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0114  */
    /* JADX WARN: Code duplicated, block: B:62:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0131  */
    /* JADX WARN: Code duplicated, block: B:67:0x013f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0147  */
    /* JADX WARN: Code duplicated, block: B:72:0x0158 A[PHI: r1 r2 r3 r4
      0x0158: PHI (r1v19 boolean) = (r1v15 boolean), (r1v23 boolean) binds: [B:71:0x0156, B:15:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r2v11 java.lang.String) = (r2v8 java.lang.String), (r2v12 java.lang.String) binds: [B:71:0x0156, B:15:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r3v18 java.lang.Object) = (r3v14 java.lang.Object), (r3v1 java.lang.Object) binds: [B:71:0x0156, B:15:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0158: PHI (r4v14 ym9) = (r4v11 ym9), (r4v15 ym9) binds: [B:71:0x0156, B:15:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x015c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0164  */
    /* JADX WARN: Code duplicated, block: B:78:0x0168  */
    /* JADX WARN: Code duplicated, block: B:82:0x0170  */
    /* JADX WARN: Code duplicated, block: B:84:0x0176  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c9, code lost:
    
        if (r1 != r15) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.ym9 r18, defpackage.cmh r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.i(ym9, cmh, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    /* JADX WARN: Code duplicated, block: B:49:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0132  */
    /* JADX WARN: Code duplicated, block: B:54:0x013c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0140  */
    /* JADX WARN: Code duplicated, block: B:58:0x0144  */
    /* JADX WARN: Code duplicated, block: B:59:0x014f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0158  */
    /* JADX WARN: Code duplicated, block: B:65:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:0x017d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0193  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01dd A[PHI: r4
      0x01dd: PHI (r4v8 java.lang.Object) = 
      (r4v5 java.lang.Object)
      (r4v6 java.lang.Object)
      (r4v7 java.lang.Object)
      (r4v9 java.lang.Object)
      (r4v9 java.lang.Object)
     binds: [B:40:0x00e6, B:43:0x00fd, B:50:0x0130, B:80:0x01db, B:66:0x017a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x01de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x01df  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object j(ym9 ym9Var, cmh cmhVar, cn9 cn9Var, la3 la3Var) {
        io9 io9Var;
        String str;
        Double d;
        cn9 cn9Var2;
        Object obj;
        ym9 ym9Var2;
        Double d2;
        String str2;
        ym9 ym9Var3;
        kt4 kt4Var;
        int i;
        int i2;
        Object objH;
        int i3;
        String str3;
        Double d3;
        int i4;
        lv4 lv4Var;
        Double d4;
        boolean z;
        un9 un9Var;
        int iQ;
        Integer num;
        Integer num2;
        String str4;
        Integer num3;
        Double d5;
        Integer num4;
        cmh cmhVar2 = cmhVar;
        if (la3Var instanceof io9) {
            io9Var = (io9) la3Var;
            int i5 = io9Var.F;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                io9Var.F = i5 - Integer.MIN_VALUE;
            } else {
                io9Var = new io9(this, la3Var);
            }
        } else {
            io9Var = new io9(this, la3Var);
        }
        io9 io9Var2 = io9Var;
        Object objF = io9Var2.D;
        int i6 = io9Var2.F;
        in9 in9Var = in9.a;
        Object obj2 = jc3.q;
        if (i6 == 0) {
            d26.N(objF);
            wv0 wv0Var = wv0.v;
            un9 un9Var2 = un9.t;
            wv0 wv0Var2 = this.a;
            if (wv0Var2 == wv0Var || ym9Var.l == null) {
                return new kn9(un9Var2);
            }
            str = cmhVar2.a;
            Double d6 = ym9Var.j;
            if (d6 != null) {
                double dDoubleValue = d6.doubleValue();
                if (zm9.a.contains(wv0Var2)) {
                    dDoubleValue = Math.floor(dDoubleValue);
                }
                d = new Double(dDoubleValue);
            } else {
                d = null;
            }
            if (ym9Var.i && d == null) {
                return new kn9(un9Var2);
            }
            String str5 = ym9Var.e;
            Integer num5 = ym9Var.f;
            Integer num6 = new Integer(ym9Var.d);
            String str6 = ym9Var.g;
            Integer num7 = ym9Var.h;
            io9Var2.v = ym9Var;
            io9Var2.w = cmhVar2;
            cn9Var2 = cn9Var;
            io9Var2.x = cn9Var2;
            io9Var2.y = str;
            io9Var2.z = d;
            io9Var2.F = 1;
            Double d7 = d;
            obj = obj2;
            if (ate.i(this.d, str, str5, num5, num6, str6, num7, null, null, io9Var2, 384) != obj) {
                ym9Var2 = ym9Var;
                d2 = d7;
            }
            return obj;
        }
        if (i6 == 1) {
            d2 = io9Var2.z;
            String str7 = io9Var2.y;
            cn9 cn9Var3 = io9Var2.x;
            cmh cmhVar3 = io9Var2.w;
            ym9Var2 = io9Var2.v;
            d26.N(objF);
            str = str7;
            cn9Var2 = cn9Var3;
            cmhVar2 = cmhVar3;
            obj = obj2;
        } else {
            if (i6 == 2) {
                d2 = io9Var2.z;
                String str8 = io9Var2.y;
                ym9 ym9Var4 = io9Var2.v;
                d26.N(objF);
                str2 = str8;
                ym9Var3 = ym9Var4;
                obj = obj2;
                kt4Var = (kt4) objF;
                if (kt4Var == null) {
                    return new kn9(un9.u);
                }
                wn9 wn9Var = (wn9) kt4Var.f;
                i = wn9Var.b;
                i2 = wn9Var.c;
                io9Var2.v = ym9Var3;
                io9Var2.w = null;
                io9Var2.x = null;
                io9Var2.y = str2;
                io9Var2.z = d2;
                io9Var2.A = kt4Var;
                io9Var2.B = i;
                io9Var2.C = i2;
                io9Var2.F = 3;
                objH = this.f.h(i, i2, io9Var2, str2);
                if (objH != obj) {
                    String str9 = str2;
                    i3 = i2;
                    objF = objH;
                    str3 = str9;
                    d3 = d2;
                    i4 = i;
                }
                return obj;
            }
            if (i6 != 3) {
                if (i6 == 4 || i6 == 5) {
                    d26.N(objF);
                    return in9Var;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = io9Var2.C;
            int i8 = io9Var2.B;
            kt4 kt4Var2 = io9Var2.A;
            Double d8 = io9Var2.z;
            String str10 = io9Var2.y;
            ym9Var3 = io9Var2.v;
            d26.N(objF);
            d3 = d8;
            str3 = str10;
            i3 = i7;
            i4 = i8;
            kt4Var = kt4Var2;
            obj = obj2;
        }
        lv4Var = (lv4) objF;
        if (lv4Var == null) {
            d4 = null;
        } else {
            d4 = lv4Var.m;
            if (d4 == null) {
                num4 = lv4Var.l;
                if (num4 != null) {
                    d4 = new Double(num4.intValue());
                } else {
                    d4 = null;
                }
            }
        }
        z = ym9Var3.i;
        un9Var = un9.q;
        if (z) {
            if (d4 == null) {
                return new kn9(un9Var);
            }
            io9Var2.v = null;
            io9Var2.w = null;
            io9Var2.x = null;
            io9Var2.y = null;
            io9Var2.z = null;
            io9Var2.A = null;
            io9Var2.B = i4;
            io9Var2.C = i3;
            io9Var2.F = 4;
            if (this.h.y(str3, i4, i3, false, io9Var2) != obj) {
                return obj;
            }
            return in9Var;
        }
        if (d3 == null && zm9.b(d4, d3.doubleValue(), ym9Var3.b)) {
            return new kn9(un9Var);
        }
        if (d3 != null) {
            ds.r("Required value was null.");
            return null;
        }
        iQ = ul8.Q(d3.doubleValue());
        num = kt4Var.e;
        num2 = new Integer(ym9Var3.d);
        str4 = ym9Var3.g;
        num3 = ym9Var3.h;
        if (d3.doubleValue() % 1.0d == 0.0d) {
            d5 = null;
        } else {
            d5 = d3;
        }
        io9Var2.v = null;
        io9Var2.w = null;
        io9Var2.x = null;
        io9Var2.y = null;
        io9Var2.z = null;
        io9Var2.A = null;
        io9Var2.B = i4;
        io9Var2.C = i3;
        io9Var2.F = 5;
        if (lxc.b(this.h, str3, i4, i3, iQ, null, num, num2, str4, num3, d5, io9Var2, 80) != obj) {
            return obj;
        }
        return in9Var;
        io9Var2.v = ym9Var2;
        io9Var2.w = null;
        io9Var2.x = null;
        io9Var2.y = str;
        io9Var2.z = d2;
        io9Var2.F = 2;
        objF = f(ym9Var2, cmhVar2, cn9Var2, io9Var2);
        if (objF != obj) {
            str2 = str;
            ym9Var3 = ym9Var2;
            kt4Var = (kt4) objF;
            if (kt4Var == null) {
                return new kn9(un9.u);
            }
            wn9 wn9Var2 = (wn9) kt4Var.f;
            i = wn9Var2.b;
            i2 = wn9Var2.c;
            io9Var2.v = ym9Var3;
            io9Var2.w = null;
            io9Var2.x = null;
            io9Var2.y = str2;
            io9Var2.z = d2;
            io9Var2.A = kt4Var;
            io9Var2.B = i;
            io9Var2.C = i2;
            io9Var2.F = 3;
            objH = this.f.h(i, i2, io9Var2, str2);
            if (objH != obj) {
                String str11 = str2;
                i3 = i2;
                objF = objH;
                str3 = str11;
                d3 = d2;
                i4 = i;
                lv4Var = (lv4) objF;
                if (lv4Var == null) {
                    d4 = null;
                } else {
                    d4 = lv4Var.m;
                    if (d4 == null) {
                        num4 = lv4Var.l;
                        if (num4 != null) {
                            d4 = new Double(num4.intValue());
                        } else {
                            d4 = null;
                        }
                    }
                }
                z = ym9Var3.i;
                un9Var = un9.q;
                if (z) {
                    if (d3 == null) {
                    }
                    if (d3 != null) {
                        ds.r("Required value was null.");
                        return null;
                    }
                    iQ = ul8.Q(d3.doubleValue());
                    num = kt4Var.e;
                    num2 = new Integer(ym9Var3.d);
                    str4 = ym9Var3.g;
                    num3 = ym9Var3.h;
                    if (d3.doubleValue() % 1.0d == 0.0d) {
                        d5 = null;
                    } else {
                        d5 = d3;
                    }
                    io9Var2.v = null;
                    io9Var2.w = null;
                    io9Var2.x = null;
                    io9Var2.y = null;
                    io9Var2.z = null;
                    io9Var2.A = null;
                    io9Var2.B = i4;
                    io9Var2.C = i3;
                    io9Var2.F = 5;
                    if (lxc.b(this.h, str3, i4, i3, iQ, null, num, num2, str4, num3, d5, io9Var2, 80) != obj) {
                        return in9Var;
                    }
                } else {
                    if (d4 == null) {
                        return new kn9(un9Var);
                    }
                    io9Var2.v = null;
                    io9Var2.w = null;
                    io9Var2.x = null;
                    io9Var2.y = null;
                    io9Var2.z = null;
                    io9Var2.A = null;
                    io9Var2.B = i4;
                    io9Var2.C = i3;
                    io9Var2.F = 4;
                    if (this.h.y(str3, i4, i3, false, io9Var2) != obj) {
                        return in9Var;
                    }
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x011a, code lost:
    
        if (r2 == r12) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.ym9 r17, defpackage.cmh r18, defpackage.tn9 r19, defpackage.it7 r20, defpackage.cn9 r21, defpackage.la3 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.k(ym9, cmh, tn9, it7, cn9, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x010e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0114  */
    /* JADX WARN: Code duplicated, block: B:44:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0169  */
    /* JADX WARN: Code duplicated, block: B:52:0x017e  */
    /* JADX WARN: Code duplicated, block: B:66:0x01af  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00dd, code lost:
    
        if (defpackage.ate.i(r19.d, r6, r7, r13, r9, r10, r11, null, r4, r14, 256) == r0) goto L43;
     */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [cmh, cn9, it7, tn9] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.ym9 r20, defpackage.cmh r21, defpackage.tn9 r22, defpackage.it7 r23, defpackage.cn9 r24, defpackage.la3 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.l(ym9, cmh, tn9, it7, cn9, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c6, code lost:
    
        if (defpackage.k65.c(r4, r5, r6, r7, r0, r1, null, null, null, r13, 224) == r15) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.ym9 r18, defpackage.cmh r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.m(ym9, cmh, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:55:0x0105  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:60:0x010f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0117  */
    /* JADX WARN: Code duplicated, block: B:65:0x011f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0127  */
    /* JADX WARN: Code duplicated, block: B:69:0x012b  */
    /* JADX WARN: Code duplicated, block: B:71:0x012f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0134  */
    /* JADX WARN: Code duplicated, block: B:74:0x0138  */
    /* JADX WARN: Code duplicated, block: B:75:0x013b  */
    /* JADX WARN: Code duplicated, block: B:77:0x013e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146  */
    /* JADX WARN: Code duplicated, block: B:82:0x0156  */
    /* JADX WARN: Code duplicated, block: B:85:0x015f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0167  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x018f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0107, code lost:
    
        if (r0 == r12) goto L81;
     */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String, ym9] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(defpackage.ym9 r22, defpackage.cmh r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.n(ym9, cmh, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:71:0x0133 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0134 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object o(ym9 ym9Var, cmh cmhVar, la3 la3Var) {
        po9 po9Var;
        String str;
        ym9 ym9Var2;
        boolean z;
        ym9 ym9Var3;
        String str2;
        n0a n0aVar;
        boolean z2;
        un9 un9Var;
        un9 un9Var2;
        boolean zContains;
        vm9 vm9Var;
        String str3;
        String str4;
        Integer num;
        Integer num2;
        String str5;
        d3j d3jVar;
        if (la3Var instanceof po9) {
            po9Var = (po9) la3Var;
            int i = po9Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                po9Var.A = i - Integer.MIN_VALUE;
            } else {
                po9Var = new po9(this, la3Var);
            }
        } else {
            po9Var = new po9(this, la3Var);
        }
        po9 po9Var2 = po9Var;
        Object objI = po9Var2.y;
        int i2 = po9Var2.A;
        in9 in9Var = in9.a;
        wv0 wv0Var = this.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objI);
            wh9 wh9Var = wh9.t;
            if (!this.t.b(wv0Var, ty1.W, wh9Var)) {
                return new kn9(un9.t);
            }
            str = cmhVar.a;
            po9Var2.v = ym9Var;
            po9Var2.w = str;
            po9Var2.A = 1;
            objI = sc6.i(this.e, de6.t, wh9Var, str, po9Var2);
            if (objI != jc3Var) {
                ym9Var2 = ym9Var;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            str = po9Var2.w;
            ym9Var2 = po9Var2.v;
            d26.N(objI);
        } else {
            if (i2 != 2) {
                if (i2 == 3 || i2 == 4) {
                    d26.N(objI);
                    return in9Var;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = po9Var2.x;
            str2 = po9Var2.w;
            ym9Var3 = po9Var2.v;
            d26.N(objI);
        }
        n0aVar = (n0a) objI;
        z2 = ym9Var3.i;
        d3j d3jVar2 = d3j.u;
        un9Var = un9.q;
        un9Var2 = un9.w;
        if (!z2) {
            if (!z) {
                return new kn9(un9Var);
            }
            if (wv0Var != wv0.v && n0aVar != null && n0aVar.i != null && n0aVar.h != d3jVar2) {
                return new kn9(un9Var2, vm9.v);
            }
            po9Var2.v = null;
            po9Var2.w = null;
            po9Var2.x = z;
            po9Var2.A = 3;
            if (this.q.s(po9Var2, str2, false) != jc3Var) {
                return jc3Var;
            }
            return in9Var;
        }
        if (z) {
            return new kn9(un9Var);
        }
        zContains = x.contains(wv0Var);
        vm9Var = vm9.w;
        if (zContains) {
            if (n0aVar != null) {
                d3jVar = n0aVar.h;
            } else {
                d3jVar = null;
            }
            if (d3jVar == d3j.t) {
                return new kn9(un9Var2, vm9Var);
            }
        }
        if (wv0Var != wv0.v && n0aVar != null && (n0aVar.h == d3jVar2 || n0aVar.s > 0)) {
            return new kn9(un9Var2, vm9Var);
        }
        str3 = str2;
        str4 = ym9Var3.e;
        num = ym9Var3.f;
        num2 = new Integer(ym9Var3.d);
        str5 = ym9Var3.g;
        po9Var2.v = null;
        po9Var2.w = null;
        po9Var2.x = z;
        po9Var2.A = 4;
        if (this.q.f(str3, str4, num, num2, str5, (32 & 32) != 0 ? null : null, (32 & 64) != 0, po9Var2) != jc3Var) {
            return jc3Var;
        }
        return in9Var;
        boolean zBooleanValue = ((Boolean) objI).booleanValue();
        po9Var2.v = ym9Var2;
        po9Var2.w = str;
        po9Var2.x = zBooleanValue;
        po9Var2.A = 2;
        Object objE = this.c.e(str, po9Var2);
        if (objE != jc3Var) {
            String str6 = str;
            z = zBooleanValue;
            objI = objE;
            ym9Var3 = ym9Var2;
            str2 = str6;
            n0aVar = (n0a) objI;
            z2 = ym9Var3.i;
            d3j d3jVar3 = d3j.u;
            un9Var = un9.q;
            un9Var2 = un9.w;
            if (!z2) {
                if (!z) {
                    return new kn9(un9Var);
                }
                if (wv0Var != wv0.v) {
                }
                po9Var2.v = null;
                po9Var2.w = null;
                po9Var2.x = z;
                po9Var2.A = 3;
                if (this.q.s(po9Var2, str2, false) != jc3Var) {
                    return in9Var;
                }
            } else {
                if (z) {
                    return new kn9(un9Var);
                }
                zContains = x.contains(wv0Var);
                vm9Var = vm9.w;
                if (zContains) {
                    if (n0aVar != null) {
                        d3jVar = n0aVar.h;
                    } else {
                        d3jVar = null;
                    }
                    if (d3jVar == d3j.t) {
                        return new kn9(un9Var2, vm9Var);
                    }
                }
                if (wv0Var != wv0.v) {
                }
                str3 = str2;
                str4 = ym9Var3.e;
                num = ym9Var3.f;
                num2 = new Integer(ym9Var3.d);
                str5 = ym9Var3.g;
                po9Var2.v = null;
                po9Var2.w = null;
                po9Var2.x = z;
                po9Var2.A = 4;
                if (this.q.f(str3, str4, num, num2, str5, (32 & 32) != 0 ? null : null, (32 & 64) != 0, po9Var2) != jc3Var) {
                    return in9Var;
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0131  */
    /* JADX WARN: Code duplicated, block: B:63:0x0135  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ba, code lost:
    
        if (r18.j.J(r12, r5, false) == r11) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(defpackage.ym9 r19, defpackage.cmh r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.p(ym9, cmh, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:59:0x010a  */
    /* JADX WARN: Code duplicated, block: B:61:0x010d  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object q(ym9 ym9Var, cmh cmhVar, la3 la3Var) {
        ro9 ro9Var;
        ym9 ym9Var2;
        String str;
        ym9 ym9Var3;
        boolean z;
        String str2;
        String strL;
        un9 un9Var;
        Object objB;
        if (la3Var instanceof ro9) {
            ro9Var = (ro9) la3Var;
            int i = ro9Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ro9Var.A = i - Integer.MIN_VALUE;
            } else {
                ro9Var = new ro9(this, la3Var);
            }
        } else {
            ro9Var = new ro9(this, la3Var);
        }
        ro9 ro9Var2 = ro9Var;
        Object objX = ro9Var2.y;
        int i2 = ro9Var2.A;
        un9 un9Var2 = un9.q;
        boolean z2 = true;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objX);
            String str3 = cmhVar.a;
            ym9Var2 = ym9Var;
            ro9Var2.v = ym9Var2;
            ro9Var2.w = str3;
            ro9Var2.A = 1;
            Object objE = this.c.e(str3, ro9Var2);
            if (objE != jc3Var) {
                str = str3;
                objX = objE;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            String str4 = ro9Var2.w;
            ym9 ym9Var4 = ro9Var2.v;
            d26.N(objX);
            str = str4;
            ym9Var2 = ym9Var4;
        } else if (i2 == 2) {
            z = ro9Var2.x;
            str2 = ro9Var2.w;
            ym9Var3 = ro9Var2.v;
            d26.N(objX);
            if (!tl8.v((String) objX)) {
                return new kn9(un9.t);
            }
            str = str2;
            z2 = z;
            ym9Var2 = ym9Var3;
            strL = gu3.L(ym9Var2.q);
            if (strL == null) {
                strL = "unknown";
            }
            String str5 = ym9Var2.e;
            Integer num = ym9Var2.f;
            Integer num2 = new Integer(ym9Var2.d);
            String str6 = ym9Var2.g;
            ro9Var2.v = null;
            ro9Var2.w = null;
            ro9Var2.x = z2;
            ro9Var2.A = 3;
            un9Var = un9Var2;
            objB = w6j.b(this.j, str, strL, str5, num, num2, str6, null, null, null, null, ro9Var2, 6080);
            if (objB == jc3Var) {
                return jc3Var;
            }
            objX = objB;
        } else {
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objX);
            un9Var = un9Var2;
        }
        return e77.i((tk8) objX, sk8.a) ? in9.a : new kn9(un9Var);
        n0a n0aVar = (n0a) objX;
        wv0 wv0Var = this.a;
        if (n0aVar == null || (n0aVar.h != d3j.u && (n0aVar.s <= 0 || wv0Var == wv0.w))) {
            z2 = false;
        }
        if (z2 && !ym9Var2.r) {
            return new kn9(un9Var2);
        }
        if (ym9Var2.r && z2 && wv0Var == wv0.v) {
            o4f o4fVar = this.w.t;
            ro9Var2.v = ym9Var2;
            ro9Var2.w = str;
            ro9Var2.x = z2;
            ro9Var2.A = 2;
            objX = bf3.x(o4fVar, ro9Var2);
            if (objX != jc3Var) {
                ym9Var3 = ym9Var2;
                z = z2;
                str2 = str;
                if (!tl8.v((String) objX)) {
                    return new kn9(un9.t);
                }
                str = str2;
                z2 = z;
                ym9Var2 = ym9Var3;
            }
            return jc3Var;
        }
        strL = gu3.L(ym9Var2.q);
        if (strL == null) {
            strL = "unknown";
        }
        String str7 = ym9Var2.e;
        Integer num3 = ym9Var2.f;
        Integer num4 = new Integer(ym9Var2.d);
        String str8 = ym9Var2.g;
        ro9Var2.v = null;
        ro9Var2.w = null;
        ro9Var2.x = z2;
        ro9Var2.A = 3;
        un9Var = un9Var2;
        objB = w6j.b(this.j, str, strL, str7, num3, num4, str8, null, null, null, null, ro9Var2, 6080);
        if (objB == jc3Var) {
            return jc3Var;
        }
        objX = objB;
        if (e77.i((tk8) objX, sk8.a)) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:66:0x011d  */
    /* JADX WARN: Code duplicated, block: B:68:0x012e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0141  */
    /* JADX WARN: Code duplicated, block: B:73:0x0149  */
    /* JADX WARN: Code duplicated, block: B:74:0x014d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0155 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x0189  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cd, code lost:
    
        if (defpackage.kfa.f(r5, r6, true, null, null, null, null, r12, 120) == r14) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e5, code lost:
    
        if (defpackage.kfa.m(r5, r6, true, null, null, null, null, r12, 120) == r14) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0166, code lost:
    
        if (r3 == r14) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(defpackage.ym9 r26, defpackage.cmh r27, defpackage.cn9 r28, defpackage.la3 r29) {
        /*
            Method dump skipped, instruction units count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.r(ym9, cmh, cn9, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cf A[PHI: r1 r2
      0x00cf: PHI (r1v4 ym9) = (r1v1 ym9), (r1v1 ym9), (r1v13 ym9), (r1v13 ym9) binds: [B:34:0x0093, B:38:0x009b, B:44:0x00ba, B:48:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v2 java.lang.String), (r2v9 java.lang.String), (r2v9 java.lang.String) binds: [B:34:0x0093, B:38:0x009b, B:44:0x00ba, B:48:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    /* JADX WARN: Code duplicated, block: B:66:0x0109  */
    /* JADX WARN: Code duplicated, block: B:68:0x0117  */
    /* JADX WARN: Code duplicated, block: B:71:0x0123  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:75:0x0140  */
    /* JADX WARN: Code duplicated, block: B:76:0x0142  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:82:0x0166  */
    /* JADX WARN: Code duplicated, block: B:86:0x018b  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
    
        if (r4 != r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b6, code lost:
    
        if (r4 != r7) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f2, code lost:
    
        if (r0.z(r15, r2, false) == r7) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0100, code lost:
    
        if (r0.C(r15, r2, false) == r7) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(defpackage.ym9 r20, defpackage.cmh r21, defpackage.cn9 r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.s(ym9, cmh, cn9, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:113:0x030c  */
    /* JADX WARN: Code duplicated, block: B:115:0x032f A[PHI: r5
      0x032f: PHI (r5v28 jc3) = 
      (r5v6 jc3)
      (r5v10 jc3)
      (r5v11 jc3)
      (r5v17 jc3)
      (r5v17 jc3)
      (r5v24 jc3)
      (r5v24 jc3)
      (r5v24 jc3)
      (r5v29 jc3)
      (r5v29 jc3)
     binds: [B:55:0x0195, B:34:0x0127, B:40:0x014b, B:68:0x022b, B:63:0x01e2, B:103:0x02d3, B:82:0x027f, B:79:0x025f, B:114:0x032d, B:111:0x0309] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x0330 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x014d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0153  */
    /* JADX WARN: Code duplicated, block: B:46:0x0159  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:69:0x022d  */
    /* JADX WARN: Code duplicated, block: B:73:0x023d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x023f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0245  */
    /* JADX WARN: Code duplicated, block: B:78:0x0249  */
    /* JADX WARN: Code duplicated, block: B:81:0x0263  */
    /* JADX WARN: Code duplicated, block: B:84:0x0283  */
    /* JADX WARN: Code duplicated, block: B:86:0x0287  */
    /* JADX WARN: Code duplicated, block: B:88:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0291  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0294  */
    /* JADX WARN: Code duplicated, block: B:93:0x0299  */
    /* JADX WARN: Code duplicated, block: B:95:0x02a9  */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02d3, code lost:
    
        if (r4 != r5) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0195, code lost:
    
        if (r2 != r5) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r22v2, types: [ja3] */
    /* JADX WARN: Type inference failed for: r28v0, types: [ap9] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [cmh, cn9, java.lang.Integer, java.lang.String, ym9] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [cmh, cn9] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v3, types: [cmh, cn9] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [cmh, cn9, java.lang.Integer, java.lang.String, ym9] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(defpackage.ym9 r29, defpackage.cmh r30, defpackage.cn9 r31, defpackage.la3 r32) {
        /*
            Method dump skipped, instruction units count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.t(ym9, cmh, cn9, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:63:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x0115  */
    /* JADX WARN: Code duplicated, block: B:67:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b  */
    /* JADX WARN: Code duplicated, block: B:74:0x014d  */
    /* JADX WARN: Code duplicated, block: B:75:0x014f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0169  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0111, code lost:
    
        if (r21.h.B(r3, r8, false, r15) == r11) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(defpackage.ym9 r22, defpackage.cmh r23, defpackage.cn9 r24, defpackage.la3 r25) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.u(ym9, cmh, cn9, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x010d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121  */
    /* JADX WARN: Code duplicated, block: B:73:0x0125  */
    /* JADX WARN: Code duplicated, block: B:74:0x0127  */
    /* JADX WARN: Code duplicated, block: B:76:0x012a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0130 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x0137  */
    /* JADX WARN: Code duplicated, block: B:83:0x0139  */
    /* JADX WARN: Code duplicated, block: B:84:0x013b  */
    /* JADX WARN: Code duplicated, block: B:86:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0143  */
    /* JADX WARN: Code duplicated, block: B:89:0x0148  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0150  */
    /* JADX WARN: Code duplicated, block: B:96:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0158  */
    /* JADX WARN: Code duplicated, block: B:98:0x015b  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        if (r4 != r7) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d3, code lost:
    
        if (r8.s <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ea, code lost:
    
        if (r1 > 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x010a, code lost:
    
        if (r0.g(r14, r4, false) == r7) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x011c, code lost:
    
        if (r0.h(r14, r4, false) == r7) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(defpackage.ym9 r21, defpackage.cmh r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.v(ym9, cmh, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00be -> B:37:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object w(defpackage.ym9 r10, defpackage.la3 r11) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.w(ym9, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        if (r2 != r9) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ba, code lost:
    
        if (r2 == r9) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable x(defpackage.ym9 r19, defpackage.cmh r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap9.x(ym9, cmh, la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object y(ym9 ym9Var, cmh cmhVar, la3 la3Var) {
        zo9 zo9Var;
        int i;
        jc3 jc3Var;
        List list;
        ap9 ap9Var = this;
        cmh cmhVar2 = cmhVar;
        if (la3Var instanceof zo9) {
            zo9Var = (zo9) la3Var;
            int i2 = zo9Var.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zo9Var.A = i2 - Integer.MIN_VALUE;
            } else {
                zo9Var = new zo9(ap9Var, la3Var);
            }
        } else {
            zo9Var = new zo9(ap9Var, la3Var);
        }
        zo9 zo9Var2 = zo9Var;
        Object obj = zo9Var2.y;
        int i3 = zo9Var2.A;
        Object obj2 = null;
        jc3 jc3Var2 = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            String str = cmhVar2.a;
            String str2 = ym9Var.e;
            Integer num = ym9Var.f;
            Integer num2 = new Integer(ym9Var.d);
            String str3 = ym9Var.g;
            Integer num3 = ym9Var.h;
            zo9Var2.v = cmhVar2;
            zo9Var2.w = ap9Var;
            zo9Var2.A = 1;
            i = 2;
            jc3Var = jc3Var2;
            if (ate.i(ap9Var.d, str, str2, num, num2, str3, num3, null, null, zo9Var2, 384) != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            ap9Var = zo9Var2.w;
            cmh cmhVar3 = zo9Var2.v;
            d26.N(obj);
            cmhVar2 = cmhVar3;
            i = 2;
            jc3Var = jc3Var2;
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ap9Var = zo9Var2.x;
            d26.N(obj);
            obj2 = null;
        }
        list = (List) obj;
        ap9Var.getClass();
        if (!list.isEmpty()) {
            return list;
        }
        ds.r("The target has no episode tree for this show yet");
        return obj2;
        q0e q0eVar = ap9Var.k;
        String str4 = cmhVar2.a;
        zo9Var2.v = obj2;
        zo9Var2.w = obj2;
        zo9Var2.x = ap9Var;
        zo9Var2.A = i;
        Object objB = q0eVar.b(zo9Var2, str4, false);
        if (objB != jc3Var) {
            obj = objB;
            list = (List) obj;
            ap9Var.getClass();
            if (!list.isEmpty()) {
                return list;
            }
            ds.r("The target has no episode tree for this show yet");
            return obj2;
        }
        return jc3Var;
    }
}
