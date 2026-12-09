package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jph implements kph {
    public static final ef8 m = new ef8("TokenManager");
    public final lth a;
    public final ne4 b;
    public final i9a c;
    public final ne4 d;
    public final v4a e;
    public final v4a f;
    public volatile String g;
    public volatile boolean h;
    public final rg5 i;
    public final rg5 j;
    public final rg5 k;
    public final rg5 l;

    public jph(lth lthVar, ne4 ne4Var, i9a i9aVar, ne4 ne4Var2) {
        lthVar.getClass();
        ne4Var.getClass();
        i9aVar.getClass();
        ne4Var2.getClass();
        this.a = lthVar;
        this.b = ne4Var;
        this.c = i9aVar;
        this.d = ne4Var2;
        this.e = new v4a();
        this.f = new v4a();
        this.i = lthVar.i;
        this.j = lthVar.j;
        this.k = lthVar.k;
        this.l = lthVar.l;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008f A[Catch: all -> 0x00b3, PHI: r10 r11
      0x008f: PHI (r10v6 v4a) = (r10v17 v4a), (r10v18 v4a) binds: [B:35:0x008d, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r11v11 java.lang.Object) = (r11v7 java.lang.Object), (r11v1 java.lang.Object) binds: [B:35:0x008d, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00b3, blocks: (B:20:0x003c, B:36:0x008f, B:39:0x0095, B:29:0x006b, B:31:0x006f, B:33:0x0077, B:34:0x007f), top: B:54:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095 A[Catch: all -> 0x00b3, TRY_LEAVE, TryCatch #0 {all -> 0x00b3, blocks: (B:20:0x003c, B:36:0x008f, B:39:0x0095, B:29:0x006b, B:31:0x006f, B:33:0x0077, B:34:0x007f), top: B:54:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v8, types: [t4a] */
    /* JADX WARN: Type inference failed for: r9v0, types: [jph] */
    /* JADX WARN: Type inference failed for: r9v12, types: [v4a] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [t4a] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // defpackage.kph
    public final Object a(String str, ja3 ja3Var) throws Throwable {
        dph dphVar;
        Throwable th;
        ?? r9;
        String str2;
        v4a v4aVar;
        String str3;
        v4a v4aVar2;
        abg abgVar;
        ?? r10;
        if (ja3Var instanceof dph) {
            dphVar = (dph) ja3Var;
            int i = dphVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                dphVar.z = i - Integer.MIN_VALUE;
            } else {
                dphVar = new dph(this, ja3Var);
            }
        } else {
            dphVar = new dph(this, ja3Var);
        }
        Object objV = dphVar.x;
        jc3 jc3Var = jc3.q;
        int i2 = dphVar.z;
        try {
            if (i2 == 0) {
                d26.N(objV);
                dphVar.v = str;
                dphVar.z = 1;
                if (d(dphVar) != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    v4a v4aVar3 = dphVar.w;
                    str2 = dphVar.v;
                    d26.N(objV);
                    v4aVar = v4aVar3;
                    if (this.g != null || e77.i(this.g, str2)) {
                        lth lthVar = this.a;
                        dphVar.v = null;
                        dphVar.w = v4aVar;
                        dphVar.z = 3;
                        objV = bf3.v(lthVar.r, dphVar);
                        v4aVar2 = v4aVar;
                        if (objV != jc3Var) {
                            abgVar = (abg) objV;
                            if (abgVar != null) {
                                str3 = null;
                                r10 = v4aVar2;
                            } else {
                                dphVar.v = null;
                                dphVar.w = v4aVar2;
                                dphVar.z = 4;
                                objV = e(abgVar, dphVar);
                                if (objV != jc3Var) {
                                    r9 = v4aVar2;
                                    r10 = r9;
                                    str3 = (String) objV;
                                }
                            }
                        }
                        return jc3Var;
                    }
                    m.getClass();
                    str3 = this.g;
                    r10 = v4aVar;
                    r10.g(null);
                    return str3;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r9 = dphVar.w;
                    try {
                        d26.N(objV);
                        r9 = r9;
                        r10 = r9;
                        str3 = (String) objV;
                        r10.g(null);
                        return str3;
                    } catch (Throwable th2) {
                        th = th2;
                        r9.g(null);
                        throw th;
                    }
                }
                v4a v4aVar4 = dphVar.w;
                d26.N(objV);
                v4aVar2 = v4aVar4;
                abgVar = (abg) objV;
                if (abgVar != null) {
                    dphVar.v = null;
                    dphVar.w = v4aVar2;
                    dphVar.z = 4;
                    objV = e(abgVar, dphVar);
                    if (objV != jc3Var) {
                        r9 = v4aVar2;
                        r10 = r9;
                        str3 = (String) objV;
                    }
                    return jc3Var;
                }
                str3 = null;
                r10 = v4aVar2;
                r10.g(null);
                return str3;
            }
            str = dphVar.v;
            d26.N(objV);
            v4a v4aVar5 = this.e;
            dphVar.v = str;
            dphVar.w = v4aVar5;
            dphVar.z = 2;
            if (v4aVar5.c(dphVar) != jc3Var) {
                str2 = str;
                v4aVar = v4aVar5;
                if (this.g != null) {
                }
                lth lthVar2 = this.a;
                dphVar.v = null;
                dphVar.w = v4aVar;
                dphVar.z = 3;
                objV = bf3.v(lthVar2.r, dphVar);
                v4aVar2 = v4aVar;
                if (objV != jc3Var) {
                    abgVar = (abg) objV;
                    if (abgVar != null) {
                        str3 = null;
                        r10 = v4aVar2;
                    } else {
                        dphVar.v = null;
                        dphVar.w = v4aVar2;
                        dphVar.z = 4;
                        objV = e(abgVar, dphVar);
                        if (objV != jc3Var) {
                            r9 = v4aVar2;
                            r10 = r9;
                            str3 = (String) objV;
                        }
                    }
                    r10.g(null);
                    return str3;
                }
            }
            return jc3Var;
        } catch (Throwable th3) {
            th = th3;
            r9 = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.kph
    public final Object b(ja3 ja3Var) {
        aph aphVar;
        if (ja3Var instanceof aph) {
            aphVar = (aph) ja3Var;
            int i = aphVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                aphVar.x = i - Integer.MIN_VALUE;
            } else {
                aphVar = new aph(this, (la3) ja3Var);
            }
        } else {
            aphVar = new aph(this, (la3) ja3Var);
        }
        Object obj = aphVar.v;
        Object obj2 = jc3.q;
        int i2 = aphVar.x;
        if (i2 == 0) {
            d26.N(obj);
            aphVar.x = 1;
            if (d(aphVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return this.g;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) throws Throwable {
        bph bphVar;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof bph) {
            bphVar = (bph) la3Var;
            int i = bphVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                bphVar.y = i - Integer.MIN_VALUE;
            } else {
                bphVar = new bph(this, la3Var);
            }
        } else {
            bphVar = new bph(this, la3Var);
        }
        Object obj = bphVar.w;
        int i2 = bphVar.y;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                v4aVar = this.e;
                bphVar.v = v4aVar;
                bphVar.y = 1;
                if (v4aVar.c(bphVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = bphVar.v;
                try {
                    d26.N(obj);
                    woi woiVar = woi.a;
                    v4aVar2.g(null);
                    return woiVar;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4a v4aVar3 = bphVar.v;
            d26.N(obj);
            v4aVar = v4aVar3;
            bphVar.v = v4aVar;
            bphVar.y = 2;
            if (h(bphVar) != obj2) {
                v4aVar2 = v4aVar;
                woi woiVar2 = woi.a;
                v4aVar2.g(null);
                return woiVar2;
            }
            return obj2;
        } catch (Throwable th3) {
            v4a v4aVar4 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar4;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a A[Catch: all -> 0x008e, TryCatch #1 {all -> 0x008e, blocks: (B:13:0x002b, B:29:0x0066, B:31:0x006a, B:33:0x006e, B:35:0x0074, B:40:0x0087), top: B:53:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[Catch: all -> 0x008e, TryCatch #1 {all -> 0x008e, blocks: (B:13:0x002b, B:29:0x0066, B:31:0x006a, B:33:0x006e, B:35:0x0074, B:40:0x0087), top: B:53:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087 A[Catch: all -> 0x008e, TRY_LEAVE, TryCatch #1 {all -> 0x008e, blocks: (B:13:0x002b, B:29:0x0066, B:31:0x006a, B:33:0x006e, B:35:0x0074, B:40:0x0087), top: B:53:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(ja3 ja3Var) {
        cph cphVar;
        v4a v4aVar;
        v4a v4aVar2;
        abg abgVar;
        String str;
        boolean z;
        woi woiVar = woi.a;
        if (ja3Var instanceof cph) {
            cphVar = (cph) ja3Var;
            int i = cphVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                cphVar.y = i - Integer.MIN_VALUE;
            } else {
                cphVar = new cph(this, ja3Var);
            }
        } else {
            cphVar = new cph(this, ja3Var);
        }
        Object obj = cphVar.w;
        jc3 jc3Var = jc3.q;
        int i2 = cphVar.y;
        try {
            if (i2 == 0) {
                d26.N(obj);
                if (this.h) {
                    return woiVar;
                }
                v4aVar = this.f;
                cphVar.v = v4aVar;
                cphVar.y = 1;
                if (v4aVar.c(cphVar) != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = cphVar.v;
                try {
                    d26.N(obj);
                    abgVar = (abg) obj;
                    if (abgVar != null) {
                        str = abgVar.a;
                    } else {
                        str = null;
                    }
                    this.g = str;
                    this.h = true;
                    if (abgVar != null) {
                        if (gu3.A() >= abgVar.c - 300000) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            m.getClass();
                        }
                    }
                    v4aVar = v4aVar2;
                    v4aVar.g(null);
                    return woiVar;
                } catch (Throwable th) {
                    th = th;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4a v4aVar3 = cphVar.v;
            d26.N(obj);
            v4aVar = v4aVar3;
            if (!this.h) {
                lth lthVar = this.a;
                cphVar.v = v4aVar;
                cphVar.y = 2;
                Object objV = bf3.v(lthVar.r, cphVar);
                if (objV != jc3Var) {
                    v4aVar2 = v4aVar;
                    obj = objV;
                    abgVar = (abg) obj;
                    if (abgVar != null) {
                        str = abgVar.a;
                    } else {
                        str = null;
                    }
                    this.g = str;
                    this.h = true;
                    if (abgVar != null) {
                        if (gu3.A() >= abgVar.c - 300000) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            m.getClass();
                        }
                    }
                    v4aVar = v4aVar2;
                }
                return jc3Var;
            }
            v4aVar.g(null);
            return woiVar;
        } catch (Throwable th2) {
            th = th2;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e5, code lost:
    
        if (h(r8) == r12) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.abg r14, defpackage.ja3 r15) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jph.e(abg, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j, la3 la3Var, String str, String str2) throws Throwable {
        fph fphVar;
        v4a v4aVar;
        String str3;
        long j2;
        String str4;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof fph) {
            fphVar = (fph) la3Var;
            int i = fphVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                fphVar.B = i - Integer.MIN_VALUE;
            } else {
                fphVar = new fph(this, la3Var);
            }
        } else {
            fphVar = new fph(this, la3Var);
        }
        Object obj = fphVar.z;
        int i2 = fphVar.B;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                fphVar.v = str;
                fphVar.w = str2;
                v4a v4aVar3 = this.e;
                fphVar.x = v4aVar3;
                fphVar.y = j;
                fphVar.B = 1;
                if (v4aVar3.c(fphVar) != obj2) {
                    v4aVar = v4aVar3;
                    str3 = str;
                    j2 = j;
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = fphVar.x;
                try {
                    d26.N(obj);
                    woi woiVar = woi.a;
                    v4aVar2.g(null);
                    return woiVar;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            long j3 = fphVar.y;
            v4a v4aVar4 = fphVar.x;
            str2 = fphVar.w;
            String str5 = fphVar.v;
            d26.N(obj);
            v4aVar = v4aVar4;
            j2 = j3;
            str3 = str5;
            fphVar.v = null;
            fphVar.w = null;
            fphVar.x = v4aVar;
            fphVar.y = j2;
            fphVar.B = 2;
            if (g(str3, str4, j2, fphVar) != obj2) {
                v4aVar2 = v4aVar;
                woi woiVar2 = woi.a;
                v4aVar2.g(null);
                return woiVar2;
            }
            return obj2;
        } catch (Throwable th3) {
            th = th3;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
        str4 = str2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(String str, String str2, long j, ja3 ja3Var) {
        gph gphVar;
        String str3;
        if (ja3Var instanceof gph) {
            gphVar = (gph) ja3Var;
            int i = gphVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                gphVar.y = i - Integer.MIN_VALUE;
            } else {
                gphVar = new gph(this, ja3Var);
            }
        } else {
            gphVar = new gph(this, ja3Var);
        }
        gph gphVar2 = gphVar;
        Object obj = gphVar2.w;
        jc3 jc3Var = jc3.q;
        int i2 = gphVar2.y;
        if (i2 == 0) {
            d26.N(obj);
            lth lthVar = this.a;
            gphVar2.v = str;
            gphVar2.y = 1;
            if (lthVar.h(str, str2, j, gphVar2) == jc3Var) {
                return jc3Var;
            }
            str3 = str;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = gphVar2.v;
            d26.N(obj);
        }
        this.g = str3;
        this.h = true;
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(ja3 ja3Var) {
        hph hphVar;
        if (ja3Var instanceof hph) {
            hphVar = (hph) ja3Var;
            int i = hphVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                hphVar.x = i - Integer.MIN_VALUE;
            } else {
                hphVar = new hph(this, ja3Var);
            }
        } else {
            hphVar = new hph(this, ja3Var);
        }
        Object obj = hphVar.v;
        jc3 jc3Var = jc3.q;
        int i2 = hphVar.x;
        if (i2 == 0) {
            d26.N(obj);
            lth lthVar = this.a;
            hphVar.x = 1;
            if (lthVar.a(hphVar) == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        this.g = null;
        this.h = true;
        return woi.a;
    }
}
