package defpackage;

import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class wuh {
    public final wv0 a;
    public final ne4 b;
    public final ne4 c;
    public final jq2 d;
    public final utg e;
    public final rud f;
    public final wu4 g;
    public final pti h;
    public final mv9 i;
    public final ate j;
    public final bug k;
    public final lth l;
    public final qb9 m;
    public final ha7 n;
    public final rg5 o;
    public final rg5 p;
    public final f42 q;

    public wuh(wv0 wv0Var, ne4 ne4Var, ne4 ne4Var2, jq2 jq2Var, utg utgVar, rud rudVar, wu4 wu4Var, pti ptiVar, mv9 mv9Var, ate ateVar, bug bugVar, jph jphVar, lth lthVar, qb9 qb9Var, ha7 ha7Var) {
        wv0Var.getClass();
        ne4Var.getClass();
        ne4Var2.getClass();
        jq2Var.getClass();
        utgVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        ptiVar.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        bugVar.getClass();
        jphVar.getClass();
        lthVar.getClass();
        qb9Var.getClass();
        ha7Var.getClass();
        this.a = wv0Var;
        this.b = ne4Var;
        this.c = ne4Var2;
        this.d = jq2Var;
        this.e = utgVar;
        this.f = rudVar;
        this.g = wu4Var;
        this.h = ptiVar;
        this.i = mv9Var;
        this.j = ateVar;
        this.k = bugVar;
        this.l = lthVar;
        this.m = qb9Var;
        this.n = ha7Var;
        this.o = jphVar.i;
        this.p = lthVar.l;
        this.q = di5.b(new ba0(wv0Var, (byte) 7), new wi((ja3) null, (Object) this, (byte) 15));
    }

    public static mq2 j(pbd pbdVar, String str) {
        int i = pbdVar.a;
        if (i == 401) {
            return new mq2("comment_error_unauthorized");
        }
        if (i == 404) {
            return new mq2("comment_error_not_found");
        }
        if (i == 409) {
            return new mq2("comment_error_conflict");
        }
        if (i != 422) {
            return new mq2(str);
        }
        v1 v1Var = pbdVar.e;
        String strA = v1Var != null ? v1Var.a() : null;
        if (strA != null) {
            if (xcg.K0(strA, "5 words", true)) {
                return new mq2("comment_min_words");
            }
            if (xcg.K0(strA, "English", true)) {
                return new mq2("comment_error_english_only");
            }
        }
        return new mq2("comment_error_validation");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0183, code lost:
    
        if (i(r3, r2, r9) == r13) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.jz1 r27, java.lang.String r28, boolean r29, defpackage.euh r30, defpackage.la3 r31) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuh.a(jz1, java.lang.String, boolean, euh, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00aa, code lost:
    
        if (r12 == r11) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r13, defpackage.la3 r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof defpackage.guh
            if (r0 == 0) goto L14
            r0 = r15
            guh r0 = (defpackage.guh) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.y = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            guh r0 = new guh
            r0.<init>(r12, r15)
            goto L12
        L1a:
            java.lang.Object r15 = r6.w
            int r0 = r6.y
            r7 = 0
            woi r8 = defpackage.woi.a
            r9 = 2
            r10 = 1
            jc3 r11 = defpackage.jc3.q
            if (r0 == 0) goto L3c
            if (r0 == r10) goto L36
            if (r0 != r9) goto L30
            defpackage.d26.N(r15)     // Catch: java.lang.Throwable -> Lad
            goto Lad
        L30:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r12)
            return r7
        L36:
            long r13 = r6.v
            defpackage.d26.N(r15)     // Catch: java.lang.Exception -> Lb3
            goto L65
        L3c:
            defpackage.d26.N(r15)
            ne4 r15 = r12.b     // Catch: java.lang.Exception -> Lb3
            java.lang.Object r15 = r15.getValue()     // Catch: java.lang.Exception -> Lb3
            ydi r15 = (defpackage.ydi) r15     // Catch: java.lang.Exception -> Lb3
            r6.v = r13     // Catch: java.lang.Exception -> Lb3
            r6.y = r10     // Catch: java.lang.Exception -> Lb3
            bm2 r1 = r15.a     // Catch: java.lang.Exception -> Lb3
            qo6 r2 = defpackage.qo6.f     // Catch: java.lang.Exception -> Lb3
            java.lang.String r3 = "comments/{id}"
            xa r4 = new xa     // Catch: java.lang.Exception -> Lb3
            r15 = 27
            r4.<init>(r13, r15)     // Catch: java.lang.Exception -> Lb3
            w9i r5 = new w9i     // Catch: java.lang.Exception -> Lb3
            r15 = 21
            r5.<init>(r1, r15)     // Catch: java.lang.Exception -> Lb3
            java.lang.Object r15 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> Lb3
            if (r15 == r11) goto Lac
        L65:
            pbd r15 = (defpackage.pbd) r15     // Catch: java.lang.Exception -> Lb3
            boolean r0 = r15.a()     // Catch: java.lang.Exception -> Lb3
            if (r0 != 0) goto L93
            int r15 = r15.a     // Catch: java.lang.Exception -> Lb3
            r0 = 404(0x194, float:5.66E-43)
            if (r15 == r0) goto L93
            r12 = 401(0x191, float:5.62E-43)
            if (r15 == r12) goto L8b
            r12 = 409(0x199, float:5.73E-43)
            if (r15 == r12) goto L83
            mq2 r12 = new mq2     // Catch: java.lang.Exception -> Lb3
            java.lang.String r13 = "comment_error_delete_failed"
            r12.<init>(r13)     // Catch: java.lang.Exception -> Lb3
            goto Lba
        L83:
            mq2 r12 = new mq2     // Catch: java.lang.Exception -> Lb3
            java.lang.String r13 = "comment_error_delete_conflict"
            r12.<init>(r13)     // Catch: java.lang.Exception -> Lb3
            goto Lba
        L8b:
            mq2 r12 = new mq2     // Catch: java.lang.Exception -> Lb3
            java.lang.String r13 = "comment_error_unauthorized"
            r12.<init>(r13)     // Catch: java.lang.Exception -> Lb3
            goto Lba
        L93:
            pti r12 = r12.h     // Catch: java.lang.Throwable -> Lad
            r6.v = r13     // Catch: java.lang.Throwable -> Lad
            r6.y = r9     // Catch: java.lang.Throwable -> Lad
            tgd r12 = r12.a     // Catch: java.lang.Throwable -> Lad
            w41 r15 = new w41     // Catch: java.lang.Throwable -> Lad
            r0 = 19
            r15.<init>(r13, r7, r0)     // Catch: java.lang.Throwable -> Lad
            r13 = 0
            java.lang.Object r12 = defpackage.leg.M0(r6, r15, r12, r13, r10)     // Catch: java.lang.Throwable -> Lad
            if (r12 == r11) goto Laa
            r12 = r8
        Laa:
            if (r12 != r11) goto Lad
        Lac:
            return r11
        Lad:
            nq2 r12 = new nq2     // Catch: java.lang.Exception -> Lb3
            r12.<init>(r8)     // Catch: java.lang.Exception -> Lb3
            goto Lba
        Lb3:
            mq2 r12 = new mq2
            java.lang.String r13 = "error_network"
            r12.<init>(r13)
        Lba:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuh.b(long, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, la3 la3Var) {
        huh huhVar;
        Iterator it;
        String str;
        if (la3Var instanceof huh) {
            huhVar = (huh) la3Var;
            int i = huhVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                huhVar.A = i - Integer.MIN_VALUE;
            } else {
                huhVar = new huh(this, la3Var);
            }
        } else {
            huhVar = new huh(this, la3Var);
        }
        Object obj = huhVar.y;
        int i2 = huhVar.A;
        if (i2 == 0) {
            d26.N(obj);
            String strValueOf = String.valueOf(j);
            it = bn1.O(rmg.B, rmg.C, rmg.z, rmg.A).iterator();
            str = strValueOf;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = huhVar.v;
            it = huhVar.x;
            String str2 = huhVar.w;
            d26.N(obj);
            str = str2;
        }
        while (it.hasNext()) {
            rmg rmgVar = (rmg) it.next();
            huhVar.w = str;
            huhVar.x = it;
            huhVar.v = j;
            huhVar.A = 1;
            utg utgVar = this.e;
            Object objM0 = leg.M0(huhVar, new ltg(str, utgVar, rmgVar, null, (byte) 0), utgVar.a, false, true);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(long j, int i, la3 la3Var) {
        iuh iuhVar;
        Object obj;
        if (la3Var instanceof iuh) {
            iuhVar = (iuh) la3Var;
            int i2 = iuhVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iuhVar.x = i2 - Integer.MIN_VALUE;
            } else {
                iuhVar = new iuh(this, la3Var);
            }
        } else {
            iuhVar = new iuh(this, la3Var);
        }
        iuh iuhVar2 = iuhVar;
        Object objE = iuhVar2.v;
        int i3 = iuhVar2.x;
        try {
            if (i3 == 0) {
                d26.N(objE);
                ydi ydiVar = (ydi) this.b.getValue();
                iuhVar2.x = 1;
                bm2 bm2Var = ydiVar.a;
                objE = bm2Var.e(qo6.b, "comments/{id}/replies", new c86(i, j), new w9i(bm2Var, (byte) 26), iuhVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            return (!pbdVar.a() || (obj = pbdVar.d) == null) ? new mq2("error_failed_load_replies") : new nq2(obj);
        } catch (Exception unused) {
            return new mq2("error_network");
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0089, code lost:
    
        if (r12 == r8) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(int r10, int r11, defpackage.la3 r12, java.lang.String r13) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.juh
            if (r0 == 0) goto L14
            r0 = r12
            juh r0 = (defpackage.juh) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.A = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            juh r0 = new juh
            r0.<init>(r9, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.y
            int r0 = r6.A
            r1 = 2
            r2 = 1
            r7 = 0
            jc3 r8 = defpackage.jc3.q
            if (r0 == 0) goto L3d
            if (r0 == r2) goto L33
            if (r0 != r1) goto L2d
            defpackage.d26.N(r12)     // Catch: java.lang.Exception -> La0
            goto L8c
        L2d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r7
        L33:
            int r11 = r6.x
            int r10 = r6.w
            java.lang.String r13 = r6.v
            defpackage.d26.N(r12)
            goto L50
        L3d:
            defpackage.d26.N(r12)
            r6.v = r13
            r6.w = r10
            r6.x = r11
            r6.A = r2
            wu4 r12 = r9.g
            java.lang.Object r12 = r12.h(r10, r11, r6, r13)
            if (r12 == r8) goto L8b
        L50:
            lv4 r12 = (defpackage.lv4) r12
            if (r12 == 0) goto L62
            java.lang.String r12 = r12.e
            if (r12 == 0) goto L62
            int r9 = java.lang.Integer.parseInt(r12)
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
            return r10
        L62:
            ne4 r9 = r9.c     // Catch: java.lang.Exception -> La0
            java.lang.Object r9 = r9.getValue()     // Catch: java.lang.Exception -> La0
            x9i r9 = (defpackage.x9i) r9     // Catch: java.lang.Exception -> La0
            r6.v = r7     // Catch: java.lang.Exception -> La0
            r6.w = r10     // Catch: java.lang.Exception -> La0
            r6.x = r11     // Catch: java.lang.Exception -> La0
            r6.A = r1     // Catch: java.lang.Exception -> La0
            bm2 r1 = r9.a     // Catch: java.lang.Exception -> La0
            qo6 r2 = defpackage.qo6.b     // Catch: java.lang.Exception -> La0
            java.lang.String r3 = "shows/{id}/seasons/{season}/episodes/{episode}"
            vmh r4 = new vmh     // Catch: java.lang.Exception -> La0
            r9 = 4
            r4.<init>(r13, r10, r11, r9)     // Catch: java.lang.Exception -> La0
            s9i r5 = new s9i     // Catch: java.lang.Exception -> La0
            r9 = 9
            r5.<init>(r1, r9)     // Catch: java.lang.Exception -> La0
            java.lang.Object r12 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> La0
            if (r12 != r8) goto L8c
        L8b:
            return r8
        L8c:
            pbd r12 = (defpackage.pbd) r12     // Catch: java.lang.Exception -> La0
            java.lang.Object r9 = r12.d     // Catch: java.lang.Exception -> La0
            zwh r9 = (defpackage.zwh) r9     // Catch: java.lang.Exception -> La0
            if (r9 == 0) goto La0
            yyh r9 = r9.f     // Catch: java.lang.Exception -> La0
            if (r9 == 0) goto La0
            int r9 = r9.a     // Catch: java.lang.Exception -> La0
            java.lang.Integer r10 = new java.lang.Integer     // Catch: java.lang.Exception -> La0
            r10.<init>(r9)     // Catch: java.lang.Exception -> La0
            return r10
        La0:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuh.e(int, int, la3, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r10 != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008d, code lost:
    
        if (r10 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(int r9, defpackage.la3 r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.kuh
            if (r0 == 0) goto L13
            r0 = r10
            kuh r0 = (defpackage.kuh) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            kuh r0 = new kuh
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L28
            defpackage.d26.N(r10)
            goto L69
        L28:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            r8 = 0
            return r8
        L2f:
            defpackage.d26.N(r10)
            goto L90
        L33:
            defpackage.d26.N(r10)
            ne4 r8 = r8.c
            jc3 r1 = defpackage.jc3.q
            if (r11 == 0) goto L6c
            boolean r10 = defpackage.xcg.X0(r11)
            if (r10 != 0) goto L6c
            java.lang.Object r8 = r8.getValue()
            x9i r8 = (defpackage.x9i) r8
            r0.x = r2
            bm2 r8 = r8.a
            r6 = r9
            qo6 r9 = defpackage.qo6.b
            yn8 r2 = new yn8
            r7 = 3
            r3 = r11
            r4 = r12
            r5 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r11 = r2
            s9i r12 = new s9i
            r10 = 15
            r12.<init>(r8, r10)
            java.lang.String r10 = "users/{user_id}/lists/{list_id}/comments/{sort}"
            r13 = r0
            java.lang.Object r10 = r8.e(r9, r10, r11, r12, r13)
            if (r10 == r1) goto L8f
        L69:
            pbd r10 = (defpackage.pbd) r10
            goto L92
        L6c:
            r6 = r9
            r4 = r12
            r5 = r13
            r13 = r0
            java.lang.Object r8 = r8.getValue()
            x9i r8 = (defpackage.x9i) r8
            r13.x = r3
            bm2 r8 = r8.a
            qo6 r9 = defpackage.qo6.b
            vn8 r11 = new vn8
            r10 = 7
            r11.<init>(r4, r5, r6, r10)
            t9i r12 = new t9i
            r12.<init>(r8, r10)
            java.lang.String r10 = "lists/{list_id}/comments/{sort}"
            java.lang.Object r10 = r8.e(r9, r10, r11, r12, r13)
            if (r10 != r1) goto L90
        L8f:
            return r1
        L90:
            pbd r10 = (defpackage.pbd) r10
        L92:
            java.lang.Object r8 = r10.d
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L9a
            mp4 r8 = defpackage.mp4.q
        L9a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuh.f(int, la3, java.lang.String, java.lang.String, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(long j, la3 la3Var) {
        luh luhVar;
        if (la3Var instanceof luh) {
            luhVar = (luh) la3Var;
            int i = luhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                luhVar.x = i - Integer.MIN_VALUE;
            } else {
                luhVar = new luh(this, la3Var);
            }
        } else {
            luhVar = new luh(this, la3Var);
        }
        Object objL = luhVar.v;
        int i2 = luhVar.x;
        try {
            if (i2 == 0) {
                d26.N(objL);
                x9i x9iVar = (x9i) this.c.getValue();
                luhVar.x = 1;
                objL = x9iVar.l(j, luhVar);
                jc3 jc3Var = jc3.q;
                if (objL == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objL);
            }
            pbd pbdVar = (pbd) objL;
            p7i p7iVar = (p7i) pbdVar.d;
            if (p7iVar == null || !pbdVar.a()) {
                return null;
            }
            return p7iVar;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (r11 == r8) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(int r10, defpackage.la3 r11, java.lang.String r12) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.muh
            if (r0 == 0) goto L14
            r0 = r11
            muh r0 = (defpackage.muh) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.z = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            muh r0 = new muh
            r0.<init>(r9, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.x
            int r0 = r6.z
            r1 = 2
            r2 = 1
            r7 = 0
            jc3 r8 = defpackage.jc3.q
            if (r0 == 0) goto L3b
            if (r0 == r2) goto L33
            if (r0 != r1) goto L2d
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L9f
            goto L89
        L2d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r7
        L33:
            int r10 = r6.w
            java.lang.String r12 = r6.v
            defpackage.d26.N(r11)
            goto L4c
        L3b:
            defpackage.d26.N(r11)
            r6.v = r12
            r6.w = r10
            r6.z = r2
            rud r11 = r9.f
            java.lang.Object r11 = r11.h(r10, r6, r12)
            if (r11 == r8) goto L88
        L4c:
            xzd r11 = (defpackage.xzd) r11
            if (r11 == 0) goto L60
            java.lang.String r11 = r11.b()
            if (r11 == 0) goto L60
            int r9 = java.lang.Integer.parseInt(r11)
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
            return r10
        L60:
            ne4 r9 = r9.c     // Catch: java.lang.Exception -> L9f
            java.lang.Object r9 = r9.getValue()     // Catch: java.lang.Exception -> L9f
            x9i r9 = (defpackage.x9i) r9     // Catch: java.lang.Exception -> L9f
            r6.v = r7     // Catch: java.lang.Exception -> L9f
            r6.w = r10     // Catch: java.lang.Exception -> L9f
            r6.z = r1     // Catch: java.lang.Exception -> L9f
            bm2 r1 = r9.a     // Catch: java.lang.Exception -> L9f
            qo6 r2 = defpackage.qo6.b     // Catch: java.lang.Exception -> L9f
            java.lang.String r3 = "shows/{id}/seasons/{season}/info"
            xn8 r4 = new xn8     // Catch: java.lang.Exception -> L9f
            r9 = 12
            r4.<init>(r12, r10, r9)     // Catch: java.lang.Exception -> L9f
            t9i r5 = new t9i     // Catch: java.lang.Exception -> L9f
            r9 = 15
            r5.<init>(r1, r9)     // Catch: java.lang.Exception -> L9f
            java.lang.Object r11 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L9f
            if (r11 != r8) goto L89
        L88:
            return r8
        L89:
            pbd r11 = (defpackage.pbd) r11     // Catch: java.lang.Exception -> L9f
            java.lang.Object r9 = r11.d     // Catch: java.lang.Exception -> L9f
            p8i r9 = (defpackage.p8i) r9     // Catch: java.lang.Exception -> L9f
            if (r9 == 0) goto L9f
            yyh r9 = r9.e()     // Catch: java.lang.Exception -> L9f
            if (r9 == 0) goto L9f
            int r9 = r9.a     // Catch: java.lang.Exception -> L9f
            java.lang.Integer r10 = new java.lang.Integer     // Catch: java.lang.Exception -> L9f
            r10.<init>(r9)     // Catch: java.lang.Exception -> L9f
            return r10
        L9f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuh.h(int, la3, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:48:0x013a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0140  */
    /* JADX WARN: Code duplicated, block: B:51:0x0149  */
    /* JADX WARN: Code duplicated, block: B:54:0x0169  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object i(jz1 jz1Var, yth ythVar, la3 la3Var) {
        nuh nuhVar;
        rti rtiVarK;
        rti rtiVarA;
        n0a n0aVar;
        rp2 rp2Var;
        Long lJ0;
        long jLongValue;
        Integer num;
        String str;
        Serializable serializableM;
        Integer num2;
        String str2;
        cze czeVar;
        tp2 tp2Var;
        Long lJ1;
        long jLongValue2;
        Integer numZ;
        String strY;
        Serializable serializableM2;
        Integer num3;
        long j;
        String str3;
        jz1 jz1Var2 = jz1Var;
        if (la3Var instanceof nuh) {
            nuhVar = (nuh) la3Var;
            int i = nuhVar.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                nuhVar.E = i - Integer.MIN_VALUE;
            } else {
                nuhVar = new nuh(this, la3Var);
            }
        } else {
            nuhVar = new nuh(this, la3Var);
        }
        Object objK = nuhVar.C;
        int i2 = nuhVar.E;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        Serializable serializable = jc3.q;
        if (i2 == 0) {
            d26.N(objK);
            String strB = ythVar.b();
            if (strB == null) {
                gu3 gu3Var = gu3.a;
                strB = gu3.B();
            }
            rtiVarK = qsh.K(ythVar, strB);
            if (jz1Var2 instanceof rp2) {
                String strF0 = ((rp2) jz1Var2).f0();
                nuhVar.v = jz1Var2;
                nuhVar.w = rtiVarK;
                nuhVar.E = 1;
                objK = this.i.e(strF0, nuhVar);
                if (objK != serializable) {
                    n0aVar = (n0a) objK;
                    rp2Var = (rp2) jz1Var2;
                    lJ0 = edg.J0(rp2Var.f0());
                    if (lJ0 != null) {
                        jLongValue = lJ0.longValue();
                        if (n0aVar != null) {
                            str = n0aVar.f;
                            num = n0aVar.c;
                        } else {
                            num = null;
                            str = null;
                        }
                        String strF1 = rp2Var.f0();
                        wh9 wh9Var = wh9.t;
                        nuhVar.v = null;
                        nuhVar.w = null;
                        nuhVar.x = rtiVarK;
                        nuhVar.y = "movie";
                        nuhVar.z = str;
                        nuhVar.A = num;
                        nuhVar.B = jLongValue;
                        nuhVar.E = 2;
                        serializableM = m(nuhVar, wh9Var, strF1);
                        if (serializableM != serializable) {
                            num2 = num;
                            str2 = "movie";
                            objK = serializableM;
                            rtiVarA = rti.a(rtiVarK, str2, jLongValue, str, null, num2, null, null, null, null, null, null, null, (String) objK, 125782015);
                        }
                    }
                }
            } else {
                if (!(jz1Var2 instanceof tp2)) {
                    if (jz1Var2 instanceof sp2) {
                        Long lJ2 = edg.J0(((sp2) jz1Var2).f0());
                        if (lJ2 != null) {
                            rtiVarA = rti.a(rtiVarK, "season", lJ2.longValue(), null, null, null, null, null, null, null, null, null, null, null, 134211583);
                        }
                    } else if (jz1Var2 instanceof pp2) {
                        Long lJ3 = edg.J0(((pp2) jz1Var2).f0());
                        if (lJ3 != null) {
                            rtiVarA = rti.a(rtiVarK, "episode", lJ3.longValue(), null, null, null, null, null, null, null, null, null, null, null, 134211583);
                        }
                    } else {
                        if (!(jz1Var2 instanceof qp2)) {
                            qp3.c();
                            return null;
                        }
                        qp2 qp2Var = (qp2) jz1Var2;
                        Long lJ4 = edg.J0(qp2Var.f0());
                        if (lJ4 != null) {
                            rtiVarA = rti.a(rtiVarK, "list", lJ4.longValue(), null, null, null, null, null, null, null, null, null, qp2Var.g0(), null, 130017279);
                        }
                    }
                }
                String strF2 = ((tp2) jz1Var2).f0();
                nuhVar.v = jz1Var2;
                nuhVar.w = rtiVarK;
                nuhVar.E = 3;
                objK = this.j.k(strF2, nuhVar);
                if (objK != serializable) {
                    czeVar = (cze) objK;
                    tp2Var = (tp2) jz1Var2;
                    lJ1 = edg.J0(tp2Var.f0());
                    if (lJ1 != null) {
                        jLongValue2 = lJ1.longValue();
                        if (czeVar != null) {
                            strY = czeVar.y();
                            numZ = czeVar.z();
                        } else {
                            numZ = null;
                            strY = null;
                        }
                        String strF3 = tp2Var.f0();
                        wh9 wh9Var2 = wh9.u;
                        nuhVar.v = null;
                        nuhVar.w = null;
                        nuhVar.x = rtiVarK;
                        nuhVar.y = "show";
                        nuhVar.z = strY;
                        nuhVar.A = numZ;
                        nuhVar.B = jLongValue2;
                        nuhVar.E = 4;
                        serializableM2 = m(nuhVar, wh9Var2, strF3);
                        if (serializableM2 != serializable) {
                            num3 = numZ;
                            j = jLongValue2;
                            str3 = "show";
                            objK = serializableM2;
                            rtiVarA = rti.a(rtiVarK, str3, j, strY, null, num3, null, null, null, null, null, null, null, (String) objK, 125782015);
                        }
                    }
                }
            }
        }
        if (i2 == 1) {
            rti rtiVar = nuhVar.w;
            jz1 jz1Var3 = nuhVar.v;
            d26.N(objK);
            rtiVarK = rtiVar;
            jz1Var2 = jz1Var3;
            n0aVar = (n0a) objK;
            rp2Var = (rp2) jz1Var2;
            lJ0 = edg.J0(rp2Var.f0());
            if (lJ0 != null) {
                jLongValue = lJ0.longValue();
                if (n0aVar != null) {
                    str = n0aVar.f;
                    num = n0aVar.c;
                } else {
                    num = null;
                    str = null;
                }
                String strF4 = rp2Var.f0();
                wh9 wh9Var3 = wh9.t;
                nuhVar.v = null;
                nuhVar.w = null;
                nuhVar.x = rtiVarK;
                nuhVar.y = "movie";
                nuhVar.z = str;
                nuhVar.A = num;
                nuhVar.B = jLongValue;
                nuhVar.E = 2;
                serializableM = m(nuhVar, wh9Var3, strF4);
                if (serializableM != serializable) {
                    num2 = num;
                    str2 = "movie";
                    objK = serializableM;
                }
            }
        }
        if (i2 != 2) {
            if (i2 == 3) {
                rti rtiVar2 = nuhVar.w;
                jz1 jz1Var4 = nuhVar.v;
                d26.N(objK);
                rtiVarK = rtiVar2;
                jz1Var2 = jz1Var4;
                czeVar = (cze) objK;
                tp2Var = (tp2) jz1Var2;
                lJ1 = edg.J0(tp2Var.f0());
                if (lJ1 != null) {
                    jLongValue2 = lJ1.longValue();
                    if (czeVar != null) {
                        strY = czeVar.y();
                        numZ = czeVar.z();
                    } else {
                        numZ = null;
                        strY = null;
                    }
                    String strF5 = tp2Var.f0();
                    wh9 wh9Var4 = wh9.u;
                    nuhVar.v = null;
                    nuhVar.w = null;
                    nuhVar.x = rtiVarK;
                    nuhVar.y = "show";
                    nuhVar.z = strY;
                    nuhVar.A = numZ;
                    nuhVar.B = jLongValue2;
                    nuhVar.E = 4;
                    serializableM2 = m(nuhVar, wh9Var4, strF5);
                    if (serializableM2 != serializable) {
                        num3 = numZ;
                        j = jLongValue2;
                        str3 = "show";
                        objK = serializableM2;
                    }
                }
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    d26.N(objK);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j2 = nuhVar.B;
            Integer num4 = nuhVar.A;
            strY = nuhVar.z;
            String str4 = nuhVar.y;
            rtiVarK = nuhVar.x;
            d26.N(objK);
            num3 = num4;
            j = j2;
            str3 = str4;
            rtiVarA = rti.a(rtiVarK, str3, j, strY, null, num3, null, null, null, null, null, null, null, (String) objK, 125782015);
        } else {
            jLongValue = nuhVar.B;
            Integer num5 = nuhVar.A;
            str = nuhVar.z;
            String str5 = nuhVar.y;
            rtiVarK = nuhVar.x;
            d26.N(objK);
            num2 = num5;
            str2 = str5;
        }
        rtiVarA = rti.a(rtiVarK, str2, jLongValue, str, null, num2, null, null, null, null, null, null, null, (String) objK, 125782015);
        nuhVar.v = null;
        nuhVar.w = null;
        nuhVar.x = null;
        nuhVar.y = null;
        nuhVar.z = null;
        nuhVar.A = null;
        nuhVar.E = 5;
        pti ptiVar = this.h;
        Object objM0 = leg.M0(nuhVar, new ttg((byte) 10, ja3Var, (Object) ptiVar, (Object) rtiVarA), ptiVar.a, false, true);
        if (objM0 != serializable) {
            objM0 = woiVar;
        }
        return objM0 == serializable ? serializable : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d5, code lost:
    
        if (r30.k.b(r30.a, r12, r4) == r11) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(long r31, defpackage.iyc r33, defpackage.la3 r34) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuh.k(long, iyc, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
    
        if (r15 == r8) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(long r10, java.lang.String r12, boolean r13, defpackage.euh r14, defpackage.la3 r15) {
        /*
            r9 = this;
            boolean r0 = r15 instanceof defpackage.ruh
            if (r0 == 0) goto L14
            r0 = r15
            ruh r0 = (defpackage.ruh) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.z = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            ruh r0 = new ruh
            r0.<init>(r9, r15)
            goto L12
        L1a:
            java.lang.Object r15 = r6.x
            int r0 = r6.z
            r7 = 2
            r1 = 1
            jc3 r8 = defpackage.jc3.q
            if (r0 == 0) goto L3b
            if (r0 == r1) goto L33
            if (r0 != r7) goto L2c
            defpackage.d26.N(r15)     // Catch: java.lang.Exception -> L92
            goto L85
        L2c:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            r9 = 0
            return r9
        L33:
            boolean r13 = r6.w
            long r10 = r6.v
            defpackage.d26.N(r15)     // Catch: java.lang.Exception -> L92
            goto L6a
        L3b:
            defpackage.d26.N(r15)
            q9d r15 = new q9d     // Catch: java.lang.Exception -> L92
            r15.<init>(r12, r13, r14)     // Catch: java.lang.Exception -> L92
            ne4 r12 = r9.b     // Catch: java.lang.Exception -> L92
            java.lang.Object r12 = r12.getValue()     // Catch: java.lang.Exception -> L92
            ydi r12 = (defpackage.ydi) r12     // Catch: java.lang.Exception -> L92
            r6.v = r10     // Catch: java.lang.Exception -> L92
            r6.w = r13     // Catch: java.lang.Exception -> L92
            r6.z = r1     // Catch: java.lang.Exception -> L92
            bm2 r1 = r12.a     // Catch: java.lang.Exception -> L92
            qo6 r2 = defpackage.qo6.c     // Catch: java.lang.Exception -> L92
            java.lang.String r3 = "comments/{id}/replies"
            em7 r4 = new em7     // Catch: java.lang.Exception -> L92
            r12 = 8
            r4.<init>(r10, r15, r12)     // Catch: java.lang.Exception -> L92
            xdi r5 = new xdi     // Catch: java.lang.Exception -> L92
            r12 = 3
            r5.<init>(r1, r12)     // Catch: java.lang.Exception -> L92
            java.lang.Object r15 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L92
            if (r15 == r8) goto L84
        L6a:
            pbd r15 = (defpackage.pbd) r15     // Catch: java.lang.Exception -> L92
            boolean r12 = r15.a()     // Catch: java.lang.Exception -> L92
            if (r12 == 0) goto L8b
            java.lang.Object r12 = r15.d     // Catch: java.lang.Exception -> L92
            if (r12 == 0) goto L8b
            yth r12 = (defpackage.yth) r12     // Catch: java.lang.Exception -> L92
            r6.v = r10     // Catch: java.lang.Exception -> L92
            r6.w = r13     // Catch: java.lang.Exception -> L92
            r6.z = r7     // Catch: java.lang.Exception -> L92
            java.lang.Object r15 = r9.p(r12, r6)     // Catch: java.lang.Exception -> L92
            if (r15 != r8) goto L85
        L84:
            return r8
        L85:
            nq2 r9 = new nq2     // Catch: java.lang.Exception -> L92
            r9.<init>(r15)     // Catch: java.lang.Exception -> L92
            return r9
        L8b:
            java.lang.String r9 = "comment_error_reply_failed"
            mq2 r9 = j(r15, r9)     // Catch: java.lang.Exception -> L92
            return r9
        L92:
            mq2 r9 = new mq2
            java.lang.String r10 = "error_network"
            r9.<init>(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuh.l(long, java.lang.String, boolean, euh, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable m(la3 la3Var, wh9 wh9Var, String str) {
        suh suhVar;
        Serializable acdVar;
        if (la3Var instanceof suh) {
            suhVar = (suh) la3Var;
            int i = suhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                suhVar.x = i - Integer.MIN_VALUE;
            } else {
                suhVar = new suh(this, la3Var);
            }
        } else {
            suhVar = new suh(this, la3Var);
        }
        Object objA = suhVar.v;
        int i2 = suhVar.x;
        try {
            if (i2 == 0) {
                d26.N(objA);
                qb9 qb9Var = this.m;
                suhVar.x = 1;
                objA = qb9Var.a(suhVar, wh9Var, str);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objA);
            }
            rb9 rb9Var = (rb9) objA;
            acdVar = rb9Var != null ? rb9Var.n() : null;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (acdVar instanceof acd) {
            return null;
        }
        return acdVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[PHI: r1 r5
      0x0094: PHI (r1v3 long) = (r1v2 long), (r1v7 long) binds: [B:28:0x0092, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0094: PHI (r5v5 kq2) = (r5v4 kq2), (r5v12 kq2) binds: [B:28:0x0092, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e9, code lost:
    
        if (r33.k.b(r33.a, r15, r4) == r14) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(long r34, defpackage.la3 r36) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuh.n(long, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x013c A[Catch: all -> 0x017d, TryCatch #8 {all -> 0x017d, blocks: (B:62:0x0134, B:65:0x013c, B:68:0x0144, B:70:0x014a, B:74:0x0171), top: B:109:0x0134 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0141  */
    /* JADX WARN: Code duplicated, block: B:68:0x0144 A[Catch: all -> 0x017d, TryCatch #8 {all -> 0x017d, blocks: (B:62:0x0134, B:65:0x013c, B:68:0x0144, B:70:0x014a, B:74:0x0171), top: B:109:0x0134 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:82:0x0183 A[Catch: Exception -> 0x01ad, PHI: r1 r3 r4 r6 r7 r8
      0x0183: PHI (r1v8 boolean) = (r1v7 boolean), (r1v9 boolean) binds: [B:60:0x0130, B:81:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0183: PHI (r3v10 boolean) = (r3v8 boolean), (r3v12 boolean) binds: [B:60:0x0130, B:81:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0183: PHI (r4v10 long) = (r4v7 long), (r4v11 long) binds: [B:60:0x0130, B:81:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0183: PHI (r6v4 pbd) = (r6v3 pbd), (r6v5 pbd) binds: [B:60:0x0130, B:81:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0183: PHI (r7v6 ??) = (r7v5 ??), (r7v8 ??) binds: [B:60:0x0130, B:81:0x0180] A[DONT_GENERATE, DONT_INLINE]
      0x0183: PHI (r8v16 jc3) = (r8v14 jc3), (r8v17 jc3) binds: [B:60:0x0130, B:81:0x0180] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {Exception -> 0x01ad, blocks: (B:18:0x0041, B:85:0x01a0, B:82:0x0183, B:29:0x0077, B:40:0x00d3, B:42:0x00db, B:86:0x01a6, B:32:0x0088, B:35:0x008e, B:38:0x0097, B:36:0x0093), top: B:98:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0118, code lost:
    
        if (r4 == r8) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0178, code lost:
    
        if (r15 == r8) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x019d, code lost:
    
        if (r7 == r8) goto L84;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r24v0, types: [wuh] */
    /* JADX WARN: Type inference failed for: r26v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r27v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r28v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v5, types: [euh, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v6, types: [euh, java.lang.String, pbd] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(long r25, java.lang.String r27, boolean r28, defpackage.euh r29, boolean r30, defpackage.la3 r31) {
        /*
            Method dump skipped, instruction units count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuh.o(long, java.lang.String, boolean, euh, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object p(yth ythVar, la3 la3Var) {
        vuh vuhVar;
        oei oeiVar;
        Map map;
        yth ythVar2 = ythVar;
        if (la3Var instanceof vuh) {
            vuhVar = (vuh) la3Var;
            int i = vuhVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                vuhVar.z = i - Integer.MIN_VALUE;
            } else {
                vuhVar = new vuh(this, la3Var);
            }
        } else {
            vuhVar = new vuh(this, la3Var);
        }
        Object obj = vuhVar.x;
        int i2 = vuhVar.z;
        String str = null;
        if (i2 == 0) {
            d26.N(obj);
            oei oeiVarG = ythVar2.g();
            if (oeiVarG != null) {
                uei ueiVar = oeiVarG.i;
                if (ueiVar != null && (map = ueiVar.a) != null) {
                    str = (String) map.get("full");
                }
                if (str == null || str.length() == 0) {
                    rg5 rg5Var = this.l.j;
                    vuhVar.v = ythVar2;
                    vuhVar.w = oeiVarG;
                    vuhVar.z = 1;
                    Object objV = bf3.v(rg5Var, vuhVar);
                    jc3 jc3Var = jc3.q;
                    if (objV == jc3Var) {
                        return jc3Var;
                    }
                    obj = objV;
                    oeiVar = oeiVarG;
                }
            }
            return ythVar2;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        oeiVar = vuhVar.w;
        ythVar2 = vuhVar.v;
        d26.N(obj);
        yth ythVar3 = ythVar2;
        String str2 = (String) obj;
        if (str2 == null) {
            return ythVar3;
        }
        Map mapSingletonMap = Collections.singletonMap("full", str2);
        mapSingletonMap.getClass();
        uei ueiVar2 = new uei(mapSingletonMap);
        String str3 = oeiVar.a;
        boolean z = oeiVar.b;
        boolean z2 = oeiVar.c;
        String str4 = oeiVar.d;
        boolean z3 = oeiVar.e;
        boolean z4 = oeiVar.f;
        boolean z5 = oeiVar.g;
        rei reiVar = oeiVar.h;
        String str5 = oeiVar.j;
        String str6 = oeiVar.k;
        String str7 = oeiVar.l;
        String str8 = oeiVar.m;
        Integer num = oeiVar.n;
        boolean z6 = oeiVar.o;
        Integer num2 = oeiVar.p;
        String str9 = oeiVar.q;
        str3.getClass();
        return yth.a(ythVar3, null, false, 0, 0, new oei(str3, z, z2, str4, z3, z4, z5, reiVar, ueiVar2, str5, str6, str7, str8, num, z6, num2, str9), null, 61439);
    }
}
