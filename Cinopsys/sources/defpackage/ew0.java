package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class ew0 {
    public final zsg a;
    public final Map b;
    public final hc3 c;
    public final az0 d;
    public final pae e;
    public final fsc f;
    public final ef8 g;
    public final AtomicLong h;
    public final v4a i;
    public final LinkedHashMap j;
    public final n5g k;
    public final n5g l;
    public final oyc m;
    public final n5g n;
    public final n5g o;
    public final LinkedHashMap p;
    public final LinkedHashMap q;
    public final LinkedHashMap r;
    public final oyc s;

    public ew0(zsg zsgVar, Map map, hc3 hc3Var, az0 az0Var, pae paeVar, ock ockVar, fsc fscVar) {
        zsgVar.getClass();
        map.getClass();
        hc3Var.getClass();
        paeVar.getClass();
        ockVar.getClass();
        this.a = zsgVar;
        this.b = map;
        this.c = hc3Var;
        this.d = az0Var;
        this.e = paeVar;
        this.f = fscVar;
        this.g = new ef8("BackendBinder");
        this.h = new AtomicLong(0L);
        this.i = new v4a();
        ws4 ws4Var = wv0.z;
        int iQ = kk8.Q(rl2.t0(ws4Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            linkedHashMap.put(next, new v4a());
        }
        this.j = linkedHashMap;
        n5g n5gVarA = o5g.a(tp4.q);
        this.k = n5gVarA;
        this.l = n5gVarA;
        nsg nsgVar = this.a.f;
        hc3 hc3Var2 = this.c;
        gu3 gu3Var = gu3.a;
        gu3.A();
        ja3 ja3Var = null;
        byte b = 1;
        wv0 wv0Var = (wv0) bf3.b0(ip4.q, new x40(this, ja3Var, b));
        ef8 ef8Var = this.g;
        gu3.A();
        Objects.toString(wv0Var);
        ef8Var.getClass();
        jy1 jy1Var = nqe.a;
        oyc oycVarW = rn3.W(nsgVar, hc3Var2, jy1Var, wv0Var);
        this.m = oycVarW;
        n5g n5gVarA2 = o5g.a(f((wv0) oycVarW.q.getValue()));
        this.n = n5gVarA2;
        this.o = n5gVarA2;
        ws4 ws4Var2 = wv0.z;
        int iQ2 = kk8.Q(rl2.t0(ws4Var2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 < 16 ? 16 : iQ2);
        g2 g2Var2 = new g2(ws4Var2);
        while (g2Var2.hasNext()) {
            Object next2 = g2Var2.next();
            linkedHashMap2.put(next2, rn3.W(((yc1) jk8.R((wv0) next2, this.b)).i, this.c, jy1Var, Boolean.FALSE));
        }
        this.p = linkedHashMap2;
        ws4 ws4Var3 = wv0.z;
        int iQ3 = kk8.Q(rl2.t0(ws4Var3, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iQ3 < 16 ? 16 : iQ3);
        g2 g2Var3 = new g2(ws4Var3);
        while (g2Var3.hasNext()) {
            Object next3 = g2Var3.next();
            wv0 wv0Var2 = (wv0) next3;
            zsg zsgVar2 = this.a;
            zsgVar2.getClass();
            wv0Var2.getClass();
            linkedHashMap3.put(next3, rn3.W(zsgVar2.H(wv0Var2), this.c, jy1Var, Boolean.TRUE));
        }
        this.q = linkedHashMap3;
        ws4 ws4Var4 = wv0.z;
        int iQ4 = kk8.Q(rl2.t0(ws4Var4, 10));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(iQ4 >= 16 ? iQ4 : 16);
        g2 g2Var4 = new g2(ws4Var4);
        while (g2Var4.hasNext()) {
            Object next4 = g2Var4.next();
            wv0 wv0Var3 = (wv0) next4;
            linkedHashMap4.put(next4, rn3.W(new c83((rg5) jk8.R(wv0Var3, this.p), (rg5) jk8.R(wv0Var3, this.q), new yv0(3, ja3Var, (byte) 0), b), this.c, jy1Var, Boolean.FALSE));
        }
        this.r = linkedHashMap4;
        this.s = rn3.W(ockVar.a(), this.c, jy1Var, Boolean.FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r8 == r5) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.wv0 r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.zv0
            if (r0 == 0) goto L13
            r0 = r8
            zv0 r0 = (defpackage.zv0) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            zv0 r0 = new zv0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r8)
            goto L6d
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            wv0 r7 = r0.v
            defpackage.d26.N(r8)
            goto L4e
        L37:
            defpackage.d26.N(r8)
            java.util.Map r8 = r6.b
            java.lang.Object r8 = defpackage.jk8.R(r7, r8)
            yc1 r8 = (defpackage.yc1) r8
            rg5 r8 = r8.i
            r0.v = r7
            r0.y = r4
            java.lang.Object r8 = defpackage.bf3.v(r8, r0)
            if (r8 == r5) goto L6c
        L4e:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L75
            zsg r6 = r6.a
            r6.getClass()
            r7.getClass()
            jog r6 = r6.H(r7)
            r0.v = r2
            r0.y = r3
            java.lang.Object r8 = defpackage.bf3.v(r6, r0)
            if (r8 != r5) goto L6d
        L6c:
            return r5
        L6d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r6 = r8.booleanValue()
            if (r6 == 0) goto L76
        L75:
            r4 = 0
        L76:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew0.a(wv0, la3):java.lang.Object");
    }

    public final boolean b(wv0 wv0Var) {
        wv0Var.getClass();
        return ((Boolean) ((l5g) jk8.R(wv0Var, this.r)).getValue()).booleanValue();
    }

    public final l5g c(wv0 wv0Var) {
        wv0Var.getClass();
        return (l5g) jk8.R(wv0Var, this.r);
    }

    public final boolean d(wv0 wv0Var) {
        wv0Var.getClass();
        return ((Boolean) this.s.q.getValue()).booleanValue() || e(wv0Var);
    }

    public final boolean e(wv0 wv0Var) {
        wv0Var.getClass();
        Set set = (Set) this.k.getValue();
        return set.contains(wv0Var) || set.contains(((zy0) this.n.getValue()).b);
    }

    public final zy0 f(wv0 wv0Var) {
        da3 da3VarA = bv3.a(i53.G(jn4.q(), xc4.a).O(new aw0(this)));
        AtomicLong atomicLong = this.h;
        atomicLong.getClass();
        long jAddAndGet = atomicLong.addAndGet(1L);
        wv0Var.getClass();
        fa0 fa0Var = this.d.q;
        fa0Var.getClass();
        return new zy0(jAddAndGet, wv0Var, new ea0(fa0Var, wv0Var, da3VarA), da3VarA);
    }

    public final Object g(wv0 wv0Var, la3 la3Var) {
        return i53.c(this.c, null, new lg0((byte) 1, (ja3) null, (Object) this, (Object) wv0Var), 3).C(la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:51:0x0146  */
    /* JADX WARN: Code duplicated, block: B:52:0x014c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0163  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a3, code lost:
    
        if (r1 != r11) goto L32;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00b1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x0101, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.wv0 r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew0.h(wv0, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bf A[Catch: all -> 0x010d, TRY_LEAVE, TryCatch #5 {all -> 0x010d, blocks: (B:33:0x00a4, B:35:0x00b5, B:37:0x00bf), top: B:71:0x00a4, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce A[Catch: all -> 0x0112, TryCatch #0 {all -> 0x0112, blocks: (B:38:0x00c5, B:40:0x00ce, B:41:0x00d4, B:53:0x010e, B:54:0x0111, B:33:0x00a4, B:35:0x00b5, B:37:0x00bf), top: B:71:0x00a4, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3 A[Catch: all -> 0x013c, TryCatch #3 {all -> 0x013c, blocks: (B:45:0x00ed, B:47:0x00f3, B:48:0x00f8, B:60:0x011f, B:62:0x0125, B:63:0x012a, B:65:0x013b), top: B:76:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0125 A[Catch: all -> 0x013c, TryCatch #3 {all -> 0x013c, blocks: (B:45:0x00ed, B:47:0x00f3, B:48:0x00f8, B:60:0x011f, B:62:0x0125, B:63:0x012a, B:65:0x013b), top: B:76:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [t4a] */
    /* JADX WARN: Type inference failed for: r12v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r13v10, types: [t4a] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v3, types: [t4a] */
    /* JADX WARN: Type inference failed for: r13v7, types: [t4a] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [ut5] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r9v0 */
    public final Object i(wv0 wv0Var, ut5 ut5Var, la3 la3Var) throws Throwable {
        dw0 dw0Var;
        ?? r13;
        ?? r12;
        o1d o1dVar;
        wv0 wv0Var2;
        Throwable th;
        o1d o1dVar2;
        wv0 wv0Var3;
        v4a v4aVar;
        ?? r4;
        o1d o1dVar3;
        ?? r14;
        Object value;
        zy0 zy0Var;
        Object objP;
        ?? r11;
        zy0 zy0Var2;
        Object value2;
        zy0 zy0Var3;
        Object value3;
        n5g n5gVar = this.n;
        if (la3Var instanceof dw0) {
            dw0Var = (dw0) la3Var;
            int i = dw0Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                dw0Var.C = i - Integer.MIN_VALUE;
            } else {
                dw0Var = new dw0(this, la3Var);
            }
        } else {
            dw0Var = new dw0(this, la3Var);
        }
        Object obj = dw0Var.A;
        int i2 = dw0Var.C;
        n5g n5gVar2 = this.k;
        jc3 jc3Var = jc3.q;
        try {
            try {
                try {
                    if (i2 == 0) {
                        d26.N(obj);
                        t4a t4aVar = (t4a) jk8.R(wv0Var, this.j);
                        dw0Var.v = wv0Var;
                        dw0Var.w = (ojg) ut5Var;
                        dw0Var.x = t4aVar;
                        dw0Var.C = 1;
                        Object objC = t4aVar.c(dw0Var);
                        r12 = ut5Var;
                        r13 = t4aVar;
                        if (objC != jc3Var) {
                        }
                        return jc3Var;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            v4aVar = dw0Var.z;
                            o1dVar3 = dw0Var.y;
                            t4a t4aVar2 = dw0Var.x;
                            ut5 ut5Var2 = (ut5) dw0Var.w;
                            wv0Var3 = dw0Var.v;
                            try {
                                d26.N(obj);
                                r14 = t4aVar2;
                                r4 = ut5Var2;
                                do {
                                    try {
                                        try {
                                            value = n5gVar2.getValue();
                                        } catch (Throwable th2) {
                                            th = th2;
                                            o1dVar2 = o1dVar3;
                                            wv0Var2 = wv0Var3;
                                            zy0Var2 = (zy0) o1dVar2.q;
                                            if (zy0Var2 != null) {
                                                bv3.j(zy0Var2.d, null);
                                            }
                                            do {
                                                value2 = n5gVar2.getValue();
                                            } while (!n5gVar2.i(value2, cce.k0((Set) value2, wv0Var2)));
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        v4aVar.g(null);
                                        throw th3;
                                    }
                                } while (!n5gVar2.i(value, cce.o0((Set) value, wv0Var3)));
                                if (((zy0) n5gVar.getValue()).b != wv0Var3) {
                                    o1dVar3.q = f(wv0Var3);
                                }
                                v4aVar.g(null);
                                zy0Var = (zy0) o1dVar3.q;
                                if (zy0Var == null) {
                                    zy0Var = (zy0) n5gVar.getValue();
                                }
                                ea0 ea0Var = zy0Var.c;
                                dw0Var.v = wv0Var3;
                                dw0Var.w = null;
                                dw0Var.x = r14;
                                dw0Var.y = o1dVar3;
                                dw0Var.z = null;
                                dw0Var.C = 3;
                                objP = r4.p(ea0Var, dw0Var);
                                if (objP != jc3Var) {
                                    r11 = r14;
                                    obj = objP;
                                    o1dVar2 = o1dVar3;
                                    wv0Var2 = wv0Var3;
                                }
                                return jc3Var;
                            } catch (Throwable th4) {
                                th = th4;
                                o1dVar2 = o1dVar3;
                                wv0Var2 = wv0Var3;
                                zy0Var2 = (zy0) o1dVar2.q;
                                if (zy0Var2 != null) {
                                    bv3.j(zy0Var2.d, null);
                                }
                                do {
                                    value2 = n5gVar2.getValue();
                                } while (!n5gVar2.i(value2, cce.k0((Set) value2, wv0Var2)));
                                throw th;
                            }
                        }
                        if (i2 != 3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        o1dVar2 = dw0Var.y;
                        t4a t4aVar3 = dw0Var.x;
                        wv0Var2 = dw0Var.v;
                        try {
                            d26.N(obj);
                            r11 = t4aVar3;
                        } catch (Throwable th5) {
                            th = th5;
                            zy0Var2 = (zy0) o1dVar2.q;
                            if (zy0Var2 != null) {
                                bv3.j(zy0Var2.d, null);
                            }
                            do {
                                value2 = n5gVar2.getValue();
                            } while (!n5gVar2.i(value2, cce.k0((Set) value2, wv0Var2)));
                            throw th;
                        }
                        zy0Var3 = (zy0) o1dVar2.q;
                        if (zy0Var3 != null) {
                            bv3.j(zy0Var3.d, null);
                        }
                        do {
                            value3 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value3, cce.k0((Set) value3, wv0Var2)));
                        r11.g(null);
                        return obj;
                    }
                    t4a t4aVar4 = dw0Var.x;
                    ut5 ut5Var3 = (ut5) dw0Var.w;
                    wv0 wv0Var4 = dw0Var.v;
                    d26.N(obj);
                    r13 = t4aVar4;
                    wv0Var = wv0Var4;
                    r12 = ut5Var3;
                    v4a v4aVar2 = this.i;
                    dw0Var.v = wv0Var;
                    dw0Var.w = (ojg) r12;
                    dw0Var.x = r13;
                    dw0Var.y = o1dVar;
                    dw0Var.z = v4aVar2;
                    dw0Var.C = 2;
                    if (v4aVar2.c(dw0Var) != jc3Var) {
                        wv0Var3 = wv0Var;
                        v4aVar = v4aVar2;
                        r4 = r12;
                        o1dVar3 = o1dVar;
                        r14 = r13;
                        do {
                            value = n5gVar2.getValue();
                        } while (!n5gVar2.i(value, cce.o0((Set) value, wv0Var3)));
                        if (((zy0) n5gVar.getValue()).b != wv0Var3) {
                            o1dVar3.q = f(wv0Var3);
                        }
                        v4aVar.g(null);
                        zy0Var = (zy0) o1dVar3.q;
                        if (zy0Var == null) {
                            zy0Var = (zy0) n5gVar.getValue();
                        }
                        ea0 ea0Var2 = zy0Var.c;
                        dw0Var.v = wv0Var3;
                        dw0Var.w = null;
                        dw0Var.x = r14;
                        dw0Var.y = o1dVar3;
                        dw0Var.z = null;
                        dw0Var.C = 3;
                        objP = r4.p(ea0Var2, dw0Var);
                        if (objP != jc3Var) {
                            r11 = r14;
                            obj = objP;
                            o1dVar2 = o1dVar3;
                            wv0Var2 = wv0Var3;
                            zy0Var3 = (zy0) o1dVar2.q;
                            if (zy0Var3 != null) {
                                bv3.j(zy0Var3.d, null);
                            }
                            do {
                                value3 = n5gVar2.getValue();
                            } while (!n5gVar2.i(value3, cce.k0((Set) value3, wv0Var2)));
                            r11.g(null);
                            return obj;
                        }
                    }
                    return jc3Var;
                } catch (Throwable th6) {
                    wv0Var2 = wv0Var;
                    th = th6;
                    o1dVar2 = o1dVar;
                    zy0Var2 = (zy0) o1dVar2.q;
                    if (zy0Var2 != null) {
                        bv3.j(zy0Var2.d, null);
                    }
                    do {
                        value2 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value2, cce.k0((Set) value2, wv0Var2)));
                    throw th;
                }
                o1dVar = new o1d();
            } catch (Throwable th7) {
                th = th7;
                r13.g(null);
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            r13 = wv0Var;
        }
    }
}
