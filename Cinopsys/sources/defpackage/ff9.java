package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ff9 {
    public final wv0 a;
    public final mv9 b;
    public final ate c;
    public final rud d;
    public final wu4 e;
    public final w1j f;
    public final l0f g;
    public final h1f h;

    public ff9(wv0 wv0Var, mv9 mv9Var, ate ateVar, rud rudVar, wu4 wu4Var, utg utgVar, w1j w1jVar, l0f l0fVar, pp6 pp6Var, h1f h1fVar) {
        wv0Var.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        utgVar.getClass();
        w1jVar.getClass();
        l0fVar.getClass();
        h1fVar.getClass();
        this.a = wv0Var;
        this.b = mv9Var;
        this.c = ateVar;
        this.d = rudVar;
        this.e = wu4Var;
        this.f = w1jVar;
        this.g = l0fVar;
        this.h = h1fVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, la3 la3Var) {
        de9 de9Var;
        if (la3Var instanceof de9) {
            de9Var = (de9) la3Var;
            int i = de9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                de9Var.x = i - Integer.MIN_VALUE;
            } else {
                de9Var = new de9(this, la3Var);
            }
        } else {
            de9Var = new de9(this, la3Var);
        }
        Object objK = de9Var.v;
        int i2 = de9Var.x;
        if (i2 == 0) {
            d26.N(objK);
            de9Var.x = 1;
            objK = this.c.k(str, de9Var);
            jc3 jc3Var = jc3.q;
            if (objK == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objK);
        }
        cze czeVar = (cze) objK;
        if (czeVar != null) {
            return Boolean.valueOf(czeVar.H());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, la3 la3Var) {
        ee9 ee9Var;
        if (la3Var instanceof ee9) {
            ee9Var = (ee9) la3Var;
            int i = ee9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ee9Var.x = i - Integer.MIN_VALUE;
            } else {
                ee9Var = new ee9(this, la3Var);
            }
        } else {
            ee9Var = new ee9(this, la3Var);
        }
        Object objK = ee9Var.v;
        int i2 = ee9Var.x;
        if (i2 == 0) {
            d26.N(objK);
            ee9Var.x = 1;
            objK = this.c.k(str, ee9Var);
            jc3 jc3Var = jc3.q;
            if (objK == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objK);
        }
        cze czeVar = (cze) objK;
        if (czeVar != null) {
            return czeVar.z();
        }
        return null;
    }

    public final rg5 c(String str) {
        str.getClass();
        return leg.a0(di5.b(new c83(this.g.b, v8h.a(), new ue9((byte) 0), (byte) 1), new oe9(null, this, str, (byte) 4)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object d(nv9 nv9Var, la3 la3Var) {
        we9 we9Var;
        jc3 jc3Var;
        nv9 nv9Var2;
        if (la3Var instanceof we9) {
            we9Var = (we9) la3Var;
            int i = we9Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                we9Var.y = i - Integer.MIN_VALUE;
            } else {
                we9Var = new we9(this, la3Var);
            }
        } else {
            we9Var = new we9(this, la3Var);
        }
        we9 we9Var2 = we9Var;
        Object obj = we9Var2.w;
        int i2 = we9Var2.y;
        jc3 jc3Var2 = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                nv9Var2 = we9Var2.v;
                d26.N(obj);
                jc3Var = jc3Var2;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            s06.k(((Number) obj).intValue());
            return woi.a;
        }
        d26.N(obj);
        jc3Var = jc3Var2;
        String strB = nv9Var.b();
        Integer numB = gk7.B(nv9Var);
        String strS = gk7.s(nv9Var);
        Integer numI = nv9Var.i();
        Double dF = nv9Var.f();
        ea8 ea8VarH = nv9Var.h();
        String string = ea8VarH != null ? ea8VarH.toString() : null;
        String strC = nv9Var.c();
        if (strC == null) {
            strC = nv9Var.k();
        }
        String str = strC;
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        nv9Var2 = nv9Var;
        we9Var2.v = nv9Var2;
        we9Var2.y = 1;
        if (this.b.E(strB, numB, strS, numI, dF, string, str, jA, we9Var2) != jc3Var) {
        }
        return jc3Var;
        Integer numI2 = nv9Var2.i();
        if (numI2 != null) {
            int iIntValue = numI2.intValue();
            String strB2 = nv9Var2.b();
            we9Var2.v = null;
            we9Var2.y = 2;
            Object objD = this.f.D(iIntValue, we9Var2, strB2);
            if (objD != jc3Var) {
                obj = objD;
                s06.k(((Number) obj).intValue());
            }
            return jc3Var;
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(cte cteVar, la3 la3Var) {
        xe9 xe9Var;
        cte cteVar2;
        if (la3Var instanceof xe9) {
            xe9Var = (xe9) la3Var;
            int i = xe9Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                xe9Var.y = i - Integer.MIN_VALUE;
            } else {
                xe9Var = new xe9(this, la3Var);
            }
        } else {
            xe9Var = new xe9(this, la3Var);
        }
        Object obj = xe9Var.w;
        int i2 = xe9Var.y;
        woi woiVar = woi.a;
        ate ateVar = this.c;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                cte cteVar3 = xe9Var.v;
                d26.N(obj);
                cteVar2 = cteVar3;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        }
        d26.N(obj);
        String strD = cteVar.d();
        Integer numW = h7e.W(cteVar);
        String strP = h7e.P(cteVar);
        Integer numX = h7e.X(cteVar);
        Integer numM = cteVar.m();
        Double dK = cteVar.k();
        String strO = cteVar.o();
        String strE = cteVar.e();
        if (strE == null) {
            strE = cteVar.q();
        }
        String str = strE;
        ore oreVarB = cteVar.b();
        String strA = oreVarB != null ? oreVarB.a() : null;
        cteVar2 = cteVar;
        xe9Var.v = cteVar2;
        xe9Var.y = 1;
        Object objM0 = leg.M0(xe9Var, new nse(numW, strP, numX, numM, dK, strO, null, strA, str, strD, null), ateVar.a, false, true);
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        if (objM0 != jc3Var) {
        }
        String strD2 = cteVar2.d();
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        xe9Var.v = null;
        xe9Var.y = 2;
        return ateVar.Q(jA, xe9Var, strD2) == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(la3 la3Var, String str, List list) {
        ye9 ye9Var;
        if (la3Var instanceof ye9) {
            ye9Var = (ye9) la3Var;
            int i = ye9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ye9Var.x = i - Integer.MIN_VALUE;
            } else {
                ye9Var = new ye9(this, la3Var);
            }
        } else {
            ye9Var = new ye9(this, la3Var);
        }
        Object obj = ye9Var.v;
        int i2 = ye9Var.x;
        if (i2 == 0) {
            d26.N(obj);
            ye9Var.x = 1;
            Object objA = this.h.a(ye9Var, str, list);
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
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x013d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0147  */
    /* JADX WARN: Code duplicated, block: B:46:0x0173  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(int r38, defpackage.la3 r39, java.lang.Integer r40, java.lang.String r41, java.util.List r42) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff9.g(int, la3, java.lang.Integer, java.lang.String, java.util.List):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object h(String str, int i, ArrayList arrayList, Integer num, Boolean bool, la3 la3Var) {
        af9 af9Var;
        ArrayList arrayList2;
        int i2;
        String str2;
        int i3;
        ArrayList arrayList3;
        String str3;
        ArrayList arrayList4;
        int size;
        int i4;
        ea8 ea8VarB;
        String string;
        if (la3Var instanceof af9) {
            af9Var = (af9) la3Var;
            int i5 = af9Var.A;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                af9Var.A = i5 - Integer.MIN_VALUE;
            } else {
                af9Var = new af9(this, la3Var);
            }
        } else {
            af9Var = new af9(this, la3Var);
        }
        af9 af9Var2 = af9Var;
        Object obj = af9Var2.y;
        int i6 = af9Var2.A;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i6 == 0) {
            d26.N(obj);
            if (!arrayList.isEmpty()) {
                af9Var2.v = str;
                arrayList2 = arrayList;
                af9Var2.w = arrayList2;
                i2 = i;
                af9Var2.x = i2;
                af9Var2.A = 1;
                if (ate.g(this.c, str, num, null, null, bool, af9Var2, 32) != jc3Var) {
                    str2 = str;
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i6 == 1) {
            i2 = af9Var2.x;
            ArrayList arrayList5 = af9Var2.w;
            str2 = af9Var2.v;
            d26.N(obj);
            arrayList2 = arrayList5;
        } else {
            if (i6 != 2) {
                if (i6 == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = af9Var2.x;
            arrayList3 = af9Var2.w;
            str2 = af9Var2.v;
            d26.N(obj);
            i3 = i7;
        }
        str3 = str2;
        arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
        size = arrayList3.size();
        i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            nx4 nx4Var = (nx4) obj2;
            int iD = nx4Var.d();
            String strC = nx4Var.c();
            ea8VarB = nx4Var.b();
            if (ea8VarB != null) {
                string = ea8VarB.toString();
            } else {
                string = null;
            }
            arrayList4.add(new lv4(str3, i3, iD, strC, null, null, string, nx4Var.g(), false, null, null, null, null, nx4Var.f(), null, 0, null, null, null, 4177505));
        }
        af9Var2.v = null;
        af9Var2.w = null;
        af9Var2.x = i3;
        af9Var2.A = 3;
        if (this.e.p(arrayList4, af9Var2) != jc3Var) {
            return jc3Var;
        }
        return woiVar;
        af9Var2.v = str2;
        af9Var2.w = arrayList2;
        af9Var2.x = i2;
        af9Var2.A = 2;
        int i8 = i2;
        if (rud.f(this.d, str2, i8, null, af9Var2, 12) != jc3Var) {
            i3 = i8;
            arrayList3 = arrayList2;
            str3 = str2;
            arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
            size = arrayList3.size();
            i4 = 0;
            while (i4 < size) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                nx4 nx4Var2 = (nx4) obj3;
                int iD2 = nx4Var2.d();
                String strC2 = nx4Var2.c();
                ea8VarB = nx4Var2.b();
                if (ea8VarB != null) {
                    string = ea8VarB.toString();
                } else {
                    string = null;
                }
                arrayList4.add(new lv4(str3, i3, iD2, strC2, null, null, string, nx4Var2.g(), false, null, null, null, null, nx4Var2.f(), null, 0, null, null, null, 4177505));
            }
            af9Var2.v = null;
            af9Var2.w = null;
            af9Var2.x = i3;
            af9Var2.A = 3;
            if (this.e.p(arrayList4, af9Var2) != jc3Var) {
                return woiVar;
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r6.c.L(r7, r1, null, r0) == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.String r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.bf9
            if (r0 == 0) goto L13
            r0 = r8
            bf9 r0 = (defpackage.bf9) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            bf9 r0 = new bf9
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
            goto L5e
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            java.lang.String r7 = r0.v
            defpackage.d26.N(r8)
            goto L46
        L37:
            defpackage.d26.N(r8)
            r0.v = r7
            r0.y = r4
            rud r8 = r6.d
            java.lang.Object r8 = r8.j(r7, r0)
            if (r8 == r5) goto L5d
        L46:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r8)
            r0.v = r2
            r0.y = r3
            ate r6 = r6.c
            java.lang.Object r6 = defpackage.ate.M(r6, r7, r1, r0)
            if (r6 != r5) goto L5e
        L5d:
            return r5
        L5e:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff9.i(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [ff9] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Integer, java.util.List, p8i] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Integer, java.lang.String, java.util.Iterator, java.util.List, p8i] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a4 -> B:38:0x00f7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00f5 -> B:39:0x00f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(java.lang.String r17, java.util.List r18, java.lang.Integer r19, java.lang.String r20, java.lang.Integer r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff9.j(java.lang.String, java.util.List, java.lang.Integer, java.lang.String, java.lang.Integer, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Integer, java.lang.String] */
    public final Object l(String str, int i, Integer num, Integer num2, Boolean bool, la3 la3Var) {
        df9 df9Var;
        Integer num3;
        Object obj;
        Integer num4;
        int i2;
        String str2;
        Integer num5;
        String str3;
        int i3;
        Integer num6;
        ?? r2;
        if (la3Var instanceof df9) {
            df9Var = (df9) la3Var;
            int i4 = df9Var.A;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                df9Var.A = i4 - Integer.MIN_VALUE;
            } else {
                df9Var = new df9(this, la3Var);
            }
        } else {
            df9Var = new df9(this, la3Var);
        }
        df9 df9Var2 = df9Var;
        Object obj2 = df9Var2.y;
        int i5 = df9Var2.A;
        woi woiVar = woi.a;
        Object obj3 = jc3.q;
        if (i5 == 0) {
            d26.N(obj2);
            if (num != null) {
                df9Var2.v = str;
                df9Var2.w = num;
                df9Var2.x = i;
                df9Var2.A = 1;
                num3 = null;
                obj = obj3;
                if (ate.g(this.c, str, num2, null, null, bool, df9Var2, 32) != obj) {
                    num4 = num;
                    i2 = i;
                    str2 = str;
                }
                return obj;
            }
            return woiVar;
        }
        if (i5 == 1) {
            i2 = df9Var2.x;
            num4 = df9Var2.w;
            str2 = df9Var2.v;
            d26.N(obj2);
            num3 = null;
            obj = obj3;
        } else {
            if (i5 == 2) {
                i3 = df9Var2.x;
                Integer num7 = df9Var2.w;
                String str4 = df9Var2.v;
                d26.N(obj2);
                num5 = num7;
                str3 = str4;
                num6 = null;
                obj = obj3;
                df9Var2.v = str3;
                df9Var2.w = num6;
                df9Var2.x = i3;
                df9Var2.A = 3;
                r2 = num6;
                if (this.d.q(i3, df9Var2, num5, str3) != obj) {
                }
                return obj;
            }
            if (i5 != 3) {
                if (i5 == 4) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = df9Var2.x;
            str3 = df9Var2.v;
            d26.N(obj2);
            r2 = 0;
            obj = obj3;
        }
        df9Var2.v = r2;
        df9Var2.w = r2;
        df9Var2.x = i3;
        df9Var2.A = 4;
        if (i(str3, df9Var2) != obj) {
            return obj;
        }
        return woiVar;
        df9Var2.v = str2;
        df9Var2.w = num4;
        df9Var2.x = i2;
        df9Var2.A = 2;
        int i6 = i2;
        if (rud.f(this.d, str2, i6, null, df9Var2, 12) != obj) {
            String str5 = str2;
            num5 = num4;
            str3 = str5;
            i3 = i6;
            num6 = num3;
            df9Var2.v = str3;
            df9Var2.w = num6;
            df9Var2.x = i3;
            df9Var2.A = 3;
            r2 = num6;
            if (this.d.q(i3, df9Var2, num5, str3) != obj) {
                df9Var2.v = r2;
                df9Var2.w = r2;
                df9Var2.x = i3;
                df9Var2.A = 4;
                if (i(str3, df9Var2) != obj) {
                    return woiVar;
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r8v3 */
    public final Object m(String str, Integer num, Integer num2, String str2, Integer num3, String str3, Boolean bool, String str4, la3 la3Var) {
        ef9 ef9Var;
        int i;
        jc3 jc3Var;
        String str5;
        String str6;
        String str7;
        String str8;
        Integer num4 = num;
        String str9 = str3;
        if (la3Var instanceof ef9) {
            ef9Var = (ef9) la3Var;
            int i2 = ef9Var.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ef9Var.B = i2 - Integer.MIN_VALUE;
            } else {
                ef9Var = new ef9(this, la3Var);
            }
        } else {
            ef9Var = new ef9(this, la3Var);
        }
        ef9 ef9Var2 = ef9Var;
        Object obj = ef9Var2.z;
        int i3 = ef9Var2.B;
        ate ateVar = this.c;
        woi woiVar = woi.a;
        Object[] objArr = 0;
        jc3 jc3Var2 = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            if (num4 != null || str9 != null || str4 != null) {
                ef9Var2.v = str;
                ef9Var2.w = num4;
                ef9Var2.x = str9;
                ef9Var2.y = str4;
                ef9Var2.B = 1;
                i = 2;
                jc3Var = jc3Var2;
                if (ate.g(this.c, str, num2, str2, num3, bool, ef9Var2, 32) != jc3Var) {
                    str5 = str4;
                    str6 = str;
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i3 == 1) {
            String str10 = ef9Var2.y;
            String str11 = ef9Var2.x;
            Integer num5 = ef9Var2.w;
            str6 = ef9Var2.v;
            d26.N(obj);
            str5 = str10;
            i = 2;
            str9 = str11;
            num4 = num5;
            jc3Var = jc3Var2;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str8 = ef9Var2.y;
            str7 = ef9Var2.v;
            d26.N(obj);
            objArr = 0;
            jc3Var = jc3Var2;
        }
        str5 = str8;
        str6 = str7;
        if (str5 != null) {
            ef9Var2.v = objArr;
            ef9Var2.w = objArr;
            ef9Var2.x = objArr;
            ef9Var2.y = objArr;
            ef9Var2.B = 3;
            if (ateVar.N(str6, str5, ef9Var2) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
        if (num4 == null && str9 == null) {
            if (str5 != null) {
                ef9Var2.v = objArr;
                ef9Var2.w = objArr;
                ef9Var2.x = objArr;
                ef9Var2.y = objArr;
                ef9Var2.B = 3;
                if (ateVar.N(str6, str5, ef9Var2) == jc3Var) {
                }
            }
            return woiVar;
        }
        ef9Var2.v = str6;
        ef9Var2.w = objArr;
        ef9Var2.x = objArr;
        ef9Var2.y = str5;
        ef9Var2.B = i;
        if (ateVar.L(str6, num4, str9, ef9Var2) != jc3Var) {
            str7 = str6;
            str8 = str5;
            str5 = str8;
            str6 = str7;
            if (str5 != null) {
                ef9Var2.v = objArr;
                ef9Var2.w = objArr;
                ef9Var2.x = objArr;
                ef9Var2.y = objArr;
                ef9Var2.B = 3;
                if (ateVar.N(str6, str5, ef9Var2) == jc3Var) {
                }
            }
            return woiVar;
        }
        return jc3Var;
    }
}
