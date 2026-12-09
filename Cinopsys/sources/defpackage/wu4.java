package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wu4 {
    public final tgd a;
    public final ts0 b = new ts0(6);
    public final jk2 c = new jk2(1);

    public wu4(tgd tgdVar) {
        this.a = tgdVar;
    }

    public static Object K(wu4 wu4Var, String str, int i, int i2, int i3, String str2, Integer num, Double d, la3 la3Var) {
        Object objL0 = leg.L0(la3Var, new uu4(wu4Var, str, i, i2, i3, str2, null, num, d, null), wu4Var.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static Object L(wu4 wu4Var, String str, int i, int i2, int i3, String str2, String str3, Integer num, Double d, la3 la3Var) {
        zt4 zt4Var;
        String str4;
        String str5;
        int i4;
        int i5;
        int i6;
        String str6;
        Integer num2;
        Double d2;
        wu4 wu4Var2;
        if (la3Var instanceof zt4) {
            zt4Var = (zt4) la3Var;
            int i7 = zt4Var.G;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                zt4Var.G = i7 - Integer.MIN_VALUE;
            } else {
                zt4Var = new zt4(wu4Var, la3Var);
            }
        } else {
            zt4Var = new zt4(wu4Var, la3Var);
        }
        zt4 zt4Var2 = zt4Var;
        Object obj = zt4Var2.E;
        int i8 = zt4Var2.G;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i8 == 0) {
            d26.N(obj);
            zt4Var2.v = wu4Var;
            zt4Var2.w = str;
            zt4Var2.x = str2;
            str4 = str3;
            zt4Var2.y = str4;
            zt4Var2.z = num;
            zt4Var2.A = d;
            zt4Var2.B = i;
            zt4Var2.C = i2;
            zt4Var2.D = i3;
            zt4Var2.G = 1;
            Object objM0 = leg.M0(zt4Var2, new du4(str, i, i2, ja3Var, (byte) 9), wu4Var.a, true, false);
            if (objM0 == jc3Var) {
                return jc3Var;
            }
            str5 = str;
            i4 = i;
            i5 = i2;
            i6 = i3;
            str6 = str2;
            obj = objM0;
            num2 = num;
            d2 = d;
            wu4Var2 = wu4Var;
        } else {
            if (i8 != 1) {
                if (i8 == 2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i9 = zt4Var2.D;
            int i10 = zt4Var2.C;
            int i11 = zt4Var2.B;
            Double d3 = zt4Var2.A;
            Integer num3 = zt4Var2.z;
            String str7 = zt4Var2.y;
            str6 = zt4Var2.x;
            String str8 = zt4Var2.w;
            wu4 wu4Var3 = zt4Var2.v;
            d26.N(obj);
            wu4Var2 = wu4Var3;
            d2 = d3;
            i4 = i11;
            str5 = str8;
            num2 = num3;
            i5 = i10;
            str4 = str7;
            i6 = i9;
        }
        if (((Number) obj).intValue() <= 0) {
            zt4Var2.v = null;
            zt4Var2.w = null;
            zt4Var2.x = null;
            zt4Var2.y = null;
            zt4Var2.z = null;
            zt4Var2.A = null;
            zt4Var2.B = i4;
            zt4Var2.C = i5;
            zt4Var2.D = i6;
            zt4Var2.G = 2;
            if (M(wu4Var2, str5, i4, i5, i6, str6, str4, num2, null, d2, zt4Var2, 384) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    public static Object M(wu4 wu4Var, String str, int i, int i2, int i3, String str2, String str3, Integer num, String str4, Double d, la3 la3Var, int i4) {
        Object objL0 = leg.L0(la3Var, new vu4(wu4Var, str, i, i2, i3, str2, str3, num, (i4 & 128) != 0 ? null : str4, (i4 & 512) == 0, (i4 & 1024) != 0 ? null : d, null), wu4Var.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b6, code lost:
    
        if (r12.H(r7, r4, r3, r0, r6, r15, r5, r8) == r11) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object N(defpackage.wu4 r16, java.lang.String r17, int r18, int r19, int r20, java.lang.String r21, java.lang.String r22, java.lang.Integer r23, java.lang.String r24, boolean r25, java.lang.Double r26, defpackage.la3 r27) {
        /*
            r0 = r16
            r1 = r27
            boolean r2 = r1 instanceof defpackage.au4
            if (r2 == 0) goto L18
            r2 = r1
            au4 r2 = (defpackage.au4) r2
            int r3 = r2.F
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.F = r3
        L16:
            r8 = r2
            goto L1e
        L18:
            au4 r2 = new au4
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r8.D
            int r2 = r8.F
            r9 = 2
            r3 = 1
            r10 = 0
            jc3 r11 = defpackage.jc3.q
            if (r2 == 0) goto L4e
            if (r2 == r3) goto L38
            if (r2 != r9) goto L32
            defpackage.d26.N(r1)
            goto Lb9
        L32:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r10
        L38:
            boolean r0 = r8.C
            int r2 = r8.B
            int r3 = r8.A
            int r4 = r8.z
            java.lang.Double r5 = r8.y
            java.lang.String r6 = r8.x
            java.lang.String r7 = r8.w
            wu4 r12 = r8.v
            defpackage.d26.N(r1)
            r15 = r0
            r14 = r2
            goto L89
        L4e:
            defpackage.d26.N(r1)
            r8.v = r0
            r1 = r17
            r8.w = r1
            r12 = r21
            r8.x = r12
            r13 = r26
            r8.y = r13
            r2 = r18
            r8.z = r2
            r4 = r19
            r8.A = r4
            r14 = r20
            r8.B = r14
            r15 = r25
            r8.C = r15
            r8.F = r3
            r7 = 0
            r5 = r23
            r6 = r24
            r3 = r4
            r4 = r22
            java.lang.Object r4 = f(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r4 == r11) goto Lb8
            r7 = r17
            r4 = r18
            r3 = r19
            r6 = r12
            r5 = r13
            r12 = r16
        L89:
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r14)
            r8.v = r10
            r8.w = r10
            r8.x = r10
            r8.y = r10
            r8.z = r4
            r8.A = r3
            r8.B = r14
            r8.C = r15
            r8.F = r9
            r20 = r0
            r19 = r3
            r18 = r4
            r23 = r5
            r21 = r6
            r17 = r7
            r24 = r8
            r16 = r12
            r22 = r15
            java.lang.Object r0 = r16.H(r17, r18, r19, r20, r21, r22, r23, r24)
            if (r0 != r11) goto Lb9
        Lb8:
            return r11
        Lb9:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu4.N(wu4, java.lang.String, int, int, int, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, boolean, java.lang.Double, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object e(wu4 wu4Var, ArrayList arrayList, la3 la3Var) {
        wt4 wt4Var;
        wu4 wu4Var2;
        Iterator it;
        Object obj;
        jc3 jc3Var;
        if (la3Var instanceof wt4) {
            wt4Var = (wt4) la3Var;
            int i = wt4Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                wt4Var.z = i - Integer.MIN_VALUE;
            } else {
                wt4Var = new wt4(wu4Var, la3Var);
            }
        } else {
            wt4Var = new wt4(wu4Var, la3Var);
        }
        Object obj2 = wt4Var.x;
        int i2 = wt4Var.z;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj2);
            Iterator it2 = ql2.D0(arrayList, 900).iterator();
            wu4Var2 = wu4Var;
            it = it2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = wt4Var.w;
            wu4Var2 = wt4Var.v;
            d26.N(obj2);
        }
        do {
            boolean zHasNext = it.hasNext();
            obj = woi.a;
            if (!zHasNext) {
                return obj;
            }
            List list = (List) it.next();
            wt4Var.v = wu4Var2;
            wt4Var.w = it;
            wt4Var.z = 1;
            wu4Var2.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("DELETE FROM episodes WHERE id IN (");
            String strQ = lra.q(")", sb, list);
            Object objM0 = leg.M0(wt4Var, new nw1(strQ, list, ja3Var, (byte) 5), wu4Var2.a, false, true);
            jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                obj = objM0;
            }
        } while (obj != jc3Var);
        return jc3Var;
    }

    public static Object f(wu4 wu4Var, String str, int i, int i2, String str2, Integer num, String str3, String str4, la3 la3Var) {
        Object objL0 = leg.L0(la3Var, new eu4(wu4Var, str, i, i2, str2, num, str3, str4, null, null, null, null, null), wu4Var.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0122  */
    /* JADX WARN: Code duplicated, block: B:29:0x0170  */
    /* JADX WARN: Code duplicated, block: B:31:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:33:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:35:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x0213  */
    /* JADX WARN: Code duplicated, block: B:39:0x0216  */
    /* JADX WARN: Code duplicated, block: B:42:0x021e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0223  */
    /* JADX WARN: Code duplicated, block: B:46:0x0268  */
    /* JADX WARN: Code duplicated, block: B:49:0x026c A[PHI: r0 r1 r2 r3 r4 r6 r13 r15
      0x026c: PHI (r0v12 int) = (r0v9 int), (r0v13 int) binds: [B:43:0x0221, B:48:0x026b] A[DONT_GENERATE, DONT_INLINE]
      0x026c: PHI (r1v17 int) = (r1v14 int), (r1v18 int) binds: [B:43:0x0221, B:48:0x026b] A[DONT_GENERATE, DONT_INLINE]
      0x026c: PHI (r2v12 lv4) = (r2v9 lv4), (r2v13 lv4) binds: [B:43:0x0221, B:48:0x026b] A[DONT_GENERATE, DONT_INLINE]
      0x026c: PHI (r3v11 java.lang.String) = (r3v8 java.lang.String), (r3v12 java.lang.String) binds: [B:43:0x0221, B:48:0x026b] A[DONT_GENERATE, DONT_INLINE]
      0x026c: PHI (r4v20 java.lang.String) = (r4v14 java.lang.String), (r4v26 java.lang.String) binds: [B:43:0x0221, B:48:0x026b] A[DONT_GENERATE, DONT_INLINE]
      0x026c: PHI (r6v11 java.lang.String) = (r6v8 java.lang.String), (r6v13 java.lang.String) binds: [B:43:0x0221, B:48:0x026b] A[DONT_GENERATE, DONT_INLINE]
      0x026c: PHI (r13v10 java.lang.String) = (r13v7 java.lang.String), (r13v11 java.lang.String) binds: [B:43:0x0221, B:48:0x026b] A[DONT_GENERATE, DONT_INLINE]
      0x026c: PHI (r15v14 wu4) = (r15v10 wu4), (r15v16 wu4) binds: [B:43:0x0221, B:48:0x026b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x026f  */
    /* JADX WARN: Code duplicated, block: B:61:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x0308  */
    /* JADX WARN: Code duplicated, block: B:70:0x0311  */
    /* JADX WARN: Code duplicated, block: B:75:0x034b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0269, code lost:
    
        if (r4 != r12) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0302, code lost:
    
        if (r37.G(r38, r39, r5, r41, r13) == r12) goto L74;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object g(defpackage.wu4 r37, java.lang.String r38, int r39, int r40, java.lang.String r41, java.lang.Integer r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.Integer r46, java.lang.Double r47, java.lang.String r48, defpackage.la3 r49) {
        /*
            Method dump skipped, instruction units count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu4.g(wu4, java.lang.String, int, int, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Double, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object t(wu4 wu4Var, List list, la3 la3Var) {
        yt4 yt4Var;
        wu4 wu4Var2;
        Iterator it;
        Object obj;
        jc3 jc3Var;
        if (la3Var instanceof yt4) {
            yt4Var = (yt4) la3Var;
            int i = yt4Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                yt4Var.z = i - Integer.MIN_VALUE;
            } else {
                yt4Var = new yt4(wu4Var, la3Var);
            }
        } else {
            yt4Var = new yt4(wu4Var, la3Var);
        }
        Object obj2 = yt4Var.x;
        int i2 = yt4Var.z;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj2);
            Iterator it2 = ql2.D0(list, 900).iterator();
            wu4Var2 = wu4Var;
            it = it2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = yt4Var.w;
            wu4Var2 = yt4Var.v;
            d26.N(obj2);
        }
        do {
            boolean zHasNext = it.hasNext();
            obj = woi.a;
            if (!zHasNext) {
                return obj;
            }
            List list2 = (List) it.next();
            yt4Var.v = wu4Var2;
            yt4Var.w = it;
            yt4Var.z = 1;
            wu4Var2.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("UPDATE episodes SET episode_number = -id WHERE id IN (");
            String strQ = lra.q(")", sb, list2);
            Object objM0 = leg.M0(yt4Var, new nw1(strQ, list2, ja3Var, (byte) 7), wu4Var2.a, false, true);
            jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                obj = objM0;
            }
        } while (obj != jc3Var);
        return jc3Var;
    }

    public static c83 u(wu4 wu4Var, String str, int i, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 500;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        wu4Var.getClass();
        return jn4.D(wu4Var.a, new String[]{"episodes", "shows", "show_genre_concat", "media_cache", "hidden_items"}, new ou4(str, i, i3, i5, (ja3) null, (byte) 0));
    }

    public static c83 v(wu4 wu4Var, String str, int i, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 500;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        wu4Var.getClass();
        return jn4.D(wu4Var.a, new String[]{"episodes", "shows", "show_genre_concat", "media_cache", "hidden_items"}, new ou4(str, i, i3, i5, (ja3) null, (byte) 1));
    }

    public final Object A(int i, int i2, la3 la3Var, String str) {
        Object objM0 = leg.M0(la3Var, new du4(str, i, i2, (ja3) null, (byte) 14), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object B(String str, List list, String str2, int i, ojg ojgVar) {
        StringBuilder sbH = q8k.h("\n        UPDATE episodes\n        SET is_watched = ?, watched_at = ?, plays = ?\n        WHERE show_backend_id = ?\n        AND (show_backend_id || ':' || season_number || ':' || episode_number) IN (");
        int size = list.size();
        qgl.h(size, sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        AND NOT (");
        tb2.A(sbH, "?", " AND EXISTS (", "\n", "            SELECT 1 FROM sync_queue q");
        tb2.A(sbH, "\n", "            WHERE q.operation_type = 'REMOVE_HISTORY'", "\n", "              AND q.media_type != 'MOVIE'");
        tb2.A(sbH, "\n", "              AND q.backend_id = episodes.show_backend_id", "\n", "              AND (q.season_number IS NULL OR q.season_number = episodes.season_number)");
        Object objM0 = leg.M0(ojgVar, new wg3(cg5.r(sbH, "\n", "              AND (q.episode_number IS NULL OR q.episode_number = episodes.episode_number)))", "\n", "        "), str2, i, str, list, size, (ja3) null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object C(int i, int i2, la3 la3Var, String str, String str2, boolean z) {
        Object objM0 = leg.M0(la3Var, new gu4(z, str2, str, i, i2, null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object D(String str, List list, boolean z, String str2, la3 la3Var) {
        StringBuilder sbH = q8k.h("\n        UPDATE episodes\n        SET is_watched = ?, watched_at = ?\n        WHERE show_backend_id = ?\n        AND (show_backend_id || ':' || season_number || ':' || episode_number) IN (");
        int size = list.size();
        qgl.h(size, sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        AND NOT (");
        tb2.A(sbH, "?", " AND EXISTS (", "\n", "            SELECT 1 FROM sync_queue q");
        tb2.A(sbH, "\n", "            WHERE q.operation_type = 'REMOVE_HISTORY'", "\n", "              AND q.media_type != 'MOVIE'");
        tb2.A(sbH, "\n", "              AND q.backend_id = episodes.show_backend_id", "\n", "              AND (q.season_number IS NULL OR q.season_number = episodes.season_number)");
        Object objM0 = leg.M0(la3Var, new qu4(cg5.r(sbH, "\n", "              AND (q.episode_number IS NULL OR q.episode_number = episodes.episode_number)))", "\n", "        "), z, str2, str, list, size, (ja3) null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object E(int i, int i2, la3 la3Var, String str, String str2) {
        Object objM0 = leg.M0(la3Var, new i7(str2, str, i, i2, (ja3) null, (byte) 3), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object F(int i, int i2, la3 la3Var, String str, String str2) {
        Object objM0 = leg.M0(la3Var, new i7(str2, str, i, i2, (ja3) null, (byte) 4), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object G(int i, int i2, la3 la3Var, String str, String str2) {
        Object objM0 = leg.M0(la3Var, new i7(str2, str, i, i2, (ja3) null, (byte) 5), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object H(String str, int i, int i2, Integer num, String str2, boolean z, Double d, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new su4(num, d, str2, z, str, i, i2, null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object J(int i, int i2, la3 la3Var, String str, String str2) {
        Object objM0 = leg.M0(la3Var, new tu4(i, str2, str, i2, null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object a(List list, la3 la3Var) {
        StringBuilder sbH = q8k.h("\n        UPDATE episodes\n        SET user_rating = NULL, user_rating_precise = NULL, rated_at = NULL, rating_remote_confirmed = 0\n        WHERE user_rating IS NOT NULL\n        AND (show_backend_id || ':' || season_number || ':' || episode_number) IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        ");
        Object objM0 = leg.M0(la3Var, new nw1(sbH.toString(), list, null, (byte) 4), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object b(la3 la3Var, String str, List list) {
        Object objM0 = leg.M0(la3Var, new cu4(lra.q(")", q8k.h("UPDATE episodes SET watched_remote_confirmed = 0 WHERE show_backend_id = ? AND is_watched = 0 AND show_backend_id || ':' || season_number || ':' || episode_number IN ("), list), str, list, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object c(la3 la3Var, String str, List list) {
        StringBuilder sbH = q8k.h("\n        UPDATE episodes SET is_watched = 0, watched_at = NULL, plays = 0\n        WHERE show_backend_id = ?\n        AND (season_number || ':' || episode_number) IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        AND NOT EXISTS (");
        tb2.A(sbH, "\n", "            SELECT 1 FROM watch_history wh", "\n", "            WHERE wh.media_type = 'episode'");
        tb2.A(sbH, "\n", "            AND wh.show_backend_id = episodes.show_backend_id", "\n", "            AND wh.season_number = episodes.season_number");
        tb2.A(sbH, "\n", "            AND wh.episode_number = episodes.episode_number", "\n", "        )");
        Object objM0 = leg.M0(la3Var, new cu4(tb2.q(sbH, "\n", "        "), str, list, null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object d(int i, int i2, la3 la3Var, String str) {
        Object objM0 = leg.M0(la3Var, new du4(str, i, i2, (ja3) null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object h(int i, int i2, ja3 ja3Var, String str) {
        return leg.M0(ja3Var, new du4(str, i, i2, (ja3) null, (byte) 2), this.a, true, false);
    }

    public final Object i(List list, la3 la3Var) {
        return leg.M0(la3Var, new dc1(null, lra.q(")", q8k.h("SELECT * FROM episodes WHERE show_backend_id IN ("), list), list), this.a, true, false);
    }

    public final Object j(String str, la3 la3Var) {
        return leg.M0(la3Var, new n90(str, null, (byte) 16), this.a, true, false);
    }

    public final Object k(int i, la3 la3Var, String str) {
        return leg.M0(la3Var, new c7(str, i, (ja3) null, (byte) 10), this.a, true, false);
    }

    public final Object l(String str, la3 la3Var) {
        return leg.M0(la3Var, new n90(str, null, (byte) 17), this.a, true, false);
    }

    public final Object m(int i, int i2, la3 la3Var, String str) {
        return leg.M0(la3Var, new du4(str, i, i2, (ja3) null, (byte) 3), this.a, true, false);
    }

    public final Object n(String str, la3 la3Var) {
        return leg.M0(la3Var, new n90(str, null, (byte) 24), this.a, true, false);
    }

    public final Object o(String str, int i, int i2, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new du4(str, i, i2, (ja3) null, (byte) 5), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object p(List list, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new iu4(this, list, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object q(int i, int i2, la3 la3Var, String str) {
        return leg.M0(la3Var, new du4(str, i, i2, (ja3) null, (byte) 6), this.a, true, false);
    }

    public final Object r(la3 la3Var, String str, List list) {
        StringBuilder sbH = q8k.h("\n        UPDATE episodes\n        SET watched_remote_confirmed = 1\n        WHERE show_backend_id = ?\n        AND is_watched = 1\n        AND (show_backend_id || ':' || season_number || ':' || episode_number) IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        AND NOT EXISTS (");
        tb2.A(sbH, "\n", "            SELECT 1 FROM sync_queue q", "\n", "            WHERE q.operation_type = 'REMOVE_HISTORY'");
        tb2.A(sbH, "\n", "              AND q.media_type != 'MOVIE'", "\n", "              AND q.backend_id = episodes.show_backend_id");
        tb2.A(sbH, "\n", "              AND (q.season_number IS NULL OR q.season_number = episodes.season_number)", "\n", "              AND (q.episode_number IS NULL OR q.episode_number = episodes.episode_number))");
        Object objM0 = leg.M0(la3Var, new cu4(tb2.q(sbH, "\n", "        "), str, list, null, (byte) 2), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object s(List list, g1f g1fVar) {
        Object objL0 = leg.L0(g1fVar, new c8((byte) 9, null, this, list), this.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    public final Object w(int i, int i2, la3 la3Var, String str) {
        Object objM0 = leg.M0(la3Var, new du4(str, i, i2, (ja3) null, (byte) 13), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object x(String str, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new n90(str, null, (byte) 29), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object y(int i, int i2, int i3, la3 la3Var, String str) {
        Object objM0 = leg.M0(la3Var, new ou4(i3, str, i, i2, (ja3) null, (byte) 2), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object z(int i, int i2, la3 la3Var, String str, String str2) {
        Object objM0 = leg.M0(la3Var, new i7(str2, str, i, i2, (ja3) null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
