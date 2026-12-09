package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class gw8 implements w58 {
    public final t69 a;
    public final utg b;
    public final ya8 c;
    public final ob8 d;
    public final jt7 e;
    public final ahd f;
    public final x58 g;
    public final ef8 h;
    public final hb7 i;
    public final v4a j;
    public volatile Integer k;

    public gw8(t69 t69Var, utg utgVar, ya8 ya8Var, ob8 ob8Var, jt7 jt7Var, ahd ahdVar, x58 x58Var) {
        t69Var.getClass();
        utgVar.getClass();
        ya8Var.getClass();
        ob8Var.getClass();
        jt7Var.getClass();
        ahdVar.getClass();
        x58Var.getClass();
        this.a = t69Var;
        this.b = utgVar;
        this.c = ya8Var;
        this.d = ob8Var;
        this.e = jt7Var;
        this.f = ahdVar;
        this.g = x58Var;
        this.h = new ef8("MdblistListSyncEngine");
        this.i = dtk.b(new mn6((byte) 21));
        this.j = new v4a();
    }

    public static jv8 w(gw8 gw8Var) {
        leg.X0(gw8Var.h.a, null, "MDBList rate limited (429) — leaving the op queued and ending the drain", false);
        return new jv8(0, 0, 4);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0152  */
    /* JADX WARN: Code duplicated, block: B:52:0x015f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0152 -> B:18:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.vtg r18, java.util.List r19, java.util.Set r20, java.lang.String r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.b(vtg, java.util.List, java.util.Set, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:39:0x0112  */
    /* JADX WARN: Code duplicated, block: B:42:0x0138  */
    /* JADX WARN: Code duplicated, block: B:44:0x013c A[PHI: r0 r2 r3 r5 r6
      0x013c: PHI (r0v4 vtg) = (r0v3 vtg), (r0v13 vtg) binds: [B:43:0x013a, B:18:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x013c: PHI (r2v11 lv8) = (r2v10 lv8), (r2v2 lv8) binds: [B:43:0x013a, B:18:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x013c: PHI (r3v13 long) = (r3v12 long), (r3v18 long) binds: [B:43:0x013a, B:18:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x013c: PHI (r5v6 za8) = (r5v5 za8), (r5v10 za8) binds: [B:43:0x013a, B:18:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x013c: PHI (r6v7 nu8) = (r6v6 nu8), (r6v12 nu8) binds: [B:43:0x013a, B:18:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0153  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ca -> B:32:0x00d1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.nu8 r19, long r20, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.c(nu8, long, la3):java.lang.Object");
    }

    public final Object d(String str, long j, String str2, String str3, la3 la3Var) {
        String strValueOf = String.valueOf(j);
        if (str2 == null) {
            str2 = String.valueOf(j);
        }
        String str4 = str2;
        gu3 gu3Var = gu3.a;
        Object objH = this.c.h(str, strValueOf, str4, str3, gu3.B(), la3Var);
        return objH == jc3.q ? objH : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(List list, la3 la3Var) {
        mv8 mv8Var;
        Iterator it;
        if (la3Var instanceof mv8) {
            mv8Var = (mv8) la3Var;
            int i = mv8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                mv8Var.y = i - Integer.MIN_VALUE;
            } else {
                mv8Var = new mv8(this, la3Var);
            }
        } else {
            mv8Var = new mv8(this, la3Var);
        }
        Object obj = mv8Var.w;
        int i2 = mv8Var.y;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((vtg) it2.next()).g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = mv8Var.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            mv8Var.v = it;
            mv8Var.y = 1;
            Object objE = this.b.e(list2, mv8Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ArrayList arrayList, HashSet hashSet, la3 la3Var) {
        nv8 nv8Var;
        Iterator it;
        if (la3Var instanceof nv8) {
            nv8Var = (nv8) la3Var;
            int i = nv8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                nv8Var.y = i - Integer.MIN_VALUE;
            } else {
                nv8Var = new nv8(this, la3Var);
            }
        } else {
            nv8Var = new nv8(this, la3Var);
        }
        Object obj = nv8Var.w;
        int i2 = nv8Var.y;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(obj);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                if (!ql2.E0(hashSet, ((za8) obj2).c)) {
                    arrayListV.add(obj2);
                }
            }
            it = arrayListV.iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = nv8Var.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            za8 za8Var = (za8) it.next();
            String str = za8Var.c;
            String str2 = za8Var.b;
            nv8Var.v = it;
            nv8Var.y = 1;
            Object objA = this.c.a(str2, nv8Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:121:0x02db  */
    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    /* JADX WARN: Code duplicated, block: B:46:0x011a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0228 A[Catch: Exception -> 0x024e, CancellationException -> 0x02d9, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x024e, blocks: (B:52:0x0135, B:93:0x0228), top: B:123:0x0135 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0240  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0, types: [gw8] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0296 -> B:110:0x0297). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(defpackage.la3 r27) {
        /*
            Method dump skipped, instruction units count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.g(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(la3 la3Var, vtg vtgVar, String str, boolean z) {
        pv8 pv8Var;
        if (la3Var instanceof pv8) {
            pv8Var = (pv8) la3Var;
            int i = pv8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                pv8Var.x = i - Integer.MIN_VALUE;
            } else {
                pv8Var = new pv8(this, la3Var);
            }
        } else {
            pv8Var = new pv8(this, la3Var);
        }
        Object obj = pv8Var.v;
        int i2 = pv8Var.x;
        if (i2 == 0) {
            d26.N(obj);
            if (z) {
                return new jv8(0, 0, 12);
            }
            leg.X0(this.h.a, null, bjb.D(str, ": orphaned (list deleted or CREATE gone), removing from queue"), false);
            long jG = vtgVar.g();
            pv8Var.x = 1;
            Object objD = this.b.d(jG, pv8Var);
            jc3 jc3Var = jc3.q;
            if (objD == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return new jv8(0, 0, 12);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (x(r1, "error_list_not_created", r11) != r9) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
    
        if (e(r11, r1) == r9) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.la3 r9, java.lang.String r10, java.util.List r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            ef8 r0 = r8.h
            java.lang.String r0 = r0.a
            boolean r1 = r9 instanceof defpackage.qv8
            if (r1 == 0) goto L17
            r1 = r9
            qv8 r1 = (defpackage.qv8) r1
            int r2 = r1.y
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.y = r2
            goto L1c
        L17:
            qv8 r1 = new qv8
            r1.<init>(r8, r9)
        L1c:
            java.lang.Object r9 = r1.w
            int r2 = r1.y
            r3 = 12
            r4 = 0
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L3c
            if (r2 == r6) goto L36
            if (r2 != r5) goto L30
            defpackage.d26.N(r9)
            goto L9f
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r7
        L36:
            java.util.List r11 = r1.v
            defpackage.d26.N(r9)
            goto L7b
        L3c:
            defpackage.d26.N(r9)
            if (r12 == 0) goto L4a
            r11.size()
            jv8 r8 = new jv8
            r8.<init>(r4, r4, r3)
            return r8
        L4a:
            jc3 r9 = defpackage.jc3.q
            if (r13 == 0) goto L85
            java.lang.Object r12 = defpackage.ql2.M0(r11)
            vtg r12 = (defpackage.vtg) r12
            if (r12 == 0) goto L5b
            rmg r12 = r12.l()
            goto L5c
        L5b:
            r12 = r7
        L5c:
            rmg r13 = defpackage.rmg.G
            if (r12 != r13) goto L85
            int r12 = r11.size()
            java.lang.String r13 = ": list holds no remote id and no CREATE is pending — retrying "
            java.lang.String r2 = " add(s)"
            java.lang.String r10 = defpackage.fk2.m(r12, r10, r13, r2)
            defpackage.leg.X0(r0, r7, r10, r4)
            r1.v = r11
            r1.y = r6
            java.lang.String r10 = "error_list_not_created"
            java.lang.Object r8 = r8.x(r1, r10, r11)
            if (r8 == r9) goto L9e
        L7b:
            jv8 r8 = new jv8
            int r9 = r11.size()
            r8.<init>(r4, r9, r3)
            return r8
        L85:
            int r12 = r11.size()
            java.lang.String r13 = ": orphaned, removing "
            java.lang.String r2 = " ops from queue"
            java.lang.String r10 = defpackage.fk2.m(r12, r10, r13, r2)
            defpackage.leg.X0(r0, r7, r10, r4)
            r1.v = r7
            r1.y = r5
            java.lang.Object r8 = r8.e(r11, r1)
            if (r8 != r9) goto L9f
        L9e:
            return r9
        L9f:
            jv8 r8 = new jv8
            r8.<init>(r4, r4, r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.i(la3, java.lang.String, java.util.List, boolean, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(la3 la3Var, pbd pbdVar, vtg vtgVar, String str) {
        rv8 rv8Var;
        String strA;
        if (la3Var instanceof rv8) {
            rv8Var = (rv8) la3Var;
            int i = rv8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rv8Var.x = i - Integer.MIN_VALUE;
            } else {
                rv8Var = new rv8(this, la3Var);
            }
        } else {
            rv8Var = new rv8(this, la3Var);
        }
        Object obj = rv8Var.v;
        int i2 = rv8Var.x;
        if (i2 == 0) {
            d26.N(obj);
            v1 v1Var = pbdVar.e;
            if (v1Var == null || (strA = v1Var.a()) == null) {
                strA = pbdVar.b;
            }
            this.h.b(str + " failed (" + pbdVar.a + "): " + strA);
            long jG = vtgVar.g();
            rv8Var.x = 1;
            Object objV = this.b.v(jG, rv8Var, strA);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return new jv8(0, 1, 12);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Code duplicated, block: B:20:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:39:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005e -> B:33:0x00f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x009d -> B:22:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(long r19, int r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.k(long, int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(nu8 nu8Var, la3 la3Var) {
        tv8 tv8Var;
        nu8 nu8Var2;
        String str;
        if (la3Var instanceof tv8) {
            tv8Var = (tv8) la3Var;
            int i = tv8Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                tv8Var.z = i - Integer.MIN_VALUE;
            } else {
                tv8Var = new tv8(this, la3Var);
            }
        } else {
            tv8Var = new tv8(this, la3Var);
        }
        Object obj = tv8Var.x;
        int i2 = tv8Var.z;
        if (i2 == 0) {
            d26.N(obj);
            String string = bn1.Y().toString();
            gu3 gu3Var = gu3.a;
            String strB = gu3.B();
            String strValueOf = String.valueOf(nu8Var.c());
            String strI = nu8Var.i();
            if (strI == null) {
                strI = String.valueOf(nu8Var.c());
            }
            String str2 = strI;
            String strG = nu8Var.g();
            if (strG == null) {
                strG = "";
            }
            String str3 = strG;
            String strB2 = nu8Var.b();
            String str4 = e77.i(nu8Var.o(), Boolean.FALSE) ? "public" : "private";
            String strL = nu8Var.l();
            Integer numD = nu8Var.d();
            int iIntValue = numD != null ? numD.intValue() : 0;
            String strE = nu8Var.e();
            String str5 = strE == null ? strB : strE;
            String strE2 = nu8Var.e();
            za8 za8Var = new za8(string, strValueOf, str2, str3, strB2, str4, false, false, null, null, strL, iIntValue, str5, strE2 == null ? strB : strE2, nu8Var.m(), null, null, 984961);
            nu8Var2 = nu8Var;
            tv8Var.v = nu8Var2;
            tv8Var.w = string;
            tv8Var.z = 1;
            Object objF = this.c.f(za8Var, tv8Var);
            jc3 jc3Var = jc3.q;
            if (objF == jc3Var) {
                return jc3Var;
            }
            str = string;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = tv8Var.w;
            nu8 nu8Var3 = tv8Var.v;
            d26.N(obj);
            nu8Var2 = nu8Var3;
        }
        nu8Var2.getClass();
        nu8Var2.m();
        return str;
    }

    public final String m(vtg vtgVar) {
        Object acdVar;
        Object acdVar2;
        hb7 hb7Var = this.i;
        String strN = vtgVar.n();
        if (strN == null) {
            return null;
        }
        try {
            acdVar = ((z38) hb7Var.b(z38.Companion.serializer(), strN)).b();
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (acdVar instanceof acd) {
            acdVar = null;
        }
        String str = (String) acdVar;
        if (str != null) {
            return str;
        }
        try {
            acdVar2 = ((z38) hb7Var.b(z38.Companion.serializer(), strN)).b();
        } catch (Throwable th2) {
            acdVar2 = new acd(th2);
        }
        return (String) (acdVar2 instanceof acd ? null : acdVar2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object n(la3 la3Var) {
        uv8 uv8Var;
        if (la3Var instanceof uv8) {
            uv8Var = (uv8) la3Var;
            int i = uv8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                uv8Var.x = i - Integer.MIN_VALUE;
            } else {
                uv8Var = new uv8(this, la3Var);
            }
        } else {
            uv8Var = new uv8(this, la3Var);
        }
        uv8 uv8Var2 = uv8Var;
        Object objE = uv8Var2.v;
        int i2 = uv8Var2.x;
        if (i2 == 0) {
            d26.N(objE);
            uv8Var2.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "lists/user", new q21((byte) 5, false), new ar8(bm2Var, (byte) 27), uv8Var2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (pbdVar.a()) {
            lw8 lw8Var = (lw8) pbdVar.d;
            List listA = lw8Var != null ? lw8Var.a() : null;
            return listA == null ? mp4.q : listA;
        }
        this.h.b("List pull: GET /lists/user failed with HTTP " + pbdVar.a);
        return null;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v33 ??, new type: lw8
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v33 ??, new type: lw8
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v34 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v34 ??, new type: java.util.List
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v34 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v34 ??, new type: java.util.List
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r18v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v0 'this'  ??, new type: gw8
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v20 ??, new type: java.util.List
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v21 ??, new type: java.util.List
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v25 ??, new type: java.util.List
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v37 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v37 ??, new type: java.util.List
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r18v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v0 'this'  ??, new type: gw8
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v34 ??, new type: java.util.Collection
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final java.lang.Object o(defpackage.vtg r19, boolean r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 1338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.o(vtg, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x0100  */
    /* JADX WARN: Code duplicated, block: B:41:0x010b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0110  */
    /* JADX WARN: Code duplicated, block: B:45:0x0116  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0081, code lost:
    
        if (r13.v(r5, r9, "Missing payload") == r15) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bf, code lost:
    
        if (r13.v(r5, r9, r0) != r15) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x013b, code lost:
    
        if (r13.d(r0, r9) != r15) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0161, code lost:
    
        if (r13.d(r0, r9) == r15) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(defpackage.vtg r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.p(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.String, vtg] */
    /* JADX WARN: Type inference failed for: r4v24 */
    public final Object q(vtg vtgVar, boolean z, la3 la3Var) {
        xv8 xv8Var;
        long jLongValue;
        Object obj;
        Object obj2;
        String str;
        Object obj3;
        Object obj4;
        pbd pbdVar;
        ?? r4;
        vtg vtgVar2 = vtgVar;
        boolean z2 = z;
        if (la3Var instanceof xv8) {
            xv8Var = (xv8) la3Var;
            int i = xv8Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                xv8Var.B = i - Integer.MIN_VALUE;
            } else {
                xv8Var = new xv8(this, la3Var);
            }
        } else {
            xv8Var = new xv8(this, la3Var);
        }
        xv8 xv8Var2 = xv8Var;
        Object obj5 = xv8Var2.z;
        int i2 = xv8Var2.B;
        byte b = 0;
        utg utgVar = this.b;
        Object obj6 = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj5);
                return new jv8(0, 0, 12);
            }
            if (i2 == 2) {
                long j = xv8Var2.y;
                boolean z3 = xv8Var2.x;
                str = xv8Var2.w;
                vtg vtgVar3 = xv8Var2.v;
                d26.N(obj5);
                jLongValue = j;
                z2 = z3;
                vtgVar2 = vtgVar3;
                obj4 = null;
                obj3 = obj6;
                pbdVar = (pbd) obj5;
                obj = obj3;
                r4 = obj4;
            } else if (i2 == 3) {
                long j2 = xv8Var2.y;
                boolean z4 = xv8Var2.x;
                str = xv8Var2.w;
                vtg vtgVar4 = xv8Var2.v;
                d26.N(obj5);
                jLongValue = j2;
                z2 = z4;
                vtgVar2 = vtgVar4;
                obj2 = null;
                obj = obj6;
                pbdVar = (pbd) obj5;
                r4 = obj2;
            } else {
                if (i2 != 4) {
                    if (i2 == 5) {
                        d26.N(obj5);
                        return obj5;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
            }
            return new jv8(1, 0, 12);
        }
        d26.N(obj5);
        String str2 = z2 ? "LIKE_LIST" : "UNLIKE_LIST";
        Long lJ0 = edg.J0(vtgVar2.b());
        if (lJ0 == null) {
            leg.X0(this.h.a, null, cg5.n(str2, ": malformed list id '", vtgVar2.b(), "', dropping"), false);
            long jG = vtgVar2.g();
            xv8Var2.v = null;
            xv8Var2.w = null;
            xv8Var2.x = z2;
            xv8Var2.B = 1;
            if (utgVar.d(jG, xv8Var2) == obj6) {
                return obj6;
            }
            return new jv8(0, 0, 12);
        }
        jLongValue = lJ0.longValue();
        t69 t69Var = this.a;
        if (z2) {
            xv8Var2.v = vtgVar2;
            xv8Var2.w = str2;
            xv8Var2.x = z2;
            xv8Var2.y = jLongValue;
            xv8Var2.B = 2;
            bm2 bm2Var = t69Var.a;
            obj3 = obj6;
            obj4 = null;
            Object objE = bm2Var.e(qo6.d, "lists/{id}/like", new xa(jLongValue, (byte) 15), new s69(bm2Var, b), xv8Var2);
            if (objE == obj3) {
                return obj3;
            }
            str = str2;
            obj5 = objE;
            pbdVar = (pbd) obj5;
            obj = obj3;
            r4 = obj4;
        } else {
            xv8Var2.v = vtgVar2;
            xv8Var2.w = str2;
            xv8Var2.x = z2;
            xv8Var2.y = jLongValue;
            xv8Var2.B = 3;
            bm2 bm2Var2 = t69Var.a;
            qo6 qo6Var = qo6.f;
            xa xaVar = new xa(jLongValue, (byte) 14);
            s69 s69Var = new s69(bm2Var2, (byte) 11);
            obj = obj6;
            obj2 = null;
            Object objE2 = bm2Var2.e(qo6Var, "lists/{id}/like", xaVar, s69Var, xv8Var2);
            if (objE2 == obj) {
                return obj;
            }
            str = str2;
            obj5 = objE2;
            pbdVar = (pbd) obj5;
            r4 = obj2;
        }
        if (pbdVar.a == 429) {
            return w(this);
        }
        if (!pbdVar.a() && pbdVar.a != 404) {
            xv8Var2.v = r4;
            xv8Var2.w = r4;
            xv8Var2.x = z2;
            xv8Var2.y = jLongValue;
            xv8Var2.B = 5;
            Object objJ = j(xv8Var2, pbdVar, vtgVar2, str);
            return objJ != obj ? objJ : obj;
        }
        long jG2 = vtgVar2.g();
        xv8Var2.v = r4;
        xv8Var2.w = r4;
        xv8Var2.x = z2;
        xv8Var2.y = jLongValue;
        xv8Var2.B = 4;
        if (utgVar.d(jG2, xv8Var2) == obj) {
            return obj;
        }
        return new jv8(1, 0, 12);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:104:0x0313  */
    /* JADX WARN: Code duplicated, block: B:109:0x0336 A[LOOP:2: B:107:0x0330->B:109:0x0336, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x0358  */
    /* JADX WARN: Code duplicated, block: B:116:0x0368  */
    /* JADX WARN: Code duplicated, block: B:118:0x037c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0392  */
    /* JADX WARN: Code duplicated, block: B:124:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:129:0x03c9 A[LOOP:5: B:127:0x03c3->B:129:0x03c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:135:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:137:0x0417  */
    /* JADX WARN: Code duplicated, block: B:214:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x037f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:93:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:96:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:98:0x02e9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.lang.String, java.util.List, za8] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:195:0x05ff -> B:196:0x0603). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object r(java.util.List r28, boolean r29, defpackage.la3 r30) {
        /*
            Method dump skipped, instruction units count: 1628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.r(java.util.List, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(la3 la3Var) throws Throwable {
        zv8 zv8Var;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof zv8) {
            zv8Var = (zv8) la3Var;
            int i = zv8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                zv8Var.y = i - Integer.MIN_VALUE;
            } else {
                zv8Var = new zv8(this, la3Var);
            }
        } else {
            zv8Var = new zv8(this, la3Var);
        }
        Object obj = zv8Var.w;
        int i2 = zv8Var.y;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                v4aVar = this.j;
                zv8Var.v = v4aVar;
                zv8Var.y = 1;
                if (v4aVar.c(zv8Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = zv8Var.v;
                try {
                    d26.N(obj);
                    v68 v68Var = (v68) obj;
                    v4aVar2.g(null);
                    return v68Var;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4a v4aVar3 = zv8Var.v;
            d26.N(obj);
            v4aVar = v4aVar3;
            zv8Var.v = v4aVar;
            zv8Var.y = 2;
            Object objG = g(zv8Var);
            if (objG != obj2) {
                v4a v4aVar4 = v4aVar;
                obj = objG;
                v4aVar2 = v4aVar4;
                v68 v68Var2 = (v68) obj;
                v4aVar2.g(null);
                return v68Var2;
            }
            return obj2;
        } catch (Throwable th3) {
            v4a v4aVar5 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar5;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0114  */
    /* JADX WARN: Code duplicated, block: B:40:0x011e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0137  */
    /* JADX WARN: Code duplicated, block: B:45:0x0141  */
    /* JADX WARN: Code duplicated, block: B:48:0x014d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0152  */
    /* JADX WARN: Code duplicated, block: B:56:0x0175  */
    /* JADX WARN: Code duplicated, block: B:58:0x0179  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e7 A[PHI: r0 r2 r3 r5 r12
      0x01e7: PHI (r0v33 java.lang.Object) = (r0v20 java.lang.Object), (r0v1 java.lang.Object) binds: [B:63:0x01e5, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x01e7: PHI (r2v26 utg) = (r2v21 utg), (r2v28 utg) binds: [B:63:0x01e5, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x01e7: PHI (r3v12 vtg) = (r3v6 vtg), (r3v15 vtg) binds: [B:63:0x01e5, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x01e7: PHI (r5v19 ??) = (r5v13 ??), (r5v20 ??) binds: [B:63:0x01e5, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x01e7: PHI (r12v4 java.lang.Long) = (r12v2 java.lang.Long), (r12v5 java.lang.Long) binds: [B:63:0x01e5, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:73:0x021a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0221  */
    /* JADX WARN: Code duplicated, block: B:79:0x0255  */
    /* JADX WARN: Code duplicated, block: B:81:0x0267 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0268 A[PHI: r1 r3
      0x0268: PHI (r1v3 gw8) = (r1v0 gw8), (r1v5 gw8) binds: [B:49:0x014e, B:54:0x016f] A[DONT_GENERATE, DONT_INLINE]
      0x0268: PHI (r3v8 vtg) = (r3v6 vtg), (r3v10 vtg) binds: [B:49:0x014e, B:54:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x027f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c7, code lost:
    
        if (r9.v(r5, r11, "Missing payload") == r15) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x010d, code lost:
    
        if (r9.v(r5, r11, r0) != r15) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0167, code lost:
    
        if (r0 != r15) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0196, code lost:
    
        if (r9.d(r0, r11) != r15) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x020e, code lost:
    
        if (r2.d(r0, r11) != r15) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0249, code lost:
    
        if (r2.d(r0, r11) != r15) goto L77;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0221, please report this as an issue */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v19, types: [gw8, java.lang.Long, java.lang.Throwable, vtg, z48] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(defpackage.vtg r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.t(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00de  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:45:0x0107  */
    /* JADX WARN: Code duplicated, block: B:46:0x010a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0120  */
    /* JADX WARN: Code duplicated, block: B:51:0x0125  */
    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0135  */
    /* JADX WARN: Code duplicated, block: B:59:0x015c  */
    /* JADX WARN: Code duplicated, block: B:61:0x015f  */
    /* JADX WARN: Code duplicated, block: B:64:0x016d A[DONT_INVERT, PHI: r0 r2
      0x016d: PHI (r0v19 boolean) = (r0v17 boolean), (r0v20 boolean) binds: [B:63:0x016b, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x016d: PHI (r2v15 java.util.ArrayList) = (r2v13 java.util.ArrayList), (r2v16 java.util.ArrayList) binds: [B:63:0x016b, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x016f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0185 A[PHI: r0 r1 r2
      0x0185: PHI (r0v21 boolean) = (r0v19 boolean), (r0v26 boolean) binds: [B:66:0x0183, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r1v12 java.lang.Object) = (r1v11 java.lang.Object), (r1v1 java.lang.Object) binds: [B:66:0x0183, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r2v17 java.util.ArrayList) = (r2v15 java.util.ArrayList), (r2v19 java.util.ArrayList) binds: [B:66:0x0183, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0196  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8 A[LOOP:1: B:74:0x01b6->B:75:0x01b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x01da  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00b1 A[SYNTHETIC] */
    public final Object u(boolean z, la3 la3Var) {
        bw8 bw8Var;
        boolean z2;
        Object objE;
        pbd pbdVar;
        lw8 lw8Var;
        List listA;
        ArrayList arrayList;
        String strB;
        ArrayList arrayList2;
        int size;
        int i;
        Object objM0;
        boolean z3;
        nu8 nu8Var;
        String strK;
        String str;
        String strG;
        String str2;
        String str3;
        Integer numD;
        int iIntValue;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int size2;
        ArrayList arrayListF1;
        boolean zIsEmpty;
        if (la3Var instanceof bw8) {
            bw8Var = (bw8) la3Var;
            int i2 = bw8Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bw8Var.z = i2 - Integer.MIN_VALUE;
            } else {
                bw8Var = new bw8(this, la3Var);
            }
        } else {
            bw8Var = new bw8(this, la3Var);
        }
        bw8 bw8Var2 = bw8Var;
        Object objM1 = bw8Var2.x;
        int i3 = bw8Var2.z;
        jc3 jc3Var = jc3.q;
        int i4 = 0;
        jt7 jt7Var = this.e;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        switch (i3) {
            case 0:
                d26.N(objM1);
                z2 = z;
                bw8Var2.v = z2;
                bw8Var2.z = 1;
                bm2 bm2Var = this.a.a;
                objE = bm2Var.e(qo6.b, "lists/liked", d60.t, new ar8(bm2Var, (byte) 21), bw8Var2);
                if (objE != jc3Var) {
                    pbdVar = (pbd) objE;
                    if (!pbdVar.a()) {
                        leg.X0(this.h.a, null, bjb.C(pbdVar.a, "Liked lists fetch failed with HTTP "), false);
                        return woiVar;
                    }
                    lw8Var = (lw8) pbdVar.d;
                    if (lw8Var != null) {
                        listA = lw8Var.a();
                    } else {
                        listA = null;
                    }
                    if (listA == null) {
                        listA = mp4.q;
                    }
                    arrayList = new ArrayList();
                    for (Object obj : listA) {
                        if (((nu8) obj).c() != null) {
                            arrayList.add(obj);
                        }
                    }
                    gu3 gu3Var = gu3.a;
                    strB = gu3.B();
                    arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    size = arrayList.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        nu8Var = (nu8) obj2;
                        String strValueOf = String.valueOf(nu8Var.c());
                        strK = nu8Var.k();
                        if (strK == null) {
                            str = "";
                        } else {
                            str = strK;
                        }
                        String strK2 = nu8Var.k();
                        strG = nu8Var.g();
                        if (strG == null) {
                            str2 = "";
                        } else {
                            str2 = strG;
                        }
                        String strI = nu8Var.i();
                        String strB2 = nu8Var.b();
                        if (e77.i(nu8Var.o(), Boolean.FALSE)) {
                            str3 = "public";
                        } else {
                            str3 = "private";
                        }
                        String str4 = str3;
                        numD = nu8Var.d();
                        if (numD != null) {
                            iIntValue = numD.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        arrayList2.add(new lt7(strValueOf, str, strK2, str2, strI, strB2, str4, iIntValue, strB, nu8Var.e(), null, 1024));
                    }
                    bw8Var2.w = arrayList;
                    bw8Var2.v = z2;
                    bw8Var2.z = 2;
                    objM0 = leg.M0(bw8Var2, new it7((byte) 2, ja3Var, jt7Var, arrayList2), jt7Var.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = woiVar;
                    }
                    if (objM0 != jc3Var) {
                        z3 = z2;
                        bw8Var2.w = arrayList;
                        bw8Var2.v = z3;
                        bw8Var2.z = 3;
                        if (jt7Var.c(bw8Var2) != jc3Var) {
                            if (z3) {
                                bw8Var2.w = arrayList;
                                bw8Var2.v = z3;
                                bw8Var2.z = 4;
                                objM1 = leg.M0(bw8Var2, new mu4(ja3Var, (byte) 24), jt7Var.a, true, false);
                                if (objM1 != jc3Var) {
                                    arrayList3 = new ArrayList();
                                    for (Object obj3 : (Iterable) objM1) {
                                        if (edg.E0((String) obj3, "official:", false)) {
                                            arrayList3.add(obj3);
                                        }
                                    }
                                    arrayList4 = new ArrayList(rl2.t0(arrayList, 10));
                                    size2 = arrayList.size();
                                    while (i4 < size2) {
                                        Object obj4 = arrayList.get(i4);
                                        i4++;
                                        arrayList4.add(String.valueOf(((nu8) obj4).c()));
                                    }
                                    arrayListF1 = ql2.f1(arrayList4, arrayList3);
                                    zIsEmpty = arrayListF1.isEmpty();
                                    bw8Var2.w = null;
                                    bw8Var2.v = z3;
                                    if (zIsEmpty) {
                                        bw8Var2.z = 5;
                                        if (jt7Var.a(bw8Var2) == jc3Var) {
                                        }
                                    } else {
                                        bw8Var2.z = 6;
                                        if (jt7Var.b(arrayListF1, bw8Var2) == jc3Var) {
                                        }
                                    }
                                }
                            }
                            return woiVar;
                        }
                    }
                }
                return jc3Var;
            case 1:
                boolean z4 = bw8Var2.v;
                d26.N(objM1);
                objE = objM1;
                z2 = z4;
                pbdVar = (pbd) objE;
                if (!pbdVar.a()) {
                    leg.X0(this.h.a, null, bjb.C(pbdVar.a, "Liked lists fetch failed with HTTP "), false);
                    return woiVar;
                }
                lw8Var = (lw8) pbdVar.d;
                if (lw8Var != null) {
                    listA = lw8Var.a();
                } else {
                    listA = null;
                }
                if (listA == null) {
                    listA = mp4.q;
                }
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (((nu8) obj).c() != null) {
                        arrayList.add(obj);
                    }
                }
                gu3 gu3Var2 = gu3.a;
                strB = gu3.B();
                arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    Object obj5 = arrayList.get(i);
                    i++;
                    nu8Var = (nu8) obj5;
                    String strValueOf2 = String.valueOf(nu8Var.c());
                    strK = nu8Var.k();
                    if (strK == null) {
                        str = "";
                    } else {
                        str = strK;
                    }
                    String strK3 = nu8Var.k();
                    strG = nu8Var.g();
                    if (strG == null) {
                        str2 = "";
                    } else {
                        str2 = strG;
                    }
                    String strI2 = nu8Var.i();
                    String strB3 = nu8Var.b();
                    if (e77.i(nu8Var.o(), Boolean.FALSE)) {
                        str3 = "public";
                    } else {
                        str3 = "private";
                    }
                    String str5 = str3;
                    numD = nu8Var.d();
                    if (numD != null) {
                        iIntValue = numD.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    arrayList2.add(new lt7(strValueOf2, str, strK3, str2, strI2, strB3, str5, iIntValue, strB, nu8Var.e(), null, 1024));
                }
                bw8Var2.w = arrayList;
                bw8Var2.v = z2;
                bw8Var2.z = 2;
                objM0 = leg.M0(bw8Var2, new it7((byte) 2, ja3Var, jt7Var, arrayList2), jt7Var.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                if (objM0 != jc3Var) {
                    z3 = z2;
                    bw8Var2.w = arrayList;
                    bw8Var2.v = z3;
                    bw8Var2.z = 3;
                    if (jt7Var.c(bw8Var2) != jc3Var) {
                        if (z3) {
                            bw8Var2.w = arrayList;
                            bw8Var2.v = z3;
                            bw8Var2.z = 4;
                            objM1 = leg.M0(bw8Var2, new mu4(ja3Var, (byte) 24), jt7Var.a, true, false);
                            if (objM1 != jc3Var) {
                                arrayList3 = new ArrayList();
                                while (r1.hasNext()) {
                                    if (edg.E0((String) obj3, "official:", false)) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                arrayList4 = new ArrayList(rl2.t0(arrayList, 10));
                                size2 = arrayList.size();
                                while (i4 < size2) {
                                    Object obj6 = arrayList.get(i4);
                                    i4++;
                                    arrayList4.add(String.valueOf(((nu8) obj6).c()));
                                }
                                arrayListF1 = ql2.f1(arrayList4, arrayList3);
                                zIsEmpty = arrayListF1.isEmpty();
                                bw8Var2.w = null;
                                bw8Var2.v = z3;
                                if (zIsEmpty) {
                                    bw8Var2.z = 5;
                                    if (jt7Var.a(bw8Var2) == jc3Var) {
                                    }
                                } else {
                                    bw8Var2.z = 6;
                                    if (jt7Var.b(arrayListF1, bw8Var2) == jc3Var) {
                                    }
                                }
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var;
            case 2:
                z3 = bw8Var2.v;
                arrayList = bw8Var2.w;
                d26.N(objM1);
                bw8Var2.w = arrayList;
                bw8Var2.v = z3;
                bw8Var2.z = 3;
                if (jt7Var.c(bw8Var2) != jc3Var) {
                    if (z3) {
                        bw8Var2.w = arrayList;
                        bw8Var2.v = z3;
                        bw8Var2.z = 4;
                        objM1 = leg.M0(bw8Var2, new mu4(ja3Var, (byte) 24), jt7Var.a, true, false);
                        if (objM1 != jc3Var) {
                            arrayList3 = new ArrayList();
                            while (r1.hasNext()) {
                                if (edg.E0((String) obj3, "official:", false)) {
                                    arrayList3.add(obj3);
                                }
                            }
                            arrayList4 = new ArrayList(rl2.t0(arrayList, 10));
                            size2 = arrayList.size();
                            while (i4 < size2) {
                                Object obj7 = arrayList.get(i4);
                                i4++;
                                arrayList4.add(String.valueOf(((nu8) obj7).c()));
                            }
                            arrayListF1 = ql2.f1(arrayList4, arrayList3);
                            zIsEmpty = arrayListF1.isEmpty();
                            bw8Var2.w = null;
                            bw8Var2.v = z3;
                            if (zIsEmpty) {
                                bw8Var2.z = 5;
                                if (jt7Var.a(bw8Var2) == jc3Var) {
                                }
                            } else {
                                bw8Var2.z = 6;
                                if (jt7Var.b(arrayListF1, bw8Var2) == jc3Var) {
                                }
                            }
                        }
                    }
                    return woiVar;
                }
                return jc3Var;
            case 3:
                z3 = bw8Var2.v;
                arrayList = bw8Var2.w;
                d26.N(objM1);
                if (z3) {
                    bw8Var2.w = arrayList;
                    bw8Var2.v = z3;
                    bw8Var2.z = 4;
                    objM1 = leg.M0(bw8Var2, new mu4(ja3Var, (byte) 24), jt7Var.a, true, false);
                    if (objM1 != jc3Var) {
                        arrayList3 = new ArrayList();
                        while (r1.hasNext()) {
                            if (edg.E0((String) obj3, "official:", false)) {
                                arrayList3.add(obj3);
                            }
                        }
                        arrayList4 = new ArrayList(rl2.t0(arrayList, 10));
                        size2 = arrayList.size();
                        while (i4 < size2) {
                            Object obj8 = arrayList.get(i4);
                            i4++;
                            arrayList4.add(String.valueOf(((nu8) obj8).c()));
                        }
                        arrayListF1 = ql2.f1(arrayList4, arrayList3);
                        zIsEmpty = arrayListF1.isEmpty();
                        bw8Var2.w = null;
                        bw8Var2.v = z3;
                        if (zIsEmpty) {
                            bw8Var2.z = 5;
                            if (jt7Var.a(bw8Var2) == jc3Var) {
                            }
                        } else {
                            bw8Var2.z = 6;
                            if (jt7Var.b(arrayListF1, bw8Var2) == jc3Var) {
                            }
                        }
                    }
                    return jc3Var;
                }
                return woiVar;
            case 4:
                z3 = bw8Var2.v;
                arrayList = bw8Var2.w;
                d26.N(objM1);
                arrayList3 = new ArrayList();
                while (r1.hasNext()) {
                    if (edg.E0((String) obj3, "official:", false)) {
                        arrayList3.add(obj3);
                    }
                }
                arrayList4 = new ArrayList(rl2.t0(arrayList, 10));
                size2 = arrayList.size();
                while (i4 < size2) {
                    Object obj9 = arrayList.get(i4);
                    i4++;
                    arrayList4.add(String.valueOf(((nu8) obj9).c()));
                }
                arrayListF1 = ql2.f1(arrayList4, arrayList3);
                zIsEmpty = arrayListF1.isEmpty();
                bw8Var2.w = null;
                bw8Var2.v = z3;
                if (zIsEmpty) {
                    bw8Var2.z = 5;
                    if (jt7Var.a(bw8Var2) == jc3Var) {
                        return jc3Var;
                    }
                    return woiVar;
                }
                bw8Var2.z = 6;
                if (jt7Var.b(arrayListF1, bw8Var2) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 5:
            case 6:
                d26.N(objM1);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0229: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:554), block:B:53:0x021c */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0309: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:778), block:B:68:0x02fc */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0228: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:553), block:B:53:0x021c */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0308: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:777), block:B:68:0x02fc */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x021c: MOVE (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:541), block:B:53:0x021c */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x02fc: MOVE (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:765), block:B:68:0x02fc */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x022b: MOVE (r8 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]) (LINE:556), block:B:53:0x021c */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x030b: MOVE (r8 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]) (LINE:780), block:B:68:0x02fc */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x022a: MOVE (r13 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:555), block:B:53:0x021c */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x030a: MOVE (r13 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:779), block:B:68:0x02fc */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:161:0x0505 -> B:162:0x050f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:180:0x054d -> B:99:0x03ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:246:0x06ff -> B:370:0x0701). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 22341. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object v(boolean r32, defpackage.ja3 r33) {
        /*
            Method dump skipped, instruction units count: 2234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw8.v(boolean, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(la3 la3Var, String str, List list) {
        dw8 dw8Var;
        Iterator it;
        String str2;
        if (la3Var instanceof dw8) {
            dw8Var = (dw8) la3Var;
            int i = dw8Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                dw8Var.z = i - Integer.MIN_VALUE;
            } else {
                dw8Var = new dw8(this, la3Var);
            }
        } else {
            dw8Var = new dw8(this, la3Var);
        }
        Object obj = dw8Var.x;
        int i2 = dw8Var.z;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((vtg) it2.next()).g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
            str2 = str;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = dw8Var.w;
            String str3 = dw8Var.v;
            d26.N(obj);
            str2 = str3;
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            dw8Var.v = str2;
            dw8Var.w = it;
            dw8Var.z = 1;
            Object objW = this.b.w(dw8Var, str2, list2);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    public final Object y(za8 za8Var, nu8 nu8Var, cw8 cw8Var) {
        String strG = nu8Var.g();
        if (strG == null) {
            strG = za8Var.e;
        }
        String str = strG;
        String strB = nu8Var.b();
        if (strB == null) {
            strB = za8Var.f;
        }
        String str2 = strB;
        String str3 = e77.i(nu8Var.o(), Boolean.FALSE) ? "public" : "private";
        String strL = nu8Var.l();
        if (strL == null) {
            strL = za8Var.l;
        }
        String str4 = strL;
        Integer numD = nu8Var.d();
        int iIntValue = numD != null ? numD.intValue() : za8Var.m;
        String strE = nu8Var.e();
        if (strE == null) {
            strE = za8Var.o;
        }
        Object objI = this.c.i(za8.a(za8Var, null, str, str2, str3, false, false, null, null, str4, iIntValue, strE, nu8Var.m(), null, null, 993167), cw8Var);
        return objI == jc3.q ? objI : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:109:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:111:0x0305  */
    /* JADX WARN: Code duplicated, block: B:117:0x0334 A[LOOP:2: B:116:0x0332->B:117:0x0334, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0353  */
    /* JADX WARN: Code duplicated, block: B:121:0x0368  */
    /* JADX WARN: Code duplicated, block: B:123:0x036b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0379  */
    /* JADX WARN: Code duplicated, block: B:132:0x0389  */
    /* JADX WARN: Code duplicated, block: B:134:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:140:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:142:0x0404  */
    /* JADX WARN: Code duplicated, block: B:161:0x047d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0484  */
    /* JADX WARN: Code duplicated, block: B:167:0x0499  */
    /* JADX WARN: Code duplicated, block: B:169:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:171:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:172:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:174:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:175:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:178:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:180:0x04da  */
    /* JADX WARN: Code duplicated, block: B:187:0x0541  */
    /* JADX WARN: Code duplicated, block: B:190:0x054a  */
    /* JADX WARN: Code duplicated, block: B:191:0x054f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0487 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0505 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0497 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:41:0x0110  */
    /* JADX WARN: Code duplicated, block: B:45:0x0127  */
    /* JADX WARN: Code duplicated, block: B:46:0x012c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0140  */
    /* JADX WARN: Code duplicated, block: B:53:0x0150 A[LOOP:7: B:51:0x014a->B:53:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x018c  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a9 A[LOOP:6: B:58:0x01a3->B:60:0x01a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x0210 A[LOOP:0: B:66:0x020a->B:68:0x0210, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0254  */
    /* JADX WARN: Code duplicated, block: B:74:0x025c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0268  */
    /* JADX WARN: Code duplicated, block: B:77:0x0272  */
    /* JADX WARN: Code duplicated, block: B:79:0x0276  */
    /* JADX WARN: Code duplicated, block: B:81:0x0281  */
    /* JADX WARN: Code duplicated, block: B:83:0x0285  */
    /* JADX WARN: Code duplicated, block: B:85:0x028a  */
    /* JADX WARN: Code duplicated, block: B:87:0x028f  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:90:0x029a  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b7  */
    /* JADX WARN: Instruction removed from duplicated block: B:132:0x0389, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:134:0x03ae, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x0150, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x01a9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0210, please report this as an issue */
    public final Object z(String str, List list, boolean z, la3 la3Var) {
        ew8 ew8Var;
        long j;
        List list2;
        boolean z2;
        Object objC;
        String str2;
        boolean z3;
        List list3;
        List list4;
        za8 za8Var;
        boolean z4;
        n1d n1dVar;
        Iterator it;
        Long l;
        Long l2;
        long jLongValue;
        int iQ;
        LinkedHashMap linkedHashMap;
        Iterator it2;
        Object objM;
        List list5;
        boolean z5;
        boolean z6;
        LinkedHashMap linkedHashMap2;
        n1d n1dVar2;
        ArrayList arrayList;
        Iterator it3;
        Set setD1;
        Object objS;
        Set set;
        boolean z7;
        List list6;
        boolean z8;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it4;
        int i;
        boolean z9;
        boolean z10;
        jc3 jc3Var;
        ArrayList arrayList4;
        int size;
        int i2;
        Set setD2;
        int size2;
        boolean z11;
        boolean z12;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int size3;
        int i3;
        ArrayList arrayList7;
        int size4;
        int i4;
        fw8 fw8Var;
        boolean z13;
        boolean z14;
        ArrayList arrayList8;
        ArrayList arrayList9;
        k3b k3bVar;
        pb8 pb8Var;
        pb8 pb8VarA;
        long j2;
        String str3;
        zu8 zu8Var;
        long jLongValue2;
        String strD;
        long j3;
        int i5;
        String str4;
        pb8 pb8Var2;
        pb8 pb8Var3;
        wh9 wh9Var;
        String str5;
        Object next;
        int i6;
        String strC;
        String lowerCase;
        jc3 jc3Var2;
        wh9 wh9Var2;
        iji ijiVar;
        Integer numH;
        int iHashCode;
        int size5;
        String str6 = str;
        if (la3Var instanceof ew8) {
            ew8Var = (ew8) la3Var;
            int i7 = ew8Var.I;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                ew8Var.I = i7 - Integer.MIN_VALUE;
            } else {
                ew8Var = new ew8(this, la3Var);
            }
        } else {
            ew8Var = new ew8(this, la3Var);
        }
        ew8 ew8Var2 = ew8Var;
        Object obj = ew8Var2.G;
        int i8 = ew8Var2.I;
        utg utgVar = this.b;
        jc3 jc3Var3 = jc3.q;
        if (i8 == 0) {
            j = 1;
            d26.N(obj);
            ew8Var2.v = str6;
            list2 = list;
            ew8Var2.w = list2;
            z2 = z;
            ew8Var2.D = z2;
            ew8Var2.I = 1;
            objC = this.d.c(str6, ew8Var2);
            if (objC != jc3Var3) {
            }
            return jc3Var3;
        }
        if (i8 == 1) {
            j = 1;
            boolean z15 = ew8Var2.D;
            List list7 = ew8Var2.w;
            String str7 = ew8Var2.v;
            d26.N(obj);
            z2 = z15;
            str6 = str7;
            objC = obj;
            list2 = list7;
        } else {
            if (i8 == 2) {
                j = 1;
                z3 = ew8Var2.D;
                list3 = ew8Var2.x;
                list4 = ew8Var2.w;
                str2 = ew8Var2.v;
                d26.N(obj);
                za8Var = (za8) obj;
                if (za8Var == null && za8Var.q) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                n1dVar = new n1d();
                it = list3.iterator();
                if (it.hasNext()) {
                    l = new Long(((pb8) it.next()).o);
                    while (it.hasNext()) {
                        l2 = new Long(((pb8) it.next()).o);
                        if (l.compareTo(l2) < 0) {
                            l = l2;
                        }
                    }
                } else {
                    l = null;
                }
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                n1dVar.q = jLongValue + j;
                iQ = kk8.Q(rl2.t0(list3, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                linkedHashMap = new LinkedHashMap(iQ);
                for (it2 = list3.iterator(); it2.hasNext(); it2 = it2) {
                    Object next2 = it2.next();
                    pb8 pb8Var4 = (pb8) next2;
                    linkedHashMap.put(pb8Var4.c + ":" + pb8Var4.d, next2);
                }
                ew8Var2.v = str2;
                ew8Var2.w = list4;
                ew8Var2.x = list3;
                ew8Var2.y = n1dVar;
                ew8Var2.z = linkedHashMap;
                ew8Var2.D = z3;
                ew8Var2.E = z4;
                ew8Var2.I = 3;
                objM = utgVar.m(str2, ew8Var2);
                if (objM != jc3Var3) {
                    list5 = list3;
                    z5 = z3;
                    z6 = z4;
                    obj = objM;
                    linkedHashMap2 = linkedHashMap;
                    n1dVar2 = n1dVar;
                    Iterable iterable = (Iterable) obj;
                    arrayList = new ArrayList(rl2.t0(iterable, 10));
                    for (it3 = iterable.iterator(); it3.hasNext(); it3 = it3) {
                        ebb ebbVar = (ebb) it3.next();
                        arrayList.add(ebbVar.b() + ":" + ebbVar.a());
                    }
                    setD1 = ql2.D1(arrayList);
                    ew8Var2.v = str2;
                    ew8Var2.w = list4;
                    ew8Var2.x = list5;
                    ew8Var2.y = n1dVar2;
                    ew8Var2.z = linkedHashMap2;
                    ew8Var2.A = setD1;
                    ew8Var2.D = z5;
                    ew8Var2.E = z6;
                    ew8Var2.I = 4;
                    objS = utgVar.s(str2, ew8Var2);
                    if (objS != jc3Var3) {
                        set = setD1;
                        obj = objS;
                        z7 = z6;
                        list6 = list5;
                        z8 = z5;
                        Iterable<ebb> iterable2 = (Iterable) obj;
                        arrayList2 = new ArrayList(rl2.t0(iterable2, 10));
                        for (ebb ebbVar2 : iterable2) {
                            arrayList2.add(ebbVar2.b() + ":" + ebbVar2.a());
                            list6 = list6;
                        }
                        List list8 = list6;
                        Set setD3 = ql2.D1(arrayList2);
                        gu3 gu3Var = gu3.a;
                        String strB = gu3.B();
                        arrayList3 = new ArrayList();
                        it4 = list4.iterator();
                        i = 0;
                        while (it4.hasNext()) {
                            next = it4.next();
                            i6 = i + 1;
                            if (i >= 0) {
                                bn1.b0();
                                throw null;
                            }
                            zu8 zu8Var2 = (zu8) next;
                            Iterator it5 = it4;
                            strC = zu8Var2.c();
                            List list9 = list4;
                            if (strC != null) {
                                lowerCase = strC.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                            } else {
                                lowerCase = null;
                            }
                            if (lowerCase != null) {
                                iHashCode = lowerCase.hashCode();
                                jc3Var2 = jc3Var3;
                                if (iHashCode != -905838985) {
                                    if (iHashCode != 3714) {
                                        if (iHashCode != 3529469) {
                                            if (iHashCode != 104087344) {
                                            }
                                        } else if (!lowerCase.equals("show")) {
                                            wh9Var2 = wh9.u;
                                        }
                                    } else if (!lowerCase.equals("tv")) {
                                        wh9Var2 = wh9.u;
                                    }
                                } else if (lowerCase.equals("series")) {
                                    wh9Var2 = wh9.u;
                                }
                                if (wh9Var2 != null) {
                                    z8 = z8;
                                    ijiVar = null;
                                } else {
                                    z8 = z8;
                                    ijiVar = null;
                                }
                                if (ijiVar != null) {
                                    arrayList3.add(ijiVar);
                                }
                                it4 = it5;
                                list4 = list9;
                                i = i6;
                                jc3Var3 = jc3Var2;
                                z7 = z7;
                                z8 = z8;
                            } else {
                                jc3Var2 = jc3Var3;
                            }
                            wh9Var2 = null;
                            if (wh9Var2 != null) {
                                z8 = z8;
                                ijiVar = null;
                            } else {
                                z8 = z8;
                                ijiVar = null;
                            }
                            if (ijiVar != null) {
                                arrayList3.add(ijiVar);
                            }
                            it4 = it5;
                            list4 = list9;
                            i = i6;
                            jc3Var3 = jc3Var2;
                            z7 = z7;
                            z8 = z8;
                        }
                        List list10 = list4;
                        z9 = z7;
                        z10 = z8;
                        jc3Var = jc3Var3;
                        arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                        size = arrayList3.size();
                        i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList3.get(i2);
                            i2++;
                            arrayList4.add((String) ((iji) obj2).q);
                        }
                        setD2 = ql2.D1(arrayList4);
                        size2 = list10.size() - arrayList3.size();
                        if (size2 > 0) {
                            z11 = false;
                            leg.X0(this.h.a, null, tb2.n("List ", str2, ": ", size2, " remote rows have no usable media type"), false);
                        } else {
                            z11 = false;
                        }
                        if (z10) {
                            z12 = z11;
                        } else {
                            z12 = z11;
                        }
                        arrayList5 = new ArrayList();
                        for (Object obj3 : list8) {
                            pb8Var3 = (pb8) obj3;
                            wh9Var = pb8Var3.c;
                            str5 = pb8Var3.d;
                            String str8 = str2;
                            if (!setD2.contains(wh9Var + ":" + str5)) {
                                if (!set.contains(pb8Var3.c + ":" + str5)) {
                                    arrayList5.add(obj3);
                                }
                            }
                            str2 = str8;
                        }
                        String str9 = str2;
                        arrayList6 = new ArrayList();
                        size3 = arrayList3.size();
                        i3 = 0;
                        while (i3 < size3) {
                            Object obj4 = arrayList3.get(i3);
                            i5 = i3 + 1;
                            iji ijiVar2 = (iji) obj4;
                            str4 = (String) ijiVar2.q;
                            wh9 wh9Var3 = (wh9) ijiVar2.t;
                            k3b k3bVar2 = (k3b) ijiVar2.u;
                            zu8 zu8Var3 = (zu8) k3bVar2.q;
                            long jLongValue3 = ((Number) k3bVar2.t).longValue();
                            if (linkedHashMap2.containsKey(str4)) {
                                size3 = size3;
                                i5 = i5;
                                pb8Var2 = null;
                            } else {
                                size3 = size3;
                                i5 = i5;
                                pb8Var2 = null;
                            }
                            if (pb8Var2 != null) {
                                arrayList6.add(pb8Var2);
                            }
                            size3 = size3;
                            i3 = i5;
                        }
                        arrayList7 = new ArrayList();
                        size4 = arrayList3.size();
                        i4 = 0;
                        while (i4 < size4) {
                            Object obj5 = arrayList3.get(i4);
                            i4++;
                            iji ijiVar3 = (iji) obj5;
                            String str10 = (String) ijiVar3.q;
                            k3bVar = (k3b) ijiVar3.u;
                            pb8Var = (pb8) linkedHashMap2.get(str10);
                            if (pb8Var != null) {
                                j2 = pb8Var.o;
                                str3 = pb8Var.f;
                                zu8Var = (zu8) k3bVar.q;
                                jLongValue2 = ((Number) k3bVar.t).longValue();
                                if (str3 == null) {
                                    strD = zu8Var.d();
                                } else {
                                    strD = str3;
                                }
                                if (z9) {
                                    j3 = j2;
                                } else {
                                    j3 = jLongValue2;
                                }
                                if (j2 == j3) {
                                }
                                pb8VarA = pb8.a(pb8Var, strD, null, null, null, null, null, null, j3, null, null, null, null, null, false, null, null, 16760799);
                            } else {
                                pb8VarA = null;
                            }
                            if (pb8VarA != null) {
                                arrayList7.add(pb8VarA);
                            }
                        }
                        z13 = z12;
                        fw8Var = new fw8(z13, arrayList5, arrayList7, this, arrayList6, str9, null, (byte) 0);
                        ew8Var2.v = null;
                        ew8Var2.w = null;
                        ew8Var2.x = null;
                        ew8Var2.y = null;
                        ew8Var2.z = null;
                        ew8Var2.A = null;
                        ew8Var2.B = arrayList5;
                        ew8Var2.C = arrayList6;
                        ew8Var2.D = z10;
                        ew8Var2.E = z9;
                        ew8Var2.F = z13;
                        ew8Var2.I = 5;
                        if (this.f.a(ew8Var2, fw8Var) == jc3Var) {
                            return jc3Var;
                        }
                        z14 = z13;
                        arrayList8 = arrayList5;
                        arrayList9 = arrayList6;
                    }
                }
                return jc3Var3;
            }
            if (i8 == 3) {
                j = 1;
                z6 = ew8Var2.E;
                z5 = ew8Var2.D;
                LinkedHashMap linkedHashMap3 = ew8Var2.z;
                n1d n1dVar3 = ew8Var2.y;
                List list11 = ew8Var2.x;
                List list12 = ew8Var2.w;
                String str11 = ew8Var2.v;
                d26.N(obj);
                linkedHashMap2 = linkedHashMap3;
                list4 = list12;
                list5 = list11;
                n1dVar2 = n1dVar3;
                str2 = str11;
                Iterable iterable3 = (Iterable) obj;
                arrayList = new ArrayList(rl2.t0(iterable3, 10));
                while (it3.hasNext()) {
                    ebb ebbVar3 = (ebb) it3.next();
                    arrayList.add(ebbVar3.b() + ":" + ebbVar3.a());
                }
                setD1 = ql2.D1(arrayList);
                ew8Var2.v = str2;
                ew8Var2.w = list4;
                ew8Var2.x = list5;
                ew8Var2.y = n1dVar2;
                ew8Var2.z = linkedHashMap2;
                ew8Var2.A = setD1;
                ew8Var2.D = z5;
                ew8Var2.E = z6;
                ew8Var2.I = 4;
                objS = utgVar.s(str2, ew8Var2);
                if (objS != jc3Var3) {
                    set = setD1;
                    obj = objS;
                    z7 = z6;
                    list6 = list5;
                    z8 = z5;
                    Iterable<ebb> iterable4 = (Iterable) obj;
                    arrayList2 = new ArrayList(rl2.t0(iterable4, 10));
                    while (r1.hasNext()) {
                        arrayList2.add(ebbVar2.b() + ":" + ebbVar2.a());
                        list6 = list6;
                    }
                    List list13 = list6;
                    Set setD4 = ql2.D1(arrayList2);
                    gu3 gu3Var2 = gu3.a;
                    String strB2 = gu3.B();
                    arrayList3 = new ArrayList();
                    it4 = list4.iterator();
                    i = 0;
                    while (it4.hasNext()) {
                        next = it4.next();
                        i6 = i + 1;
                        if (i >= 0) {
                            bn1.b0();
                            throw null;
                        }
                        zu8 zu8Var4 = (zu8) next;
                        Iterator it6 = it4;
                        strC = zu8Var4.c();
                        List list14 = list4;
                        if (strC != null) {
                            lowerCase = strC.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        } else {
                            lowerCase = null;
                        }
                        if (lowerCase != null) {
                            iHashCode = lowerCase.hashCode();
                            jc3Var2 = jc3Var3;
                            if (iHashCode != -905838985) {
                                if (iHashCode != 3714) {
                                    if (iHashCode != 3529469) {
                                        if (iHashCode != 104087344) {
                                        }
                                    } else if (!lowerCase.equals("show")) {
                                        wh9Var2 = wh9.u;
                                    }
                                } else if (!lowerCase.equals("tv")) {
                                    wh9Var2 = wh9.u;
                                }
                            } else if (lowerCase.equals("series")) {
                                wh9Var2 = wh9.u;
                            }
                            if (wh9Var2 != null) {
                                z8 = z8;
                                ijiVar = null;
                            } else {
                                z8 = z8;
                                ijiVar = null;
                            }
                            if (ijiVar != null) {
                                arrayList3.add(ijiVar);
                            }
                            it4 = it6;
                            list4 = list14;
                            i = i6;
                            jc3Var3 = jc3Var2;
                            z7 = z7;
                            z8 = z8;
                        } else {
                            jc3Var2 = jc3Var3;
                        }
                        wh9Var2 = null;
                        if (wh9Var2 != null) {
                            z8 = z8;
                            ijiVar = null;
                        } else {
                            z8 = z8;
                            ijiVar = null;
                        }
                        if (ijiVar != null) {
                            arrayList3.add(ijiVar);
                        }
                        it4 = it6;
                        list4 = list14;
                        i = i6;
                        jc3Var3 = jc3Var2;
                        z7 = z7;
                        z8 = z8;
                    }
                    List list15 = list4;
                    z9 = z7;
                    z10 = z8;
                    jc3Var = jc3Var3;
                    arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                    size = arrayList3.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList3.get(i2);
                        i2++;
                        arrayList4.add((String) ((iji) obj6).q);
                    }
                    setD2 = ql2.D1(arrayList4);
                    size2 = list15.size() - arrayList3.size();
                    if (size2 > 0) {
                        z11 = false;
                        leg.X0(this.h.a, null, tb2.n("List ", str2, ": ", size2, " remote rows have no usable media type"), false);
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        z12 = z11;
                    } else {
                        z12 = z11;
                    }
                    arrayList5 = new ArrayList();
                    while (r10.hasNext()) {
                        pb8Var3 = (pb8) obj3;
                        wh9Var = pb8Var3.c;
                        str5 = pb8Var3.d;
                        String str12 = str2;
                        if (!setD2.contains(wh9Var + ":" + str5)) {
                            if (!set.contains(pb8Var3.c + ":" + str5)) {
                                arrayList5.add(obj3);
                            }
                        }
                        str2 = str12;
                    }
                    String str13 = str2;
                    arrayList6 = new ArrayList();
                    size3 = arrayList3.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj7 = arrayList3.get(i3);
                        i5 = i3 + 1;
                        iji ijiVar4 = (iji) obj7;
                        str4 = (String) ijiVar4.q;
                        wh9 wh9Var4 = (wh9) ijiVar4.t;
                        k3b k3bVar3 = (k3b) ijiVar4.u;
                        zu8 zu8Var5 = (zu8) k3bVar3.q;
                        long jLongValue4 = ((Number) k3bVar3.t).longValue();
                        if (linkedHashMap2.containsKey(str4)) {
                            size3 = size3;
                            i5 = i5;
                            pb8Var2 = null;
                        } else {
                            size3 = size3;
                            i5 = i5;
                            pb8Var2 = null;
                        }
                        if (pb8Var2 != null) {
                            arrayList6.add(pb8Var2);
                        }
                        size3 = size3;
                        i3 = i5;
                    }
                    arrayList7 = new ArrayList();
                    size4 = arrayList3.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj8 = arrayList3.get(i4);
                        i4++;
                        iji ijiVar5 = (iji) obj8;
                        String str14 = (String) ijiVar5.q;
                        k3bVar = (k3b) ijiVar5.u;
                        pb8Var = (pb8) linkedHashMap2.get(str14);
                        if (pb8Var != null) {
                            j2 = pb8Var.o;
                            str3 = pb8Var.f;
                            zu8Var = (zu8) k3bVar.q;
                            jLongValue2 = ((Number) k3bVar.t).longValue();
                            if (str3 == null) {
                                strD = zu8Var.d();
                            } else {
                                strD = str3;
                            }
                            if (z9) {
                                j3 = j2;
                            } else {
                                j3 = jLongValue2;
                            }
                            if (j2 == j3) {
                            }
                            pb8VarA = pb8.a(pb8Var, strD, null, null, null, null, null, null, j3, null, null, null, null, null, false, null, null, 16760799);
                        } else {
                            pb8VarA = null;
                        }
                        if (pb8VarA != null) {
                            arrayList7.add(pb8VarA);
                        }
                    }
                    z13 = z12;
                    fw8Var = new fw8(z13, arrayList5, arrayList7, this, arrayList6, str13, null, (byte) 0);
                    ew8Var2.v = null;
                    ew8Var2.w = null;
                    ew8Var2.x = null;
                    ew8Var2.y = null;
                    ew8Var2.z = null;
                    ew8Var2.A = null;
                    ew8Var2.B = arrayList5;
                    ew8Var2.C = arrayList6;
                    ew8Var2.D = z10;
                    ew8Var2.E = z9;
                    ew8Var2.F = z13;
                    ew8Var2.I = 5;
                    if (this.f.a(ew8Var2, fw8Var) == jc3Var) {
                        return jc3Var;
                    }
                    z14 = z13;
                    arrayList8 = arrayList5;
                    arrayList9 = arrayList6;
                }
                return jc3Var3;
            }
            if (i8 == 4) {
                z6 = ew8Var2.E;
                z5 = ew8Var2.D;
                set = ew8Var2.A;
                linkedHashMap2 = ew8Var2.z;
                n1dVar2 = ew8Var2.y;
                list5 = ew8Var2.x;
                j = 1;
                list4 = ew8Var2.w;
                str2 = ew8Var2.v;
                d26.N(obj);
                z7 = z6;
                list6 = list5;
                z8 = z5;
                Iterable<ebb> iterable5 = (Iterable) obj;
                arrayList2 = new ArrayList(rl2.t0(iterable5, 10));
                while (r1.hasNext()) {
                    arrayList2.add(ebbVar2.b() + ":" + ebbVar2.a());
                    list6 = list6;
                }
                List list16 = list6;
                Set setD5 = ql2.D1(arrayList2);
                gu3 gu3Var3 = gu3.a;
                String strB3 = gu3.B();
                arrayList3 = new ArrayList();
                it4 = list4.iterator();
                i = 0;
                while (it4.hasNext()) {
                    next = it4.next();
                    i6 = i + 1;
                    if (i >= 0) {
                        bn1.b0();
                        throw null;
                    }
                    zu8 zu8Var6 = (zu8) next;
                    Iterator it7 = it4;
                    strC = zu8Var6.c();
                    List list17 = list4;
                    if (strC != null) {
                        lowerCase = strC.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } else {
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        iHashCode = lowerCase.hashCode();
                        jc3Var2 = jc3Var3;
                        if (iHashCode != -905838985) {
                            if (iHashCode != 3714) {
                                if (iHashCode != 3529469) {
                                    if (iHashCode != 104087344 && lowerCase.equals("movie")) {
                                        wh9Var2 = wh9.t;
                                    }
                                } else if (!lowerCase.equals("show")) {
                                    wh9Var2 = wh9.u;
                                }
                            } else if (!lowerCase.equals("tv")) {
                                wh9Var2 = wh9.u;
                            }
                        } else if (lowerCase.equals("series")) {
                            wh9Var2 = wh9.u;
                        }
                        if (wh9Var2 != null || (numH = zu8Var6.h()) == null) {
                            z8 = z8;
                            ijiVar = null;
                        } else {
                            String str15 = wh9Var2 + ":" + numH.intValue();
                            Long lE = zu8Var6.e();
                            ijiVar = new iji(str15, wh9Var2, new k3b(zu8Var6, new Long(lE != null ? lE.longValue() : i)));
                        }
                        if (ijiVar != null) {
                            arrayList3.add(ijiVar);
                        }
                        it4 = it7;
                        list4 = list17;
                        i = i6;
                        jc3Var3 = jc3Var2;
                        z7 = z7;
                        z8 = z8;
                    } else {
                        jc3Var2 = jc3Var3;
                    }
                    wh9Var2 = null;
                    if (wh9Var2 != null) {
                        z8 = z8;
                        ijiVar = null;
                    } else {
                        z8 = z8;
                        ijiVar = null;
                    }
                    if (ijiVar != null) {
                        arrayList3.add(ijiVar);
                    }
                    it4 = it7;
                    list4 = list17;
                    i = i6;
                    jc3Var3 = jc3Var2;
                    z7 = z7;
                    z8 = z8;
                }
                List list18 = list4;
                z9 = z7;
                z10 = z8;
                jc3Var = jc3Var3;
                arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                size = arrayList3.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj9 = arrayList3.get(i2);
                    i2++;
                    arrayList4.add((String) ((iji) obj9).q);
                }
                setD2 = ql2.D1(arrayList4);
                size2 = list18.size() - arrayList3.size();
                if (size2 > 0) {
                    z11 = false;
                    leg.X0(this.h.a, null, tb2.n("List ", str2, ": ", size2, " remote rows have no usable media type"), false);
                } else {
                    z11 = false;
                }
                if (z10 || (arrayList3.isEmpty() && !list18.isEmpty())) {
                    z12 = z11;
                } else {
                    z12 = true;
                }
                arrayList5 = new ArrayList();
                while (r10.hasNext()) {
                    pb8Var3 = (pb8) obj3;
                    wh9Var = pb8Var3.c;
                    str5 = pb8Var3.d;
                    String str16 = str2;
                    if (!setD2.contains(wh9Var + ":" + str5)) {
                        if (!set.contains(pb8Var3.c + ":" + str5)) {
                            arrayList5.add(obj3);
                        }
                    }
                    str2 = str16;
                }
                String str17 = str2;
                arrayList6 = new ArrayList();
                size3 = arrayList3.size();
                i3 = 0;
                while (i3 < size3) {
                    Object obj10 = arrayList3.get(i3);
                    i5 = i3 + 1;
                    iji ijiVar6 = (iji) obj10;
                    str4 = (String) ijiVar6.q;
                    wh9 wh9Var5 = (wh9) ijiVar6.t;
                    k3b k3bVar4 = (k3b) ijiVar6.u;
                    zu8 zu8Var7 = (zu8) k3bVar4.q;
                    long jLongValue5 = ((Number) k3bVar4.t).longValue();
                    if (linkedHashMap2.containsKey(str4) || setD5.contains(str4)) {
                        size3 = size3;
                        i5 = i5;
                        pb8Var2 = null;
                    } else {
                        String strValueOf = String.valueOf(zu8Var7.h());
                        String strG = zu8Var7.g();
                        if (strG == null) {
                            strG = "";
                        }
                        String str18 = strG;
                        String strD2 = zu8Var7.d();
                        Integer numF = zu8Var7.f();
                        if (z9) {
                            jLongValue5 = n1dVar2.q;
                            n1dVar2.q = jLongValue5 + j;
                        }
                        long j4 = jLongValue5;
                        Integer numH2 = zu8Var7.h();
                        zs8 zs8VarB = zu8Var7.b();
                        String strA = zs8VarB != null ? zs8VarB.a() : null;
                        zs8 zs8VarB2 = zu8Var7.b();
                        pb8Var2 = new pb8(str17, wh9Var5, strValueOf, str18, strD2, numF, (String) null, (Double) null, (String) null, (Integer) null, (Integer) null, (Integer) null, strB3, j4, (String) null, strA, numH2, (String) null, zs8VarB2 != null ? zs8VarB2.e() : null, false, (String) null, (Integer) null, (String) null, 16031617);
                    }
                    if (pb8Var2 != null) {
                        arrayList6.add(pb8Var2);
                    }
                    size3 = size3;
                    i3 = i5;
                }
                arrayList7 = new ArrayList();
                size4 = arrayList3.size();
                i4 = 0;
                while (i4 < size4) {
                    Object obj11 = arrayList3.get(i4);
                    i4++;
                    iji ijiVar7 = (iji) obj11;
                    String str19 = (String) ijiVar7.q;
                    k3bVar = (k3b) ijiVar7.u;
                    pb8Var = (pb8) linkedHashMap2.get(str19);
                    if (pb8Var != null) {
                        j2 = pb8Var.o;
                        str3 = pb8Var.f;
                        zu8Var = (zu8) k3bVar.q;
                        jLongValue2 = ((Number) k3bVar.t).longValue();
                        if (str3 == null) {
                            strD = zu8Var.d();
                        } else {
                            strD = str3;
                        }
                        if (z9) {
                            j3 = j2;
                        } else {
                            j3 = jLongValue2;
                        }
                        if (j2 == j3 || !e77.i(str3, strD)) {
                            pb8VarA = pb8.a(pb8Var, strD, null, null, null, null, null, null, j3, null, null, null, null, null, false, null, null, 16760799);
                        } else {
                            pb8VarA = null;
                        }
                    } else {
                        pb8VarA = null;
                    }
                    if (pb8VarA != null) {
                        arrayList7.add(pb8VarA);
                    }
                }
                z13 = z12;
                fw8Var = new fw8(z13, arrayList5, arrayList7, this, arrayList6, str17, null, (byte) 0);
                ew8Var2.v = null;
                ew8Var2.w = null;
                ew8Var2.x = null;
                ew8Var2.y = null;
                ew8Var2.z = null;
                ew8Var2.A = null;
                ew8Var2.B = arrayList5;
                ew8Var2.C = arrayList6;
                ew8Var2.D = z10;
                ew8Var2.E = z9;
                ew8Var2.F = z13;
                ew8Var2.I = 5;
                if (this.f.a(ew8Var2, fw8Var) == jc3Var) {
                    return jc3Var;
                }
                z14 = z13;
                arrayList8 = arrayList5;
                arrayList9 = arrayList6;
            } else {
                if (i8 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z14 = ew8Var2.F;
                arrayList9 = ew8Var2.C;
                arrayList8 = ew8Var2.B;
                Set set2 = ew8Var2.A;
                d26.N(obj);
            }
        }
        int size6 = arrayList9.size();
        if (z14) {
            size5 = arrayList8.size();
        } else {
            size5 = 0;
        }
        return new Integer(size6 + size5);
        List list19 = (List) objC;
        ew8Var2.v = str6;
        ew8Var2.w = list2;
        ew8Var2.x = list19;
        ew8Var2.D = z2;
        ew8Var2.I = 2;
        Object objD = this.c.d(str6, ew8Var2);
        if (objD != jc3Var3) {
            str2 = str6;
            z3 = z2;
            list3 = list19;
            list4 = list2;
            obj = objD;
            za8Var = (za8) obj;
            if (za8Var == null) {
                z4 = false;
            } else {
                z4 = false;
            }
            n1dVar = new n1d();
            it = list3.iterator();
            if (it.hasNext()) {
                l = null;
            } else {
                l = new Long(((pb8) it.next()).o);
                while (it.hasNext()) {
                    l2 = new Long(((pb8) it.next()).o);
                    if (l.compareTo(l2) < 0) {
                        l = l2;
                    }
                }
            }
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            n1dVar.q = jLongValue + j;
            iQ = kk8.Q(rl2.t0(list3, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            linkedHashMap = new LinkedHashMap(iQ);
            while (it2.hasNext()) {
                Object next3 = it2.next();
                pb8 pb8Var5 = (pb8) next3;
                linkedHashMap.put(pb8Var5.c + ":" + pb8Var5.d, next3);
            }
            ew8Var2.v = str2;
            ew8Var2.w = list4;
            ew8Var2.x = list3;
            ew8Var2.y = n1dVar;
            ew8Var2.z = linkedHashMap;
            ew8Var2.D = z3;
            ew8Var2.E = z4;
            ew8Var2.I = 3;
            objM = utgVar.m(str2, ew8Var2);
            if (objM != jc3Var3) {
                list5 = list3;
                z5 = z3;
                z6 = z4;
                obj = objM;
                linkedHashMap2 = linkedHashMap;
                n1dVar2 = n1dVar;
                Iterable iterable6 = (Iterable) obj;
                arrayList = new ArrayList(rl2.t0(iterable6, 10));
                while (it3.hasNext()) {
                    ebb ebbVar4 = (ebb) it3.next();
                    arrayList.add(ebbVar4.b() + ":" + ebbVar4.a());
                }
                setD1 = ql2.D1(arrayList);
                ew8Var2.v = str2;
                ew8Var2.w = list4;
                ew8Var2.x = list5;
                ew8Var2.y = n1dVar2;
                ew8Var2.z = linkedHashMap2;
                ew8Var2.A = setD1;
                ew8Var2.D = z5;
                ew8Var2.E = z6;
                ew8Var2.I = 4;
                objS = utgVar.s(str2, ew8Var2);
                if (objS != jc3Var3) {
                    set = setD1;
                    obj = objS;
                    z7 = z6;
                    list6 = list5;
                    z8 = z5;
                    Iterable<ebb> iterable7 = (Iterable) obj;
                    arrayList2 = new ArrayList(rl2.t0(iterable7, 10));
                    while (r1.hasNext()) {
                        arrayList2.add(ebbVar2.b() + ":" + ebbVar2.a());
                        list6 = list6;
                    }
                    List list110 = list6;
                    Set setD6 = ql2.D1(arrayList2);
                    gu3 gu3Var4 = gu3.a;
                    String strB4 = gu3.B();
                    arrayList3 = new ArrayList();
                    it4 = list4.iterator();
                    i = 0;
                    while (it4.hasNext()) {
                        next = it4.next();
                        i6 = i + 1;
                        if (i >= 0) {
                            bn1.b0();
                            throw null;
                        }
                        zu8 zu8Var8 = (zu8) next;
                        Iterator it8 = it4;
                        strC = zu8Var8.c();
                        List list111 = list4;
                        if (strC != null) {
                            lowerCase = strC.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        } else {
                            lowerCase = null;
                        }
                        if (lowerCase != null) {
                            iHashCode = lowerCase.hashCode();
                            jc3Var2 = jc3Var3;
                            if (iHashCode != -905838985) {
                                if (iHashCode != 3714) {
                                    if (iHashCode != 3529469) {
                                        if (iHashCode != 104087344) {
                                        }
                                    } else if (!lowerCase.equals("show")) {
                                        wh9Var2 = wh9.u;
                                    }
                                } else if (!lowerCase.equals("tv")) {
                                    wh9Var2 = wh9.u;
                                }
                            } else if (lowerCase.equals("series")) {
                                wh9Var2 = wh9.u;
                            }
                            if (wh9Var2 != null) {
                                z8 = z8;
                                ijiVar = null;
                            } else {
                                z8 = z8;
                                ijiVar = null;
                            }
                            if (ijiVar != null) {
                                arrayList3.add(ijiVar);
                            }
                            it4 = it8;
                            list4 = list111;
                            i = i6;
                            jc3Var3 = jc3Var2;
                            z7 = z7;
                            z8 = z8;
                        } else {
                            jc3Var2 = jc3Var3;
                        }
                        wh9Var2 = null;
                        if (wh9Var2 != null) {
                            z8 = z8;
                            ijiVar = null;
                        } else {
                            z8 = z8;
                            ijiVar = null;
                        }
                        if (ijiVar != null) {
                            arrayList3.add(ijiVar);
                        }
                        it4 = it8;
                        list4 = list111;
                        i = i6;
                        jc3Var3 = jc3Var2;
                        z7 = z7;
                        z8 = z8;
                    }
                    List list112 = list4;
                    z9 = z7;
                    z10 = z8;
                    jc3Var = jc3Var3;
                    arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                    size = arrayList3.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj12 = arrayList3.get(i2);
                        i2++;
                        arrayList4.add((String) ((iji) obj12).q);
                    }
                    setD2 = ql2.D1(arrayList4);
                    size2 = list112.size() - arrayList3.size();
                    if (size2 > 0) {
                        z11 = false;
                        leg.X0(this.h.a, null, tb2.n("List ", str2, ": ", size2, " remote rows have no usable media type"), false);
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        z12 = z11;
                    } else {
                        z12 = z11;
                    }
                    arrayList5 = new ArrayList();
                    while (r10.hasNext()) {
                        pb8Var3 = (pb8) obj3;
                        wh9Var = pb8Var3.c;
                        str5 = pb8Var3.d;
                        String str110 = str2;
                        if (!setD2.contains(wh9Var + ":" + str5)) {
                            if (!set.contains(pb8Var3.c + ":" + str5)) {
                                arrayList5.add(obj3);
                            }
                        }
                        str2 = str110;
                    }
                    String str111 = str2;
                    arrayList6 = new ArrayList();
                    size3 = arrayList3.size();
                    i3 = 0;
                    while (i3 < size3) {
                        Object obj13 = arrayList3.get(i3);
                        i5 = i3 + 1;
                        iji ijiVar8 = (iji) obj13;
                        str4 = (String) ijiVar8.q;
                        wh9 wh9Var6 = (wh9) ijiVar8.t;
                        k3b k3bVar5 = (k3b) ijiVar8.u;
                        zu8 zu8Var9 = (zu8) k3bVar5.q;
                        long jLongValue6 = ((Number) k3bVar5.t).longValue();
                        if (linkedHashMap2.containsKey(str4)) {
                            size3 = size3;
                            i5 = i5;
                            pb8Var2 = null;
                        } else {
                            size3 = size3;
                            i5 = i5;
                            pb8Var2 = null;
                        }
                        if (pb8Var2 != null) {
                            arrayList6.add(pb8Var2);
                        }
                        size3 = size3;
                        i3 = i5;
                    }
                    arrayList7 = new ArrayList();
                    size4 = arrayList3.size();
                    i4 = 0;
                    while (i4 < size4) {
                        Object obj14 = arrayList3.get(i4);
                        i4++;
                        iji ijiVar9 = (iji) obj14;
                        String str112 = (String) ijiVar9.q;
                        k3bVar = (k3b) ijiVar9.u;
                        pb8Var = (pb8) linkedHashMap2.get(str112);
                        if (pb8Var != null) {
                            j2 = pb8Var.o;
                            str3 = pb8Var.f;
                            zu8Var = (zu8) k3bVar.q;
                            jLongValue2 = ((Number) k3bVar.t).longValue();
                            if (str3 == null) {
                                strD = zu8Var.d();
                            } else {
                                strD = str3;
                            }
                            if (z9) {
                                j3 = j2;
                            } else {
                                j3 = jLongValue2;
                            }
                            if (j2 == j3) {
                            }
                            pb8VarA = pb8.a(pb8Var, strD, null, null, null, null, null, null, j3, null, null, null, null, null, false, null, null, 16760799);
                        } else {
                            pb8VarA = null;
                        }
                        if (pb8VarA != null) {
                            arrayList7.add(pb8VarA);
                        }
                    }
                    z13 = z12;
                    fw8Var = new fw8(z13, arrayList5, arrayList7, this, arrayList6, str111, null, (byte) 0);
                    ew8Var2.v = null;
                    ew8Var2.w = null;
                    ew8Var2.x = null;
                    ew8Var2.y = null;
                    ew8Var2.z = null;
                    ew8Var2.A = null;
                    ew8Var2.B = arrayList5;
                    ew8Var2.C = arrayList6;
                    ew8Var2.D = z10;
                    ew8Var2.E = z9;
                    ew8Var2.F = z13;
                    ew8Var2.I = 5;
                    if (this.f.a(ew8Var2, fw8Var) == jc3Var) {
                        return jc3Var;
                    }
                    z14 = z13;
                    arrayList8 = arrayList5;
                    arrayList9 = arrayList6;
                    int size7 = arrayList9.size();
                    if (z14) {
                        size5 = arrayList8.size();
                    } else {
                        size5 = 0;
                    }
                    return new Integer(size7 + size5);
                }
            }
        }
        return jc3Var3;
    }
}
