package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class rud {
    public final tgd a;
    public final lud b = new lud(0);
    public final kq9 c = new kq9((byte) 3);

    public rud(tgd tgdVar) {
        this.a = tgdVar;
    }

    public static /* synthetic */ Object f(rud rudVar, String str, int i, String str2, la3 la3Var, int i2) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return rudVar.e(str, i, str2, null, la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0157 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static Object g(rud rudVar, String str, int i, String str2, Integer num, la3 la3Var) {
        hud hudVar;
        rud rudVar2;
        int i2;
        String str3;
        String str4;
        Integer num2;
        String str5;
        rud rudVar3;
        xzd xzdVar;
        if (la3Var instanceof hud) {
            hudVar = (hud) la3Var;
            int i3 = hudVar.C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hudVar.C = i3 - Integer.MIN_VALUE;
            } else {
                hudVar = new hud(rudVar, la3Var);
            }
        } else {
            hudVar = new hud(rudVar, la3Var);
        }
        Object obj = hudVar.A;
        int i4 = hudVar.C;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i4 == 0) {
            d26.N(obj);
            hudVar.v = rudVar;
            hudVar.w = str;
            hudVar.x = str2;
            hudVar.y = num;
            hudVar.z = i;
            hudVar.C = 1;
            Object objH = rudVar.h(i, hudVar, str);
            if (objH != jc3Var) {
                rudVar2 = rudVar;
                i2 = i;
                str3 = str2;
                obj = objH;
                str4 = str;
                num2 = num;
            }
            return jc3Var;
        }
        if (i4 == 1) {
            i2 = hudVar.z;
            num2 = hudVar.y;
            str3 = hudVar.x;
            String str6 = hudVar.w;
            rudVar2 = hudVar.v;
            d26.N(obj);
            str4 = str6;
        } else {
            if (i4 != 2) {
                if (i4 == 3 || i4 == 4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = hudVar.z;
            num2 = hudVar.y;
            str3 = hudVar.x;
            str5 = hudVar.w;
            rudVar3 = hudVar.v;
            d26.N(obj);
        }
        int i5 = i2;
        xzdVar = new xzd(0L, str5, i5, str3, num2, null, null, false, null, null, null, null, null, 32737);
        hudVar.v = null;
        hudVar.w = null;
        hudVar.x = null;
        hudVar.y = null;
        hudVar.z = i5;
        hudVar.C = 3;
        if (leg.M0(hudVar, new oza((byte) 29, ja3Var, (Object) rudVar3, (Object) xzdVar), rudVar3.a, false, true) != jc3Var) {
            return jc3Var;
        }
        return woiVar;
        if (((xzd) obj) == null) {
            cze czeVar = new cze(str4, null, null, null, null, "", null, null, false, false, null, null, null, null, 0, null, null, null, null, 0L, null, null, null, 0, null, null, null, false, -67, 3);
            str5 = str4;
            hudVar.v = rudVar2;
            hudVar.w = str5;
            hudVar.x = str3;
            hudVar.y = num2;
            hudVar.z = i2;
            hudVar.C = 2;
            Object objM0 = leg.M0(hudVar, new oza((byte) 28, ja3Var, (Object) rudVar2, (Object) czeVar), rudVar2.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                rudVar3 = rudVar2;
                int i6 = i2;
                xzdVar = new xzd(0L, str5, i6, str3, num2, null, null, false, null, null, null, null, null, 32737);
                hudVar.v = null;
                hudVar.w = null;
                hudVar.x = null;
                hudVar.y = null;
                hudVar.z = i6;
                hudVar.C = 3;
                if (leg.M0(hudVar, new oza((byte) 29, ja3Var, (Object) rudVar3, (Object) xzdVar), rudVar3.a, false, true) != jc3Var) {
                    return woiVar;
                }
            }
        } else {
            hudVar.v = null;
            hudVar.w = null;
            hudVar.x = null;
            hudVar.y = null;
            hudVar.z = i2;
            hudVar.C = 4;
            String str7 = str3;
            Object objM1 = leg.M0(hudVar, new k45(str7, num2, str4, i2, null), rudVar2.a, false, true);
            if (objM1 != jc3Var) {
                objM1 = woiVar;
            }
            if (objM1 != jc3Var) {
                return woiVar;
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r0.l(r1, r3) != r5) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object n(defpackage.rud r19, java.util.ArrayList r20, defpackage.la3 r21) {
        /*
            r0 = r19
            r1 = r20
            r2 = r21
            boolean r3 = r2 instanceof defpackage.iud
            if (r3 == 0) goto L19
            r3 = r2
            iud r3 = (defpackage.iud) r3
            int r4 = r3.A
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.A = r4
            goto L1e
        L19:
            iud r3 = new iud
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
            rud r1 = r3.v
            defpackage.d26.N(r2)
            goto L60
        L35:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r8
        L3b:
            java.util.ArrayList r0 = r3.w
            rud r1 = r3.v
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
            if (r2 == r5) goto La5
        L57:
            java.util.Iterator r1 = r1.iterator()
            r18 = r1
            r1 = r0
            r0 = r18
        L60:
            boolean r2 = r0.hasNext()
            woi r4 = defpackage.woi.a
            if (r2 == 0) goto La6
            java.lang.Object r2 = r0.next()
            xzd r2 = (defpackage.xzd) r2
            java.lang.String r15 = r2.i()
            int r16 = r2.h()
            java.lang.String r10 = r2.b()
            java.lang.Integer r11 = r2.j()
            java.lang.Integer r12 = r2.a()
            java.lang.String r13 = r2.e()
            java.lang.Integer r14 = r2.c()
            r3.v = r1
            r3.w = r8
            r3.x = r0
            r3.A = r6
            tgd r2 = r1.a
            j45 r9 = new j45
            r17 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r10 = 0
            java.lang.Object r2 = defpackage.leg.M0(r3, r9, r2, r10, r7)
            if (r2 != r5) goto La3
            r4 = r2
        La3:
            if (r4 != r5) goto L60
        La5:
            return r5
        La6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rud.n(rud, java.util.ArrayList, la3):java.lang.Object");
    }

    public static Object v(rud rudVar, String str, int i, int i2, String str2, Integer num, Double d, la3 la3Var, int i3) {
        Object objL0 = leg.L0(la3Var, new pud(rudVar, str, i, i2, str2, null, (i3 & 32) != 0 ? null : num, d, null), rudVar.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static Object w(rud rudVar, String str, int i, int i2, String str2, String str3, Integer num, Double d, la3 la3Var) {
        jud judVar;
        int i3;
        String str4;
        String str5;
        Integer num2;
        Double d2;
        int i4;
        rud rudVar2;
        String str6;
        if (la3Var instanceof jud) {
            judVar = (jud) la3Var;
            int i5 = judVar.F;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                judVar.F = i5 - Integer.MIN_VALUE;
            } else {
                judVar = new jud(rudVar, la3Var);
            }
        } else {
            judVar = new jud(rudVar, la3Var);
        }
        Object obj = judVar.D;
        int i6 = judVar.F;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i6 == 0) {
            d26.N(obj);
            judVar.v = rudVar;
            judVar.w = str;
            judVar.x = str2;
            judVar.y = str3;
            judVar.z = num;
            judVar.A = d;
            judVar.B = i;
            judVar.C = i2;
            judVar.F = 1;
            Object objM0 = leg.M0(judVar, new nud(str, i, ja3Var, (byte) 6), rudVar.a, true, false);
            if (objM0 != jc3Var) {
                i3 = i;
                str4 = str2;
                str5 = str3;
                obj = objM0;
                num2 = num;
                d2 = d;
                i4 = i2;
                rudVar2 = rudVar;
                str6 = str;
            }
            return jc3Var;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i7 = judVar.C;
        int i8 = judVar.B;
        Double d3 = judVar.A;
        Integer num3 = judVar.z;
        String str7 = judVar.y;
        String str8 = judVar.x;
        String str9 = judVar.w;
        rud rudVar3 = judVar.v;
        d26.N(obj);
        str6 = str9;
        rudVar2 = rudVar3;
        i4 = i7;
        i3 = i8;
        d2 = d3;
        num2 = num3;
        str5 = str7;
        str4 = str8;
        if (((Number) obj).intValue() <= 0) {
            judVar.v = null;
            judVar.w = null;
            judVar.x = null;
            judVar.y = null;
            judVar.z = null;
            judVar.A = null;
            judVar.B = i3;
            judVar.C = i4;
            judVar.F = 2;
            Object objL0 = leg.L0(judVar, new qud(rudVar2, str6, i3, i4, str4, str5, num2, true, d2, null), rudVar2.a);
            if (objL0 != jc3Var) {
                objL0 = woiVar;
            }
            if (objL0 == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    public static Object x(rud rudVar, String str, int i, int i2, String str2, String str3, Integer num, Double d, la3 la3Var, int i3) {
        Object objL0 = leg.L0(la3Var, new qud(rudVar, str, i, i2, str2, str3, num, (i3 & 64) == 0, (i3 & 128) != 0 ? null : d, null), rudVar.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0098, code lost:
    
        if (r13.t(r14, r15, r2, r0, r12, r1, r7) == r10) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object y(defpackage.rud r13, java.lang.String r14, int r15, int r16, java.lang.String r17, java.lang.String r18, java.lang.Integer r19, boolean r20, java.lang.Double r21, defpackage.la3 r22) {
        /*
            r0 = r22
            boolean r1 = r0 instanceof defpackage.kud
            if (r1 == 0) goto L16
            r1 = r0
            kud r1 = (defpackage.kud) r1
            int r2 = r1.E
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.E = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            kud r1 = new kud
            r1.<init>(r13, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.C
            int r1 = r7.E
            r8 = 2
            r2 = 1
            r9 = 0
            jc3 r10 = defpackage.jc3.q
            if (r1 == 0) goto L4d
            if (r1 == r2) goto L36
            if (r1 != r8) goto L30
            defpackage.d26.N(r0)
            goto L9b
        L30:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r13)
            return r9
        L36:
            boolean r13 = r7.B
            int r14 = r7.A
            int r15 = r7.z
            java.lang.Double r1 = r7.y
            java.lang.String r2 = r7.x
            java.lang.String r3 = r7.w
            rud r4 = r7.v
            defpackage.d26.N(r0)
            r12 = r13
            r11 = r14
            r0 = r2
            r14 = r3
            r13 = r4
            goto L75
        L4d:
            defpackage.d26.N(r0)
            r7.v = r13
            r7.w = r14
            r0 = r17
            r7.x = r0
            r1 = r21
            r7.y = r1
            r7.z = r15
            r11 = r16
            r7.A = r11
            r12 = r20
            r7.B = r12
            r7.E = r2
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r18
            r6 = r19
            java.lang.Object r5 = r2.e(r3, r4, r5, r6, r7)
            if (r5 == r10) goto L9a
        L75:
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r11)
            r7.v = r9
            r7.w = r9
            r7.x = r9
            r7.y = r9
            r7.z = r15
            r7.A = r11
            r7.B = r12
            r7.E = r8
            r17 = r0
            r19 = r1
            r16 = r2
            r20 = r7
            r18 = r12
            java.lang.Object r13 = r13.t(r14, r15, r16, r17, r18, r19, r20)
            if (r13 != r10) goto L9b
        L9a:
            return r10
        L9b:
            woi r13 = defpackage.woi.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rud.y(rud, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.Integer, boolean, java.lang.Double, la3):java.lang.Object");
    }

    public final Object a(String str, int i, Integer num, Double d, String str2, g1f g1fVar) {
        Object objM0 = leg.M0(g1fVar, new nc6(num, d, str2, str, i, (ja3) null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object b(String str, int i, boolean z, String str2, String str3, g1f g1fVar) {
        Object objM0 = leg.M0(g1fVar, new vf2(z, str2, str3, str, i, (ja3) null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object c(List list, la3 la3Var) {
        StringBuilder sbH = q8k.h("\n        UPDATE seasons\n        SET user_rating = NULL, user_rating_precise = NULL, rated_at = NULL, rating_remote_confirmed = 0\n        WHERE user_rating IS NOT NULL\n        AND (show_backend_id || ':' || season_number) IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        ");
        Object objM0 = leg.M0(la3Var, new mud(sbH.toString(), list, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object d(int i, la3 la3Var, String str) {
        Object objM0 = leg.M0(la3Var, new nud(str, i, (ja3) null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object e(String str, int i, String str2, Integer num, la3 la3Var) {
        Object objL0 = leg.L0(la3Var, new oud(this, str, i, str2, num, null), this.a);
        return objL0 == jc3.q ? objL0 : woi.a;
    }

    public final Object h(int i, ja3 ja3Var, String str) {
        return leg.M0(ja3Var, new nud(str, i, (ja3) null, (byte) 1), this.a, true, false);
    }

    public final Object i(List list, la3 la3Var) {
        return leg.M0(la3Var, new mud(lra.q(")", q8k.h("SELECT * FROM seasons WHERE show_backend_id IN ("), list), list, null, (byte) 1), this.a, true, false);
    }

    public final Object j(String str, la3 la3Var) {
        return leg.M0(la3Var, new rbc(str, null, (byte) 18), this.a, true, false);
    }

    public final Object k(String str, int i, int i2, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new du4(i2, str, i, (ja3) null, (byte) 18), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object l(List list, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new oza((byte) 27, (ja3) null, (Object) this, (Object) list), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object m(String str, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new rbc(str, null, (byte) 21), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object o(la3 la3Var, String str, List list) {
        StringBuilder sbH = q8k.h("\n        DELETE FROM seasons\n        WHERE show_backend_id = ?\n          AND season_number NOT IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("          AND NOT EXISTS (");
        tb2.A(sbH, "\n", "            SELECT 1 FROM episodes", "\n", "            WHERE episodes.show_backend_id = seasons.show_backend_id");
        tb2.A(sbH, "\n", "              AND episodes.season_number = seasons.season_number", "\n", "          )");
        return leg.M0(la3Var, new ha(tb2.q(sbH, "\n", "        "), str, list, null, (byte) 19), this.a, false, true);
    }

    public final Object p(String str, int i, int i2, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new du4(i2, str, i, (ja3) null, (byte) 19), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object q(int i, la3 la3Var, Integer num, String str) {
        Object objM0 = leg.M0(la3Var, new g16(num, str, i, (ja3) null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object r(int i, la3 la3Var, String str, String str2) {
        Object objM0 = leg.M0(la3Var, new xu9(str2, str, i, null, (byte) 16), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object s(int i, ja3 ja3Var, String str, String str2) {
        Object objM0 = leg.M0(ja3Var, new xu9(str2, str, i, null, (byte) 17), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object t(String str, int i, Integer num, String str2, boolean z, Double d, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new qu4(num, d, str2, z, str, i, (ja3) null), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
