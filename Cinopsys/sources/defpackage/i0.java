package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 extends sz3 implements nmb, sd7, b8e, s13, dla, d07, iw5 {
    public c3a I;
    public tz6 J;
    public boolean K;
    public String L;
    public hgd M;
    public boolean N;
    public et5 O;
    public final rk5 P;
    public tz6 Q;
    public jw5 R;
    public String S = "idle";
    public pz3 T;
    public oqb U;
    public jl6 V;
    public final f3a W;
    public long X;
    public oqb Y;
    public c3a Z;
    public boolean a0;
    public p4g b0;

    public i0(c3a c3aVar, tz6 tz6Var, boolean z, boolean z2, String str, hgd hgdVar, et5 et5Var) {
        this.I = c3aVar;
        this.J = tz6Var;
        this.K = z;
        this.L = str;
        this.M = hgdVar;
        this.N = z2;
        this.O = et5Var;
        this.P = new rk5(c3aVar, 0, new b0(1, this, i0.class, "onFocusChange", "onFocusChange(Z)V", 0, (byte) 0));
        int i = vf8.a;
        this.W = new f3a(6);
        this.X = 0L;
        c3a c3aVar2 = this.I;
        this.Z = c3aVar2;
        this.a0 = c3aVar2 == null;
    }

    public final void A1(long j, boolean z) {
        c3a c3aVar = this.I;
        if (c3aVar != null) {
            p4g p4gVar = this.b0;
            if (p4gVar == null || !p4gVar.c()) {
                oqb oqbVar = z ? this.Y : this.U;
                if (oqbVar != null) {
                    i53.A(h1(), null, null, new e0(oqbVar, c3aVar, null), 3);
                }
            } else {
                p4gVar.l(null);
                i53.A(h1(), null, null, new d0((Object) p4gVar, j, c3aVar, (ja3) null, (byte) 0), 3);
            }
            if (z) {
                this.Y = null;
            } else {
                this.U = null;
            }
        }
    }

    public final void B1(vz6 vz6Var) {
        c3a c3aVar = this.I;
        if (c3aVar != null) {
            oqb oqbVar = new oqb(0, vz6Var.b());
            o1d o1dVar = new o1d();
            cs4.m0(this, new os(o1dVar, (byte) 2));
            ja3 ja3Var = null;
            if (o1dVar.q != null || sh2.a(this)) {
                this.b0 = i53.A(h1(), null, null, new f0(c3aVar, oqbVar, this, ja3Var, (byte) 0), 3);
            } else {
                this.Y = oqbVar;
                i53.A(h1(), null, null, new e0(c3aVar, oqbVar, ja3Var, (byte) 1), 3);
            }
        }
    }

    public final void C1(jmb jmbVar) {
        c3a c3aVar = this.I;
        if (c3aVar != null) {
            oqb oqbVar = new oqb(0, jmbVar.g());
            o1d o1dVar = new o1d();
            byte b = 2;
            cs4.m0(this, new os(o1dVar, b));
            ja3 ja3Var = null;
            if (o1dVar.q != null || sh2.a(this)) {
                this.b0 = i53.A(h1(), null, null, new f0(c3aVar, oqbVar, this, ja3Var, (byte) 1), 3);
            } else {
                this.U = oqbVar;
                i53.A(h1(), null, null, new e0(c3aVar, oqbVar, ja3Var, b), 3);
            }
        }
    }

    public final void D1() {
        if (this.T == null) {
            tz6 tz6Var = this.K ? this.Q : this.J;
            if (tz6Var != null) {
                c3a c3aVar = this.I;
                if (c3aVar == null) {
                    c3aVar = new c3a();
                    this.I = c3aVar;
                }
                this.P.x1(c3aVar);
                c3a c3aVar2 = this.I;
                c3aVar2.getClass();
                pz3 pz3VarA = tz6Var.a(c3aVar2);
                t1(pz3VarA);
                this.T = pz3VarA;
            }
        }
    }

    public boolean F1(KeyEvent keyEvent) {
        return false;
    }

    public void G1(KeyEvent keyEvent) {
        H1();
    }

    public final void H1() {
        k1g k1gVar = (k1g) bki.p(this, x13.r);
        if (k1gVar != null) {
            k1gVar.a();
        }
        this.O.b();
    }

    @Override // defpackage.dla
    public final void I0() {
        if (this.K) {
            ual.T(this, new y(this, (byte) 0));
        }
    }

    public final void I1(c3a c3aVar, tz6 tz6Var, boolean z, boolean z2, String str, hgd hgdVar, et5 et5Var) {
        boolean z3;
        boolean z4;
        boolean z5 = true;
        if (e77.i(this.Z, c3aVar)) {
            z3 = false;
        } else {
            x1();
            this.Z = c3aVar;
            this.I = c3aVar;
            z3 = true;
        }
        if (!e77.i(this.J, tz6Var)) {
            this.J = tz6Var;
            z3 = true;
        }
        if (this.K != z) {
            this.K = z;
            if (z) {
                I0();
            }
            z3 = true;
        }
        boolean z6 = this.N;
        rk5 rk5Var = this.P;
        if (z6 != z2) {
            if (z2) {
                t1(rk5Var);
            } else {
                u1(rk5Var);
                x1();
            }
            leg.v0(this);
            if (!z2) {
                pz3 pz3Var = this.R;
                if (pz3Var != null) {
                    u1(pz3Var);
                }
                this.R = null;
                this.S = "idle";
            }
            this.N = z2;
        }
        if (!e77.i(this.L, str)) {
            this.L = str;
            leg.v0(this);
        }
        if (!e77.i(this.M, hgdVar)) {
            this.M = hgdVar;
            leg.v0(this);
        }
        this.O = et5Var;
        boolean z7 = this.a0;
        c3a c3aVar2 = this.Z;
        if (z7 == (c3aVar2 == null)) {
            z5 = z3;
            z4 = z7;
        } else {
            z4 = c3aVar2 == null;
            this.a0 = z4;
            if (z4 || this.T != null) {
                z7 = z4;
                z5 = z3;
                z4 = z7;
            }
        }
        if (z5) {
            pz3 pz3Var2 = this.T;
            if (pz3Var2 != null) {
                u1(pz3Var2);
            } else if (!z4) {
            }
            this.T = null;
            D1();
        }
        rk5Var.x1(this.I);
    }

    @Override // defpackage.nmb
    public void M(bmb bmbVar, cmb cmbVar, long j) {
        long jY = d26.y(j);
        this.X = (((long) Float.floatToRawIntBits((int) (jY >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jY & 4294967295L))) & 4294967295L);
        D1();
        if (this.N) {
            if (this.R == null) {
                jw5 jw5VarD = cs4.D(this);
                t1(jw5VarD);
                this.R = jw5VarD;
            }
            if (cmbVar == cmb.t) {
                byte b = bmbVar.f;
                ja3 ja3Var = null;
                if (b == 4) {
                    i53.A(h1(), null, null, new h0(this, ja3Var, (byte) 0), 3);
                } else if (b == 5) {
                    i53.A(h1(), null, null, new h0(this, ja3Var, (byte) 1), 3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007f A[RETURN] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.sd7
    public final boolean S(KeyEvent keyEvent) {
        boolean z;
        D1();
        long jW = gq4.W(keyEvent);
        boolean z2 = this.N;
        byte b = 3;
        ja3 ja3Var = null;
        f3a f3aVar = this.W;
        if (z2) {
            byte b2 = 2;
            if (dq4.l(gq4.X(keyEvent), 2) && ayc.M(keyEvent)) {
                if (f3aVar.b(jW)) {
                    z = false;
                } else {
                    oqb oqbVar = new oqb(0, this.X);
                    f3aVar.g(jW, oqbVar);
                    if (this.I != null) {
                        i53.A(h1(), null, null, new g0(this, oqbVar, ja3Var, b2), 3);
                    }
                    z = true;
                }
                if (F1(keyEvent) || z) {
                    return true;
                }
                return false;
            }
        }
        if (this.N && dq4.l(gq4.X(keyEvent), 1) && ayc.M(keyEvent)) {
            oqb oqbVar2 = (oqb) f3aVar.f(jW);
            if (oqbVar2 != null) {
                if (this.I != null) {
                    i53.A(h1(), null, null, new g0(this, oqbVar2, ja3Var, b), 3);
                }
                G1(keyEvent);
            }
            if (oqbVar2 != null) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        hgd hgdVar = this.M;
        if (hgdVar != null) {
            j8e.r(l8eVar, hgdVar.a);
        }
        j8e.e(l8eVar, this.L, new y(this, (byte) 1));
        if (this.N) {
            this.P.Y0(l8eVar);
        } else {
            j8e.a(l8eVar);
        }
        w1(l8eVar);
    }

    @Override // defpackage.b8e
    public final boolean Z0() {
        return true;
    }

    @Override // defpackage.iw5
    public final String g0() {
        return this.S;
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.rr9
    public final void l1() {
        I0();
        if (!this.a0) {
            D1();
        }
        if (this.N) {
            t1(this.P);
        }
    }

    @Override // defpackage.rr9
    public final void m1() {
        x1();
        if (this.Z == null) {
            this.I = null;
        }
        pz3 pz3Var = this.T;
        if (pz3Var != null) {
            u1(pz3Var);
        }
        this.T = null;
        jw5 jw5Var = this.R;
        if (jw5Var != null) {
            u1(jw5Var);
        }
        this.R = null;
    }

    @Override // defpackage.sd7
    public final boolean p(KeyEvent keyEvent) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:16:0x0037->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[EDGE_INSN: B:30:0x0076->B:27:0x0076 BREAK  A[LOOP:0: B:16:0x0037->B:26:0x0073], SYNTHETIC] */
    public final void x1() {
        c3a c3aVar = this.I;
        f3a f3aVar = this.W;
        if (c3aVar != null) {
            oqb oqbVar = this.U;
            if (oqbVar != null) {
                c3aVar.c(new nqb(oqbVar));
            }
            oqb oqbVar2 = this.Y;
            if (oqbVar2 != null) {
                c3aVar.c(new nqb(oqbVar2));
            }
            jl6 jl6Var = this.V;
            if (jl6Var != null) {
                c3aVar.c(new kl6(jl6Var));
            }
            Object[] objArr = f3aVar.c;
            long[] jArr = f3aVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                c3aVar.c(new nqb((oqb) objArr[(i << 3) + i3]));
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        this.U = null;
        this.Y = null;
        this.V = null;
        f3aVar.a();
    }

    public final long y1(long j) {
        long jT0 = rn3.S(this).R.T0(((fzi) bki.p(this, x13.p)).e());
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jT0 >> 32)) - ((int) (j >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jT0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    public final void z1(boolean z) {
        c3a c3aVar = this.I;
        if (c3aVar != null) {
            p4g p4gVar = this.b0;
            ja3 ja3Var = null;
            if (p4gVar == null || !p4gVar.c()) {
                oqb oqbVar = z ? this.Y : this.U;
                if (oqbVar != null) {
                    nqb nqbVar = new nqb(oqbVar);
                    u97 u97Var = (u97) ((da3) h1()).q.R(akd.H);
                    i53.A(h1(), null, null, new c0((Object) c3aVar, (Object) nqbVar, (Object) (u97Var != null ? u97Var.W(new z(c3aVar, nqbVar, (byte) 0)) : null), ja3Var, (byte) 0), 3);
                }
            } else {
                p4g p4gVar2 = this.b0;
                if (p4gVar2 != null) {
                    p4gVar2.l(null);
                }
            }
            if (z) {
                this.Y = null;
            } else {
                this.U = null;
            }
        }
    }

    public void E1() {
    }

    public void w1(l8e l8eVar) {
    }
}
