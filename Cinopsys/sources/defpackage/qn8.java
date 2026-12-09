package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class qn8 implements xq2 {
    public final n5g A;
    public final rg5 B;
    public final oyc C;
    public final oyc D;
    public final Set E;
    public final br8 q;
    public final ef8 t;
    public final i23 u;
    public final i23 v;
    public final i23 w;
    public final i23 x;
    public final v4a y;
    public final n5g z;

    public qn8(br8 br8Var, jm8 jm8Var) {
        br8Var.getClass();
        jm8Var.getClass();
        this.q = br8Var;
        this.t = new ef8("MdblistCommentSource");
        this.u = new i23();
        this.v = new i23();
        this.w = new i23();
        this.x = new i23();
        this.y = new v4a();
        n5g n5gVarA = o5g.a(np4.q);
        this.z = n5gVarA;
        n5g n5gVarA2 = o5g.a(null);
        this.A = n5gVarA2;
        this.B = jm8Var.i;
        this.C = rn3.s(n5gVarA);
        this.D = rn3.s(n5gVarA2);
        this.E = ze0.f1(new String[]{"newest", "likes"});
    }

    public static cn8 a(mr2 mr2Var) {
        if (mr2Var instanceof ir2) {
            String strA = ((ir2) mr2Var).a();
            if (xcg.X0(strA)) {
                strA = null;
            }
            if (strA != null) {
                return new cn8("movie", strA);
            }
        } else {
            if (!(mr2Var instanceof kr2)) {
                if ((mr2Var instanceof jr2) || (mr2Var instanceof hr2) || (mr2Var instanceof lr2)) {
                    return null;
                }
                qp3.c();
                return null;
            }
            String strA2 = ((kr2) mr2Var).a();
            if (xcg.X0(strA2)) {
                strA2 = null;
            }
            if (strA2 != null) {
                return new cn8("show", strA2);
            }
        }
        return null;
    }

    public static String b(pbd pbdVar, String str) {
        int i = pbdVar.a;
        if (i == 401) {
            return "comment_error_unauthorized";
        }
        if (i == 404) {
            return "comment_error_not_found";
        }
        if (i != 409) {
            return i != 429 ? str : "comment_error_quota";
        }
        return "comment_error_conflict";
    }

    public static p7i l(int i, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s39 s39Var = (s39) it.next();
            String strB = s39Var.b();
            iyc.t.getClass();
            iyc iycVarL = okb.l(strB);
            k3b k3bVar = iycVarL != null ? new k3b(iycVarL.a(), Integer.valueOf(s39Var.a())) : null;
            if (k3bVar != null) {
                arrayList.add(k3bVar);
            }
        }
        Map mapB0 = jk8.b0(arrayList);
        ws4 ws4VarB = iyc.b();
        int iQ = kk8.Q(rl2.t0(ws4VarB, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        g2 g2Var = new g2(ws4VarB);
        while (g2Var.hasNext()) {
            iyc iycVar = (iyc) g2Var.next();
            String strA = iycVar.a();
            Integer num = (Integer) mapB0.get(iycVar.a());
            linkedHashMap.put(strA, Integer.valueOf(num != null ? num.intValue() : 0));
        }
        return new p7i(i, i, linkedHashMap);
    }

    @Override // defpackage.xq2
    public final Set B() {
        return this.E;
    }

    @Override // defpackage.xq2
    public final boolean E() {
        return true;
    }

    @Override // defpackage.xq2
    public final boolean H() {
        return false;
    }

    @Override // defpackage.xq2
    public final rg5 I() {
        return this.D;
    }

    @Override // defpackage.xq2
    public final Object J(yth ythVar, String str, boolean z, ii iiVar) {
        return t("comment_error_reply_failed", new bt4(this, ythVar, str, (ja3) null), iiVar);
    }

    @Override // defpackage.xq2
    public final Object O(yth ythVar, String str, boolean z, ojg ojgVar) {
        return ythVar.f() != 0 ? new mq2("comment_error_unsupported") : t("comment_error_update_failed", new en8(this, (Object) ythVar, str, z, (ja3) null, (byte) 1), ojgVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.xq2
    public final Object P(mr2 mr2Var, long j, iyc iycVar, ja3 ja3Var) throws Throwable {
        in8 in8Var;
        iyc iycVar2;
        if (ja3Var instanceof in8) {
            in8Var = (in8) ja3Var;
            int i = in8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                in8Var.y = i - Integer.MIN_VALUE;
            } else {
                in8Var = new in8(this, (la3) ja3Var);
            }
        } else {
            in8Var = new in8(this, (la3) ja3Var);
        }
        in8 in8Var2 = in8Var;
        Object objJ = in8Var2.w;
        int i2 = in8Var2.y;
        if (i2 == 0) {
            d26.N(objJ);
            in8Var2.v = iycVar;
            in8Var2.y = 1;
            objJ = j(mr2Var, j, iycVar, in8Var2);
            Object obj = jc3.q;
            if (objJ == obj) {
                return obj;
            }
            iycVar2 = iycVar;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iycVar2 = in8Var2.v;
            d26.N(objJ);
        }
        dn8 dn8Var = (dn8) objJ;
        return Boolean.valueOf((dn8Var != null ? dn8Var.a() : null) == iycVar2);
    }

    @Override // defpackage.xq2
    public final rg5 Q() {
        return this.C;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.xq2
    public final Object Z(mr2 mr2Var, long j, ja3 ja3Var) throws Throwable {
        nn8 nn8Var;
        if (ja3Var instanceof nn8) {
            nn8Var = (nn8) ja3Var;
            int i = nn8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nn8Var.x = i - Integer.MIN_VALUE;
            } else {
                nn8Var = new nn8(this, (la3) ja3Var);
            }
        } else {
            nn8Var = new nn8(this, (la3) ja3Var);
        }
        nn8 nn8Var2 = nn8Var;
        Object objJ = nn8Var2.v;
        int i2 = nn8Var2.x;
        if (i2 == 0) {
            d26.N(objJ);
            nn8Var2.x = 1;
            objJ = j(mr2Var, j, null, nn8Var2);
            Object obj = jc3.q;
            if (objJ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objJ);
        }
        dn8 dn8Var = (dn8) objJ;
        return Boolean.valueOf(dn8Var != null && dn8Var.a() == null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        if (r11 != r5) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        if (r11 == r5) goto L29;
     */
    @Override // defpackage.xq2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b0(defpackage.yth r10, defpackage.ja3 r11) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn8.b0(yth, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        if (r12 == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
    
        if (r12 == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
    
        r10 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.mr2 r9, long r10, defpackage.la3 r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof defpackage.jn8
            if (r0 == 0) goto L14
            r0 = r12
            jn8 r0 = (defpackage.jn8) r0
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
            jn8 r0 = new jn8
            r0.<init>(r8, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.w
            int r0 = r6.y
            r1 = 2
            r2 = 1
            r7 = 0
            if (r0 == 0) goto L33
            if (r0 == r2) goto L2d
            if (r0 == r1) goto L2d
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r7
        L2d:
            long r10 = r6.v
            defpackage.d26.N(r12)     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L82
            goto L6c
        L33:
            defpackage.d26.N(r12)
            java.lang.Long r12 = new java.lang.Long
            r12.<init>(r10)
            i23 r0 = r8.w
            java.lang.Object r12 = r0.c(r12)
            java.lang.Long r12 = (java.lang.Long) r12
            jc3 r0 = defpackage.jc3.q
            if (r12 == 0) goto L5f
            long r3 = r12.longValue()     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L82
            r6.v = r10     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L82
            r6.y = r2     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L82
            r1 = r8
            r2 = r3
            r4 = r10
            java.lang.Object r12 = r1.e(r2, r4, r6)     // Catch: java.lang.Exception -> L5a java.util.concurrent.CancellationException -> L82
            r8 = r1
            if (r12 != r0) goto L6b
            goto L6a
        L5a:
            r0 = move-exception
            r8 = r1
        L5c:
            r9 = r0
            r10 = r4
            goto L74
        L5f:
            r4 = r10
            r6.v = r4     // Catch: java.lang.Exception -> L72 java.util.concurrent.CancellationException -> L82
            r6.y = r1     // Catch: java.lang.Exception -> L72 java.util.concurrent.CancellationException -> L82
            java.lang.Object r12 = r8.g(r9, r4, r6)     // Catch: java.lang.Exception -> L72 java.util.concurrent.CancellationException -> L82
            if (r12 != r0) goto L6b
        L6a:
            return r0
        L6b:
            r10 = r4
        L6c:
            dn8 r12 = (defpackage.dn8) r12     // Catch: java.lang.Exception -> L6f java.util.concurrent.CancellationException -> L82
            return r12
        L6f:
            r0 = move-exception
            r9 = r0
            goto L74
        L72:
            r0 = move-exception
            goto L5c
        L74:
            java.lang.String r12 = "Reaction re-read failed for "
            java.lang.String r10 = defpackage.tb2.m(r12, r10)
            ef8 r8 = r8.t
            java.lang.String r8 = r8.a
            defpackage.leg.g0(r8, r10, r9)
            return r7
        L82:
            r0 = move-exception
            r8 = r0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn8.c(mr2, long, la3):java.lang.Object");
    }

    @Override // defpackage.xq2
    public final int c0() {
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(long j, long j2, la3 la3Var) {
        kn8 kn8Var;
        List listA;
        Object next;
        if (la3Var instanceof kn8) {
            kn8Var = (kn8) la3Var;
            int i = kn8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                kn8Var.y = i - Integer.MIN_VALUE;
            } else {
                kn8Var = new kn8(this, la3Var);
            }
        } else {
            kn8Var = new kn8(this, la3Var);
        }
        kn8 kn8Var2 = kn8Var;
        Object objE = kn8Var2.w;
        int i2 = kn8Var2.y;
        if (i2 == 0) {
            d26.N(objE);
            kn8Var2.v = j2;
            kn8Var2.y = 1;
            bm2 bm2Var = this.q.a;
            objE = bm2Var.e(qo6.b, "discussion/comments/{id}/replies", new xa(j, (byte) 11), new df7(bm2Var, (byte) 29), kn8Var2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = kn8Var2.v;
            d26.N(objE);
        }
        vq8 vq8Var = (vq8) ((pbd) objE).d;
        if (vq8Var != null && (listA = vq8Var.a()) != null) {
            Iterator it = listA.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((mq8) next).c() != j2);
            mq8 mq8Var = (mq8) next;
            if (mq8Var != null) {
                return h(mq8Var, j2);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0095  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0095 -> B:22:0x009c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(defpackage.mr2 r20, long r21, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn8.g(mr2, long, la3):java.lang.Object");
    }

    public final dn8 h(mq8 mq8Var, long j) {
        String strF = mq8Var.f();
        iyc.t.getClass();
        iyc iycVarL = okb.l(strF);
        if (iycVarL == null) {
            iycVarL = (mq8Var.e() && mq8Var.f() == null) ? iyc.u : null;
        }
        dn8 dn8Var = new dn8(iycVarL);
        this.u.g(Long.valueOf(j), dn8Var);
        this.v.g(Long.valueOf(j), l(mq8Var.d(), mq8Var.g()));
        return dn8Var;
    }

    @Override // defpackage.xq2
    public final Object i(mr2 mr2Var, String str, boolean z, ii iiVar) {
        cn8 cn8VarA = a(mr2Var);
        return cn8VarA == null ? new mq2("comment_error_unsupported") : t("comment_error_post_failed", new en8(this, (Object) cn8VarA, str, z, (ja3) null, (byte) 0), iiVar);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x021b A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0228 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0230 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x023a A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0249 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0251  */
    /* JADX WARN: Code duplicated, block: B:117:0x0265  */
    /* JADX WARN: Code duplicated, block: B:120:0x026a A[Catch: all -> 0x02d9, TRY_ENTER, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x026e A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0282 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x028f A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0297 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02a1 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x024b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0187 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0124 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x013c A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0142 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0156 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0163 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x016b A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0175 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x018c  */
    /* JADX WARN: Code duplicated, block: B:77:0x019e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ef A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:96:0x01fc A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0201 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0207 A[Catch: all -> 0x02d9, TryCatch #10 {all -> 0x02d9, blocks: (B:118:0x0266, B:120:0x026a, B:121:0x026e, B:122:0x0275, B:124:0x0282, B:126:0x028f, B:129:0x02a9, B:127:0x0297, B:128:0x02a1, B:133:0x02b5, B:138:0x02d6, B:91:0x01eb, B:93:0x01ef, B:96:0x01fc, B:97:0x0201, B:99:0x0207, B:100:0x020e, B:102:0x021b, B:104:0x0228, B:107:0x0242, B:105:0x0230, B:106:0x023a, B:111:0x024b, B:114:0x0253, B:88:0x01b7, B:140:0x02d8, B:55:0x011d, B:58:0x0124, B:59:0x013c, B:61:0x0142, B:62:0x0149, B:64:0x0156, B:66:0x0163, B:69:0x017d, B:67:0x016b, B:68:0x0175, B:73:0x0187, B:75:0x018d, B:17:0x004b), top: B:150:0x0038, inners: #5 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x0124, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [t4a] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r20v0, types: [qn8] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [v4a] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [v4a] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [t4a] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v25, types: [v4a] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [v4a] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v17, types: [v4a] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public final Object j(mr2 mr2Var, long j, iyc iycVar, la3 la3Var) throws Throwable {
        mn8 mn8Var;
        ?? r6;
        Object obj;
        iyc iycVar2;
        long j2;
        v4a v4aVar;
        mr2 mr2Var2;
        String str;
        ?? r7;
        long j3;
        dn8 dn8Var;
        iyc iycVar3;
        Exception e;
        mr2 mr2Var3;
        ?? r8;
        long j4;
        Exception e2;
        iyc iycVar4;
        Object value;
        Map map;
        iyc iycVarA;
        Map mapT;
        Long lValueOf;
        iyc iycVarA2;
        Object value2;
        Map map2;
        iyc iycVarA3;
        Map mapT2;
        Long lValueOf2;
        dn8 dn8Var2;
        ?? r15;
        Object obj2;
        ?? r9;
        ?? r16;
        iyc iycVarA4;
        Object value3;
        Map map3;
        iyc iycVarA5;
        Map mapT3;
        Long lValueOf3;
        long j5;
        v4a v4aVar2;
        String str2 = this.t.a;
        ?? r10 = "Reaction id ";
        if (la3Var instanceof mn8) {
            mn8Var = (mn8) la3Var;
            int i = mn8Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                mn8Var.B = i - Integer.MIN_VALUE;
            } else {
                mn8Var = new mn8(this, la3Var);
            }
        } else {
            mn8Var = new mn8(this, la3Var);
        }
        Object objC = mn8Var.z;
        int i2 = mn8Var.B;
        n5g n5gVar = this.z;
        i23 i23Var = this.u;
        jc3 jc3Var = jc3.q;
        try {
            try {
                try {
                    if (i2 == 0) {
                        d26.N(objC);
                        mn8Var.v = mr2Var;
                        iycVar2 = iycVar;
                        mn8Var.w = iycVar2;
                        v4a v4aVar3 = this.y;
                        mn8Var.x = v4aVar3;
                        j2 = j;
                        mn8Var.y = j2;
                        mn8Var.B = 1;
                        if (v4aVar3.c(mn8Var) != jc3Var) {
                            v4aVar = v4aVar3;
                            mr2Var2 = mr2Var;
                        }
                        return jc3Var;
                    }
                    if (i2 != 1) {
                        try {
                            if (i2 == 2) {
                                j5 = mn8Var.y;
                                v4a v4aVar4 = mn8Var.x;
                                iycVar2 = mn8Var.w;
                                mr2Var2 = mn8Var.v;
                                d26.N(objC);
                                str = "Reaction retry failed for ";
                                v4aVar2 = v4aVar4;
                                dn8Var = (dn8) objC;
                                j2 = j5;
                                r10 = v4aVar2;
                                if (dn8Var != null) {
                                    if (dn8Var.a() != iycVar2) {
                                        if (iycVar2 == null) {
                                            try {
                                                iycVarA4 = dn8Var.a();
                                            } catch (CancellationException e3) {
                                                throw e3;
                                            } catch (Exception e4) {
                                                e = e4;
                                                leg.X0(str2, null, "Reaction response lost for " + j2 + " (" + e.getMessage() + "); re-reading before any retry", false);
                                                mn8Var.v = null;
                                                mn8Var.w = iycVar2;
                                                mn8Var.x = r10;
                                                mn8Var.y = j2;
                                                mn8Var.B = 4;
                                                objC = c(mr2Var2, j2, mn8Var);
                                                if (objC != jc3Var) {
                                                    j3 = j2;
                                                    r7 = r10;
                                                    dn8Var = (dn8) objC;
                                                    if (dn8Var == null) {
                                                        i23Var.d(new Long(j3));
                                                        r9 = r7;
                                                    } else {
                                                        iycVar3 = iycVar2;
                                                        r10 = r7;
                                                        if (dn8Var == null) {
                                                            if (dn8Var.a() == iycVar3) {
                                                                i23Var.g(Long.valueOf(j3), dn8Var);
                                                                do {
                                                                    value2 = n5gVar.getValue();
                                                                    map2 = (Map) value2;
                                                                    iycVarA3 = dn8Var.a();
                                                                    if (iycVarA3 != null) {
                                                                        lValueOf2 = Long.valueOf(j3);
                                                                        map2.getClass();
                                                                        if (map2.isEmpty()) {
                                                                            mapT2 = Collections.singletonMap(lValueOf2, iycVarA3);
                                                                            mapT2.getClass();
                                                                        } else {
                                                                            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                                                                            linkedHashMap.put(lValueOf2, iycVarA3);
                                                                            mapT2 = linkedHashMap;
                                                                        }
                                                                    } else {
                                                                        mapT2 = jk8.T(Long.valueOf(j3), map2);
                                                                    }
                                                                } while (!n5gVar.i(value2, mapT2));
                                                            } else {
                                                                if (iycVar3 == null) {
                                                                    iycVarA2 = dn8Var.a();
                                                                } else {
                                                                    iycVarA2 = iycVar3;
                                                                }
                                                                mn8Var.v = null;
                                                                mn8Var.w = iycVar3;
                                                                mn8Var.x = r10;
                                                                mn8Var.y = j3;
                                                                mn8Var.B = 5;
                                                                objC = v(j3, iycVarA2, mn8Var);
                                                                if (objC != jc3Var) {
                                                                    iycVar4 = iycVar3;
                                                                    r10 = r10;
                                                                    dn8Var = (dn8) objC;
                                                                    if (dn8Var == null) {
                                                                        p(j3, iycVar4);
                                                                        r9 = r10;
                                                                    } else {
                                                                        i23Var.g(Long.valueOf(j3), dn8Var);
                                                                        do {
                                                                            value = n5gVar.getValue();
                                                                            map = (Map) value;
                                                                            iycVarA = dn8Var.a();
                                                                            if (iycVarA != null) {
                                                                                lValueOf = Long.valueOf(j3);
                                                                                map.getClass();
                                                                                if (map.isEmpty()) {
                                                                                    mapT = Collections.singletonMap(lValueOf, iycVarA);
                                                                                    mapT.getClass();
                                                                                } else {
                                                                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                                                                                    linkedHashMap2.put(lValueOf, iycVarA);
                                                                                    mapT = linkedHashMap2;
                                                                                }
                                                                            } else {
                                                                                mapT = jk8.T(Long.valueOf(j3), map);
                                                                            }
                                                                        } while (!n5gVar.i(value, mapT));
                                                                    }
                                                                }
                                                            }
                                                            dn8Var2 = dn8Var;
                                                            r15 = r10;
                                                            obj2 = null;
                                                            r15.g(obj2);
                                                            return dn8Var2;
                                                        }
                                                        p(j3, iycVar3);
                                                        r9 = r10;
                                                    }
                                                    r16 = r9;
                                                    obj2 = null;
                                                    dn8Var2 = null;
                                                    r15 = r16;
                                                    r15.g(obj2);
                                                    return dn8Var2;
                                                }
                                            }
                                        } else {
                                            iycVarA4 = iycVar2;
                                        }
                                        mn8Var.v = mr2Var2;
                                        mn8Var.w = iycVar2;
                                        mn8Var.x = r10;
                                        mn8Var.y = j2;
                                        mn8Var.B = 3;
                                        objC = v(j2, iycVarA4, mn8Var);
                                        if (objC != jc3Var) {
                                            iyc iycVar5 = iycVar2;
                                            r8 = r10;
                                            j4 = j2;
                                            iycVar3 = iycVar5;
                                            mr2Var3 = mr2Var2;
                                            dn8Var = (dn8) objC;
                                            j3 = j4;
                                            r10 = r8;
                                            if (dn8Var == null) {
                                                p(j3, iycVar3);
                                                r9 = r10;
                                            } else if (dn8Var.a() == iycVar3) {
                                                i23Var.g(Long.valueOf(j3), dn8Var);
                                                do {
                                                    value2 = n5gVar.getValue();
                                                    map2 = (Map) value2;
                                                    iycVarA3 = dn8Var.a();
                                                    if (iycVarA3 != null) {
                                                        lValueOf2 = Long.valueOf(j3);
                                                        map2.getClass();
                                                        if (map2.isEmpty()) {
                                                            mapT2 = Collections.singletonMap(lValueOf2, iycVarA3);
                                                            mapT2.getClass();
                                                        } else {
                                                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(map2);
                                                            linkedHashMap3.put(lValueOf2, iycVarA3);
                                                            mapT2 = linkedHashMap3;
                                                        }
                                                    } else {
                                                        mapT2 = jk8.T(Long.valueOf(j3), map2);
                                                    }
                                                } while (!n5gVar.i(value2, mapT2));
                                            } else {
                                                if (iycVar3 == null) {
                                                    iycVarA2 = dn8Var.a();
                                                } else {
                                                    iycVarA2 = iycVar3;
                                                }
                                                mn8Var.v = null;
                                                mn8Var.w = iycVar3;
                                                mn8Var.x = r10;
                                                mn8Var.y = j3;
                                                mn8Var.B = 5;
                                                objC = v(j3, iycVarA2, mn8Var);
                                                if (objC != jc3Var) {
                                                    iycVar4 = iycVar3;
                                                    r10 = r10;
                                                    dn8Var = (dn8) objC;
                                                    if (dn8Var == null) {
                                                        p(j3, iycVar4);
                                                        r9 = r10;
                                                    } else {
                                                        i23Var.g(Long.valueOf(j3), dn8Var);
                                                        do {
                                                            value = n5gVar.getValue();
                                                            map = (Map) value;
                                                            iycVarA = dn8Var.a();
                                                            if (iycVarA != null) {
                                                                lValueOf = Long.valueOf(j3);
                                                                map.getClass();
                                                                if (map.isEmpty()) {
                                                                    mapT = Collections.singletonMap(lValueOf, iycVarA);
                                                                    mapT.getClass();
                                                                } else {
                                                                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(map);
                                                                    linkedHashMap4.put(lValueOf, iycVarA);
                                                                    mapT = linkedHashMap4;
                                                                }
                                                            } else {
                                                                mapT = jk8.T(Long.valueOf(j3), map);
                                                            }
                                                        } while (!n5gVar.i(value, mapT));
                                                    }
                                                }
                                            }
                                        }
                                        return jc3Var;
                                    }
                                    i23Var.g(Long.valueOf(j2), dn8Var);
                                    do {
                                        value3 = n5gVar.getValue();
                                        map3 = (Map) value3;
                                        iycVarA5 = dn8Var.a();
                                        if (iycVarA5 != null) {
                                            lValueOf3 = Long.valueOf(j2);
                                            map3.getClass();
                                            if (map3.isEmpty()) {
                                                mapT3 = Collections.singletonMap(lValueOf3, iycVarA5);
                                                mapT3.getClass();
                                            } else {
                                                LinkedHashMap linkedHashMap5 = new LinkedHashMap(map3);
                                                linkedHashMap5.put(lValueOf3, iycVarA5);
                                                mapT3 = linkedHashMap5;
                                            }
                                        } else {
                                            mapT3 = jk8.T(Long.valueOf(j2), map3);
                                        }
                                    } while (!n5gVar.i(value3, mapT3));
                                    dn8Var2 = dn8Var;
                                    r15 = r10;
                                    obj2 = null;
                                    r15.g(obj2);
                                    return dn8Var2;
                                }
                                leg.X0(str2, null, "Cannot establish reaction state for " + j2 + "; refusing to write blind", false);
                                r9 = r10;
                                r16 = r9;
                                obj2 = null;
                                dn8Var2 = null;
                                r15 = r16;
                                r15.g(obj2);
                                return dn8Var2;
                            }
                            if (i2 == 3) {
                                j4 = mn8Var.y;
                                r8 = mn8Var.x;
                                iycVar3 = mn8Var.w;
                                mr2Var3 = mn8Var.v;
                                try {
                                    try {
                                        d26.N(objC);
                                        str = "Reaction retry failed for ";
                                        r8 = r8;
                                        try {
                                            dn8Var = (dn8) objC;
                                            j3 = j4;
                                            r10 = r8;
                                        } catch (Exception e5) {
                                            e = e5;
                                            mr2Var2 = mr2Var3;
                                            r10 = r8;
                                            iycVar2 = iycVar3;
                                            j2 = j4;
                                            leg.X0(str2, null, "Reaction response lost for " + j2 + " (" + e.getMessage() + "); re-reading before any retry", false);
                                            mn8Var.v = null;
                                            mn8Var.w = iycVar2;
                                            mn8Var.x = r10;
                                            mn8Var.y = j2;
                                            mn8Var.B = 4;
                                            objC = c(mr2Var2, j2, mn8Var);
                                            if (objC != jc3Var) {
                                                j3 = j2;
                                                r7 = r10;
                                                dn8Var = (dn8) objC;
                                                if (dn8Var == null) {
                                                    i23Var.d(new Long(j3));
                                                    r9 = r7;
                                                } else {
                                                    iycVar3 = iycVar2;
                                                    r10 = r7;
                                                }
                                                r16 = r9;
                                                obj2 = null;
                                                dn8Var2 = null;
                                                r15 = r16;
                                                r15.g(obj2);
                                                return dn8Var2;
                                            }
                                            return jc3Var;
                                        } catch (Throwable th) {
                                            th = th;
                                            r10 = r8;
                                            obj = null;
                                            r6 = r10;
                                            r6.g(obj);
                                            throw th;
                                        }
                                    } catch (CancellationException e6) {
                                        throw e6;
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    str = "Reaction retry failed for ";
                                    mr2Var2 = mr2Var3;
                                    r10 = r8;
                                    iycVar2 = iycVar3;
                                    j2 = j4;
                                    leg.X0(str2, null, "Reaction response lost for " + j2 + " (" + e.getMessage() + "); re-reading before any retry", false);
                                    mn8Var.v = null;
                                    mn8Var.w = iycVar2;
                                    mn8Var.x = r10;
                                    mn8Var.y = j2;
                                    mn8Var.B = 4;
                                    objC = c(mr2Var2, j2, mn8Var);
                                    if (objC != jc3Var) {
                                        j3 = j2;
                                        r7 = r10;
                                        dn8Var = (dn8) objC;
                                        if (dn8Var == null) {
                                            i23Var.d(new Long(j3));
                                            r9 = r7;
                                        } else {
                                            iycVar3 = iycVar2;
                                            r10 = r7;
                                            if (dn8Var == null) {
                                                if (dn8Var.a() == iycVar3) {
                                                    i23Var.g(Long.valueOf(j3), dn8Var);
                                                    do {
                                                        value2 = n5gVar.getValue();
                                                        map2 = (Map) value2;
                                                        iycVarA3 = dn8Var.a();
                                                        if (iycVarA3 != null) {
                                                            lValueOf2 = Long.valueOf(j3);
                                                            map2.getClass();
                                                            if (map2.isEmpty()) {
                                                                mapT2 = Collections.singletonMap(lValueOf2, iycVarA3);
                                                                mapT2.getClass();
                                                            } else {
                                                                LinkedHashMap linkedHashMap6 = new LinkedHashMap(map2);
                                                                linkedHashMap6.put(lValueOf2, iycVarA3);
                                                                mapT2 = linkedHashMap6;
                                                            }
                                                        } else {
                                                            mapT2 = jk8.T(Long.valueOf(j3), map2);
                                                        }
                                                    } while (!n5gVar.i(value2, mapT2));
                                                } else {
                                                    if (iycVar3 == null) {
                                                        iycVarA2 = dn8Var.a();
                                                    } else {
                                                        iycVarA2 = iycVar3;
                                                    }
                                                    mn8Var.v = null;
                                                    mn8Var.w = iycVar3;
                                                    mn8Var.x = r10;
                                                    mn8Var.y = j3;
                                                    mn8Var.B = 5;
                                                    objC = v(j3, iycVarA2, mn8Var);
                                                    if (objC != jc3Var) {
                                                        iycVar4 = iycVar3;
                                                        r10 = r10;
                                                        dn8Var = (dn8) objC;
                                                        if (dn8Var == null) {
                                                            p(j3, iycVar4);
                                                            r9 = r10;
                                                        } else {
                                                            i23Var.g(Long.valueOf(j3), dn8Var);
                                                            do {
                                                                value = n5gVar.getValue();
                                                                map = (Map) value;
                                                                iycVarA = dn8Var.a();
                                                                if (iycVarA != null) {
                                                                    lValueOf = Long.valueOf(j3);
                                                                    map.getClass();
                                                                    if (map.isEmpty()) {
                                                                        mapT = Collections.singletonMap(lValueOf, iycVarA);
                                                                        mapT.getClass();
                                                                    } else {
                                                                        LinkedHashMap linkedHashMap7 = new LinkedHashMap(map);
                                                                        linkedHashMap7.put(lValueOf, iycVarA);
                                                                        mapT = linkedHashMap7;
                                                                    }
                                                                } else {
                                                                    mapT = jk8.T(Long.valueOf(j3), map);
                                                                }
                                                            } while (!n5gVar.i(value, mapT));
                                                        }
                                                    }
                                                }
                                                dn8Var2 = dn8Var;
                                                r15 = r10;
                                                obj2 = null;
                                                r15.g(obj2);
                                                return dn8Var2;
                                            }
                                            p(j3, iycVar3);
                                            r9 = r10;
                                        }
                                        r16 = r9;
                                        obj2 = null;
                                        dn8Var2 = null;
                                        r15 = r16;
                                        r15.g(obj2);
                                        return dn8Var2;
                                    }
                                    return jc3Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r10 = r8;
                                    obj = null;
                                    r6 = r10;
                                    r6.g(obj);
                                    throw th;
                                }
                                if (dn8Var == null) {
                                    if (dn8Var.a() == iycVar3) {
                                        if (iycVar3 == null) {
                                            iycVarA2 = dn8Var.a();
                                        } else {
                                            iycVarA2 = iycVar3;
                                        }
                                        mn8Var.v = null;
                                        mn8Var.w = iycVar3;
                                        mn8Var.x = r10;
                                        mn8Var.y = j3;
                                        mn8Var.B = 5;
                                        objC = v(j3, iycVarA2, mn8Var);
                                        if (objC != jc3Var) {
                                            iycVar4 = iycVar3;
                                            r10 = r10;
                                        }
                                        return jc3Var;
                                    }
                                    i23Var.g(Long.valueOf(j3), dn8Var);
                                    do {
                                        value2 = n5gVar.getValue();
                                        map2 = (Map) value2;
                                        iycVarA3 = dn8Var.a();
                                        if (iycVarA3 != null) {
                                            lValueOf2 = Long.valueOf(j3);
                                            map2.getClass();
                                            if (map2.isEmpty()) {
                                                mapT2 = Collections.singletonMap(lValueOf2, iycVarA3);
                                                mapT2.getClass();
                                            } else {
                                                LinkedHashMap linkedHashMap8 = new LinkedHashMap(map2);
                                                linkedHashMap8.put(lValueOf2, iycVarA3);
                                                mapT2 = linkedHashMap8;
                                            }
                                        } else {
                                            mapT2 = jk8.T(Long.valueOf(j3), map2);
                                        }
                                    } while (!n5gVar.i(value2, mapT2));
                                    dn8Var2 = dn8Var;
                                    r15 = r10;
                                    obj2 = null;
                                    r15.g(obj2);
                                    return dn8Var2;
                                }
                                p(j3, iycVar3);
                                r9 = r10;
                                r16 = r9;
                                obj2 = null;
                                dn8Var2 = null;
                                r15 = r16;
                                r15.g(obj2);
                                return dn8Var2;
                            }
                            if (i2 == 4) {
                                j3 = mn8Var.y;
                                v4a v4aVar5 = mn8Var.x;
                                iycVar2 = mn8Var.w;
                                d26.N(objC);
                                str = "Reaction retry failed for ";
                                r7 = v4aVar5;
                                dn8Var = (dn8) objC;
                                if (dn8Var == null) {
                                    i23Var.d(new Long(j3));
                                    r9 = r7;
                                } else {
                                    iycVar3 = iycVar2;
                                    r10 = r7;
                                    if (dn8Var == null) {
                                        if (dn8Var.a() == iycVar3) {
                                            if (iycVar3 == null) {
                                                try {
                                                    iycVarA2 = dn8Var.a();
                                                } catch (Exception e8) {
                                                    e2 = e8;
                                                    leg.g0(str2, str + j3, e2);
                                                    i23Var.d(new Long(j3));
                                                    r9 = r10;
                                                }
                                            } else {
                                                iycVarA2 = iycVar3;
                                            }
                                            mn8Var.v = null;
                                            mn8Var.w = iycVar3;
                                            mn8Var.x = r10;
                                            mn8Var.y = j3;
                                            mn8Var.B = 5;
                                            objC = v(j3, iycVarA2, mn8Var);
                                            if (objC != jc3Var) {
                                                iycVar4 = iycVar3;
                                                r10 = r10;
                                            }
                                            return jc3Var;
                                        }
                                        i23Var.g(Long.valueOf(j3), dn8Var);
                                        do {
                                            value2 = n5gVar.getValue();
                                            map2 = (Map) value2;
                                            iycVarA3 = dn8Var.a();
                                            if (iycVarA3 != null) {
                                                lValueOf2 = Long.valueOf(j3);
                                                map2.getClass();
                                                if (map2.isEmpty()) {
                                                    mapT2 = Collections.singletonMap(lValueOf2, iycVarA3);
                                                    mapT2.getClass();
                                                } else {
                                                    LinkedHashMap linkedHashMap9 = new LinkedHashMap(map2);
                                                    linkedHashMap9.put(lValueOf2, iycVarA3);
                                                    mapT2 = linkedHashMap9;
                                                }
                                            } else {
                                                mapT2 = jk8.T(Long.valueOf(j3), map2);
                                            }
                                        } while (!n5gVar.i(value2, mapT2));
                                        dn8Var2 = dn8Var;
                                        r15 = r10;
                                        obj2 = null;
                                        r15.g(obj2);
                                        return dn8Var2;
                                    }
                                    p(j3, iycVar3);
                                    r9 = r10;
                                }
                                r16 = r9;
                                obj2 = null;
                                dn8Var2 = null;
                                r15 = r16;
                                r15.g(obj2);
                                return dn8Var2;
                            }
                            if (i2 != 5) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            j3 = mn8Var.y;
                            r10 = mn8Var.x;
                            iycVar4 = mn8Var.w;
                            try {
                                d26.N(objC);
                                str = "Reaction retry failed for ";
                                r10 = r10;
                            } catch (Exception e9) {
                                e2 = e9;
                                str = "Reaction retry failed for ";
                                leg.g0(str2, str + j3, e2);
                                i23Var.d(new Long(j3));
                                r9 = r10;
                            }
                            dn8Var = (dn8) objC;
                            if (dn8Var == null) {
                                p(j3, iycVar4);
                                r9 = r10;
                                r16 = r9;
                                obj2 = null;
                                dn8Var2 = null;
                                r15 = r16;
                                r15.g(obj2);
                                return dn8Var2;
                            }
                            i23Var.g(Long.valueOf(j3), dn8Var);
                            do {
                                value = n5gVar.getValue();
                                map = (Map) value;
                                iycVarA = dn8Var.a();
                                if (iycVarA != null) {
                                    lValueOf = Long.valueOf(j3);
                                    map.getClass();
                                    if (map.isEmpty()) {
                                        mapT = Collections.singletonMap(lValueOf, iycVarA);
                                        mapT.getClass();
                                    } else {
                                        LinkedHashMap linkedHashMap10 = new LinkedHashMap(map);
                                        linkedHashMap10.put(lValueOf, iycVarA);
                                        mapT = linkedHashMap10;
                                    }
                                } else {
                                    mapT = jk8.T(Long.valueOf(j3), map);
                                }
                            } while (!n5gVar.i(value, mapT));
                            dn8Var2 = dn8Var;
                            r15 = r10;
                            obj2 = null;
                            r15.g(obj2);
                            return dn8Var2;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        j2 = mn8Var.y;
                        v4a v4aVar6 = mn8Var.x;
                        iycVar2 = mn8Var.w;
                        mr2Var2 = mn8Var.v;
                        d26.N(objC);
                        v4aVar = v4aVar6;
                    }
                    str = "Reaction retry failed for ";
                    if (!this.w.b(new Long(j2)) || !this.x.b(new Long(j2))) {
                        dn8Var = (dn8) i23Var.c(new Long(j2));
                        if (dn8Var == null) {
                            mn8Var.v = mr2Var2;
                            mn8Var.w = iycVar2;
                            mn8Var.x = v4aVar;
                            mn8Var.y = j2;
                            mn8Var.B = 2;
                            objC = c(mr2Var2, j2, mn8Var);
                            if (objC != jc3Var) {
                                v4aVar2 = v4aVar;
                                j5 = j2;
                                dn8Var = (dn8) objC;
                                j2 = j5;
                                r10 = v4aVar2;
                                if (dn8Var != null) {
                                    if (dn8Var.a() != iycVar2) {
                                        i23Var.g(Long.valueOf(j2), dn8Var);
                                        do {
                                            value3 = n5gVar.getValue();
                                            map3 = (Map) value3;
                                            iycVarA5 = dn8Var.a();
                                            if (iycVarA5 != null) {
                                                lValueOf3 = Long.valueOf(j2);
                                                map3.getClass();
                                                if (map3.isEmpty()) {
                                                    mapT3 = Collections.singletonMap(lValueOf3, iycVarA5);
                                                    mapT3.getClass();
                                                } else {
                                                    LinkedHashMap linkedHashMap11 = new LinkedHashMap(map3);
                                                    linkedHashMap11.put(lValueOf3, iycVarA5);
                                                    mapT3 = linkedHashMap11;
                                                }
                                            } else {
                                                mapT3 = jk8.T(Long.valueOf(j2), map3);
                                            }
                                        } while (!n5gVar.i(value3, mapT3));
                                    } else {
                                        if (iycVar2 == null) {
                                            iycVarA4 = dn8Var.a();
                                        } else {
                                            iycVarA4 = iycVar2;
                                        }
                                        mn8Var.v = mr2Var2;
                                        mn8Var.w = iycVar2;
                                        mn8Var.x = r10;
                                        mn8Var.y = j2;
                                        mn8Var.B = 3;
                                        objC = v(j2, iycVarA4, mn8Var);
                                        if (objC != jc3Var) {
                                            iyc iycVar6 = iycVar2;
                                            r8 = r10;
                                            j4 = j2;
                                            iycVar3 = iycVar6;
                                            mr2Var3 = mr2Var2;
                                            dn8Var = (dn8) objC;
                                            j3 = j4;
                                            r10 = r8;
                                            if (dn8Var == null) {
                                                p(j3, iycVar3);
                                                r9 = r10;
                                            } else if (dn8Var.a() == iycVar3) {
                                                i23Var.g(Long.valueOf(j3), dn8Var);
                                                do {
                                                    value2 = n5gVar.getValue();
                                                    map2 = (Map) value2;
                                                    iycVarA3 = dn8Var.a();
                                                    if (iycVarA3 != null) {
                                                        lValueOf2 = Long.valueOf(j3);
                                                        map2.getClass();
                                                        if (map2.isEmpty()) {
                                                            mapT2 = Collections.singletonMap(lValueOf2, iycVarA3);
                                                            mapT2.getClass();
                                                        } else {
                                                            LinkedHashMap linkedHashMap12 = new LinkedHashMap(map2);
                                                            linkedHashMap12.put(lValueOf2, iycVarA3);
                                                            mapT2 = linkedHashMap12;
                                                        }
                                                    } else {
                                                        mapT2 = jk8.T(Long.valueOf(j3), map2);
                                                    }
                                                } while (!n5gVar.i(value2, mapT2));
                                            } else {
                                                if (iycVar3 == null) {
                                                    iycVarA2 = dn8Var.a();
                                                } else {
                                                    iycVarA2 = iycVar3;
                                                }
                                                mn8Var.v = null;
                                                mn8Var.w = iycVar3;
                                                mn8Var.x = r10;
                                                mn8Var.y = j3;
                                                mn8Var.B = 5;
                                                objC = v(j3, iycVarA2, mn8Var);
                                                if (objC != jc3Var) {
                                                    iycVar4 = iycVar3;
                                                    r10 = r10;
                                                    dn8Var = (dn8) objC;
                                                    if (dn8Var == null) {
                                                        p(j3, iycVar4);
                                                        r9 = r10;
                                                    } else {
                                                        i23Var.g(Long.valueOf(j3), dn8Var);
                                                        do {
                                                            value = n5gVar.getValue();
                                                            map = (Map) value;
                                                            iycVarA = dn8Var.a();
                                                            if (iycVarA != null) {
                                                                lValueOf = Long.valueOf(j3);
                                                                map.getClass();
                                                                if (map.isEmpty()) {
                                                                    mapT = Collections.singletonMap(lValueOf, iycVarA);
                                                                    mapT.getClass();
                                                                } else {
                                                                    LinkedHashMap linkedHashMap13 = new LinkedHashMap(map);
                                                                    linkedHashMap13.put(lValueOf, iycVarA);
                                                                    mapT = linkedHashMap13;
                                                                }
                                                            } else {
                                                                mapT = jk8.T(Long.valueOf(j3), map);
                                                            }
                                                        } while (!n5gVar.i(value, mapT));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    dn8Var2 = dn8Var;
                                    r15 = r10;
                                    obj2 = null;
                                    r15.g(obj2);
                                    return dn8Var2;
                                }
                                leg.X0(str2, null, "Cannot establish reaction state for " + j2 + "; refusing to write blind", false);
                                r9 = r10;
                                r16 = r9;
                            }
                        } else {
                            r10 = v4aVar;
                            if (dn8Var != null) {
                                if (dn8Var.a() != iycVar2) {
                                    i23Var.g(Long.valueOf(j2), dn8Var);
                                    do {
                                        value3 = n5gVar.getValue();
                                        map3 = (Map) value3;
                                        iycVarA5 = dn8Var.a();
                                        if (iycVarA5 != null) {
                                            lValueOf3 = Long.valueOf(j2);
                                            map3.getClass();
                                            if (map3.isEmpty()) {
                                                mapT3 = Collections.singletonMap(lValueOf3, iycVarA5);
                                                mapT3.getClass();
                                            } else {
                                                LinkedHashMap linkedHashMap14 = new LinkedHashMap(map3);
                                                linkedHashMap14.put(lValueOf3, iycVarA5);
                                                mapT3 = linkedHashMap14;
                                            }
                                        } else {
                                            mapT3 = jk8.T(Long.valueOf(j2), map3);
                                        }
                                    } while (!n5gVar.i(value3, mapT3));
                                } else {
                                    if (iycVar2 == null) {
                                        iycVarA4 = dn8Var.a();
                                    } else {
                                        iycVarA4 = iycVar2;
                                    }
                                    mn8Var.v = mr2Var2;
                                    mn8Var.w = iycVar2;
                                    mn8Var.x = r10;
                                    mn8Var.y = j2;
                                    mn8Var.B = 3;
                                    objC = v(j2, iycVarA4, mn8Var);
                                    if (objC != jc3Var) {
                                        iyc iycVar7 = iycVar2;
                                        r8 = r10;
                                        j4 = j2;
                                        iycVar3 = iycVar7;
                                        mr2Var3 = mr2Var2;
                                        dn8Var = (dn8) objC;
                                        j3 = j4;
                                        r10 = r8;
                                        if (dn8Var == null) {
                                            p(j3, iycVar3);
                                            r9 = r10;
                                        } else if (dn8Var.a() == iycVar3) {
                                            i23Var.g(Long.valueOf(j3), dn8Var);
                                            do {
                                                value2 = n5gVar.getValue();
                                                map2 = (Map) value2;
                                                iycVarA3 = dn8Var.a();
                                                if (iycVarA3 != null) {
                                                    lValueOf2 = Long.valueOf(j3);
                                                    map2.getClass();
                                                    if (map2.isEmpty()) {
                                                        mapT2 = Collections.singletonMap(lValueOf2, iycVarA3);
                                                        mapT2.getClass();
                                                    } else {
                                                        LinkedHashMap linkedHashMap15 = new LinkedHashMap(map2);
                                                        linkedHashMap15.put(lValueOf2, iycVarA3);
                                                        mapT2 = linkedHashMap15;
                                                    }
                                                } else {
                                                    mapT2 = jk8.T(Long.valueOf(j3), map2);
                                                }
                                            } while (!n5gVar.i(value2, mapT2));
                                        } else {
                                            if (iycVar3 == null) {
                                                iycVarA2 = dn8Var.a();
                                            } else {
                                                iycVarA2 = iycVar3;
                                            }
                                            mn8Var.v = null;
                                            mn8Var.w = iycVar3;
                                            mn8Var.x = r10;
                                            mn8Var.y = j3;
                                            mn8Var.B = 5;
                                            objC = v(j3, iycVarA2, mn8Var);
                                            if (objC != jc3Var) {
                                                iycVar4 = iycVar3;
                                                r10 = r10;
                                                dn8Var = (dn8) objC;
                                                if (dn8Var == null) {
                                                    p(j3, iycVar4);
                                                    r9 = r10;
                                                } else {
                                                    i23Var.g(Long.valueOf(j3), dn8Var);
                                                    do {
                                                        value = n5gVar.getValue();
                                                        map = (Map) value;
                                                        iycVarA = dn8Var.a();
                                                        if (iycVarA != null) {
                                                            lValueOf = Long.valueOf(j3);
                                                            map.getClass();
                                                            if (map.isEmpty()) {
                                                                mapT = Collections.singletonMap(lValueOf, iycVarA);
                                                                mapT.getClass();
                                                            } else {
                                                                LinkedHashMap linkedHashMap16 = new LinkedHashMap(map);
                                                                linkedHashMap16.put(lValueOf, iycVarA);
                                                                mapT = linkedHashMap16;
                                                            }
                                                        } else {
                                                            mapT = jk8.T(Long.valueOf(j3), map);
                                                        }
                                                    } while (!n5gVar.i(value, mapT));
                                                }
                                            }
                                        }
                                    }
                                }
                                dn8Var2 = dn8Var;
                                r15 = r10;
                                obj2 = null;
                                r15.g(obj2);
                                return dn8Var2;
                            }
                            leg.X0(str2, null, "Cannot establish reaction state for " + j2 + "; refusing to write blind", false);
                            r9 = r10;
                            r16 = r9;
                        }
                        return jc3Var;
                    }
                    leg.X0(str2, null, "Reaction id " + j2 + " is both a comment and a reply; refusing to write", false);
                    r16 = v4aVar;
                    obj2 = null;
                    dn8Var2 = null;
                    r15 = r16;
                    r15.g(obj2);
                    return dn8Var2;
                } catch (Throwable th4) {
                    th = th4;
                    r10 = v4aVar;
                    obj = null;
                    r6 = r10;
                    r6.g(obj);
                    throw th;
                }
            } catch (CancellationException e10) {
                throw e10;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    public final yth m(mq8 mq8Var, long j) {
        Long lValueOf;
        Object objValueOf;
        i23 i23Var;
        String strC;
        String strA;
        uei ueiVar = null;
        if (mq8Var.c() <= 0) {
            this.t.b("Dropping MDBList comment with invalid id " + mq8Var.c());
            return null;
        }
        long jC = mq8Var.c();
        if (j != 0) {
            lValueOf = Long.valueOf(jC);
            objValueOf = Long.valueOf(j);
            i23Var = this.w;
        } else {
            lValueOf = Long.valueOf(jC);
            objValueOf = woi.a;
            i23Var = this.x;
        }
        i23Var.g(lValueOf, objValueOf);
        h(mq8Var, mq8Var.c());
        long jC2 = mq8Var.c();
        String strA2 = mq8Var.a();
        boolean zI = mq8Var.i();
        String strB = mq8Var.b();
        String strJ = mq8Var.j();
        int iH = mq8Var.h();
        int iD = mq8Var.d();
        Double dL = mq8Var.l();
        Integer numValueOf = dL != null ? Integer.valueOf(ul8.Q(dL.doubleValue())) : null;
        hr8 hr8VarK = mq8Var.k();
        if (hr8VarK != null && (strC = hr8VarK.c()) != null) {
            if (xcg.X0(strC)) {
                strC = null;
            }
            if (strC == null) {
                if (mq8Var.m()) {
                    strC = "__mdblist_self__";
                } else {
                    strC = "mdblist";
                }
            }
        } else if (mq8Var.m()) {
            strC = "__mdblist_self__";
        } else {
            strC = "mdblist";
        }
        if (mq8Var.m()) {
            this.A.n(null, strC);
        }
        hr8 hr8VarK2 = mq8Var.k();
        String strB2 = hr8VarK2 != null ? hr8VarK2.b() : null;
        rei reiVar = new rei(strC);
        hr8 hr8VarK3 = mq8Var.k();
        if (hr8VarK3 != null && (strA = hr8VarK3.a()) != null) {
            Map mapSingletonMap = Collections.singletonMap("full", strA);
            mapSingletonMap.getClass();
            ueiVar = new uei(mapSingletonMap);
        }
        return new yth(jC2, strA2, zI, false, j, strB, strJ, iH, iD, numValueOf, (String) null, new oei(strC, strB2, false, reiVar, ueiVar, 130678), (euh) null, false, (String) null, 60424);
    }

    public final ArrayList n(long j, List list) {
        n5g n5gVar;
        Object value;
        LinkedHashMap linkedHashMap;
        iyc iycVarA;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yth ythVarM = m((mq8) it.next(), j);
            if (ythVarM != null) {
                arrayList.add(ythVarM);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(Long.valueOf(((yth) obj).d()));
        }
        Set setD1 = ql2.D1(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            yth ythVar = (yth) obj2;
            dn8 dn8Var = (dn8) this.u.c(Long.valueOf(ythVar.d()));
            k3b k3bVar = (dn8Var == null || (iycVarA = dn8Var.a()) == null) ? null : new k3b(Long.valueOf(ythVar.d()), iycVarA);
            if (k3bVar != null) {
                arrayList3.add(k3bVar);
            }
        }
        Map mapB0 = jk8.b0(arrayList3);
        do {
            n5gVar = this.z;
            value = n5gVar.getValue();
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) value).entrySet()) {
                if (!setD1.contains(Long.valueOf(((Number) entry.getKey()).longValue()))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } while (!n5gVar.i(value, jk8.W(linkedHashMap, mapB0)));
        return arrayList;
    }

    @Override // defpackage.xq2
    public final Object o(long j, vu2 vu2Var) {
        return this.v.c(new Long(j));
    }

    public final void p(long j, iyc iycVar) {
        n5g n5gVar;
        Object value;
        Map mapT;
        do {
            n5gVar = this.z;
            value = n5gVar.getValue();
            Map map = (Map) value;
            Long lValueOf = Long.valueOf(j);
            if (iycVar != null) {
                map.getClass();
                if (map.isEmpty()) {
                    mapT = Collections.singletonMap(lValueOf, iycVar);
                    mapT.getClass();
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                    linkedHashMap.put(lValueOf, iycVar);
                    mapT = linkedHashMap;
                }
            } else {
                mapT = jk8.T(lValueOf, map);
            }
        } while (!n5gVar.i(value, mapT));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // defpackage.xq2
    public final Object r(mr2 mr2Var, String str, int i, String str2, la3 la3Var) throws o71 {
        gn8 gn8Var;
        String str3;
        jc3 jc3Var;
        if (la3Var instanceof gn8) {
            gn8Var = (gn8) la3Var;
            int i2 = gn8Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gn8Var.x = i2 - Integer.MIN_VALUE;
            } else {
                gn8Var = new gn8(this, la3Var);
            }
        } else {
            gn8Var = new gn8(this, la3Var);
        }
        gn8 gn8Var2 = gn8Var;
        Object objE = gn8Var2.v;
        int i3 = gn8Var2.x;
        String str4 = null;
        if (i3 == 0) {
            d26.N(objE);
            cn8 cn8VarA = a(mr2Var);
            if (cn8VarA == null) {
                throw new o71("comment_error_unsupported", (byte) 2);
            }
            int i4 = i - 1;
            if (i4 < 0) {
                i4 = 0;
            }
            int i5 = i4 * 30;
            String strB = cn8VarA.b();
            String strA = cn8VarA.a();
            if (e77.i(str, "likes")) {
                str4 = "popular";
            } else {
                if (e77.i(str, "newest")) {
                    str3 = "newest";
                }
                gn8Var2.x = 1;
                bm2 bm2Var = this.q.a;
                objE = bm2Var.e(qo6.b, "discussion/{provider}/{type}/{id}", new yn8(strB, strA, str3, i5, (byte) 2), new df7(bm2Var, (byte) 28), gn8Var2);
                jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            }
            str3 = str4;
            gn8Var2.x = 1;
            bm2 bm2Var2 = this.q.a;
            objE = bm2Var2.e(qo6.b, "discussion/{provider}/{type}/{id}", new yn8(strB, strA, str3, i5, (byte) 2), new df7(bm2Var2, (byte) 28), gn8Var2);
            jc3Var = jc3.q;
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
        if (!pbdVar.a()) {
            throw new o71(b(pbdVar, "error_network"), (byte) 2);
        }
        er8 er8Var = (er8) pbdVar.d;
        return er8Var == null ? new dq2(mp4.q, false) : new dq2(n(0L, er8Var.a()), er8Var.b());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.xq2
    public final Object s(long j, la3 la3Var) {
        hn8 hn8Var;
        if (la3Var instanceof hn8) {
            hn8Var = (hn8) la3Var;
            int i = hn8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                hn8Var.y = i - Integer.MIN_VALUE;
            } else {
                hn8Var = new hn8(this, la3Var);
            }
        } else {
            hn8Var = new hn8(this, la3Var);
        }
        hn8 hn8Var2 = hn8Var;
        Object objE = hn8Var2.w;
        int i2 = hn8Var2.y;
        try {
            if (i2 == 0) {
                d26.N(objE);
                br8 br8Var = this.q;
                hn8Var2.v = j;
                hn8Var2.y = 1;
                bm2 bm2Var = br8Var.a;
                objE = bm2Var.e(qo6.b, "discussion/comments/{id}/replies", new xa(j, (byte) 11), new df7(bm2Var, (byte) 29), hn8Var2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = hn8Var2.v;
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (!pbdVar.a()) {
                return new mq2("error_failed_load_replies");
            }
            vq8 vq8Var = (vq8) pbdVar.d;
            List listA = vq8Var != null ? vq8Var.a() : null;
            if (listA == null) {
                listA = mp4.q;
            }
            return new nq2(n(j, listA));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.t.a, tb2.m("Failed to load MDBList replies for ", j), e2);
            return new mq2("error_failed_load_replies");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(String str, gt5 gt5Var, la3 la3Var) {
        on8 on8Var;
        if (la3Var instanceof on8) {
            on8Var = (on8) la3Var;
            int i = on8Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                on8Var.y = i - Integer.MIN_VALUE;
            } else {
                on8Var = new on8(this, la3Var);
            }
        } else {
            on8Var = new on8(this, la3Var);
        }
        Object objJ = on8Var.w;
        int i2 = on8Var.y;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                on8Var.v = str;
                on8Var.y = 1;
                objJ = gt5Var.j(on8Var);
                Object obj = jc3.q;
                if (objJ == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = on8Var.v;
                d26.N(objJ);
            }
            return (oq2) objJ;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.t.a, "MDBList discussion write failed", e2);
            return new mq2(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        if (r12 != r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        if (r12 == r0) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(long r9, defpackage.iyc r11, defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn8.v(long, iyc, la3):java.lang.Object");
    }

    @Override // defpackage.xq2
    public final rg5 x() {
        return this.B;
    }
}
