package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class l6k {
    public static final List c = bn1.O("history_movies", "history_episodes", "tracking", "ratings", "notes", "structure");
    public static final List d = bn1.O(skg.p0, skg.q0, skg.r0, skg.f0, skg.e0, skg.o0);
    public final mmg a;
    public final v4a b;

    public l6k(mmg mmgVar) {
        mmgVar.getClass();
        this.a = mmgVar;
        this.b = new v4a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(a5k a5kVar, la3 la3Var) {
        k6k k6kVar;
        if (la3Var instanceof k6k) {
            k6kVar = (k6k) la3Var;
            int i = k6kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                k6kVar.x = i - Integer.MIN_VALUE;
            } else {
                k6kVar = new k6k(this, la3Var);
            }
        } else {
            k6kVar = new k6k(this, la3Var);
        }
        Object objZ = k6kVar.v;
        int i2 = k6kVar.x;
        if (i2 == 0) {
            d26.N(objZ);
            skg skgVarA = a5kVar.a();
            k6kVar.x = 1;
            objZ = z(skgVarA, k6kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        String str = (String) objZ;
        if (str != null) {
            if (!edg.E0(str, "done:", false)) {
                return new d5k(str);
            }
            Integer numG0 = edg.G0(10, xcg.f1(str, "done:"));
            if (numG0 != null) {
                return new b5k(numG0.intValue());
            }
        }
        return c5k.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(o37 o37Var, la3 la3Var) {
        m5k m5kVar;
        o37 o37VarE;
        if (la3Var instanceof m5k) {
            m5kVar = (m5k) la3Var;
            int i = m5kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                m5kVar.y = i - Integer.MIN_VALUE;
            } else {
                m5kVar = new m5k(this, la3Var);
            }
        } else {
            m5kVar = new m5k(this, la3Var);
        }
        Object objZ = m5kVar.w;
        int i2 = m5kVar.y;
        skg skgVar = skg.f0;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objZ);
            m5kVar.v = o37Var;
            m5kVar.y = 1;
            objZ = z(skgVar, m5kVar);
            if (objZ != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objZ);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        o37Var = m5kVar.v;
        d26.N(objZ);
        String str = (String) objZ;
        if (str != null) {
            gu3 gu3Var = gu3.a;
            o37VarE = gu3.E(str);
        } else {
            o37VarE = null;
        }
        if (o37VarE == null || o37Var.compareTo(o37VarE) > 0) {
            String string = o37Var.toString();
            m5kVar.v = null;
            m5kVar.y = 2;
            if (t(skgVar, string, m5kVar) == obj) {
                return obj;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(Set set, la3 la3Var) {
        n5k n5kVar;
        Set set2;
        if (la3Var instanceof n5k) {
            n5kVar = (n5k) la3Var;
            int i = n5kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                n5kVar.y = i - Integer.MIN_VALUE;
            } else {
                n5kVar = new n5k(this, la3Var);
            }
        } else {
            n5kVar = new n5k(this, la3Var);
        }
        Object objH = n5kVar.w;
        int i2 = n5kVar.y;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objH);
            n5kVar.v = set;
            n5kVar.y = 1;
            objH = h(n5kVar);
            if (objH != obj) {
                set2 = set;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set3 = n5kVar.v;
            d26.N(objH);
            return woiVar;
        }
        set2 = n5kVar.v;
        d26.N(objH);
        Set setL0 = cce.l0((Set) objH, set2);
        boolean zIsEmpty = setL0.isEmpty();
        skg skgVar = skg.h0;
        if (zIsEmpty) {
            n5kVar.v = null;
            n5kVar.y = 2;
            if (this.a.a(skgVar, n5kVar) == obj) {
                return obj;
            }
            return woiVar;
        }
        String strR0 = ql2.R0(setL0, ",", null, null, null, 62);
        n5kVar.v = null;
        n5kVar.y = 3;
        if (t(skgVar, strR0, n5kVar) == obj) {
            return obj;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) {
        o5k o5kVar;
        if (la3Var instanceof o5k) {
            o5kVar = (o5k) la3Var;
            int i = o5kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                o5kVar.x = i - Integer.MIN_VALUE;
            } else {
                o5kVar = new o5k(this, la3Var);
            }
        } else {
            o5kVar = new o5k(this, la3Var);
        }
        Object objZ = o5kVar.v;
        int i2 = o5kVar.x;
        boolean z = true;
        if (i2 == 0) {
            d26.N(objZ);
            o5kVar.x = 1;
            objZ = z(skg.i0, o5kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        String str = (String) objZ;
        if (str != null && !str.equals("dirty")) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008b A[Catch: all -> 0x00c1, PHI: r1 r11
      0x008b: PHI (r1v4 ??) = (r1v15 ??), (r1v16 ??), (r1v17 ??) binds: [B:36:0x0089, B:33:0x007a, B:24:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x008b: PHI (r11v6 v4a) = (r11v15 v4a), (r11v16 v4a), (r11v17 v4a) binds: [B:36:0x0089, B:33:0x007a, B:24:0x0049] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00c1, blocks: (B:21:0x0041, B:39:0x0097, B:42:0x009d, B:44:0x00a3, B:24:0x0049, B:37:0x008b, B:32:0x006c, B:35:0x007d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0097 A[Catch: all -> 0x00c1, PHI: r1 r11 r12
      0x0097: PHI (r1v5 ??) = (r1v13 ??), (r1v14 ??) binds: [B:38:0x0095, B:21:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r11v7 ??) = (r11v13 ??), (r11v14 ??) binds: [B:38:0x0095, B:21:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r12v7 java.lang.Object) = (r12v6 java.lang.Object), (r12v1 java.lang.Object) binds: [B:38:0x0095, B:21:0x0041] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00c1, blocks: (B:21:0x0041, B:39:0x0097, B:42:0x009d, B:44:0x00a3, B:24:0x0049, B:37:0x008b, B:32:0x006c, B:35:0x007d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3 A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #0 {all -> 0x00c1, blocks: (B:21:0x0041, B:39:0x0097, B:42:0x009d, B:44:0x00a3, B:24:0x0049, B:37:0x008b, B:32:0x006c, B:35:0x007d), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b5, code lost:
    
        if (t(r12, r1, r0) == r8) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [l6k] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [t4a] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [t4a] */
    /* JADX WARN: Type inference failed for: r10v9, types: [v4a] */
    /* JADX WARN: Type inference failed for: r11v0, types: [o37] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v7, types: [v4a] */
    /* JADX WARN: Type inference failed for: r12v8, types: [o37] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [o37] */
    /* JADX WARN: Type inference failed for: r1v4, types: [o37] */
    /* JADX WARN: Type inference failed for: r1v5, types: [o37] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.o37 r11, defpackage.la3 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6k.d(o37, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, la3 la3Var) {
        q5k q5kVar;
        if (la3Var instanceof q5k) {
            q5kVar = (q5k) la3Var;
            int i = q5kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                q5kVar.y = i - Integer.MIN_VALUE;
            } else {
                q5kVar = new q5k(this, la3Var);
            }
        } else {
            q5kVar = new q5k(this, la3Var);
        }
        Object objN = q5kVar.w;
        int i2 = q5kVar.y;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objN);
            q5kVar.v = j;
            q5kVar.y = 1;
            objN = n(q5kVar);
            if (objN != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objN);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = q5kVar.v;
        d26.N(objN);
        Long l = (Long) objN;
        if (l == null || j > l.longValue()) {
            String strValueOf = String.valueOf(j);
            q5kVar.v = j;
            q5kVar.y = 2;
            if (t(skg.n0, strValueOf, q5kVar) == obj) {
                return obj;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(la3 la3Var) {
        r5k r5kVar;
        if (la3Var instanceof r5k) {
            r5kVar = (r5k) la3Var;
            int i = r5kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                r5kVar.x = i - Integer.MIN_VALUE;
            } else {
                r5kVar = new r5k(this, la3Var);
            }
        } else {
            r5kVar = new r5k(this, la3Var);
        }
        Object objZ = r5kVar.v;
        int i2 = r5kVar.x;
        Set setD1 = null;
        if (i2 == 0) {
            d26.N(objZ);
            r5kVar.x = 1;
            objZ = z(skg.p0, r5kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        String str = (String) objZ;
        if (str != null) {
            List listM1 = xcg.m1(str, new String[]{","}, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listM1) {
                if (!xcg.X0((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            setD1 = ql2.D1(arrayList);
        }
        return setD1 == null ? tp4.q : setD1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var) {
        s5k s5kVar;
        if (la3Var instanceof s5k) {
            s5kVar = (s5k) la3Var;
            int i = s5kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                s5kVar.x = i - Integer.MIN_VALUE;
            } else {
                s5kVar = new s5k(this, la3Var);
            }
        } else {
            s5kVar = new s5k(this, la3Var);
        }
        Object objZ = s5kVar.v;
        int i2 = s5kVar.x;
        if (i2 == 0) {
            d26.N(objZ);
            s5kVar.x = 1;
            objZ = z(skg.o0, s5kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        return Boolean.valueOf(objZ != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(la3 la3Var) {
        t5k t5kVar;
        if (la3Var instanceof t5k) {
            t5kVar = (t5k) la3Var;
            int i = t5kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                t5kVar.x = i - Integer.MIN_VALUE;
            } else {
                t5kVar = new t5k(this, la3Var);
            }
        } else {
            t5kVar = new t5k(this, la3Var);
        }
        Object objZ = t5kVar.v;
        int i2 = t5kVar.x;
        Set setD1 = null;
        if (i2 == 0) {
            d26.N(objZ);
            t5kVar.x = 1;
            objZ = z(skg.h0, t5kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        String str = (String) objZ;
        if (str != null) {
            List listM1 = xcg.m1(str, new String[]{","}, 6);
            ArrayList arrayList = new ArrayList();
            Iterator it = listM1.iterator();
            while (it.hasNext()) {
                Long lJ0 = edg.J0((String) it.next());
                if (lJ0 != null) {
                    arrayList.add(lJ0);
                }
            }
            setD1 = ql2.D1(arrayList);
        }
        return setD1 == null ? tp4.q : setD1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(la3 la3Var) {
        u5k u5kVar;
        if (la3Var instanceof u5k) {
            u5kVar = (u5k) la3Var;
            int i = u5kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                u5kVar.x = i - Integer.MIN_VALUE;
            } else {
                u5kVar = new u5k(this, la3Var);
            }
        } else {
            u5kVar = new u5k(this, la3Var);
        }
        Object objZ = u5kVar.v;
        int i2 = u5kVar.x;
        boolean z = true;
        if (i2 == 0) {
            d26.N(objZ);
            u5kVar.x = 1;
            objZ = z(skg.j0, u5kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        String str = (String) objZ;
        if (str != null && !str.equals("dirty")) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(la3 la3Var) {
        v5k v5kVar;
        if (la3Var instanceof v5k) {
            v5kVar = (v5k) la3Var;
            int i = v5kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                v5kVar.x = i - Integer.MIN_VALUE;
            } else {
                v5kVar = new v5k(this, la3Var);
            }
        } else {
            v5kVar = new v5k(this, la3Var);
        }
        Object objZ = v5kVar.v;
        int i2 = v5kVar.x;
        boolean z = true;
        if (i2 == 0) {
            d26.N(objZ);
            v5kVar.x = 1;
            objZ = z(skg.l0, v5kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        String str = (String) objZ;
        if (str != null && !edg.E0(str, "dirty", false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(la3 la3Var) {
        w5k w5kVar;
        if (la3Var instanceof w5k) {
            w5kVar = (w5k) la3Var;
            int i = w5kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w5kVar.x = i - Integer.MIN_VALUE;
            } else {
                w5kVar = new w5k(this, la3Var);
            }
        } else {
            w5kVar = new w5k(this, la3Var);
        }
        Object objZ = w5kVar.v;
        int i2 = w5kVar.x;
        if (i2 == 0) {
            d26.N(objZ);
            w5kVar.x = 1;
            objZ = z(skg.l0, w5kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        String str = (String) objZ;
        if (str == null || edg.E0(str, "dirty", false)) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(la3 la3Var) {
        x5k x5kVar;
        if (la3Var instanceof x5k) {
            x5kVar = (x5k) la3Var;
            int i = x5kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                x5kVar.x = i - Integer.MIN_VALUE;
            } else {
                x5kVar = new x5k(this, la3Var);
            }
        } else {
            x5kVar = new x5k(this, la3Var);
        }
        Object objZ = x5kVar.v;
        int i2 = x5kVar.x;
        if (i2 == 0) {
            d26.N(objZ);
            x5kVar.x = 1;
            objZ = z(skg.m0, x5kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        String str = (String) objZ;
        if (str == null) {
            return null;
        }
        gu3 gu3Var = gu3.a;
        return gu3.E(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(la3 la3Var) {
        y5k y5kVar;
        if (la3Var instanceof y5k) {
            y5kVar = (y5k) la3Var;
            int i = y5kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                y5kVar.x = i - Integer.MIN_VALUE;
            } else {
                y5kVar = new y5k(this, la3Var);
            }
        } else {
            y5kVar = new y5k(this, la3Var);
        }
        Object objF = y5kVar.v;
        int i2 = y5kVar.x;
        if (i2 == 0) {
            d26.N(objF);
            y5kVar.x = 1;
            objF = f(y5kVar);
            Object obj = jc3.q;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objF);
        }
        return Boolean.valueOf(((Set) objF).containsAll(c));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(la3 la3Var) {
        z5k z5kVar;
        if (la3Var instanceof z5k) {
            z5kVar = (z5k) la3Var;
            int i = z5kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                z5kVar.x = i - Integer.MIN_VALUE;
            } else {
                z5kVar = new z5k(this, la3Var);
            }
        } else {
            z5kVar = new z5k(this, la3Var);
        }
        Object objZ = z5kVar.v;
        int i2 = z5kVar.x;
        if (i2 == 0) {
            d26.N(objZ);
            z5kVar.x = 1;
            objZ = z(skg.n0, z5kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        String str = (String) objZ;
        if (str != null) {
            return edg.I0(10, str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(la3 la3Var) {
        a6k a6kVar;
        if (la3Var instanceof a6k) {
            a6kVar = (a6k) la3Var;
            int i = a6kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                a6kVar.x = i - Integer.MIN_VALUE;
            } else {
                a6kVar = new a6k(this, la3Var);
            }
        } else {
            a6kVar = new a6k(this, la3Var);
        }
        Object objZ = a6kVar.v;
        int i2 = a6kVar.x;
        if (i2 == 0) {
            d26.N(objZ);
            a6kVar.x = 1;
            objZ = z(skg.g0, a6kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        return Boolean.valueOf(objZ != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (r13.t(r15, r14, r0) == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(java.lang.String r14, defpackage.la3 r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof defpackage.b6k
            if (r0 == 0) goto L13
            r0 = r15
            b6k r0 = (defpackage.b6k) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            b6k r0 = new b6k
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.y
            int r1 = r0.A
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L40
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.d26.N(r15)
            goto L73
        L2b:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r13)
            return r4
        L31:
            skg r13 = r0.x
            l6k r14 = r0.w
            java.lang.String r1 = r0.v
            defpackage.d26.N(r15)
            r12 = r15
            r15 = r13
            r13 = r14
            r14 = r1
            r1 = r12
            goto L53
        L40:
            defpackage.d26.N(r15)
            r0.v = r14
            r0.w = r13
            skg r15 = defpackage.skg.p0
            r0.x = r15
            r0.A = r3
            java.lang.Object r1 = r13.f(r0)
            if (r1 == r5) goto L72
        L53:
            java.util.Set r1 = (java.util.Set) r1
            java.util.LinkedHashSet r6 = defpackage.cce.o0(r1, r14)
            r10 = 0
            r11 = 62
            java.lang.String r7 = ","
            r8 = 0
            r9 = 0
            java.lang.String r14 = defpackage.ql2.R0(r6, r7, r8, r9, r10, r11)
            r0.v = r4
            r0.w = r4
            r0.x = r4
            r0.A = r2
            java.lang.Object r13 = r13.t(r15, r14, r0)
            if (r13 != r5) goto L73
        L72:
            return r5
        L73:
            woi r13 = defpackage.woi.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6k.p(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[Catch: all -> 0x00bc, TryCatch #2 {all -> 0x00bc, blocks: (B:30:0x007b, B:34:0x0086, B:35:0x008d, B:37:0x0091, B:39:0x00a0, B:27:0x006a), top: B:57:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0091 A[Catch: all -> 0x00bc, TryCatch #2 {all -> 0x00bc, blocks: (B:30:0x007b, B:34:0x0086, B:35:0x008d, B:37:0x0091, B:39:0x00a0, B:27:0x006a), top: B:57:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0091, please report this as an issue */
    public final Object q(o37 o37Var, la3 la3Var) throws Throwable {
        c6k c6kVar;
        o37 o37Var2;
        v4a v4aVar;
        o37 o37Var3;
        Object obj;
        l6k l6kVar;
        Throwable th;
        v4a v4aVar2;
        o37 o37Var4;
        skg skgVar;
        String str;
        if (la3Var instanceof c6k) {
            c6kVar = (c6k) la3Var;
            int i = c6kVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6kVar.A = i - Integer.MIN_VALUE;
            } else {
                c6kVar = new c6k(this, la3Var);
            }
        } else {
            c6kVar = new c6k(this, la3Var);
        }
        Object obj2 = c6kVar.y;
        int i2 = c6kVar.A;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj2);
                c6kVar.v = o37Var;
                v4a v4aVar3 = this.b;
                c6kVar.w = v4aVar3;
                c6kVar.A = 1;
                if (v4aVar3.c(c6kVar) != jc3Var) {
                    o37Var2 = o37Var;
                    v4aVar = v4aVar3;
                }
                return jc3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    v4aVar2 = c6kVar.w;
                    try {
                        d26.N(obj2);
                        woi woiVar = woi.a;
                        v4aVar2.g(null);
                        return woiVar;
                    } catch (Throwable th2) {
                        th = th2;
                        v4aVar2.g(null);
                        throw th;
                    }
                }
                l6k l6kVar2 = c6kVar.x;
                v4a v4aVar4 = c6kVar.w;
                o37Var3 = c6kVar.v;
                try {
                    d26.N(obj2);
                    l6kVar = l6kVar2;
                    v4aVar = v4aVar4;
                    obj = obj2;
                    o37Var4 = (o37) obj;
                    l6kVar.getClass();
                    if (o37Var4 != null) {
                        if (o37Var3 == null) {
                            o37Var3 = o37Var4;
                        } else {
                            o37Var3 = (o37) pv2.m0(o37Var4, o37Var3);
                        }
                    }
                    skgVar = skg.l0;
                    if (o37Var3 != null) {
                        str = "dirty@" + o37Var3;
                    } else {
                        str = "dirty";
                    }
                    c6kVar.v = null;
                    c6kVar.w = v4aVar;
                    c6kVar.x = null;
                    c6kVar.A = 3;
                    if (t(skgVar, str, c6kVar) != jc3Var) {
                        v4aVar2 = v4aVar;
                        woi woiVar2 = woi.a;
                        v4aVar2.g(null);
                        return woiVar2;
                    }
                    return jc3Var;
                } catch (Throwable th3) {
                    th = th3;
                    v4aVar2 = v4aVar4;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4aVar = c6kVar.w;
            o37Var2 = c6kVar.v;
            d26.N(obj2);
            c6kVar.v = o37Var2;
            c6kVar.w = v4aVar;
            c6kVar.x = this;
            c6kVar.A = 2;
            Object objS = s(c6kVar);
            if (objS != jc3Var) {
                o37Var3 = o37Var2;
                obj = objS;
                l6kVar = this;
                o37Var4 = (o37) obj;
                l6kVar.getClass();
                if (o37Var4 != null) {
                    if (o37Var3 == null) {
                        o37Var3 = o37Var4;
                    } else {
                        o37Var3 = (o37) pv2.m0(o37Var4, o37Var3);
                    }
                }
                skgVar = skg.l0;
                if (o37Var3 != null) {
                    str = "dirty@" + o37Var3;
                } else {
                    str = "dirty";
                }
                c6kVar.v = null;
                c6kVar.w = v4aVar;
                c6kVar.x = null;
                c6kVar.A = 3;
                if (t(skgVar, str, c6kVar) != jc3Var) {
                    v4aVar2 = v4aVar;
                    woi woiVar3 = woi.a;
                    v4aVar2.g(null);
                    return woiVar3;
                }
            }
            return jc3Var;
        } catch (Throwable th4) {
            v4a v4aVar5 = v4aVar;
            th = th4;
            v4aVar2 = v4aVar5;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object r(Set set, la3 la3Var) {
        d6k d6kVar;
        skg skgVar;
        Object objH;
        Set set2;
        l6k l6kVar = this;
        if (la3Var instanceof d6k) {
            d6kVar = (d6k) la3Var;
            int i = d6kVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                d6kVar.A = i - Integer.MIN_VALUE;
            } else {
                d6kVar = new d6k(l6kVar, la3Var);
            }
        } else {
            d6kVar = new d6k(l6kVar, la3Var);
        }
        Object obj = d6kVar.y;
        int i2 = d6kVar.A;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            if (!set.isEmpty()) {
                d6kVar.v = set;
                d6kVar.w = l6kVar;
                skgVar = skg.h0;
                d6kVar.x = skgVar;
                d6kVar.A = 1;
                objH = l6kVar.h(d6kVar);
                if (objH != jc3Var) {
                    set2 = set;
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set3 = d6kVar.v;
            d26.N(obj);
            return woiVar;
        }
        skg skgVar2 = d6kVar.x;
        l6k l6kVar2 = d6kVar.w;
        set2 = d6kVar.v;
        d26.N(obj);
        skgVar = skgVar2;
        l6kVar = l6kVar2;
        objH = obj;
        String strR0 = ql2.R0(cce.n0((Set) objH, set2), ",", null, null, null, 62);
        d6kVar.v = null;
        d6kVar.w = null;
        d6kVar.x = null;
        d6kVar.A = 2;
        return l6kVar.t(skgVar, strR0, d6kVar) == jc3Var ? jc3Var : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(la3 la3Var) {
        e6k e6kVar;
        if (la3Var instanceof e6k) {
            e6kVar = (e6k) la3Var;
            int i = e6kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                e6kVar.x = i - Integer.MIN_VALUE;
            } else {
                e6kVar = new e6k(this, la3Var);
            }
        } else {
            e6kVar = new e6k(this, la3Var);
        }
        Object objZ = e6kVar.v;
        int i2 = e6kVar.x;
        if (i2 == 0) {
            d26.N(objZ);
            e6kVar.x = 1;
            objZ = z(skg.l0, e6kVar);
            Object obj = jc3.q;
            if (objZ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objZ);
        }
        String str = (String) objZ;
        if (str != null) {
            if (!edg.E0(str, "dirty@", false)) {
                str = null;
            }
            if (str != null) {
                String strQ1 = xcg.q1('@', str, str);
                gu3 gu3Var = gu3.a;
                return gu3.E(strQ1);
            }
        }
        return null;
    }

    public final Object t(skg skgVar, String str, ja3 ja3Var) {
        gu3 gu3Var = gu3.a;
        Object objC = this.a.c(new nmg(skgVar, str, new Long(gu3.A())), ja3Var);
        return objC == jc3.q ? objC : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        if (r(r9, r0) == r5) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(defpackage.la3 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.f6k
            if (r0 == 0) goto L13
            r0 = r9
            f6k r0 = (defpackage.f6k) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            f6k r0 = new f6k
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.w
            int r1 = r0.y
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L35
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L29
            defpackage.d26.N(r9)
            goto L70
        L29:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r4
        L2f:
            java.util.Iterator r1 = r0.v
            defpackage.d26.N(r9)
            goto L3f
        L35:
            defpackage.d26.N(r9)
            java.util.List r9 = defpackage.l6k.d
            java.util.Iterator r9 = r9.iterator()
            r1 = r9
        L3f:
            boolean r9 = r1.hasNext()
            jc3 r5 = defpackage.jc3.q
            if (r9 == 0) goto L5a
            java.lang.Object r9 = r1.next()
            skg r9 = (defpackage.skg) r9
            r0.v = r1
            r0.y = r3
            mmg r6 = r8.a
            java.lang.Object r9 = r6.a(r9, r0)
            if (r9 != r5) goto L3f
            goto L6f
        L5a:
            java.lang.Long r9 = new java.lang.Long
            r6 = -1
            r9.<init>(r6)
            java.util.Set r9 = defpackage.ual.a0(r9)
            r0.v = r4
            r0.y = r2
            java.lang.Object r8 = r8.r(r9, r0)
            if (r8 != r5) goto L70
        L6f:
            return r5
        L70:
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6k.u(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(String str, la3 la3Var) {
        g6k g6kVar;
        if (la3Var instanceof g6k) {
            g6kVar = (g6k) la3Var;
            int i = g6kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                g6kVar.y = i - Integer.MIN_VALUE;
            } else {
                g6kVar = new g6k(this, la3Var);
            }
        } else {
            g6kVar = new g6k(this, la3Var);
        }
        Object objZ = g6kVar.w;
        int i2 = g6kVar.y;
        skg skgVar = skg.f0;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objZ);
            g6kVar.v = str;
            g6kVar.y = 1;
            objZ = z(skgVar, g6kVar);
            if (objZ != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objZ);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = g6kVar.v;
        d26.N(objZ);
        if (objZ == null) {
            g6kVar.v = null;
            g6kVar.y = 2;
            if (t(skgVar, str, g6kVar) == obj) {
                return obj;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(String str, la3 la3Var) {
        h6k h6kVar;
        if (la3Var instanceof h6k) {
            h6kVar = (h6k) la3Var;
            int i = h6kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                h6kVar.y = i - Integer.MIN_VALUE;
            } else {
                h6kVar = new h6k(this, la3Var);
            }
        } else {
            h6kVar = new h6k(this, la3Var);
        }
        Object objY = h6kVar.w;
        int i2 = h6kVar.y;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objY);
            h6kVar.v = str;
            h6kVar.y = 1;
            objY = y(h6kVar);
            if (objY != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objY);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = h6kVar.v;
        d26.N(objY);
        if (objY == null) {
            String strP = bjb.p("all=", str);
            h6kVar.v = null;
            h6kVar.y = 2;
            if (p(strP, h6kVar) == obj) {
                return obj;
            }
        }
        return woiVar;
    }

    public final Object x(boolean z, l1k l1kVar) {
        jc3 jc3Var = jc3.q;
        skg skgVar = skg.o0;
        if (z) {
            Object objT = t(skgVar, "1", l1kVar);
            if (objT == jc3Var) {
                return objT;
            }
        } else {
            Object objA = this.a.a(skgVar, l1kVar);
            if (objA == jc3Var) {
                return objA;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(la3 la3Var) {
        i6k i6kVar;
        Object next;
        if (la3Var instanceof i6k) {
            i6kVar = (i6k) la3Var;
            int i = i6kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                i6kVar.x = i - Integer.MIN_VALUE;
            } else {
                i6kVar = new i6k(this, la3Var);
            }
        } else {
            i6kVar = new i6k(this, la3Var);
        }
        Object objF = i6kVar.v;
        int i2 = i6kVar.x;
        if (i2 == 0) {
            d26.N(objF);
            i6kVar.x = 1;
            objF = f(i6kVar);
            Object obj = jc3.q;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objF);
        }
        Iterator it = ((Iterable) objF).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!edg.E0((String) next, "all=", false));
        String str = (String) next;
        if (str != null) {
            return xcg.f1(str, "all=");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(skg skgVar, ja3 ja3Var) {
        j6k j6kVar;
        if (ja3Var instanceof j6k) {
            j6kVar = (j6k) ja3Var;
            int i = j6kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j6kVar.x = i - Integer.MIN_VALUE;
            } else {
                j6kVar = new j6k(this, ja3Var);
            }
        } else {
            j6kVar = new j6k(this, ja3Var);
        }
        Object objB = j6kVar.v;
        int i2 = j6kVar.x;
        if (i2 == 0) {
            d26.N(objB);
            j6kVar.x = 1;
            objB = this.a.b(skgVar, j6kVar);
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
        nmg nmgVar = (nmg) objB;
        if (nmgVar != null) {
            return nmgVar.b;
        }
        return null;
    }
}
