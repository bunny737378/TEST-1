package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class sp8 {
    public static final List h = bn1.O(ip8.u, ip8.v, ip8.w);
    public static final List i = bn1.O("watched", "plays", "ratings");
    public final t69 a;
    public final l99 b;
    public final au8 c;
    public final p09 d;
    public final jt8 e;
    public final zsg f;
    public final ef8 g;

    public sp8(t69 t69Var, l99 l99Var, au8 au8Var, p09 p09Var, jt8 jt8Var, zsg zsgVar) {
        t69Var.getClass();
        l99Var.getClass();
        au8Var.getClass();
        p09Var.getClass();
        jt8Var.getClass();
        zsgVar.getClass();
        this.a = t69Var;
        this.b = l99Var;
        this.c = au8Var;
        this.d = p09Var;
        this.e = jt8Var;
        this.f = zsgVar;
        this.g = new ef8("MdblistDeltaSyncRepository");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0086 A[PHI: r9 r10
      0x0086: PHI (r9v5 java.lang.String) = (r9v3 java.lang.String), (r9v3 java.lang.String), (r9v9 java.lang.String) binds: [B:24:0x0060, B:28:0x0084, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0086: PHI (r10v2 ku8) = (r10v1 ku8), (r10v1 ku8), (r10v7 ku8) binds: [B:24:0x0060, B:28:0x0084, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
    
        if (r2.c(r9, r11, r0) == r6) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ku8 r10, defpackage.la3 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.lp8
            if (r0 == 0) goto L13
            r0 = r11
            lp8 r0 = (defpackage.lp8) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            lp8 r0 = new lp8
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.x
            int r1 = r0.z
            l99 r2 = r9.b
            r3 = 3
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L47
            if (r1 == r5) goto L41
            if (r1 == r4) goto L39
            if (r1 != r3) goto L32
            ku8 r9 = r0.v
            defpackage.d26.N(r11)
            goto L9c
        L32:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            r9 = 0
            return r9
        L39:
            java.lang.String r9 = r0.w
            ku8 r10 = r0.v
            defpackage.d26.N(r11)
            goto L86
        L41:
            ku8 r10 = r0.v
            defpackage.d26.N(r11)
            goto L56
        L47:
            defpackage.d26.N(r11)
            r0.v = r10
            r0.z = r5
            jt8 r9 = r9.e
            java.lang.Object r11 = r9.h(r0)
            if (r11 == r6) goto L9b
        L56:
            java.lang.String r11 = (java.lang.String) r11
            if (r11 != 0) goto L5f
            java.lang.String r9 = r10.c()
            goto L60
        L5f:
            r9 = r11
        L60:
            if (r9 == 0) goto L86
            r0.v = r10
            r0.w = r9
            r0.z = r4
            mmg r11 = r2.a
            nmg r1 = new nmg
            gu3 r4 = defpackage.gu3.a
            long r4 = defpackage.gu3.A()
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r4)
            skg r4 = defpackage.skg.a0
            r1.<init>(r4, r9, r7)
            java.lang.Object r11 = r11.c(r1, r0)
            if (r11 == r6) goto L84
            woi r11 = defpackage.woi.a
        L84:
            if (r11 == r6) goto L9b
        L86:
            r8 = r10
            r10 = r9
            r9 = r8
            ip8 r11 = defpackage.ip8.t
            java.util.Set r11 = defpackage.ual.a0(r11)
            r0.v = r9
            r0.w = r10
            r0.z = r3
            java.lang.Object r10 = r2.c(r9, r11, r0)
            if (r10 != r6) goto L9c
        L9b:
            return r6
        L9c:
            kp8 r10 = new kp8
            java.lang.String r9 = r9.b()
            r11 = 22
            r10.<init>(r9, r11)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp8.a(ku8, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b A[PHI: r9
      0x007b: PHI (r9v7 java.lang.Object) = (r9v6 java.lang.Object), (r9v1 java.lang.Object) binds: [B:24:0x0079, B:16:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008d, code lost:
    
        if (r9 != r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bf, code lost:
    
        if (r9 != r5) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e3, code lost:
    
        if (r2.a0(r9, null, r0) == r5) goto L47;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00bf -> B:39:0x00c1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.la3 r9) throws defpackage.o71 {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp8.b(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0364  */
    /* JADX WARN: Code duplicated, block: B:117:0x036d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0110  */
    /* JADX WARN: Code duplicated, block: B:31:0x0116  */
    /* JADX WARN: Code duplicated, block: B:33:0x0121 A[PHI: r1 r3 r4
      0x0121: PHI (r1v8 boolean) = (r1v3 boolean), (r1v9 boolean) binds: [B:32:0x011f, B:23:0x00dd] A[DONT_GENERATE, DONT_INLINE]
      0x0121: PHI (r3v12 ku8) = (r3v10 ku8), (r3v14 ku8) binds: [B:32:0x011f, B:23:0x00dd] A[DONT_GENERATE, DONT_INLINE]
      0x0121: PHI (r4v4 java.lang.Object) = (r4v3 java.lang.Object), (r4v6 java.lang.Object) binds: [B:32:0x011f, B:23:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0129  */
    /* JADX WARN: Code duplicated, block: B:37:0x0136 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0137  */
    /* JADX WARN: Code duplicated, block: B:40:0x0156  */
    /* JADX WARN: Code duplicated, block: B:43:0x0160  */
    /* JADX WARN: Code duplicated, block: B:45:0x0173  */
    /* JADX WARN: Code duplicated, block: B:48:0x017d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0185  */
    /* JADX WARN: Code duplicated, block: B:53:0x019d  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0208  */
    /* JADX WARN: Code duplicated, block: B:71:0x021a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0220  */
    /* JADX WARN: Code duplicated, block: B:77:0x023b  */
    /* JADX WARN: Code duplicated, block: B:78:0x023d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0243  */
    /* JADX WARN: Code duplicated, block: B:83:0x0269  */
    /* JADX WARN: Code duplicated, block: B:88:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:93:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e7  */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22, types: [e99, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0235 -> B:62:0x01d6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x02ab -> B:89:0x02b1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.la3 r19) throws defpackage.o71 {
        /*
            Method dump skipped, instruction units count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp8.c(la3):java.lang.Object");
    }

    public final Object d(ip8 ip8Var, boolean z, la3 la3Var) {
        int iOrdinal = ip8Var.ordinal();
        byte b = 0;
        if (iOrdinal == 0) {
            return new rm8(0);
        }
        byte b2 = 1;
        ja3 ja3Var = null;
        p09 p09Var = this.d;
        if (iOrdinal == 1) {
            p09Var.getClass();
            return p09Var.f(new zz8(p09Var, z, ja3Var, b2), la3Var);
        }
        if (iOrdinal == 2) {
            p09Var.getClass();
            return p09Var.f(new zz8(p09Var, z, ja3Var, b), la3Var);
        }
        if (iOrdinal == 3) {
            p09Var.getClass();
            return p09Var.f(new b09(null, p09Var, z), la3Var);
        }
        qp3.c();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:20:0x0075  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:23:0x008a  */
    /* JADX WARN: Code duplicated, block: B:26:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x009c -> B:28:0x009f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(boolean r9, defpackage.la3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.op8
            if (r0 == 0) goto L13
            r0 = r10
            op8 r0 = (defpackage.op8) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            op8 r0 = new op8
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.y
            int r1 = r0.A
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 != r3) goto L2d
            int r9 = r0.w
            boolean r1 = r0.v
            java.util.Iterator r4 = r0.x
            defpackage.d26.N(r10)
            goto L9f
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r2
        L33:
            defpackage.d26.N(r10)
            java.lang.String r10 = "Replaying the journal is impossible; re-snapshotting watched, plays and ratings"
            ef8 r1 = r8.g
            java.lang.String r1 = r1.a
            r4 = 0
            defpackage.leg.X0(r1, r2, r10, r4)
            java.util.List r10 = defpackage.sp8.i
            java.util.Iterator r10 = r10.iterator()
            r7 = r10
            r10 = r9
            r9 = r4
            r4 = r7
        L4a:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Laf
            java.lang.Object r1 = r4.next()
            java.lang.String r1 = (java.lang.String) r1
            r0.x = r4
            r0.v = r10
            r0.w = r9
            r0.A = r3
            java.lang.String r5 = "watched"
            boolean r5 = defpackage.e77.i(r1, r5)
            p09 r6 = r8.d
            if (r5 == 0) goto L75
            r6.getClass()
            uq7 r1 = new uq7
            r1.<init>(r6, r2)
            java.lang.Object r1 = r6.f(r1, r0)
            goto L97
        L75:
            java.lang.String r5 = "plays"
            boolean r1 = defpackage.e77.i(r1, r5)
            if (r1 == 0) goto L8a
            r6.getClass()
            e09 r1 = new e09
            r1.<init>(r2, r6, r10)
            java.lang.Object r1 = r6.f(r1, r0)
            goto L97
        L8a:
            r6.getClass()
            kl2 r1 = new kl2
            r5 = 4
            r1.<init>(r6, r2, r5)
            java.lang.Object r1 = r6.f(r1, r0)
        L97:
            jc3 r5 = defpackage.jc3.q
            if (r1 != r5) goto L9c
            return r5
        L9c:
            r7 = r1
            r1 = r10
            r10 = r7
        L9f:
            sm8 r10 = (defpackage.sm8) r10
            boolean r5 = r10 instanceof defpackage.rm8
            if (r5 != 0) goto La6
            return r10
        La6:
            rm8 r10 = (defpackage.rm8) r10
            int r10 = r10.a()
            int r9 = r9 + r10
            r10 = r1
            goto L4a
        Laf:
            rm8 r8 = new rm8
            r8.<init>(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp8.e(boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, la3 la3Var) {
        pp8 pp8Var;
        if (la3Var instanceof pp8) {
            pp8Var = (pp8) la3Var;
            int i2 = pp8Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pp8Var.y = i2 - Integer.MIN_VALUE;
            } else {
                pp8Var = new pp8(this, la3Var);
            }
        } else {
            pp8Var = new pp8(this, la3Var);
        }
        Object objR = pp8Var.w;
        int i3 = pp8Var.y;
        woi woiVar = woi.a;
        zsg zsgVar = this.f;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objR);
            if (str != null) {
                wv0 wv0Var = wv0.w;
                pp8Var.v = str;
                pp8Var.y = 1;
                objR = zsgVar.r(wv0Var, pp8Var);
                if (objR != jc3Var) {
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                d26.N(objR);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = pp8Var.v;
        d26.N(objR);
        if (objR == null) {
            wv0 wv0Var2 = wv0.w;
            pp8Var.v = null;
            pp8Var.y = 2;
            if (zsgVar.a0(wv0Var2, str, pp8Var) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var) {
        qp8 qp8Var;
        if (la3Var instanceof qp8) {
            qp8Var = (qp8) la3Var;
            int i2 = qp8Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qp8Var.x = i2 - Integer.MIN_VALUE;
            } else {
                qp8Var = new qp8(this, la3Var);
            }
        } else {
            qp8Var = new qp8(this, la3Var);
        }
        Object objC = qp8Var.v;
        int i3 = qp8Var.x;
        String str = null;
        try {
            if (i3 == 0) {
                d26.N(objC);
                qp8Var.x = 1;
                objC = c(qp8Var);
                Object obj = jc3.q;
                if (objC == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objC);
            }
            return (kp8) objC;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.g.a, "Delta cycle failed", e2);
            return new kp8(str, 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x0117  */
    /* JADX WARN: Code duplicated, block: B:46:0x0126  */
    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0142 A[PHI: r1 r2 r3 r6 r14
      0x0142: PHI (r1v8 boolean) = (r1v6 boolean), (r1v9 boolean) binds: [B:45:0x0124, B:49:0x013f] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r2v8 java.lang.String) = (r2v3 java.lang.String), (r2v15 java.lang.String) binds: [B:45:0x0124, B:49:0x013f] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r3v15 tt8) = (r3v14 tt8), (r3v19 tt8) binds: [B:45:0x0124, B:49:0x013f] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r6v8 java.util.Set) = (r6v5 java.util.Set), (r6v11 java.util.Set) binds: [B:45:0x0124, B:49:0x013f] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r14v10 ku8) = (r14v7 ku8), (r14v12 ku8) binds: [B:45:0x0124, B:49:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0154  */
    /* JADX WARN: Code duplicated, block: B:55:0x0167  */
    /* JADX WARN: Code duplicated, block: B:57:0x016b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0182  */
    /* JADX WARN: Code duplicated, block: B:62:0x018b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0197  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x0200  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0210  */
    /* JADX WARN: Code duplicated, block: B:85:0x0226  */
    /* JADX WARN: Code duplicated, block: B:88:0x022e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0232  */
    /* JADX WARN: Code duplicated, block: B:92:0x0249  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d7, code lost:
    
        if (r11.d(r1, null, r5) != r13) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.ku8 r25, defpackage.e99 r26, boolean r27, defpackage.la3 r28) throws defpackage.o71 {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp8.h(ku8, e99, boolean, la3):java.lang.Object");
    }
}
