package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mv9 {
    public final tgd a;
    public final hi2 c = new hi2((byte) 3);
    public final ts0 b = new ts0(this, (byte) 21);
    public final ts0 d = new ts0(this, (byte) 22);

    public mv9(tgd tgdVar) {
        this.a = tgdVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x009f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r0.l(r1, r3) != r5) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object A(defpackage.mv9 r22, java.util.List r23, defpackage.la3 r24) {
        /*
            r0 = r22
            r1 = r23
            r2 = r24
            boolean r3 = r2 instanceof defpackage.pu9
            if (r3 == 0) goto L19
            r3 = r2
            pu9 r3 = (defpackage.pu9) r3
            int r4 = r3.A
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.A = r4
            goto L1e
        L19:
            pu9 r3 = new pu9
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.y
            int r4 = r3.A
            jc3 r5 = defpackage.jc3.q
            r6 = 2
            r7 = 1
            r8 = 0
            if (r4 == 0) goto L48
            if (r4 == r7) goto L3b
            if (r4 != r6) goto L35
            java.util.Iterator r0 = r3.x
            mv9 r1 = r3.v
            defpackage.d26.N(r2)
            goto L60
        L35:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r8
        L3b:
            java.util.List r0 = r3.w
            mv9 r1 = r3.v
            defpackage.d26.N(r2)
            r20 = r1
            r1 = r0
            r0 = r20
            goto L57
        L48:
            defpackage.d26.N(r2)
            r3.v = r0
            r3.w = r1
            r3.A = r7
            java.lang.Object r2 = r0.l(r1, r3)
            if (r2 == r5) goto La2
        L57:
            java.util.Iterator r1 = r1.iterator()
            r20 = r1
            r1 = r0
            r0 = r20
        L60:
            boolean r2 = r0.hasNext()
            woi r4 = defpackage.woi.a
            if (r2 == 0) goto La3
            java.lang.Object r2 = r0.next()
            n0a r2 = (defpackage.n0a) r2
            java.lang.String r9 = r2.b
            java.lang.String r10 = r2.f
            java.lang.Integer r11 = r2.g
            java.lang.Integer r12 = r2.c
            java.lang.String r13 = r2.d
            java.lang.String r14 = r2.l
            long r6 = r2.n
            r3.v = r1
            r3.w = r8
            r3.x = r0
            r2 = 2
            r3.A = r2
            tgd r15 = r1.a
            r17 = r9
            kv9 r9 = new kv9
            r18 = 0
            r19 = 1
            r20 = r6
            r6 = r15
            r15 = r20
            r9.<init>(r10, r11, r12, r13, r14, r15, r17, r18, r19)
            r7 = 0
            r10 = 1
            java.lang.Object r6 = defpackage.leg.M0(r3, r9, r6, r7, r10)
            if (r6 != r5) goto La0
            r4 = r6
        La0:
            if (r4 != r5) goto L60
        La2:
            return r5
        La3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv9.A(mv9, java.util.List, la3):java.lang.Object");
    }

    public static Object G(mv9 mv9Var, String str, Integer num, String str2, long j, boolean z, ojg ojgVar, int i) {
        Object objM0 = leg.M0(ojgVar, new hv9(num, null, str2, (i & 16) != 0 ? false : z, j, str, null, (byte) 0), mv9Var.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public static Object H(mv9 mv9Var, String str, Integer num, String str2, Double d, la3 la3Var, int i) {
        if ((i & 16) != 0) {
            d = null;
        }
        Object objM0 = leg.M0(la3Var, new iv9(num, d, str2, str, null, (byte) 0), mv9Var.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00df  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00e3 -> B:35:0x00e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object a(defpackage.mv9 r24, java.util.List r25, defpackage.la3 r26) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv9.a(mv9, java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0111 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static Object d(mv9 mv9Var, String str, String str2, Integer num, Integer num2, String str3, la3 la3Var) {
        lu9 lu9Var;
        Integer num3;
        String str4;
        String str5;
        Integer num4;
        String str6;
        mv9 mv9Var2;
        if (la3Var instanceof lu9) {
            lu9Var = (lu9) la3Var;
            int i = lu9Var.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                lu9Var.D = i - Integer.MIN_VALUE;
            } else {
                lu9Var = new lu9(mv9Var, la3Var);
            }
        } else {
            lu9Var = new lu9(mv9Var, la3Var);
        }
        Object obj = lu9Var.B;
        int i2 = lu9Var.D;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            lu9Var.v = mv9Var;
            lu9Var.w = str;
            lu9Var.x = str2;
            num3 = num;
            lu9Var.y = num3;
            lu9Var.z = num2;
            lu9Var.A = str3;
            lu9Var.D = 1;
            Object objE = mv9Var.e(str, lu9Var);
            if (objE != jc3Var) {
                str4 = str;
                str5 = str2;
                num4 = num2;
                str6 = str3;
                obj = objE;
                mv9Var2 = mv9Var;
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str7 = lu9Var.A;
        Integer num5 = lu9Var.z;
        num3 = lu9Var.y;
        String str8 = lu9Var.x;
        String str9 = lu9Var.w;
        mv9Var2 = lu9Var.v;
        d26.N(obj);
        str6 = str7;
        num4 = num5;
        str5 = str8;
        str4 = str9;
        Integer num6 = num3;
        n0a n0aVar = (n0a) obj;
        if (n0aVar == null) {
            n0a n0aVar2 = new n0a(str4, num4, str6, (String) null, str5, num6, (d3j) null, (Integer) null, (Double) null, (String) null, (String) null, (String) null, 0L, (Integer) null, (Double) null, (String) null, (Long) null, 0, false, false, 2097041);
            lu9Var.v = null;
            lu9Var.w = null;
            lu9Var.x = null;
            lu9Var.y = null;
            lu9Var.z = null;
            lu9Var.A = null;
            lu9Var.D = 2;
            if (mv9Var2.I(n0aVar2, lu9Var) == jc3Var) {
                return jc3Var;
            }
            return woiVar;
        }
        Integer num7 = num4;
        String str10 = str6;
        if (n0aVar.f.length() == 0 || (num7 != null && n0aVar.c == null) || (str10 != null && n0aVar.d == null)) {
            lu9Var.v = null;
            lu9Var.w = null;
            lu9Var.x = null;
            lu9Var.y = null;
            lu9Var.z = null;
            lu9Var.A = null;
            lu9Var.D = 3;
            Object objM0 = leg.M0(lu9Var, new ju6((Object) str5, (Object) num6, (Serializable) num7, (Object) str10, (Serializable) str4, (ja3) null, (byte) 3), mv9Var2.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x0087 A[LOOP:0: B:19:0x005e->B:24:0x0087, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r0.l(r1, r3) != r8) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object u(defpackage.mv9 r18, java.util.List r19, defpackage.la3 r20) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            boolean r3 = r2 instanceof defpackage.mu9
            if (r3 == 0) goto L19
            r3 = r2
            mu9 r3 = (defpackage.mu9) r3
            int r4 = r3.A
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.A = r4
            goto L1e
        L19:
            mu9 r3 = new mu9
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.y
            int r4 = r3.A
            r5 = 2
            r6 = 1
            r7 = 0
            jc3 r8 = defpackage.jc3.q
            if (r4 == 0) goto L49
            if (r4 == r6) goto L3c
            if (r4 != r5) goto L36
            java.util.Iterator r0 = r3.x
            mv9 r1 = r3.v
            defpackage.d26.N(r2)
            r9 = r1
            goto L5e
        L36:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r7
        L3c:
            java.util.List r0 = r3.w
            mv9 r1 = r3.v
            defpackage.d26.N(r2)
            r17 = r1
            r1 = r0
            r0 = r17
            goto L58
        L49:
            defpackage.d26.N(r2)
            r3.v = r0
            r3.w = r1
            r3.A = r6
            java.lang.Object r2 = r0.l(r1, r3)
            if (r2 == r8) goto L86
        L58:
            java.util.Iterator r1 = r1.iterator()
            r9 = r0
            r0 = r1
        L5e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8a
            java.lang.Object r1 = r0.next()
            n0a r1 = (defpackage.n0a) r1
            java.lang.String r10 = r1.b
            java.lang.Integer r11 = r1.c
            java.lang.String r12 = r1.d
            java.lang.Integer r13 = r1.o
            java.lang.Double r14 = r1.p
            java.lang.String r15 = r1.q
            r3.v = r9
            r3.w = r7
            r3.x = r0
            r3.A = r5
            r16 = r3
            java.lang.Object r1 = r9.D(r10, r11, r12, r13, r14, r15, r16)
            if (r1 != r8) goto L87
        L86:
            return r8
        L87:
            r3 = r16
            goto L5e
        L8a:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv9.u(mv9, java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x0092  */
    /* JADX WARN: Code duplicated, block: B:27:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r0.l(r1, r3) != r5) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object w(defpackage.mv9 r19, java.util.ArrayList r20, defpackage.la3 r21) {
        /*
            r0 = r19
            r1 = r20
            r2 = r21
            boolean r3 = r2 instanceof defpackage.nu9
            if (r3 == 0) goto L19
            r3 = r2
            nu9 r3 = (defpackage.nu9) r3
            int r4 = r3.A
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.A = r4
            goto L1e
        L19:
            nu9 r3 = new nu9
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.y
            int r4 = r3.A
            jc3 r5 = defpackage.jc3.q
            r6 = 2
            r7 = 1
            r8 = 0
            if (r4 == 0) goto L48
            if (r4 == r7) goto L3b
            if (r4 != r6) goto L35
            java.util.Iterator r0 = r3.x
            mv9 r1 = r3.v
            defpackage.d26.N(r2)
            goto L60
        L35:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r8
        L3b:
            java.util.ArrayList r0 = r3.w
            mv9 r1 = r3.v
            defpackage.d26.N(r2)
            r18 = r1
            r1 = r0
            r0 = r18
            goto L57
        L48:
            defpackage.d26.N(r2)
            r3.v = r0
            r3.w = r1
            r3.A = r7
            java.lang.Object r2 = r0.l(r1, r3)
            if (r2 == r5) goto L95
        L57:
            java.util.Iterator r1 = r1.iterator()
            r18 = r1
            r1 = r0
            r0 = r18
        L60:
            boolean r2 = r0.hasNext()
            woi r4 = defpackage.woi.a
            if (r2 == 0) goto L96
            java.lang.Object r2 = r0.next()
            n0a r2 = (defpackage.n0a) r2
            java.lang.String r15 = r2.b
            java.lang.Integer r10 = r2.i
            java.lang.Double r11 = r2.j
            java.lang.String r12 = r2.m
            long r13 = r2.n
            r3.v = r1
            r3.w = r8
            r3.x = r0
            r3.A = r6
            tgd r2 = r1.a
            qu9 r9 = new qu9
            r16 = 0
            r17 = 0
            r9.<init>(r10, r11, r12, r13, r15, r16, r17)
            r10 = 0
            java.lang.Object r2 = defpackage.leg.M0(r3, r9, r2, r10, r7)
            if (r2 != r5) goto L93
            r4 = r2
        L93:
            if (r4 != r5) goto L60
        L95:
            return r5
        L96:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv9.w(mv9, java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x009f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r0.l(r1, r3) != r5) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object y(defpackage.mv9 r22, java.util.List r23, defpackage.la3 r24) {
        /*
            r0 = r22
            r1 = r23
            r2 = r24
            boolean r3 = r2 instanceof defpackage.ou9
            if (r3 == 0) goto L19
            r3 = r2
            ou9 r3 = (defpackage.ou9) r3
            int r4 = r3.A
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.A = r4
            goto L1e
        L19:
            ou9 r3 = new ou9
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.y
            int r4 = r3.A
            jc3 r5 = defpackage.jc3.q
            r6 = 2
            r7 = 1
            r8 = 0
            if (r4 == 0) goto L48
            if (r4 == r7) goto L3b
            if (r4 != r6) goto L35
            java.util.Iterator r0 = r3.x
            mv9 r1 = r3.v
            defpackage.d26.N(r2)
            goto L60
        L35:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r8
        L3b:
            java.util.List r0 = r3.w
            mv9 r1 = r3.v
            defpackage.d26.N(r2)
            r20 = r1
            r1 = r0
            r0 = r20
            goto L57
        L48:
            defpackage.d26.N(r2)
            r3.v = r0
            r3.w = r1
            r3.A = r7
            java.lang.Object r2 = r0.l(r1, r3)
            if (r2 == r5) goto La2
        L57:
            java.util.Iterator r1 = r1.iterator()
            r20 = r1
            r1 = r0
            r0 = r20
        L60:
            boolean r2 = r0.hasNext()
            woi r4 = defpackage.woi.a
            if (r2 == 0) goto La3
            java.lang.Object r2 = r0.next()
            n0a r2 = (defpackage.n0a) r2
            java.lang.String r9 = r2.b
            java.lang.String r10 = r2.f
            java.lang.Integer r11 = r2.g
            java.lang.Integer r12 = r2.c
            java.lang.String r13 = r2.d
            java.lang.String r14 = r2.k
            long r6 = r2.n
            r3.v = r1
            r3.w = r8
            r3.x = r0
            r2 = 2
            r3.A = r2
            tgd r15 = r1.a
            r17 = r9
            kv9 r9 = new kv9
            r18 = 0
            r19 = 0
            r20 = r6
            r6 = r15
            r15 = r20
            r9.<init>(r10, r11, r12, r13, r14, r15, r17, r18, r19)
            r7 = 0
            r10 = 1
            java.lang.Object r6 = defpackage.leg.M0(r3, r9, r6, r7, r10)
            if (r6 != r5) goto La0
            r4 = r6
        La0:
            if (r4 != r5) goto L60
        La2:
            return r5
        La3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv9.y(mv9, java.util.List, la3):java.lang.Object");
    }

    public final Object B(int i, ja3 ja3Var, String str) {
        Object objM0 = leg.M0(ja3Var, new c7(i, str, (ja3) null, (byte) 25), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object C(List list, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new nw1(lra.q(")", q8k.h("UPDATE movies SET watchlist_remote_confirmed = 0 WHERE backend_id IN ("), list), list, null, (byte) 23), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object D(String str, Integer num, String str2, Integer num2, Double d, String str3, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new l45(num, str2, num2, d, str3, str, (ja3) null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object E(String str, Integer num, String str2, Integer num2, Double d, String str3, String str4, long j, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new gv9(num, str2, num2, d, str3, str4, j, str, null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object F(String str, long j, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new u41(j, str, (ja3) null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object I(n0a n0aVar, la3 la3Var) {
        return leg.M0(la3Var, new it7((byte) 16, null, this, n0aVar), this.a, false, true);
    }

    public final Object b(List list, long j, y0i y0iVar) {
        Object objM0 = leg.M0(y0iVar, new su9(lra.q(")", q8k.h("UPDATE movies SET metadata_refreshed_at = ? WHERE backend_id IN ("), list), j, list, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object c(String str, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new kb8(str, null, (byte) 8), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object e(String str, ja3 ja3Var) {
        return leg.M0(ja3Var, new yu9(str, this, null, (byte) 0), this.a, true, false);
    }

    public final Object f(List list, la3 la3Var) {
        return leg.M0(la3Var, new xh((Object) lra.q(")", q8k.h("SELECT * FROM movies WHERE backend_id IN ("), list), (Object) list, (Object) this, (ja3) null, (byte) 20), this.a, true, false);
    }

    public final Object g(la3 la3Var) {
        return leg.M0(la3Var, new va8(null, (byte) 21), this.a, true, false);
    }

    public final Object h(la3 la3Var) {
        return leg.M0(la3Var, new va8(null, (byte) 22), this.a, true, false);
    }

    public final Object i(String str, la3 la3Var) {
        return leg.M0(la3Var, new kb8(str, null, (byte) 12), this.a, true, false);
    }

    public final Object j(q2j q2jVar) {
        return leg.M0(q2jVar, new p90(2, null, (byte) 17), this.a, true, false);
    }

    public final Object k(int i, la3 la3Var) {
        return leg.M0(la3Var, new a7(i, null, (byte) 20), this.a, true, false);
    }

    public final Object l(List list, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new it7((byte) 15, null, this, list), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object m(List list, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new nw1(lra.q(") AND user_rating IS NOT NULL", q8k.h("UPDATE movies SET rating_remote_confirmed = 1 WHERE backend_id IN ("), list), list, null, (byte) 17), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object n(List list, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new nw1(lra.q(") AND watch_state = 'WATCHLIST'", q8k.h("UPDATE movies SET watchlist_remote_confirmed = 1 WHERE backend_id IN ("), list), list, null, (byte) 18), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final c83 o() {
        p90 p90Var = new p90(2, null, (byte) 22);
        return jn4.D(this.a, new String[]{"movies"}, p90Var);
    }

    public final Object p(String str, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new kb8(str, null, (byte) 16), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object q(List list, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new nw1(lra.q(") AND watch_state = 'WATCHED'", q8k.h("UPDATE movies SET watch_state = 'DEFAULT', watched_at = NULL, plays = 0 WHERE backend_id IN ("), list), list, null, (byte) 19), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object r(List list, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new nw1(lra.q(") AND watch_state = 'WATCHLIST'", q8k.h("UPDATE movies SET watch_state = 'DEFAULT', watchlisted_at = NULL, watchlist_remote_confirmed = 0 WHERE backend_id IN ("), list), list, null, (byte) 20), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object s(List list, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new nw1(lra.q(")", q8k.h("UPDATE movies SET user_rating = NULL, user_rating_precise = NULL, rated_at = NULL, rating_remote_confirmed = 0 WHERE backend_id IN ("), list), list, null, (byte) 21), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object t(List list, la3 la3Var) {
        Object objL0 = leg.L0(la3Var, new ru9(this, list, null, (byte) 1), this.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    public final Object v(ArrayList arrayList, la3 la3Var) {
        Object objL0 = leg.L0(la3Var, new c8((byte) 15, null, this, arrayList), this.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    public final Object x(List list, ojg ojgVar) {
        Object objL0 = leg.L0(ojgVar, new ru9(this, list, null, (byte) 2), this.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    public final Object z(List list, la3 la3Var) {
        Object objL0 = leg.L0(la3Var, new ru9(this, list, null, (byte) 3), this.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }
}
