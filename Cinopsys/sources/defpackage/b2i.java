package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class b2i {
    public static final rji g = new rji(300000);
    public final x9i a;
    public final zmh b;
    public final hhi c;
    public final nd3 d;
    public final ld8 e;
    public final ac3 f;

    public b2i(x9i x9iVar, zmh zmhVar, hhi hhiVar, nd3 nd3Var, ld8 ld8Var, ac3 ac3Var) {
        x9iVar.getClass();
        zmhVar.getClass();
        hhiVar.getClass();
        nd3Var.getClass();
        ld8Var.getClass();
        ac3Var.getClass();
        this.a = x9iVar;
        this.b = zmhVar;
        this.c = hhiVar;
        this.d = nd3Var;
        this.e = ld8Var;
        this.f = ac3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(l1i l1iVar, la3 la3Var) {
        p1i p1iVar;
        if (la3Var instanceof p1i) {
            p1iVar = (p1i) la3Var;
            int i = p1iVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                p1iVar.y = i - Integer.MIN_VALUE;
            } else {
                p1iVar = new p1i(this, la3Var);
            }
        } else {
            p1iVar = new p1i(this, la3Var);
        }
        Object objT = p1iVar.w;
        int i2 = p1iVar.y;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(objT);
            Integer num = l1iVar.c.d;
            if (num == null) {
                return l1iVar;
            }
            int iIntValue = num.intValue();
            p1iVar.v = l1iVar;
            p1iVar.y = 1;
            objT = i53.T(this.f, new a2i(this, iIntValue, ja3Var, b), p1iVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l1iVar = p1iVar.v;
            d26.N(objT);
        }
        vjh vjhVar = (vjh) objT;
        return vjhVar == null ? l1iVar : xuh.G(l1iVar, xuh.C(vjhVar));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, la3 la3Var) {
        q1i q1iVar;
        List list;
        if (la3Var instanceof q1i) {
            q1iVar = (q1i) la3Var;
            int i = q1iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                q1iVar.x = i - Integer.MIN_VALUE;
            } else {
                q1iVar = new q1i(this, la3Var);
            }
        } else {
            q1iVar = new q1i(this, la3Var);
        }
        Object objG = q1iVar.v;
        int i2 = q1iVar.x;
        try {
            if (i2 == 0) {
                d26.N(objG);
                x9i x9iVar = this.a;
                q1iVar.x = 1;
                objG = x9i.g(10, q1iVar, x9iVar, str, "all");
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
            if (pbdVar.a() && (list = (List) pbdVar.d) != null) {
                return list;
            }
        } catch (Exception unused) {
        }
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(int i, la3 la3Var, String str, String str2, String str3) {
        r1i r1iVar;
        if (la3Var instanceof r1i) {
            r1iVar = (r1i) la3Var;
            int i2 = r1iVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r1iVar.x = i2 - Integer.MIN_VALUE;
            } else {
                r1iVar = new r1i(this, la3Var);
            }
        } else {
            r1iVar = new r1i(this, la3Var);
        }
        Object objE = r1iVar.v;
        int i3 = r1iVar.x;
        if (i3 == 0) {
            d26.N(objE);
            r1iVar.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "movies/{id}/comments/{sort}", new yn8(str, str2, i, str3, (byte) 4), new s9i(bm2Var, (byte) 19), r1iVar);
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
        if (pbdVar.a()) {
            List list = (List) pbdVar.d;
            return list == null ? mp4.q : list;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(String str, la3 la3Var) {
        s1i s1iVar;
        if (la3Var instanceof s1i) {
            s1iVar = (s1i) la3Var;
            int i = s1iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                s1iVar.x = i - Integer.MIN_VALUE;
            } else {
                s1iVar = new s1i(this, la3Var);
            }
        } else {
            s1iVar = new s1i(this, la3Var);
        }
        s1i s1iVar2 = s1iVar;
        Object objE = s1iVar2.v;
        int i2 = s1iVar2.x;
        if (i2 == 0) {
            d26.N(objE);
            s1iVar2.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "movies/{id}/people", new b5f(str, (byte) 29), new s9i(bm2Var, (byte) 20), s1iVar2);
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
            jwh jwhVar = (jwh) pbdVar.d;
            return jwhVar == null ? new jwh() : jwhVar;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        if (r8 == r5) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.String r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.t1i
            if (r0 == 0) goto L13
            r0 = r8
            t1i r0 = (defpackage.t1i) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            t1i r0 = new t1i
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.d26.N(r8)
            goto L61
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r4
        L31:
            defpackage.d26.N(r8)
            goto L42
        L35:
            defpackage.d26.N(r8)
            r0.x = r3
            x9i r8 = r6.a
            java.lang.Object r8 = defpackage.x9i.f(r2, r0, r8, r7, r4)
            if (r8 == r5) goto L60
        L42:
            pbd r8 = (defpackage.pbd) r8
            boolean r7 = r8.a()
            if (r7 == 0) goto L6f
            java.lang.Object r7 = r8.d
            l1i r7 = (defpackage.l1i) r7
            if (r7 == 0) goto L69
            hhi r8 = r6.c
            boolean r8 = r8.i()
            if (r8 == 0) goto L64
            r0.x = r2
            java.lang.Object r8 = r6.a(r7, r0)
            if (r8 != r5) goto L61
        L60:
            return r5
        L61:
            r7 = r8
            l1i r7 = (defpackage.l1i) r7
        L64:
            nv9 r6 = defpackage.c2i.k(r7)
            return r6
        L69:
            java.lang.String r6 = "Response body is null"
            defpackage.ds.r(r6)
            return r4
        L6f:
            defpackage.w46.g(r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b2i.e(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, la3 la3Var) {
        u1i u1iVar;
        if (la3Var instanceof u1i) {
            u1iVar = (u1i) la3Var;
            int i = u1iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                u1iVar.x = i - Integer.MIN_VALUE;
            } else {
                u1iVar = new u1i(this, la3Var);
            }
        } else {
            u1iVar = new u1i(this, la3Var);
        }
        Object objH = u1iVar.v;
        int i2 = u1iVar.x;
        if (i2 == 0) {
            d26.N(objH);
            u1iVar.x = 1;
            objH = x9i.h(this.a, str, u1iVar);
            jc3 jc3Var = jc3.q;
            if (objH == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objH);
        }
        pbd pbdVar = (pbd) objH;
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        lxh lxhVar = (lxh) pbdVar.d;
        if (lxhVar != null) {
            return lxhVar;
        }
        ds.r("Response body is null");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, la3 la3Var) {
        v1i v1iVar;
        if (la3Var instanceof v1i) {
            v1iVar = (v1i) la3Var;
            int i = v1iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                v1iVar.x = i - Integer.MIN_VALUE;
            } else {
                v1iVar = new v1i(this, la3Var);
            }
        } else {
            v1iVar = new v1i(this, la3Var);
        }
        Object objI = v1iVar.v;
        int i2 = v1iVar.x;
        try {
            if (i2 == 0) {
                d26.N(objI);
                x9i x9iVar = this.a;
                v1iVar.x = 1;
                objI = x9iVar.i(str, v1iVar);
                jc3 jc3Var = jc3.q;
                if (objI == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objI);
            }
            pbd pbdVar = (pbd) objI;
            h9i h9iVar = (h9i) pbdVar.d;
            if (h9iVar != null) {
                if (!pbdVar.a()) {
                    h9iVar = null;
                }
                if (h9iVar != null) {
                    return k2a.U(h9iVar);
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(String str, la3 la3Var) {
        w1i w1iVar;
        if (la3Var instanceof w1i) {
            w1iVar = (w1i) la3Var;
            int i = w1iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w1iVar.x = i - Integer.MIN_VALUE;
            } else {
                w1iVar = new w1i(this, la3Var);
            }
        } else {
            w1iVar = new w1i(this, la3Var);
        }
        w1i w1iVar2 = w1iVar;
        Object objE = w1iVar2.v;
        int i2 = w1iVar2.x;
        if (i2 == 0) {
            d26.N(objE);
            w1iVar2.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "movies/{id}/videos", new i9i(str, (byte) 2), new s9i(bm2Var, (byte) 26), w1iVar2);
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
            List list = (List) pbdVar.d;
            return list == null ? mp4.q : list;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, la3 la3Var) {
        x1i x1iVar;
        List list;
        if (la3Var instanceof x1i) {
            x1iVar = (x1i) la3Var;
            int i = x1iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                x1iVar.x = i - Integer.MIN_VALUE;
            } else {
                x1iVar = new x1i(this, la3Var);
            }
        } else {
            x1iVar = new x1i(this, la3Var);
        }
        Object objG = x1iVar.v;
        int i2 = x1iVar.x;
        try {
            if (i2 == 0) {
                d26.N(objG);
                x9i x9iVar = this.a;
                x1iVar.x = 1;
                objG = x9i.g(1, x1iVar, x9iVar, str, "official");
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
            if (pbdVar.a() && (list = (List) pbdVar.d) != null) {
                return list;
            }
        } catch (Exception unused) {
        }
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, la3 la3Var) {
        y1i y1iVar;
        if (la3Var instanceof y1i) {
            y1iVar = (y1i) la3Var;
            int i = y1iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                y1iVar.x = i - Integer.MIN_VALUE;
            } else {
                y1iVar = new y1i(this, la3Var);
            }
        } else {
            y1iVar = new y1i(this, la3Var);
        }
        Object objH = y1iVar.v;
        int i2 = y1iVar.x;
        try {
            if (i2 == 0) {
                d26.N(objH);
                x9i x9iVar = this.a;
                y1iVar.x = 1;
                objH = x9i.h(x9iVar, str, y1iVar);
                jc3 jc3Var = jc3.q;
                if (objH == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objH);
            }
            pbd pbdVar = (pbd) objH;
            if (pbdVar.a()) {
                return (lxh) pbdVar.d;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object k(int i, la3 la3Var, String str) {
        z1i z1iVar;
        List list;
        if (la3Var instanceof z1i) {
            z1iVar = (z1i) la3Var;
            int i2 = z1iVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z1iVar.x = i2 - Integer.MIN_VALUE;
            } else {
                z1iVar = new z1i(this, la3Var);
            }
        } else {
            z1iVar = new z1i(this, la3Var);
        }
        z1i z1iVar2 = z1iVar;
        Object objE = z1iVar2.v;
        int i3 = z1iVar2.x;
        try {
            if (i3 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                z1iVar2.x = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.b, "movies/{id}/related", new un8(str, i, (byte) 1), new t9i(bm2Var, (byte) 11), z1iVar2);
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
            if (pbdVar.a() && (list = (List) pbdVar.d) != null) {
                return list;
            }
        } catch (Exception unused) {
        }
        return mp4.q;
    }
}
