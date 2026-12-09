package defpackage;

import android.content.ClipDescription;

/* JADX INFO: loaded from: classes2.dex */
public final class s3h {
    public final egi a;
    public final w4h b;
    public w04 c;
    public final wph d;
    public final hc3 e;
    public final tjb f;
    public fi2 g;
    public boolean h;
    public boolean i;
    public l76 j;
    public et5 l;
    public b1h m;
    public final f4b r;
    public final f4b s;
    public final f4b t;
    public xfl u;
    public int v;
    public oqb w;
    public final m14 x;
    public final lbb y;
    public final f4b k = tl8.B(Boolean.TRUE);
    public final f4b n = tl8.B(new rma(9205357640488583168L));
    public final f4b o = tl8.B(new rma(9205357640488583168L));
    public final f4b p = tl8.B(null);
    public final f4b q = tl8.B(f3h.q);

    public s3h(egi egiVar, w4h w4hVar, w04 w04Var, boolean z, wph wphVar, hc3 hc3Var, tjb tjbVar, fi2 fi2Var) {
        this.a = egiVar;
        this.b = w4hVar;
        this.c = w04Var;
        this.d = wphVar;
        this.e = hc3Var;
        this.f = tjbVar;
        this.g = fi2Var;
        this.i = z;
        Boolean bool = Boolean.FALSE;
        this.r = tl8.B(bool);
        this.s = tl8.B(c6h.q);
        this.t = tl8.B(bool);
        this.v = -1;
        this.x = gzf.a(new we1(this, (byte) 3));
        this.y = new lbb(this.g);
    }

    public static final void g(n1d n1dVar, n1d n1dVar2, s3h s3hVar) {
        if ((n1dVar.q & 9223372034707292159L) != 9205357640488583168L) {
            n1dVar.q = 9205357640488583168L;
            n1dVar2.q = 9205357640488583168L;
            s3hVar.b();
        }
    }

