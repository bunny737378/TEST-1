package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class eq8 {
    public final ao8 a;
    public final rji b;

    public eq8(ao8 ao8Var) {
        ao8Var.getClass();
        this.a = ao8Var;
        new ef8("MdblistDiscoverLists");
        this.b = new rji(1, 21600000L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, la3 la3Var) {
        zp8 zp8Var;
        if (la3Var instanceof zp8) {
            zp8Var = (zp8) la3Var;
            int i = zp8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zp8Var.x = i - Integer.MIN_VALUE;
            } else {
                zp8Var = new zp8(this, la3Var);
            }
        } else {
            zp8Var = new zp8(this, la3Var);
        }
        Object objB = zp8Var.v;
        int i2 = zp8Var.x;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(objB);
                rji rjiVar = this.b;
                woi woiVar = woi.a;
                kl2 kl2Var = new kl2((Object) this, ja3Var, (byte) 3);
                zp8Var.x = 1;
                objB = rjiVar.b(woiVar, z, kl2Var, zp8Var);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objB);
            }
            return (xp8) objB;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return new xp8();
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0096 A[Catch: Exception -> 0x00b7, CancellationException -> 0x00bc, TryCatch #2 {CancellationException -> 0x00bc, Exception -> 0x00b7, blocks: (B:13:0x002f, B:42:0x00ac, B:36:0x0090, B:38:0x0096, B:43:0x00b3, B:17:0x003a, B:22:0x004b, B:24:0x0053, B:26:0x0059, B:29:0x0060, B:30:0x0069, B:32:0x006f, B:34:0x007c, B:35:0x0080, B:20:0x0041), top: B:51:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ab -> B:42:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.la3 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.aq8
            if (r0 == 0) goto L13
            r0 = r8
            aq8 r0 = (defpackage.aq8) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            aq8 r0 = new aq8
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.y
            int r1 = r0.A
            r2 = 2
            mp4 r3 = defpackage.mp4.q
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L3e
            if (r1 == r4) goto L3a
            if (r1 != r2) goto L34
            java.util.ArrayList r1 = r0.x
            java.util.Iterator r4 = r0.w
            java.util.ArrayList r5 = r0.v
            defpackage.d26.N(r8)     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            goto Lac
        L34:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r5
        L3a:
            defpackage.d26.N(r8)     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            goto L4b
        L3e:
            defpackage.d26.N(r8)
            ao8 r8 = r7.a     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r0.A = r4     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            java.lang.Object r8 = defpackage.ao8.e(r8, r0)     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            if (r8 == r6) goto Laa
        L4b:
            pbd r8 = (defpackage.pbd) r8     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            boolean r1 = r8.a()     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            if (r1 == 0) goto Lb6
            java.lang.Object r8 = r8.d     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            lw8 r8 = (defpackage.lw8) r8     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            if (r8 == 0) goto L5d
            java.util.List r5 = r8.a()     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
        L5d:
            if (r5 != 0) goto L60
            r5 = r3
        L60:
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r8.<init>()     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            java.util.Iterator r1 = r5.iterator()     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
        L69:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            if (r4 == 0) goto L80
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r5 = r4
            nu8 r5 = (defpackage.nu8) r5     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            java.lang.Long r5 = r5.c()     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            if (r5 == 0) goto L69
            r8.add(r4)     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            goto L69
        L80:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r4 = 10
            int r4 = defpackage.rl2.t0(r8, r4)     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r1.<init>(r4)     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r4 = r8
        L90:
            boolean r8 = r4.hasNext()     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            if (r8 == 0) goto Lb3
            java.lang.Object r8 = r4.next()     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            nu8 r8 = (defpackage.nu8) r8     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r0.v = r1     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r0.w = r4     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r0.x = r1     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r0.A = r2     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            java.lang.Object r8 = r7.e(r8, r0)     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            if (r8 != r6) goto Lab
        Laa:
            return r6
        Lab:
            r5 = r1
        Lac:
            nu8 r8 = (defpackage.nu8) r8     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r1.add(r8)     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            r1 = r5
            goto L90
        Lb3:
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Exception -> Lb7 java.util.concurrent.CancellationException -> Lbc
            return r1
        Lb6:
            return r3
        Lb7:
            r7 = move-exception
            r7.getMessage()
            return r3
        Lbc:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq8.b(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007d -> B:25:0x0080). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.yp8 r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq8.c(yp8, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable d(String str, la3 la3Var) {
        cq8 cq8Var;
        if (la3Var instanceof cq8) {
            cq8Var = (cq8) la3Var;
            int i = cq8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cq8Var.x = i - Integer.MIN_VALUE;
            } else {
                cq8Var = new cq8(this, la3Var);
            }
        } else {
            cq8Var = new cq8(this, la3Var);
        }
        Object objG = cq8Var.v;
        int i2 = cq8Var.x;
        mp4 mp4Var = mp4.q;
        try {
            if (i2 == 0) {
                d26.N(objG);
                ao8 ao8Var = this.a;
                cq8Var.x = 1;
                objG = ao8.g(ao8Var, str, cq8Var);
                jc3 jc3Var = jc3.q;
                if (objG == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objG);
            }
            pbd pbdVar = (pbd) objG;
            if (!pbdVar.a()) {
                return mp4Var;
            }
            lw8 lw8Var = (lw8) pbdVar.d;
            List listA = lw8Var != null ? lw8Var.a() : null;
            if (listA == null) {
                listA = mp4Var;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                if (((nu8) obj).c() != null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return mp4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(nu8 nu8Var, la3 la3Var) {
        dq8 dq8Var;
        if (la3Var instanceof dq8) {
            dq8Var = (dq8) la3Var;
            int i = dq8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                dq8Var.y = i - Integer.MIN_VALUE;
            } else {
                dq8Var = new dq8(this, la3Var);
            }
        } else {
            dq8Var = new dq8(this, la3Var);
        }
        Object objD = dq8Var.w;
        int i2 = dq8Var.y;
        try {
            if (i2 == 0) {
                d26.N(objD);
                String strI = nu8Var.i();
                if (strI != null) {
                    if (xcg.X0(strI)) {
                        strI = null;
                    }
                    if (strI != null) {
                        ao8 ao8Var = this.a;
                        dq8Var.v = nu8Var;
                        dq8Var.y = 1;
                        objD = ao8.d(ao8Var, strI, null, dq8Var, 10);
                        jc3 jc3Var = jc3.q;
                        if (objD == jc3Var) {
                            return jc3Var;
                        }
                    }
                }
                return nu8Var;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nu8Var = dq8Var.v;
            d26.N(objD);
            pbd pbdVar = (pbd) objD;
            if (pbdVar.a()) {
                bv8 bv8Var = (bv8) pbdVar.d;
                List listA = bv8Var != null ? bv8Var.a() : null;
                if (listA == null) {
                    listA = mp4.q;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    String strD = ((zu8) it.next()).d();
                    if (strD == null || xcg.X0(strD)) {
                        strD = null;
                    }
                    if (strD != null) {
                        arrayList.add(strD);
                    }
                }
                List listQ1 = ql2.q1(arrayList, 4);
                if (!listQ1.isEmpty()) {
                    return nu8.a(nu8Var, listQ1);
                }
            }
            return nu8Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return nu8Var;
        }
    }
}
