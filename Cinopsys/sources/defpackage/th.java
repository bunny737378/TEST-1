package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class th {
    public final ya8 a;
    public final ob8 b;
    public final mv9 c;
    public final ate d;
    public final nma e;
    public final cpe f;
    public final g38 g;

    public th(ya8 ya8Var, ob8 ob8Var, mv9 mv9Var, ate ateVar, nma nmaVar, cpe cpeVar, g38 g38Var) {
        ya8Var.getClass();
        ob8Var.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        nmaVar.getClass();
        cpeVar.getClass();
        g38Var.getClass();
        this.a = ya8Var;
        this.b = ob8Var;
        this.c = mv9Var;
        this.d = ateVar;
        this.e = nmaVar;
        this.f = cpeVar;
        this.g = g38Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var, String str, List list) {
        nh nhVar;
        Object objA;
        if (la3Var instanceof nh) {
            nhVar = (nh) la3Var;
            int i = nhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nhVar.x = i - Integer.MIN_VALUE;
            } else {
                nhVar = new nh(this, la3Var);
            }
        } else {
            nhVar = new nh(this, la3Var);
        }
        Object obj = nhVar.v;
        int i2 = nhVar.x;
        if (i2 == 0) {
            d26.N(obj);
            nhVar.x = 1;
            objA = this.f.a(nhVar, str, list);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            objA = ((dcd) obj).q;
        }
        Throwable thA = dcd.a(objA);
        if (thA == null) {
            doe doeVar = (doe) objA;
            return new pma(new ni(doeVar.a, 0, doeVar.b, doeVar.c));
        }
        String message = thA.getMessage();
        if (message == null) {
            message = "Failed to add to the shared list";
        }
        return new oma(message);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(String str, la3 la3Var) {
        oh ohVar;
        if (la3Var instanceof oh) {
            ohVar = (oh) la3Var;
            int i = ohVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ohVar.x = i - Integer.MIN_VALUE;
            } else {
                ohVar = new oh(this, la3Var);
            }
        } else {
            ohVar = new oh(this, la3Var);
        }
        Object objC = ohVar.v;
        int i2 = ohVar.x;
        if (i2 == 0) {
            d26.N(objC);
            ohVar.x = 1;
            objC = this.b.c(str, ohVar);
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
        Iterable iterable = (Iterable) objC;
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(gk7.K((pb8) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, la3 la3Var) {
        ph phVar;
        if (la3Var instanceof ph) {
            phVar = (ph) la3Var;
            int i = phVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                phVar.y = i - Integer.MIN_VALUE;
            } else {
                phVar = new ph(this, la3Var);
            }
        } else {
            phVar = new ph(this, la3Var);
        }
        Object objB = phVar.w;
        int i2 = phVar.y;
        if (i2 == 0) {
            d26.N(objB);
            phVar.v = str;
            phVar.y = 1;
            objB = this.a.b(phVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = phVar.v;
            d26.N(objB);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objB) {
            za8 za8Var = (za8) obj;
            if (!e77.i(za8Var.b, str) && !za8Var.p) {
                arrayList.add(obj);
            }
        }
        return ql2.n1(arrayList, v76.y(new k5((byte) 28), new k5((byte) 29), new mh((byte) 0)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, la3 la3Var) {
        qh qhVar;
        if (la3Var instanceof qh) {
            qhVar = (qh) la3Var;
            int i = qhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qhVar.x = i - Integer.MIN_VALUE;
            } else {
                qhVar = new qh(this, la3Var);
            }
        } else {
            qhVar = new qh(this, la3Var);
        }
        Object objF = qhVar.v;
        int i2 = qhVar.x;
        if (i2 == 0) {
            d26.N(objF);
            qhVar.x = 1;
            objF = this.f.f(str, qhVar);
            jc3 jc3Var = jc3.q;
            if (objF == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objF);
        }
        uoe uoeVar = (uoe) objF;
        if (uoeVar == null || !uoeVar.h) {
            return null;
        }
        return uoeVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0073 -> B:24:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.uoe r12, defpackage.la3 r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.rh
            if (r0 == 0) goto L13
            r0 = r13
            rh r0 = (defpackage.rh) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            rh r0 = new rh
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.y
            int r1 = r0.A
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L38
            if (r1 != r3) goto L32
            int r12 = r0.x
            java.util.ArrayList r1 = r0.w
            java.lang.String r4 = r0.v
            defpackage.d26.N(r13)
            dcd r13 = (defpackage.dcd) r13
            java.lang.Object r13 = r13.q
            r10 = r0
            r5 = r4
            goto L74
        L32:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r2
        L38:
            defpackage.d26.N(r13)
            java.lang.String r13 = r12.c
            java.lang.String r1 = r12.a
            boolean r13 = defpackage.xcg.X0(r13)
            if (r13 != 0) goto L4d
            java.lang.String r12 = r12.c
            java.lang.String r13 = "/"
            java.lang.String r1 = defpackage.cg5.m(r12, r13, r1)
        L4d:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            r10 = r0
            r5 = r1
            r6 = r3
            r1 = r12
        L56:
            r12 = 51
            if (r6 >= r12) goto L8d
            r10.v = r5
            r10.w = r1
            r10.x = r6
            r10.A = r3
            java.lang.String r8 = "rank"
            java.lang.String r9 = "asc"
            g38 r4 = r11.g
            java.lang.String r7 = "movie,show"
            java.lang.Object r13 = r4.f(r5, r6, r7, r8, r9, r10)
            jc3 r12 = defpackage.jc3.q
            if (r13 != r12) goto L73
            return r12
        L73:
            r12 = r6
        L74:
            boolean r0 = r13 instanceof defpackage.acd
            if (r0 == 0) goto L79
            r13 = r2
        L79:
            m48 r13 = (defpackage.m48) r13
            if (r13 == 0) goto L8d
            java.util.List r0 = r13.a
            defpackage.vl2.x0(r1, r0)
            b3b r13 = r13.b
            boolean r13 = r13.b()
            if (r13 == 0) goto L8d
            int r6 = r12 + 1
            goto L56
        L8d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th.e(uoe, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a1 A[LOOP:0: B:27:0x009b->B:29:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable f(la3 la3Var) {
        sh shVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        if (la3Var instanceof sh) {
            shVar = (sh) la3Var;
            int i = shVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                shVar.y = i - Integer.MIN_VALUE;
            } else {
                shVar = new sh(this, la3Var);
            }
        } else {
            shVar = new sh(this, la3Var);
        }
        Object objM0 = shVar.w;
        int i2 = shVar.y;
        ja3 ja3Var = null;
        int i3 = 2;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            shVar.y = 1;
            objM0 = leg.M0(shVar, new va8(i3, ja3Var, (byte) 25), this.c.a, true, false);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objM0);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = shVar.v;
            d26.N(objM0);
        }
        Iterable iterable = (Iterable) objM0;
        arrayList2 = new ArrayList(rl2.t0(iterable, 10));
        it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(o7g.s0((d8j) it.next(), wh9.u));
        }
        return ql2.f1(arrayList, arrayList2);
        Iterable iterable2 = (Iterable) objM0;
        ArrayList arrayList3 = new ArrayList(rl2.t0(iterable2, 10));
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(o7g.s0((d8j) it2.next(), wh9.t));
        }
        shVar.v = arrayList3;
        shVar.y = 2;
        objM0 = leg.M0(shVar, new pse(i3, ja3Var, (byte) 9), this.d.a, true, false);
        if (objM0 != jc3Var) {
            arrayList = arrayList3;
            Iterable iterable3 = (Iterable) objM0;
            arrayList2 = new ArrayList(rl2.t0(iterable3, 10));
            it = iterable3.iterator();
            while (it.hasNext()) {
                arrayList2.add(o7g.s0((d8j) it.next(), wh9.u));
            }
            return ql2.f1(arrayList, arrayList2);
        }
        return jc3Var;
    }
}
