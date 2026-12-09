package defpackage;

import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t9a implements ma5 {
    public final String a;
    public final yra b;
    public final cvg c;
    public final cvg d;
    public final cvg e;
    public final a17 f;
    public final cvg g;

    public t9a(String str, yra yraVar, cvg cvgVar, cvg cvgVar2, cvg cvgVar3, a17 a17Var, cvg cvgVar4) {
        this.a = str;
        this.b = yraVar;
        this.c = cvgVar;
        this.d = cvgVar2;
        this.e = cvgVar3;
        this.f = a17Var;
        this.g = cvgVar4;
    }

    public static String d(String str, String str2) {
        String strV;
        if ((str2 == null || edg.E0(str2, "text/plain", false)) && (strV = gk7.v(str)) != null) {
            return strV;
        }
        if (str2 != null) {
            return xcg.t1(str2, ';');
        }
        return null;
    }

    @Override // defpackage.ma5
    public final Object a(zq4 zq4Var) {
        hoi hoiVar = (hoi) this.g.getValue();
        this.b.getClass();
        hoiVar.getClass();
        return b(zq4Var);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0190 A[Catch: Exception -> 0x01b5, PHI: r0 r1
      0x0190: PHI (r0v31 java.lang.Object) = (r0v20 java.lang.Object), (r0v1 java.lang.Object) binds: [B:74:0x018e, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r1v10 o1d) = (r1v8 o1d), (r1v16 o1d) binds: [B:74:0x018e, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x01b5, blocks: (B:15:0x003e, B:80:0x01b2, B:20:0x004f, B:75:0x0190, B:77:0x0194, B:51:0x011a, B:53:0x0120, B:59:0x012e, B:61:0x0148, B:62:0x014d, B:67:0x0159, B:69:0x015f, B:71:0x016d, B:72:0x0172, B:73:0x0173, B:36:0x00a2, B:38:0x00a9, B:40:0x00b7, B:42:0x00cc, B:44:0x00d6, B:46:0x00e8, B:48:0x00f4, B:64:0x0150, B:65:0x0157), top: B:91:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0194 A[Catch: Exception -> 0x01b5, TryCatch #1 {Exception -> 0x01b5, blocks: (B:15:0x003e, B:80:0x01b2, B:20:0x004f, B:75:0x0190, B:77:0x0194, B:51:0x011a, B:53:0x0120, B:59:0x012e, B:61:0x0148, B:62:0x014d, B:67:0x0159, B:69:0x015f, B:71:0x016d, B:72:0x0172, B:73:0x0173, B:36:0x00a2, B:38:0x00a9, B:40:0x00b7, B:42:0x00cc, B:44:0x00d6, B:46:0x00e8, B:48:0x00f4, B:64:0x0150, B:65:0x0157), top: B:91:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01af, code lost:
    
        if (r0 == r12) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ja3 r19) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t9a.b(ja3):java.lang.Object");
    }

    public final mb5 c() {
        wc7 wc7Var;
        xyc xycVar = (xyc) this.d.getValue();
        return (xycVar == null || (wc7Var = xycVar.a) == null) ? this.b.e : wc7Var;
    }

    public final daa e() {
        w25 w25Var = lv6.b;
        yra yraVar = this.b;
        v9a v9aVar = (v9a) leg.q0(yraVar, w25Var);
        v9aVar.getClass();
        u9a u9aVar = new u9a(v9aVar);
        ru1 ru1Var = yraVar.g;
        boolean z = ru1Var.q;
        if (yraVar.h.q && ((g53) this.f.q).a()) {
            if (!z) {
                if (ru1Var.t) {
                    u9aVar.b("no-cache");
                } else {
                    u9aVar.b("no-cache, no-store");
                }
            }
        } else if (z) {
            u9aVar.b("only-if-cached, max-stale=2147483647");
        } else if (!z) {
            u9aVar.b("no-cache, only-if-cached");
        }
        String str = (String) leg.q0(yraVar, lv6.a);
        v9a v9aVar2 = new v9a(jk8.c0(u9aVar.a));
        if (leg.q0(yraVar, lv6.c) == null) {
            return new daa(this.a, str, v9aVar2, yraVar.i);
        }
        w46.o();
        return null;
    }

    public final ab5 f(wyc wycVar) {
        gc4 gc4Var = wycVar.q;
        if (gc4Var.t) {
            ds.r("snapshot is closed");
            return null;
        }
        p6b p6bVar = (p6b) gc4Var.q.c.get(1);
        mb5 mb5VarC = c();
        this.b.getClass();
        return ual.a(p6bVar, mb5VarC, this.a, wycVar, 16);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(x1g x1gVar, la3 la3Var) {
        r9a r9aVar;
        dp1 dp1Var;
        if (la3Var instanceof r9a) {
            r9aVar = (r9a) la3Var;
            int i = r9aVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                r9aVar.y = i - Integer.MIN_VALUE;
            } else {
                r9aVar = new r9a(this, la3Var);
            }
        } else {
            r9aVar = new r9a(this, la3Var);
        }
        Object obj = r9aVar.w;
        int i2 = r9aVar.y;
        if (i2 == 0) {
            d26.N(obj);
            dp1 dp1Var2 = new dp1();
            r9aVar.v = dp1Var2;
            r9aVar.y = 1;
            x1gVar.c(dp1Var2);
            woi woiVar = woi.a;
            jc3 jc3Var = jc3.q;
            if (woiVar == jc3Var) {
                return jc3Var;
            }
            dp1Var = dp1Var2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dp1Var = r9aVar.v;
            d26.N(obj);
        }
        return ual.b(dp1Var, c());
    }

    public final maa h(wyc wycVar) throws Throwable {
        Throwable th;
        maa maaVarU;
        try {
            mb5 mb5VarC = c();
            gc4 gc4Var = wycVar.q;
            if (gc4Var.t) {
                throw new IllegalStateException("snapshot is closed");
            }
            qyc qycVarM = bn1.m(mb5VarC.E((p6b) gc4Var.q.c.get(0)));
            try {
                maaVarU = bki.U(qycVarM);
                try {
                    qycVarM.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    qycVarM.close();
                } catch (Throwable th4) {
                    gq4.G(th3, th4);
                }
                th = th3;
                maaVarU = null;
            }
            if (th == null) {
                return maaVarU;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0181  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object i(wyc wycVar, maa maaVar, maa maaVar2, la3 la3Var) throws Exception {
        s9a s9aVar;
        maa maaVarA;
        z8a z8aVar;
        z8a z8aVar2;
        Throwable th;
        bc4 bc4VarG;
        x1g x1gVar;
        x1g x1gVar2;
        wyc wycVar2 = wycVar;
        maa maaVar3 = maaVar2;
        if (la3Var instanceof s9a) {
            s9aVar = (s9a) la3Var;
            int i = s9aVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                s9aVar.B = i - Integer.MIN_VALUE;
            } else {
                s9aVar = new s9a(this, la3Var);
            }
        } else {
            s9aVar = new s9a(this, la3Var);
        }
        Object uu1Var = s9aVar.z;
        Object obj = jc3.q;
        int i2 = s9aVar.B;
        if (i2 == 0) {
            d26.N(uu1Var);
            if (this.b.g.t) {
                vu1 vu1Var = (vu1) this.e.getValue();
                s9aVar.v = wycVar2;
                s9aVar.w = maaVar3;
                s9aVar.B = 1;
                ((mw3) vu1Var).getClass();
                int i3 = maaVar3.a;
                if (i3 != 304 || maaVar == null) {
                    uu1Var = ((200 > i3 || i3 >= 300) && !mw3.b.contains(new Integer(i3))) ? uu1.b : new uu1(maaVar3);
                } else {
                    v9a v9aVar = maaVar.d;
                    v9a v9aVar2 = maaVar3.d;
                    v9aVar.getClass();
                    Map map = v9aVar.a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        linkedHashMap.put(entry.getKey(), ql2.A1((Collection) entry.getValue()));
                    }
                    for (Map.Entry entry2 : v9aVar2.a.entrySet()) {
                        String str = (String) entry2.getKey();
                        List list = (List) entry2.getValue();
                        String lowerCase = str.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        linkedHashMap.put(lowerCase, ql2.A1(list));
                    }
                    uu1Var = new uu1(new maa(maaVar3.a, maaVar3.b, maaVar3.c, new v9a(jk8.c0(linkedHashMap)), null, maaVar3.f));
                }
                if (uu1Var != obj) {
                }
                return obj;
            }
            if (wycVar2 != null) {
                try {
                    bjb.y(wycVar2);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
            return null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z8aVar2 = s9aVar.y;
            maaVarA = s9aVar.x;
            maaVar3 = s9aVar.w;
            try {
                d26.N(uu1Var);
                return z8aVar2.g();
            } catch (Exception e2) {
                e = e2;
                try {
                    z8aVar2.e();
                } catch (Exception unused2) {
                }
                x1gVar = maaVar3.e;
                if (x1gVar != null) {
                    try {
                        bjb.y(x1gVar);
                    } catch (RuntimeException e3) {
                        throw e3;
                    } catch (Exception unused3) {
                    }
                }
                x1gVar2 = maaVarA.e;
                if (x1gVar2 != null) {
                    throw e;
                }
                try {
                    bjb.y(x1gVar2);
                    throw e;
                } catch (RuntimeException e4) {
                    throw e4;
                } catch (Exception unused4) {
                    throw e;
                }
            }
        }
        maa maaVar4 = s9aVar.w;
        wyc wycVar3 = s9aVar.v;
        d26.N(uu1Var);
        maaVar3 = maaVar4;
        wycVar2 = wycVar3;
        maaVarA = ((uu1) uu1Var).a();
        if (maaVarA != null) {
            if (wycVar2 != null) {
                gc4 gc4Var = wycVar2.q;
                lc4 lc4Var = gc4Var.u;
                synchronized (lc4Var.z) {
                    gc4Var.close();
                    bc4VarG = lc4Var.g(gc4Var.q.a);
                }
                if (bc4VarG != null) {
                    z8aVar = new z8a(bc4VarG, (byte) 3);
                } else {
                    z8aVar = null;
                }
            } else {
                xyc xycVar = (xyc) this.d.getValue();
                if (xycVar != null) {
                    this.b.getClass();
                    String str2 = this.a;
                    lc4 lc4Var2 = xycVar.b;
                    xt1 xt1Var = xt1.v;
                    bc4 bc4VarG2 = lc4Var2.g(pp6.m(str2).c("SHA-256").e());
                    if (bc4VarG2 != null) {
                        z8aVar = new z8a(bc4VarG2, (byte) 3);
                    } else {
                        z8aVar = null;
                    }
                } else {
                    z8aVar = null;
                }
            }
            if (z8aVar != null) {
                try {
                    pyc pycVarL = bn1.l(c().B(z8aVar.l(), false));
                    try {
                        bki.h0(maaVarA, pycVarL);
                        try {
                            pycVarL.close();
                            th = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        try {
                            pycVarL.close();
                        } catch (Throwable th4) {
                            gq4.G(th3, th4);
                        }
                        th = th3;
                    }
                    if (th != null) {
                        throw th;
                    }
                    x1g x1gVar3 = maaVarA.e;
                    if (x1gVar3 != null) {
                        mb5 mb5VarC = c();
                        p6b p6bVarH = z8aVar.h();
                        s9aVar.v = null;
                        s9aVar.w = maaVar3;
                        s9aVar.x = maaVarA;
                        s9aVar.y = z8aVar;
                        s9aVar.B = 2;
                        x1gVar3.g(mb5VarC, p6bVarH);
                        uu1Var = woi.a;
                        if (uu1Var != obj) {
                            z8aVar2 = z8aVar;
                        }
                        return obj;
                    }
                    z8aVar2 = z8aVar;
                    return z8aVar2.g();
                } catch (Exception e5) {
                    e = e5;
                    z8aVar2 = z8aVar;
                    z8aVar2.e();
                    x1gVar = maaVar3.e;
                    if (x1gVar != null) {
                        bjb.y(x1gVar);
                    }
                    x1gVar2 = maaVarA.e;
                    if (x1gVar2 != null) {
                        throw e;
                    }
                    bjb.y(x1gVar2);
                    throw e;
                }
            }
        }
        return null;
    }
}
