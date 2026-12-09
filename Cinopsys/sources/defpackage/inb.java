package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class inb implements sfi, sxc {
    public final ae0 a;
    public final e53 b;
    public final boolean c;
    public final je0 d;
    public volatile boolean e;

    public inb(ae0 ae0Var, e53 e53Var, boolean z) {
        ae0Var.getClass();
        this.a = ae0Var;
        this.b = e53Var;
        this.c = z;
        this.d = new je0();
    }

    @Override // defpackage.sfi
    public final Object a(qfi qfiVar, ut5 ut5Var, ojg ojgVar) {
        if (this.e) {
            q7b.j0(21, "Connection is recycled");
            throw null;
        }
        yb3 yb3Var = ojgVar.t;
        yb3Var.getClass();
        q43 q43Var = (q43) yb3Var.R(this.a);
        if (q43Var != null && q43Var.t == this) {
            return g(qfiVar, ut5Var, ojgVar);
        }
        q7b.j0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.sxc
    public final Object b(om3 om3Var, ja3 ja3Var) throws Throwable {
        hnb hnbVar;
        ut5 ut5Var;
        e53 e53Var;
        Throwable th;
        t4a t4aVar;
        if (ja3Var instanceof hnb) {
            hnbVar = (hnb) ja3Var;
            int i = hnbVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                hnbVar.z = i - Integer.MIN_VALUE;
            } else {
                hnbVar = new hnb(this, (la3) ja3Var);
            }
        } else {
            hnbVar = new hnb(this, (la3) ja3Var);
        }
        Object objP = hnbVar.x;
        int i2 = hnbVar.z;
        e53 e53Var2 = this.b;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objP);
                hnbVar.v = om3Var;
                hnbVar.w = e53Var2;
                hnbVar.z = 1;
                if (e53Var2.t.c(hnbVar) != jc3Var) {
                    ut5Var = om3Var;
                    e53Var = e53Var2;
                }
                return jc3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                t4aVar = (t4a) hnbVar.v;
                try {
                    d26.N(objP);
                    t4aVar.g(null);
                    return objP;
                } catch (Throwable th2) {
                    th = th2;
                    t4aVar.g(null);
                    throw th;
                }
            }
            e53Var = hnbVar.w;
            ut5Var = (ut5) hnbVar.v;
            d26.N(objP);
            hnbVar.v = e53Var;
            hnbVar.w = null;
            hnbVar.z = 2;
            objP = ut5Var.p(e53Var2, hnbVar);
            if (objP != jc3Var) {
                t4aVar = e53Var;
                t4aVar.g(null);
                return objP;
            }
            return jc3Var;
        } catch (Throwable th3) {
            e53 e53Var3 = e53Var;
            th = th3;
            t4aVar = e53Var3;
            t4aVar.g(null);
            throw th;
        }
    }

    @Override // defpackage.sfi
    public final Boolean c(ja3 ja3Var) {
        if (this.e) {
            q7b.j0(21, "Connection is recycled");
            throw null;
        }
        yb3 yb3Var = ((la3) ja3Var).t;
        yb3Var.getClass();
        q43 q43Var = (q43) yb3Var.R(this.a);
        if (q43Var != null && q43Var.t == this) {
            return Boolean.valueOf(!this.d.isEmpty() || this.b.q.P());
        }
        q7b.j0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.zmb
    public final Object d(String str, ut5 ut5Var, la3 la3Var) throws Throwable {
        gnb gnbVar;
        t4a t4aVar;
        String str2;
        ut5 ut5Var2;
        AutoCloseable k6gVar;
        t4a t4aVar2;
        Throwable th;
        if (la3Var instanceof gnb) {
            gnbVar = (gnb) la3Var;
            int i = gnbVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                gnbVar.A = i - Integer.MIN_VALUE;
            } else {
                gnbVar = new gnb(this, la3Var);
            }
        } else {
            gnbVar = new gnb(this, la3Var);
        }
        gnb gnbVar2 = gnbVar;
        Object objP = gnbVar2.y;
        jc3 jc3Var = jc3.q;
        int i2 = gnbVar2.A;
        try {
            try {
                if (i2 == 0) {
                    d26.N(objP);
                    if (this.e) {
                        q7b.j0(21, "Connection is recycled");
                        throw null;
                    }
                    yb3 yb3Var = gnbVar2.t;
                    yb3Var.getClass();
                    q43 q43Var = (q43) yb3Var.R(this.a);
                    if (q43Var == null || q43Var.t != this) {
                        q7b.j0(21, "Attempted to use connection on a different coroutine");
                        throw null;
                    }
                    e53 e53Var = this.b;
                    gnbVar2.v = str;
                    gnbVar2.w = ut5Var;
                    gnbVar2.x = e53Var;
                    gnbVar2.A = 1;
                    if (e53Var.t.c(gnbVar2) != jc3Var) {
                        str2 = str;
                        t4aVar = e53Var;
                        ut5Var2 = ut5Var;
                    }
                    return jc3Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k6gVar = (AutoCloseable) gnbVar2.w;
                    t4aVar2 = (t4a) gnbVar2.v;
                    try {
                        d26.N(objP);
                        try {
                            bv3.l(k6gVar, null);
                            t4aVar2.g(null);
                            return objP;
                        } catch (Throwable th2) {
                            th = th2;
                            t4aVar = t4aVar2;
                            t4aVar.g(null);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        t4aVar = t4aVar2;
                        AutoCloseable autoCloseable = k6gVar;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            bv3.l(autoCloseable, th);
                            throw th4;
                        }
                    }
                }
                e53 e53Var2 = gnbVar2.x;
                ut5 ut5Var3 = (ut5) gnbVar2.w;
                String str3 = (String) gnbVar2.v;
                d26.N(objP);
                t4aVar = e53Var2;
                ut5Var2 = ut5Var3;
                str2 = str3;
                gnbVar2.v = t4aVar;
                gnbVar2.w = k6gVar;
                gnbVar2.x = null;
                gnbVar2.A = 2;
                objP = ut5Var2.p(k6gVar, gnbVar2);
                if (objP != jc3Var) {
                    t4aVar2 = t4aVar;
                    bv3.l(k6gVar, null);
                    t4aVar2.g(null);
                    return objP;
                }
                return jc3Var;
            } catch (Throwable th5) {
                th = th5;
                AutoCloseable autoCloseable2 = k6gVar;
                th = th;
                throw th;
            }
            jjd jjdVarF0 = this.b.f0(str2);
            ct3 ct3Var = new ct3(this, inb.class, "isRecycled", "isRecycled()Z", 0, (byte) 11);
            jjdVarF0.getClass();
            k6gVar = new k6g(jjdVarF0, ct3Var);
        } catch (Throwable th6) {
            th = th6;
            t4aVar.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cb, code lost:
    
        if (r9 == r11) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.qfi r14, defpackage.la3 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.inb.e(qfi, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ce, code lost:
    
        if (r10 == r12) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(boolean r14, defpackage.la3 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.inb.f(boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(qfi qfiVar, ut5 ut5Var, la3 la3Var) throws Throwable {
        fnb fnbVar;
        ut5 ut5Var2;
        j1d j1dVar;
        o1d o1dVar;
        o1d o1dVar2;
        j1d j1dVar2;
        o1d o1dVar3;
        j1d j1dVar3;
        Object obj;
        oca ocaVar;
        oza ozaVar;
        if (la3Var instanceof fnb) {
            fnbVar = (fnb) la3Var;
            int i = fnbVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                fnbVar.z = i - Integer.MIN_VALUE;
            } else {
                fnbVar = new fnb(this, la3Var);
            }
        } else {
            fnbVar = new fnb(this, la3Var);
        }
        fnb fnbVar2 = fnbVar;
        Object objP = fnbVar2.x;
        int i2 = fnbVar2.z;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objP);
                oca ocaVar2 = oca.t;
                nq6 nq6Var = new nq6((byte) 27, ja3Var, (Object) this, (Object) qfiVar);
                fnbVar2.v = ut5Var;
                fnbVar2.z = 1;
                if (i53.T(ocaVar2, nq6Var, fnbVar2) != jc3Var) {
                    ut5Var2 = ut5Var;
                }
                return jc3Var;
            }
            if (i2 == 1) {
                ut5Var2 = (ut5) fnbVar2.v;
                d26.N(objP);
            } else {
                if (i2 != 2) {
                    if (i2 == 3 || i2 == 4) {
                        Object obj2 = fnbVar2.v;
                        d26.N(objP);
                        return obj2;
                    }
                    if (i2 != 5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th = (Throwable) fnbVar2.v;
                    d26.N(objP);
                    throw th;
                }
                o1d o1dVar4 = fnbVar2.w;
                j1d j1dVar4 = (j1d) fnbVar2.v;
                try {
                    d26.N(objP);
                    o1dVar3 = o1dVar4;
                    j1dVar3 = j1dVar4;
                    obj = objP;
                    ocaVar = oca.t;
                    ozaVar = new oza(this, j1dVar3, o1dVar3, ja3Var, (byte) 7);
                    fnbVar2.v = obj;
                    fnbVar2.w = null;
                    fnbVar2.z = 3;
                    if (i53.T(ocaVar, ozaVar, fnbVar2) != jc3Var) {
                        return obj;
                    }
                    return jc3Var;
                } catch (Throwable th2) {
                    th = th2;
                    o1dVar2 = o1dVar4;
                    j1dVar2 = j1dVar4;
                    try {
                        j1dVar2.q = false;
                        o1dVar2.q = th;
                        throw th;
                    } catch (Throwable th3) {
                        oca ocaVar3 = oca.t;
                        oza ozaVar2 = new oza(this, j1dVar2, o1dVar2, ja3Var, (byte) 7);
                        fnbVar2.v = th3;
                        fnbVar2.w = null;
                        fnbVar2.z = 5;
                        if (i53.T(ocaVar3, ozaVar2, fnbVar2) != jc3Var) {
                            throw th3;
                        }
                    }
                }
            }
            bnb bnbVar = new bnb(this);
            fnbVar2.v = j1dVar;
            fnbVar2.w = o1dVar;
            fnbVar2.z = 2;
            objP = ut5Var2.p(bnbVar, fnbVar2);
            if (objP != jc3Var) {
                o1dVar3 = o1dVar;
                j1dVar3 = j1dVar;
                obj = objP;
                ocaVar = oca.t;
                ozaVar = new oza(this, j1dVar3, o1dVar3, ja3Var, (byte) 7);
                fnbVar2.v = obj;
                fnbVar2.w = null;
                fnbVar2.z = 3;
                if (i53.T(ocaVar, ozaVar, fnbVar2) != jc3Var) {
                    return obj;
                }
            }
            return jc3Var;
        } catch (Throwable th4) {
            th = th4;
            o1dVar2 = o1dVar;
            j1dVar2 = j1dVar;
            j1dVar2.q = false;
            o1dVar2.q = th;
            throw th;
        }
        j1dVar = new j1d();
        j1dVar.q = true;
        o1dVar = new o1d();
    }
}