    public static final void j(n1d n1dVar, n1d n1dVar2, s3h s3hVar) {
        if ((n1dVar.q & 9223372034707292159L) != 9205357640488583168L) {
            s3hVar.b();
            n1dVar.q = 9205357640488583168L;
            n1dVar2.q = 0L;
            s3hVar.v = -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(la3 la3Var) {
        r3h r3hVar;
        i0h i0hVar;
        p4g p4gVar;
        i0h i0hVar2;
        p4g p4gVar2;
        if (la3Var instanceof r3h) {
            r3hVar = (r3h) la3Var;
            int i = r3hVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                r3hVar.x = i - Integer.MIN_VALUE;
            } else {
                r3hVar = new r3h(this, la3Var);
            }
        } else {
            r3hVar = new r3h(this, la3Var);
        }
        Object objQ = r3hVar.v;
        int i2 = r3hVar.x;
        wph wphVar = this.d;
        c6h c6hVar = c6h.q;
        f4b f4bVar = this.s;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(objQ);
                lhg lhgVar = new lhg(this, ja3Var, (byte) 7);
                r3hVar.x = 1;
                objQ = bv3.q(r3hVar, lhgVar);
                jc3 jc3Var = jc3.q;
                if (objQ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objQ);
            }
            y(false);
            if (((c6h) f4bVar.getValue()) != c6hVar && (i0hVar2 = wphVar.a) != null && (p4gVar2 = i0hVar2.M) != null) {
                p4gVar2.l(null);
                i0hVar2.M = null;
            }
            return woi.a;
        } catch (Throwable th) {
            y(false);
            if (((c6h) f4bVar.getValue()) != c6hVar && (i0hVar = wphVar.a) != null && (p4gVar = i0hVar.M) != null) {
                p4gVar.l(null);
                i0hVar.M = null;
            }
            throw th;
        }
    }

    public final woi B() {
        ClipDescription primaryClipDescription;
        lbb lbbVar = this.y;
        fi2 fi2Var = (fi2) lbbVar.u;
        boolean z = false;
        if (o7g.i0(fi2Var).hasPrimaryClip() && (primaryClipDescription = o7g.i0(fi2Var).getPrimaryClipDescription()) != null && primaryClipDescription.hasMimeType("text/*")) {
            z = true;
        }
        lbbVar.t = z;
        return woi.a;
    }

    public final void C(y66 y66Var, long j) {
        this.p.setValue(y66Var);
        bjb.w(j, this.o);
    }

    public final long D(r0h r0hVar, int i, int i2, boolean z, vm4 vm4Var, boolean z2, boolean z3, m76 m76Var) {
        long j;
        boolean z4;
        long jC;
        l76 l76Var;
        long j2 = r0hVar.v;
        h5h h5hVar = new h5h(j2);
        if (z3 || (!z2 && h5h.d(j2))) {
            h5hVar = null;
        }
        u4h u4hVarD = this.b.d();
        if (u4hVarD == null) {
            jC = h5h.b;
        } else if (h5hVar == null && e77.i(vm4Var, bgd.x)) {
            jC = ual.c(i, i2);
        } else {
            int i3 = this.v;
            if (h5hVar != null) {
                j = h5hVar.a;
                z4 = false;
            } else {
                j = h5h.b;
                z4 = true;
            }
            xfl xflVarL0 = h6e.l0(u4hVarD, i, i2, i3, j, z4, z);
            if (h5hVar == null || xflVarL0.n(this.u)) {
                y6e y6eVarC = vm4Var.c(xflVarL0);
                jC = ual.c(y6eVarC.a.b, y6eVarC.b.b);
                this.u = xflVarL0;
                this.v = z ? i : i2;
            } else {
                jC = h5hVar.a;
            }
        }
        if (m76Var != null && ((h5h.g(jC) != h5h.g(j2) || h5h.f(jC) != h5h.f(j2)) && (l76Var = this.j) != null)) {
            l76Var.a(m76Var.a);
        }
        return jC;
    }

    public final b1d a(u4h u4hVar, r0h r0hVar) {
        float f;
        t4h t4hVar = u4hVar.a;
        if (!h5h.d(r0hVar.v)) {
            return b1d.e;
        }
        b1d b1dVarC = u4hVar.c(zsk.u((int) (r0hVar.v >> 32), 0, t4hVar.a.t.length()));
        float fFloor = (float) Math.floor(this.c.y0(2.0f));
        if (fFloor < 1.0f) {
            fFloor = 1.0f;
        }
        if (t4hVar.h == eh7.q) {
            f = (fFloor / 2.0f) + b1dVarC.a;
        } else {
            f = b1dVarC.c - (fFloor / 2.0f);
        }
        float f2 = fFloor / 2.0f;
        float f3 = ((int) (u4hVar.c >> 32)) - f2;
        if (f > f3) {
            f = f3;
        }
        if (f < f2) {
            f = f2;
        }
        float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f)) + 0.5f : (float) Math.rint(f);
        return new b1d(fFloor2 - f2, b1dVarC.b, fFloor2 + f2, b1dVarC.d);
    }

    public final void b() {
        this.p.setValue(null);
        bjb.w(9205357640488583168L, this.o);
        bjb.w(9205357640488583168L, this.n);
    }

    public final woi c(boolean z, ojg ojgVar) {
        b40 b40Var;
        egi egiVar = this.a;
        if (h5h.d(egiVar.f().v)) {
            b40Var = null;
        } else {
            r0h r0hVarF = egiVar.f();
            b40Var = new b40(r0hVarF.u.subSequence(h5h.g(r0hVarF.v), h5h.f(r0hVarF.v)).toString());
            if (z) {
                egiVar.a();
            }
        }
        woi woiVar = woi.a;
        if (b40Var == null) {
            return woiVar;
        }
        ((ls) this.g).a(sy1.h0(b40Var));
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(omb ombVar, ja3 ja3Var) {
        i3h i3hVar;
        if (ja3Var instanceof i3h) {
            i3hVar = (i3h) ja3Var;
            int i = i3hVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                i3hVar.x = i - Integer.MIN_VALUE;
            } else {
                i3hVar = new i3h(this, ja3Var);
            }
        } else {
            i3hVar = new i3h(this, ja3Var);
        }
        Object obj = i3hVar.v;
        int i2 = i3hVar.x;
        ja3 ja3Var2 = null;
        if (i2 == 0) {
            d26.N(obj);
            ryd rydVar = new ryd((byte) 12, ja3Var2, this, ombVar);
            i3hVar.x = 1;
            Object objQ = bv3.q(i3hVar, rydVar);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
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

    public final woi e(ojg ojgVar) {
        b40 b40Var;
        egi egiVar = this.a;
        if (h5h.d(egiVar.f().v) || !n()) {
            b40Var = null;
        } else {
            r0h r0hVarF = egiVar.f();
            b40Var = new b40(r0hVarF.u.subSequence(h5h.g(r0hVarF.v), h5h.f(r0hVarF.v)).toString());
            egiVar.c(false);
        }
        woi woiVar = woi.a;
        if (b40Var == null) {
            return woiVar;
        }
        ((ls) this.g).a(sy1.h0(b40Var));
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(omb ombVar, la3 la3Var) throws Throwable {
        j3h j3hVar;
        n1d n1dVar;
        Throwable th;
        n1d n1dVar2;
        if (la3Var instanceof j3h) {
            j3hVar = (j3h) la3Var;
            int i = j3hVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                j3hVar.z = i - Integer.MIN_VALUE;
            } else {
                j3hVar = new j3h(this, la3Var);
            }
        } else {
            j3hVar = new j3h(this, la3Var);
        }
        j3h j3hVar2 = j3hVar;
        Object obj = j3hVar2.x;
        int i2 = j3hVar2.z;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n1dVar2 = j3hVar2.w;
            n1dVar = j3hVar2.v;
            try {
                d26.N(obj);
                g(n1dVar, n1dVar2, this);
                return woi.a;
            } catch (Throwable th2) {
                th = th2;
                g(n1dVar, n1dVar2, this);
                throw th;
            }
        }
        d26.N(obj);
        n1d n1dVar3 = new n1d();
        n1dVar3.q = 9205357640488583168L;
        n1d n1dVar4 = new n1d();
        n1dVar4.q = 9205357640488583168L;
        try {
            dng dngVar = new dng(n1dVar3, this, n1dVar4, (byte) 5);
            e3h e3hVar = new e3h(n1dVar3, n1dVar4, this, (byte) 1);
            e3h e3hVar2 = new e3h(n1dVar3, n1dVar4, this, (byte) 2);
            ybg ybgVar = new ybg((Object) n1dVar4, (Object) this, (Object) n1dVar3, (byte) 8);
            j3hVar2.v = n1dVar3;
            j3hVar2.w = n1dVar4;
            j3hVar2.z = 1;
            Object objS = yy1.S(ombVar, dngVar, e3hVar, e3hVar2, ybgVar, j3hVar2);
            jc3 jc3Var = jc3.q;
            if (objS == jc3Var) {
                return jc3Var;
            }
            n1dVar = n1dVar3;
            n1dVar2 = n1dVar4;
            g(n1dVar, n1dVar2, this);
            return woi.a;
        } catch (Throwable th3) {
            n1dVar = n1dVar3;
            th = th3;
            n1dVar2 = n1dVar4;
            g(n1dVar, n1dVar2, this);
            throw th;
        }
    }

    public final Object h(omb ombVar, ojg ojgVar) {
        Object objT1 = ((vjg) ombVar).t1(ojgVar, new ba(this, null, (byte) 3));
        return objT1 == jc3.q ? objT1 : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00be  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object i(omb ombVar, boolean z, la3 la3Var) throws Throwable {
        k3h k3hVar;
        y66 y66Var;
        n1d n1dVar;
        n1d n1dVar2;
        n1d n1dVar3;
        if (la3Var instanceof k3h) {
            k3hVar = (k3h) la3Var;
            int i = k3hVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                k3hVar.A = i - Integer.MIN_VALUE;
            } else {
                k3hVar = new k3h(this, la3Var);
            }
        } else {
            k3hVar = new k3h(this, la3Var);
        }
        k3h k3hVar2 = k3hVar;
        Object obj = k3hVar2.y;
        int i2 = k3hVar2.A;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            y66Var = k3hVar2.x;
            n1dVar2 = k3hVar2.w;
            n1dVar3 = k3hVar2.v;
            try {
                d26.N(obj);
                if (m() == y66Var) {
                    j(n1dVar3, n1dVar2, this);
                }
                return woi.a;
            } catch (Throwable th) {
                th = th;
                if (m() == y66Var) {
                    j(n1dVar3, n1dVar2, this);
                }
                throw th;
            }
        }
        d26.N(obj);
        n1d n1dVar4 = new n1d();
        n1dVar4.q = 9205357640488583168L;
        n1d n1dVar5 = new n1d();
        n1dVar5.q = 0L;
        y66 y66Var2 = z ? y66.t : y66.u;
        try {
            try {
                fk9 fk9Var = new fk9(n1dVar4, this, z, y66Var2, n1dVar5, (byte) 2);
                y66Var2 = y66Var2;
                e3h e3hVar = new e3h(n1dVar4, this, n1dVar5, (byte) 3);
                e3h e3hVar2 = new e3h(n1dVar4, this, n1dVar5, (byte) 0);
                n1dVar3 = n1dVar4;
                try {
                    ob obVar = new ob((Object) n1dVar5, (Object) this, (Object) y66Var2, (Object) n1dVar3, z, (byte) 29);
                    n1dVar = n1dVar5;
                    y66Var = y66Var2;
                    n1dVar4 = n1dVar3;
                    try {
                        k3hVar2.v = n1dVar4;
                        k3hVar2.w = n1dVar;
                        k3hVar2.x = y66Var;
                        k3hVar2.A = 1;
                        Object objS = yy1.S(ombVar, fk9Var, e3hVar, e3hVar2, obVar, k3hVar2);
                        jc3 jc3Var = jc3.q;
                        if (objS == jc3Var) {
                            return jc3Var;
                        }
                        n1dVar2 = n1dVar;
                        n1dVar3 = n1dVar4;
                        if (m() == y66Var) {
                            j(n1dVar3, n1dVar2, this);
                        }
                        return woi.a;
                    } catch (Throwable th2) {
                        th = th2;
                        n1dVar2 = n1dVar;
                        n1dVar3 = n1dVar4;
                        if (m() == y66Var) {
                            j(n1dVar3, n1dVar2, this);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    y66Var = y66Var2;
                    n1dVar2 = n1dVar5;
                    if (m() == y66Var) {
                        j(n1dVar3, n1dVar2, this);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                y66Var = y66Var2;
                n1dVar = n1dVar5;
                n1dVar2 = n1dVar;
                n1dVar3 = n1dVar4;
                if (m() == y66Var) {
                    j(n1dVar3, n1dVar2, this);
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            y66Var = y66Var2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if ((r0 != null ? defpackage.q6e.w(r5, defpackage.q6e.W(r0)) : false) != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.m1h k(boolean r12) {
        /*
            r11 = this;
            egi r0 = r11.a
            r0h r0 = r0.f()
            f4b r1 = r11.r
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            f4b r2 = r11.q
            java.lang.Object r2 = r2.getValue()
            f3h r2 = (defpackage.f3h) r2
            f3h r3 = defpackage.f3h.q
            r4 = 0
            if (r2 != r3) goto L21
            r2 = 1
            goto L22
        L21:
            r2 = r4
        L22:
            y66 r3 = r11.m()
            if (r1 == 0) goto L93
            if (r2 == 0) goto L93
            long r1 = r0.v
            boolean r1 = defpackage.h5h.d(r1)
            if (r1 == 0) goto L93
            k3b r1 = r0.x
            if (r1 != 0) goto L93
            java.lang.CharSequence r0 = r0.u
            int r0 = r0.length()
            if (r0 <= 0) goto L93
            y66 r0 = defpackage.y66.q
            if (r3 == r0) goto L76
            syf r1 = defpackage.xw2.r()
            if (r1 == 0) goto L4e
            gt5 r0 = r1.e()
        L4c:
            r2 = r0
            goto L50
        L4e:
            r0 = 0
            goto L4c
        L50:
            syf r3 = defpackage.xw2.u(r1)
            b1d r0 = r11.l()     // Catch: java.lang.Throwable -> L70
            long r5 = r0.c()     // Catch: java.lang.Throwable -> L70
            defpackage.xw2.x(r1, r3, r2)
            dh7 r0 = r11.r()
            if (r0 == 0) goto L6d
            b1d r0 = defpackage.q6e.W(r0)
            boolean r4 = defpackage.q6e.w(r5, r0)
        L6d:
            if (r4 == 0) goto L93
            goto L76
        L70:
            r0 = move-exception
            r11 = r0
            defpackage.xw2.x(r1, r3, r2)
            throw r11
        L76:
            m1h r4 = new m1h
            if (r12 == 0) goto L84
            b1d r11 = r11.l()
            long r11 = r11.c()
        L82:
            r6 = r11
            goto L8a
        L84:
            r11 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            goto L82
        L8a:
            xad r9 = defpackage.xad.q
            r10 = 0
            r5 = 1
            r8 = 0
            r4.<init>(r5, r6, r8, r9, r10)
            return r4
        L93:
            m1h r11 = defpackage.m1h.f
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s3h.k(boolean):m1h");
    }

    public final b1d l() {
        u4h u4hVarD = this.b.d();
        return u4hVarD == null ? b1d.e : a(u4hVarD, this.a.f());
    }

    public final y66 m() {
        return (y66) this.p.getValue();
    }

    public final boolean n() {
        return this.i;
    }

    public final long o() {
        f4b f4bVar = this.o;
        if ((((rma) f4bVar.getValue()).a & 9223372034707292159L) == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        f4b f4bVar2 = this.n;
        if ((((rma) f4bVar2.getValue()).a & 9223372034707292159L) == 9205357640488583168L) {
            return q6e.C(this.b, ((rma) f4bVar.getValue()).a);
        }
        long j = ((rma) f4bVar.getValue()).a;
        long j2 = ((rma) f4bVar2.getValue()).a;
        dh7 dh7VarR = r();
        return rma.i(j, rma.h(j2, dh7VarR != null ? dh7VarR.e(0L) : 9205357640488583168L));
    }

    public final long p(boolean z) {
        long j;
        u4h u4hVarD = this.b.d();
        if (u4hVarD == null) {
            return 0L;
        }
        long j2 = this.a.f().v;
        if (z) {
            int i = h5h.c;
            j = j2 >> 32;
        } else {
            int i2 = h5h.c;
            j = 4294967295L & j2;
        }
        return a7e.S0(u4hVarD, (int) j, z, h5h.h(j2));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    public final m1h q(boolean z, boolean z2) {
        int iMax;
        long j;
        dh7 dh7VarR;
        y66 y66Var = z ? y66.t : y66.u;
        u4h u4hVarD = this.b.d();
        m1h m1hVar = m1h.f;
        if (u4hVarD == null) {
            return m1hVar;
        }
        egi egiVar = this.a;
        long j2 = egiVar.f().v;
        if (h5h.d(j2)) {
            return m1hVar;
        }
        long jP = p(z);
        if (((f3h) this.q.getValue()) == f3h.q) {
            if (m() != y66Var) {
                dh7 dh7VarR2 = r();
                if (dh7VarR2 != null ? q6e.w(jP, q6e.W(dh7VarR2)) : false) {
                    if (egiVar.f().x == null) {
                        if (z) {
                            iMax = (int) (j2 >> 32);
                        } else {
                            iMax = Math.max(((int) (j2 & 4294967295L)) - 1, 0);
                        }
                        xad xadVarA = u4hVarD.a(iMax);
                        boolean zH = h5h.h(j2);
                        if (z2) {
                            dh7VarR = r();
                            if (dh7VarR != null) {
                                jP = q6e.v(jP, q6e.W(dh7VarR));
                            }
                        } else {
                            jP = 9205357640488583168L;
                        }
                        long j3 = jP;
                        if (z) {
                            j = j2 >> 32;
                        } else {
                            j = j2 & 4294967295L;
                        }
                        return new m1h(true, j3, h6e.g0(u4hVarD, (int) j), xadVarA, zH);
                    }
                }
            } else if (egiVar.f().x == null) {
                if (z) {
                    iMax = (int) (j2 >> 32);
                } else {
                    iMax = Math.max(((int) (j2 & 4294967295L)) - 1, 0);
                }
                xad xadVarA2 = u4hVarD.a(iMax);
                boolean zH2 = h5h.h(j2);
                if (z2) {
                    dh7VarR = r();
                    if (dh7VarR != null) {
                        jP = q6e.v(jP, q6e.W(dh7VarR));
                    }
                } else {
                    jP = 9205357640488583168L;
                }
                long j4 = jP;
                if (z) {
                    j = j2 >> 32;
                } else {
                    j = j2 & 4294967295L;
                }
                return new m1h(true, j4, h6e.g0(u4hVarD, (int) j), xadVarA2, zH2);
            }
        }
        return m1hVar;
    }

    public final dh7 r() {
        dh7 dh7VarF = this.b.f();
        if (dh7VarF == null || !dh7VarF.w()) {
            return null;
        }
        return dh7VarF;
    }

    public final void s() {
        tjb tjbVar = this.f;
        if (tjbVar != null) {
            egi egiVar = this.a;
            CharSequence charSequence = egiVar.f().u;
            long j = egiVar.f().v;
            if (charSequence.length() <= 0 || h5h.d(j)) {
                return;
            }
            i53.A(this.e, null, lc3.v, new av2(tjbVar, charSequence, j, this, (ja3) null), 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(boolean z, la3 la3Var) {
        n3h n3hVar;
        if (la3Var instanceof n3h) {
            n3hVar = (n3h) la3Var;
            int i = n3hVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                n3hVar.y = i - Integer.MIN_VALUE;
            } else {
                n3hVar = new n3h(this, la3Var);
            }
        } else {
            n3hVar = new n3h(this, la3Var);
        }
        Object obj = n3hVar.w;
        int i2 = n3hVar.y;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            b1h b1hVar = this.m;
            if (b1hVar != null) {
                b1hVar.b();
            }
            n3hVar.v = z;
            n3hVar.y = 1;
            if (u(z, n3hVar) == obj2) {
                return obj2;
            }
            return woiVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                boolean z2 = n3hVar.v;
                d26.N(obj);
                di2 di2Var = (di2) obj;
                if (di2Var != null) {
                    di2Var.a.getDescription();
                    throw null;
                }
                n3hVar.v = z2;
                n3hVar.y = 3;
                if (u(z2, n3hVar) == obj2) {
                    return obj2;
                }
                return woiVar;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        d26.N(obj);
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (r10 == r7) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(boolean r9, defpackage.la3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.o3h
            if (r0 == 0) goto L13
            r0 = r10
            o3h r0 = (defpackage.o3h) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            o3h r0 = new o3h
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 0
            woi r4 = defpackage.woi.a
            r5 = 2
            r6 = 1
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L3c
            if (r1 == r6) goto L36
            if (r1 != r5) goto L30
            boolean r9 = r0.v
            defpackage.d26.N(r10)
            goto L7c
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r3
        L36:
            boolean r9 = r0.v
            defpackage.d26.N(r10)
            goto L5d
        L3c:
            defpackage.d26.N(r10)
            fi2 r10 = r8.g
            r0.v = r9
            r0.y = r6
            ls r10 = (defpackage.ls) r10
            pe8 r10 = r10.a
            android.content.ClipboardManager r10 = r10.y()
            android.content.ClipData r10 = r10.getPrimaryClip()
            if (r10 == 0) goto L5a
            di2 r1 = new di2
            r1.<init>(r10)
            r10 = r1
            goto L5b
        L5a:
            r10 = r3
        L5b:
            if (r10 == r7) goto L7b
        L5d:
            di2 r10 = (defpackage.di2) r10
            if (r10 == 0) goto L87
            r0.v = r9
            r0.y = r5
            android.content.ClipData r10 = r10.a
            android.content.ClipData$Item r10 = r10.getItemAt(r2)
            if (r10 == 0) goto L78
            java.lang.CharSequence r10 = r10.getText()
            if (r10 == 0) goto L78
            java.lang.String r10 = r10.toString()
            goto L79
        L78:
            r10 = r3
        L79:
            if (r10 != r7) goto L7c
        L7b:
            return r7
        L7c:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L87
            egi r8 = r8.a
            r0 = 10
            defpackage.egi.k(r8, r10, r2, r9, r0)
        L87:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s3h.u(boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00ea  */
    public final boolean v(long j) {
        int iG;
        lz6 lz6Var;
        boolean z;
        long j2;
        long j3;
        int i;
        long jC;
        q7e q7eVar;
        u4h u4hVarD = this.b.d();
        if (u4hVarD == null || (iG = u4hVarD.b.g(j)) == -1) {
            return false;
        }
        egi egiVar = this.a;
        long jG = egiVar.g(iG);
        long jI = egiVar.i(jG);
        if (h5h.d(jG) && h5h.d(jI)) {
            lz6Var = lz6.q;
        } else if (h5h.d(jG) || h5h.d(jI)) {
            lz6Var = (!h5h.d(jG) || h5h.d(jI)) ? lz6.v : lz6.t;
        } else {
            lz6Var = lz6.u;
        }
        int iOrdinal = lz6Var.ordinal();
        q7e q7eVar2 = null;
        if (iOrdinal == 0) {
            z = false;
            j2 = jG;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    z = false;
                    j2 = jG;
                    b1d b1dVarC = u4hVarD.c((int) (jI >> 32));
                    b1d b1dVarC2 = u4hVarD.c((int) (jI & 4294967295L));
                    float fH0 = xg7.h0(j, b1dVarC);
                    float fH1 = xg7.h0(j, b1dVarC2);
                    if (fH0 == fH1 || fH0 >= fH1) {
                        j3 = j2 & 4294967295L;
                    }
                    i = (int) j3;
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return false;
                    }
                    i = (int) (jG >> 32);
                    z = false;
                }
                jC = ual.c(i, i);
                if (!h5h.c(jC, egiVar.a.c().v) && (q7eVar2 == null || q7eVar2.equals(egiVar.e()))) {
                    return z;
                }
                egiVar.n(jC);
                if (q7eVar2 != null) {
                    egiVar.g.setValue(q7eVar2);
                }
                return true;
            }
            z = false;
            j2 = jG;
            b1d b1dVarC3 = u4hVarD.c((int) (jI >> 32));
            b1d b1dVarC4 = u4hVarD.c((int) (jI & 4294967295L));
            float fH2 = xg7.h0(j, b1dVarC3);
            float fH3 = xg7.h0(j, b1dVarC4);
            if (fH2 == fH3 || fH2 >= fH3) {
                g9j g9jVar = g9j.t;
                q7eVar = new q7e(g9jVar, g9jVar);
            } else {
                g9j g9jVar2 = g9j.q;
                q7eVar = new q7e(g9jVar2, g9jVar2);
            }
            q7eVar2 = q7eVar;
        }
        j3 = j2 >> 32;
        i = (int) j3;
        jC = ual.c(i, i);
        if (!h5h.c(jC, egiVar.a.c().v)) {
        }
        egiVar.n(jC);
        if (q7eVar2 != null) {
            egiVar.g.setValue(q7eVar2);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(omb ombVar, boolean z, ja3 ja3Var) {
        p3h p3hVar;
        if (ja3Var instanceof p3h) {
            p3hVar = (p3h) ja3Var;
            int i = p3hVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                p3hVar.x = i - Integer.MIN_VALUE;
            } else {
                p3hVar = new p3h(this, ja3Var);
            }
        } else {
            p3hVar = new p3h(this, ja3Var);
        }
        Object obj = p3hVar.v;
        int i2 = p3hVar.x;
        if (i2 == 0) {
            d26.N(obj);
            ttg ttgVar = new ttg(this, ombVar, z, (ja3) null);
            p3hVar.x = 1;
            Object objQ = bv3.q(p3hVar, ttgVar);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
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

    public final void x(boolean z) {
        this.k.setValue(Boolean.valueOf(z));
    }

    public final void y(boolean z) {
        this.r.setValue(Boolean.valueOf(z));
    }

    public final void z(c6h c6hVar) {
        this.s.setValue(c6hVar);
    }
}
