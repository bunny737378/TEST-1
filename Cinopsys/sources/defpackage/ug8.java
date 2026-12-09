package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ug8 extends lib implements sa9, an, ft9 {
    public boolean C;
    public boolean D;
    public boolean E;
    public g63 F;
    public gt5 H;
    public j56 I;
    public boolean N;
    public final sg8 O;
    public Object Q;
    public final sg8 S;
    public final sg8 T;
    public boolean U;
    public final gi7 x;
    public boolean y;
    public int z = Integer.MAX_VALUE;
    public int A = Integer.MAX_VALUE;
    public ai7 B = ai7.u;
    public long G = 0;
    public tg8 J = tg8.u;
    public final di7 K = new di7(this, (byte) 1);
    public final h4a L = new h4a(0, new ug8[16]);
    public boolean M = true;
    public boolean P = true;
    public long R = h63.b(0, 0, 0, 0, 15);

    /* JADX WARN: Type inference failed for: r0v6, types: [sg8] */
    /* JADX WARN: Type inference failed for: r5v4, types: [sg8] */
    /* JADX WARN: Type inference failed for: r5v5, types: [sg8] */
    public ug8(gi7 gi7Var) {
        this.x = gi7Var;
        final byte b = 1;
        final byte b2 = 0;
        this.O = new et5(this) { // from class: sg8
            public final /* synthetic */ ug8 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                qg8 qg8VarO1;
                byte b3 = b2;
                woi woiVar = woi.a;
                p3a p3aVar = null;
                placementScope = null;
                placementScope = null;
                kib placementScope = null;
                ug8 ug8Var = this.t;
                switch (b3) {
                    case 0:
                        gi7 gi7Var2 = ug8Var.x;
                        gi7Var2.h = 0;
                        ci7 ci7Var = gi7Var2.a;
                        h4a h4aVarA = ci7Var.A();
                        Object[] objArr = h4aVarA.q;
                        int i = h4aVarA.u;
                        for (int i2 = 0; i2 < i; i2++) {
                            ug8 ug8Var2 = ((ci7) objArr[i2]).Z.q;
                            ug8Var2.getClass();
                            ug8Var2.z = ug8Var2.A;
                            ug8Var2.A = Integer.MAX_VALUE;
                            if (ug8Var2.B == ai7.t) {
                                ug8Var2.B = ai7.u;
                            }
                        }
                        h4a h4aVarA2 = ci7Var.A();
                        Object[] objArr2 = h4aVarA2.q;
                        int i3 = h4aVarA2.u;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ug8 ug8Var3 = ((ci7) objArr2[i4]).Z.q;
                            ug8Var3.getClass();
                            ug8Var3.K.d = false;
                        }
                        a27 a27Var = ug8Var.k().x0;
                        if (a27Var == null) {
                            ds.r("Expected lookahead delegate");
                            return null;
                        }
                        g4a g4aVar = (g4a) ci7Var.o();
                        int i5 = g4aVar.q.u;
                        for (int i6 = 0; i6 < i5; i6++) {
                            ci7 ci7Var2 = (ci7) g4aVar.get(i6);
                            qg8 qg8VarO2 = ((gca) ci7Var2.Y.e).o1();
                            if (qg8VarO2 != null) {
                                if (qg8VarO2.G) {
                                    if (p3aVar == null) {
                                        p3aVar = new p3a();
                                    }
                                    p3aVar.b(ci7Var2);
                                }
                                qg8VarO2.G = a27Var.G;
                            }
                        }
                        a27Var.L0().d();
                        g4a g4aVar2 = (g4a) ci7Var.o();
                        int i7 = g4aVar2.q.u;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                h4a h4aVarA3 = ci7Var.A();
                                Object[] objArr3 = h4aVarA3.q;
                                int i9 = h4aVarA3.u;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ug8 ug8Var4 = ((ci7) objArr3[i10]).Z.q;
                                    ug8Var4.getClass();
                                    int i11 = ug8Var4.z;
                                    int i12 = ug8Var4.A;
                                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                        ug8Var4.B0(true);
                                    }
                                }
                                h4a h4aVarA4 = ci7Var.A();
                                Object[] objArr4 = h4aVarA4.q;
                                int i13 = h4aVarA4.u;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    ug8 ug8Var5 = ((ci7) objArr4[i14]).Z.q;
                                    ug8Var5.getClass();
                                    di7 di7Var = ug8Var5.K;
                                    di7Var.e = di7Var.d;
                                }
                                return woiVar;
                            }
                            ci7 ci7Var3 = (ci7) g4aVar2.get(i8);
                            boolean z = p3aVar != null && p3aVar.f(ci7Var3);
                            qg8 qg8VarO3 = ((gca) ci7Var3.Y.e).o1();
                            if (qg8VarO3 != null) {
                                qg8VarO3.G = z;
                            }
                            i8++;
                        }
                        break;
                    case 1:
                        qg8 qg8VarO4 = ug8Var.x.a().o1();
                        qg8VarO4.getClass();
                        qg8VarO4.I(ug8Var.R);
                        return woiVar;
                    default:
                        gi7 gi7Var3 = ug8Var.x;
                        if (rn3.E(gi7Var3.a) || gi7Var3.c) {
                            gca gcaVar = gi7Var3.a().Q;
                            if (gcaVar != null) {
                                placementScope = gcaVar.H;
                            }
                        } else {
                            gca gcaVar2 = gi7Var3.a().Q;
                            if (gcaVar2 != null && (qg8VarO1 = gcaVar2.o1()) != null) {
                                placementScope = qg8VarO1.H;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((gt) fi7.a(gi7Var3.a)).getPlacementScope();
                        }
                        qg8 qg8VarO5 = gi7Var3.a().o1();
                        qg8VarO5.getClass();
                        kib.k(placementScope, qg8VarO5, ug8Var.G);
                        return woiVar;
                }
            }
        };
        this.Q = gi7Var.p.K;
        this.S = new et5(this) { // from class: sg8
            public final /* synthetic */ ug8 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                qg8 qg8VarO1;
                byte b3 = b;
                woi woiVar = woi.a;
                p3a p3aVar = null;
                placementScope = null;
                placementScope = null;
                kib placementScope = null;
                ug8 ug8Var = this.t;
                switch (b3) {
                    case 0:
                        gi7 gi7Var2 = ug8Var.x;
                        gi7Var2.h = 0;
                        ci7 ci7Var = gi7Var2.a;
                        h4a h4aVarA = ci7Var.A();
                        Object[] objArr = h4aVarA.q;
                        int i = h4aVarA.u;
                        for (int i2 = 0; i2 < i; i2++) {
                            ug8 ug8Var2 = ((ci7) objArr[i2]).Z.q;
                            ug8Var2.getClass();
                            ug8Var2.z = ug8Var2.A;
                            ug8Var2.A = Integer.MAX_VALUE;
                            if (ug8Var2.B == ai7.t) {
                                ug8Var2.B = ai7.u;
                            }
                        }
                        h4a h4aVarA2 = ci7Var.A();
                        Object[] objArr2 = h4aVarA2.q;
                        int i3 = h4aVarA2.u;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ug8 ug8Var3 = ((ci7) objArr2[i4]).Z.q;
                            ug8Var3.getClass();
                            ug8Var3.K.d = false;
                        }
                        a27 a27Var = ug8Var.k().x0;
                        if (a27Var == null) {
                            ds.r("Expected lookahead delegate");
                            return null;
                        }
                        g4a g4aVar = (g4a) ci7Var.o();
                        int i5 = g4aVar.q.u;
                        for (int i6 = 0; i6 < i5; i6++) {
                            ci7 ci7Var2 = (ci7) g4aVar.get(i6);
                            qg8 qg8VarO2 = ((gca) ci7Var2.Y.e).o1();
                            if (qg8VarO2 != null) {
                                if (qg8VarO2.G) {
                                    if (p3aVar == null) {
                                        p3aVar = new p3a();
                                    }
                                    p3aVar.b(ci7Var2);
                                }
                                qg8VarO2.G = a27Var.G;
                            }
                        }
                        a27Var.L0().d();
                        g4a g4aVar2 = (g4a) ci7Var.o();
                        int i7 = g4aVar2.q.u;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                h4a h4aVarA3 = ci7Var.A();
                                Object[] objArr3 = h4aVarA3.q;
                                int i9 = h4aVarA3.u;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ug8 ug8Var4 = ((ci7) objArr3[i10]).Z.q;
                                    ug8Var4.getClass();
                                    int i11 = ug8Var4.z;
                                    int i12 = ug8Var4.A;
                                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                        ug8Var4.B0(true);
                                    }
                                }
                                h4a h4aVarA4 = ci7Var.A();
                                Object[] objArr4 = h4aVarA4.q;
                                int i13 = h4aVarA4.u;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    ug8 ug8Var5 = ((ci7) objArr4[i14]).Z.q;
                                    ug8Var5.getClass();
                                    di7 di7Var = ug8Var5.K;
                                    di7Var.e = di7Var.d;
                                }
                                return woiVar;
                            }
                            ci7 ci7Var3 = (ci7) g4aVar2.get(i8);
                            boolean z = p3aVar != null && p3aVar.f(ci7Var3);
                            qg8 qg8VarO3 = ((gca) ci7Var3.Y.e).o1();
                            if (qg8VarO3 != null) {
                                qg8VarO3.G = z;
                            }
                            i8++;
                        }
                        break;
                    case 1:
                        qg8 qg8VarO4 = ug8Var.x.a().o1();
                        qg8VarO4.getClass();
                        qg8VarO4.I(ug8Var.R);
                        return woiVar;
                    default:
                        gi7 gi7Var3 = ug8Var.x;
                        if (rn3.E(gi7Var3.a) || gi7Var3.c) {
                            gca gcaVar = gi7Var3.a().Q;
                            if (gcaVar != null) {
                                placementScope = gcaVar.H;
                            }
                        } else {
                            gca gcaVar2 = gi7Var3.a().Q;
                            if (gcaVar2 != null && (qg8VarO1 = gcaVar2.o1()) != null) {
                                placementScope = qg8VarO1.H;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((gt) fi7.a(gi7Var3.a)).getPlacementScope();
                        }
                        qg8 qg8VarO5 = gi7Var3.a().o1();
                        qg8VarO5.getClass();
                        kib.k(placementScope, qg8VarO5, ug8Var.G);
                        return woiVar;
                }
            }
        };
        final byte b3 = 2;
        this.T = new et5(this) { // from class: sg8
            public final /* synthetic */ ug8 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                qg8 qg8VarO1;
                byte b4 = b3;
                woi woiVar = woi.a;
                p3a p3aVar = null;
                placementScope = null;
                placementScope = null;
                kib placementScope = null;
                ug8 ug8Var = this.t;
                switch (b4) {
                    case 0:
                        gi7 gi7Var2 = ug8Var.x;
                        gi7Var2.h = 0;
                        ci7 ci7Var = gi7Var2.a;
                        h4a h4aVarA = ci7Var.A();
                        Object[] objArr = h4aVarA.q;
                        int i = h4aVarA.u;
                        for (int i2 = 0; i2 < i; i2++) {
                            ug8 ug8Var2 = ((ci7) objArr[i2]).Z.q;
                            ug8Var2.getClass();
                            ug8Var2.z = ug8Var2.A;
                            ug8Var2.A = Integer.MAX_VALUE;
                            if (ug8Var2.B == ai7.t) {
                                ug8Var2.B = ai7.u;
                            }
                        }
                        h4a h4aVarA2 = ci7Var.A();
                        Object[] objArr2 = h4aVarA2.q;
                        int i3 = h4aVarA2.u;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ug8 ug8Var3 = ((ci7) objArr2[i4]).Z.q;
                            ug8Var3.getClass();
                            ug8Var3.K.d = false;
                        }
                        a27 a27Var = ug8Var.k().x0;
                        if (a27Var == null) {
                            ds.r("Expected lookahead delegate");
                            return null;
                        }
                        g4a g4aVar = (g4a) ci7Var.o();
                        int i5 = g4aVar.q.u;
                        for (int i6 = 0; i6 < i5; i6++) {
                            ci7 ci7Var2 = (ci7) g4aVar.get(i6);
                            qg8 qg8VarO2 = ((gca) ci7Var2.Y.e).o1();
                            if (qg8VarO2 != null) {
                                if (qg8VarO2.G) {
                                    if (p3aVar == null) {
                                        p3aVar = new p3a();
                                    }
                                    p3aVar.b(ci7Var2);
                                }
                                qg8VarO2.G = a27Var.G;
                            }
                        }
                        a27Var.L0().d();
                        g4a g4aVar2 = (g4a) ci7Var.o();
                        int i7 = g4aVar2.q.u;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                h4a h4aVarA3 = ci7Var.A();
                                Object[] objArr3 = h4aVarA3.q;
                                int i9 = h4aVarA3.u;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ug8 ug8Var4 = ((ci7) objArr3[i10]).Z.q;
                                    ug8Var4.getClass();
                                    int i11 = ug8Var4.z;
                                    int i12 = ug8Var4.A;
                                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                        ug8Var4.B0(true);
                                    }
                                }
                                h4a h4aVarA4 = ci7Var.A();
                                Object[] objArr4 = h4aVarA4.q;
                                int i13 = h4aVarA4.u;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    ug8 ug8Var5 = ((ci7) objArr4[i14]).Z.q;
                                    ug8Var5.getClass();
                                    di7 di7Var = ug8Var5.K;
                                    di7Var.e = di7Var.d;
                                }
                                return woiVar;
                            }
                            ci7 ci7Var3 = (ci7) g4aVar2.get(i8);
                            boolean z = p3aVar != null && p3aVar.f(ci7Var3);
                            qg8 qg8VarO3 = ((gca) ci7Var3.Y.e).o1();
                            if (qg8VarO3 != null) {
                                qg8VarO3.G = z;
                            }
                            i8++;
                        }
                        break;
                    case 1:
                        qg8 qg8VarO4 = ug8Var.x.a().o1();
                        qg8VarO4.getClass();
                        qg8VarO4.I(ug8Var.R);
                        return woiVar;
                    default:
                        gi7 gi7Var3 = ug8Var.x;
                        if (rn3.E(gi7Var3.a) || gi7Var3.c) {
                            gca gcaVar = gi7Var3.a().Q;
                            if (gcaVar != null) {
                                placementScope = gcaVar.H;
                            }
                        } else {
                            gca gcaVar2 = gi7Var3.a().Q;
                            if (gcaVar2 != null && (qg8VarO1 = gcaVar2.o1()) != null) {
                                placementScope = qg8VarO1.H;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((gt) fi7.a(gi7Var3.a)).getPlacementScope();
                        }
                        qg8 qg8VarO5 = gi7Var3.a().o1();
                        qg8VarO5.getClass();
                        kib.k(placementScope, qg8VarO5, ug8Var.G);
                        return woiVar;
                }
            }
        };
    }

    public final boolean A0() {
        gi7 gi7Var = this.x;
        return rn3.E(gi7Var.a) || gi7Var.c;
    }

    public final void B0(boolean z) {
        if (z) {
            if (A0()) {
                return;
            }
        } else if (!A0()) {
            return;
        }
        this.J = tg8.u;
        h4a h4aVarA = this.x.a.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ug8 ug8Var = ((ci7) objArr[i2]).Z.q;
            ug8Var.getClass();
            ug8Var.B0(true);
        }
    }

    @Override // defpackage.sa9
    public final int D(int i) {
        G0();
        qg8 qg8VarO1 = this.x.a().o1();
        qg8VarO1.getClass();
        return qg8VarO1.D(i);
    }

    public final void D0() {
        tg8 tg8Var = this.J;
        gi7 gi7Var = this.x;
        boolean z = gi7Var.c;
        ci7 ci7Var = gi7Var.a;
        tg8 tg8Var2 = tg8.q;
        if (z) {
            this.J = tg8.t;
        } else {
            this.J = tg8Var2;
        }
        if (tg8Var != tg8Var2 && gi7Var.e) {
            ci7.X(ci7Var, true, 6);
        }
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var2 = (ci7) objArr[i2];
            ug8 ug8Var = ci7Var2.Z.q;
            if (ug8Var == null) {
                ds.i("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (ug8Var.A != Integer.MAX_VALUE) {
                ug8Var.D0();
                ci7.a0(ci7Var2);
            }
        }
    }

    public final void F0() {
        gi7 gi7Var = this.x;
        if (gi7Var.o > 0) {
            h4a h4aVarA = gi7Var.a.A();
            Object[] objArr = h4aVarA.q;
            int i = h4aVarA.u;
            for (int i2 = 0; i2 < i; i2++) {
                ci7 ci7Var = (ci7) objArr[i2];
                gi7 gi7Var2 = ci7Var.Z;
                if ((gi7Var2.m || gi7Var2.n) && !gi7Var2.f) {
                    ci7Var.W(false);
                }
                ug8 ug8Var = gi7Var2.q;
                if (ug8Var != null) {
                    ug8Var.F0();
                }
            }
        }
    }

    public final void G0() {
        ai7 ai7Var;
        gi7 gi7Var = this.x;
        ci7.X(gi7Var.a, false, 7);
        ci7 ci7Var = gi7Var.a;
        ci7 ci7VarV = ci7Var.v();
        if (ci7VarV == null || ci7Var.V != ai7.u) {
            return;
        }
        int iOrdinal = ci7VarV.Z.d.ordinal();
        if (iOrdinal != 0) {
            ai7Var = iOrdinal != 2 ? ci7VarV.V : ai7.t;
        } else {
            ai7Var = ai7.q;
        }
        ci7Var.V = ai7Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // defpackage.sa9
    public final lib I(long j) {
        ai7 ai7Var;
        gi7 gi7Var = this.x;
        ci7 ci7Var = gi7Var.a;
        ci7 ci7Var2 = gi7Var.a;
        ci7 ci7VarV = ci7Var.v();
        if ((ci7VarV != null ? ci7VarV.Z.d : null) == yh7.t) {
            gi7Var.b = false;
        } else {
            ci7 ci7VarV2 = ci7Var2.v();
            if ((ci7VarV2 != null ? ci7VarV2.Z.d : null) == yh7.v) {
                gi7Var.b = false;
            }
        }
        ci7 ci7VarV3 = ci7Var2.v();
        ai7 ai7Var2 = ai7.u;
        if (ci7VarV3 != null) {
            gi7 gi7Var2 = ci7VarV3.Z;
            if (this.B != ai7Var2 && !ci7Var2.X) {
                j17.c("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = gi7Var2.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                ai7Var = ai7.q;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    w46.p("Measurable could be only measured from the parent's measure or layout block. Parents state is ", gi7Var2.d);
                    return null;
                }
                ai7Var = ai7.t;
            }
            this.B = ai7Var;
        } else {
            this.B = ai7Var2;
        }
        if (ci7Var2.V == ai7Var2) {
            ci7Var2.e();
        }
        K0(j);
        return this;
    }

    public final void I0() {
        yh7 yh7Var;
        this.U = true;
        gi7 gi7Var = this.x;
        ci7 ci7VarV = gi7Var.a.v();
        tg8 tg8Var = this.J;
        if ((tg8Var != tg8.q && !gi7Var.c) || (tg8Var != tg8.t && gi7Var.c)) {
            D0();
            if (this.y && ci7VarV != null) {
                ci7VarV.W(false);
            }
        }
        if (ci7VarV != null) {
            gi7 gi7Var2 = ci7VarV.Z;
            if (!this.y && ((yh7Var = gi7Var2.d) == yh7.u || yh7Var == yh7.v)) {
                if (this.A != Integer.MAX_VALUE) {
                    j17.c("Place was called on a node which was placed already");
                }
                int i = gi7Var2.h;
                this.A = i;
                gi7Var2.h = i + 1;
            }
        } else {
            this.A = 0;
        }
        R();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a A[Catch: all -> 0x0089, TryCatch #0 {all -> 0x0089, blocks: (B:3:0x0007, B:5:0x000d, B:7:0x0013, B:9:0x0018, B:10:0x001a, B:12:0x001e, B:13:0x0023, B:15:0x0032, B:17:0x0036, B:20:0x003c, B:19:0x003a, B:21:0x003f, B:23:0x0049, B:27:0x0052, B:29:0x0080, B:28:0x006a), top: B:34:0x0007 }] */
    public final void J0(long j, gt5 gt5Var, j56 j56Var) throws Throwable {
        gi7 gi7Var = this.x;
        ci7 ci7Var = gi7Var.a;
        ci7 ci7Var2 = gi7Var.a;
        try {
            ci7 ci7VarV = ci7Var.v();
            yh7 yh7Var = ci7VarV != null ? ci7VarV.Z.d : null;
            yh7 yh7Var2 = yh7.v;
            if (yh7Var == yh7Var2) {
                gi7Var.c = false;
            }
            if (ci7Var2.j0) {
                j17.a("place is called on a deactivated node");
            }
            gi7Var.d = yh7Var2;
            this.D = true;
            this.U = false;
            if (!r47.b(j, this.G)) {
                if (gi7Var.n || gi7Var.m) {
                    gi7Var.f = true;
                }
                F0();
            }
            t0b t0bVarA = fi7.a(ci7Var2);
            this.G = j;
            if (gi7Var.f) {
                gi7Var.h(false);
                this.K.g = false;
                v0b snapshotObserver = ((gt) t0bVarA).getSnapshotObserver();
                snapshotObserver.a.d(ci7Var2, snapshotObserver.g, this.T);
            } else {
                if (this.J != tg8.u) {
                    qg8 qg8VarO1 = gi7Var.a().o1();
                    qg8VarO1.getClass();
                    qg8VarO1.h1(r47.d(j, qg8VarO1.w));
                    I0();
                } else {
                    gi7Var.h(false);
                    this.K.g = false;
                    v0b snapshotObserver2 = ((gt) t0bVarA).getSnapshotObserver();
                    snapshotObserver2.a.d(ci7Var2, snapshotObserver2.g, this.T);
                }
            }
            this.H = gt5Var;
            this.I = j56Var;
            gi7Var.d = yh7.w;
        } catch (Throwable th) {
            ci7Var.c0(th);
            throw null;
        }
    }

    public final boolean K0(long j) {
        gi7 gi7Var = this.x;
        ci7 ci7Var = gi7Var.a;
        ci7 ci7Var2 = gi7Var.a;
        try {
            if (ci7Var.j0) {
                j17.a("measure is called on a deactivated node");
            }
            ci7 ci7VarV = ci7Var2.v();
            ci7Var2.X = ci7Var2.X || (ci7VarV != null && ci7VarV.X);
            if (!ci7Var2.Z.e) {
                g63 g63Var = this.F;
                if (g63Var == null ? false : g63.b(g63Var.a, j)) {
                    gt gtVar = ci7Var2.G;
                    if (gtVar != null) {
                        gtVar.i(ci7Var2, true);
                    }
                    ci7Var2.b0();
                    return false;
                }
            }
            this.F = new g63(j);
            w0(j);
            this.K.f = false;
            h4a h4aVarA = ci7Var2.A();
            Object[] objArr = h4aVarA.q;
            int i = h4aVarA.u;
            for (int i2 = 0; i2 < i; i2++) {
                ug8 ug8Var = ((ci7) objArr[i2]).Z.q;
                ug8Var.getClass();
                ug8Var.K.c = false;
            }
            long j2 = this.E ? this.u : -9223372034707292160L;
            this.E = true;
            qg8 qg8VarO1 = gi7Var.a().o1();
            if (qg8VarO1 == null) {
                j17.c("Lookahead result from lookaheadRemeasure cannot be null");
            }
            gi7Var.c(j);
            s0((((long) qg8VarO1.q) << 32) | (((long) qg8VarO1.t) & 4294967295L));
            return (((int) (j2 >> 32)) == qg8VarO1.q && ((int) (j2 & 4294967295L)) == qg8VarO1.t) ? false : true;
        } catch (Throwable th) {
            ci7Var.c0(th);
            throw null;
        }
    }

    @Override // defpackage.an
    public final void M(j0 j0Var) {
        h4a h4aVarA = this.x.a.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ug8 ug8Var = ((ci7) objArr[i2]).Z.q;
            ug8Var.getClass();
            j0Var.j(ug8Var);
        }
    }

    @Override // defpackage.lib, defpackage.sa9
    public final Object O() {
        return this.Q;
    }

    @Override // defpackage.ft9
    public final void Q(boolean z) {
        qg8 qg8VarO1;
        gi7 gi7Var = this.x;
        qg8 qg8VarO2 = gi7Var.a().o1();
        if (Boolean.valueOf(z).equals(qg8VarO2 != null ? Boolean.valueOf(qg8VarO2.D) : null) || (qg8VarO1 = gi7Var.a().o1()) == null) {
            return;
        }
        qg8VarO1.D = z;
    }

    @Override // defpackage.an
    public final void R() {
        this.N = true;
        di7 di7Var = this.K;
        di7Var.h();
        gi7 gi7Var = this.x;
        boolean z = gi7Var.f;
        ci7 ci7Var = gi7Var.a;
        if (z) {
            h4a h4aVarA = ci7Var.A();
            Object[] objArr = h4aVarA.q;
            int i = h4aVarA.u;
            for (int i2 = 0; i2 < i; i2++) {
                ci7 ci7Var2 = (ci7) objArr[i2];
                gi7 gi7Var2 = ci7Var2.Z;
                if (gi7Var2.e && ci7Var2.t() == ai7.q) {
                    ug8 ug8Var = gi7Var2.q;
                    ug8Var.getClass();
                    ug8 ug8Var2 = gi7Var2.q;
                    g63 g63Var = ug8Var2 != null ? ug8Var2.F : null;
                    g63Var.getClass();
                    if (ug8Var.K0(g63Var.a)) {
                        ci7.X(ci7Var, false, 7);
                    }
                }
            }
        }
        a27 a27Var = k().x0;
        a27Var.getClass();
        if (gi7Var.g || (!this.C && !a27Var.G && gi7Var.f)) {
            gi7Var.f = false;
            yh7 yh7Var = gi7Var.d;
            gi7Var.d = yh7.v;
            gi7Var.i(false);
            v0b snapshotObserver = ((gt) fi7.a(ci7Var)).getSnapshotObserver();
            snapshotObserver.a.d(ci7Var, snapshotObserver.h, this.O);
            gi7Var.d = yh7Var;
            if (gi7Var.m && a27Var.G) {
                requestLayout();
            }
            gi7Var.g = false;
        }
        if (di7Var.d) {
            di7Var.e = true;
        }
        if (di7Var.b && di7Var.e()) {
            di7Var.g();
        }
        this.N = false;
    }

    @Override // defpackage.an
    public final di7 c() {
        return this.K;
    }

    @Override // defpackage.sa9
    public final int d(int i) {
        G0();
        qg8 qg8VarO1 = this.x.a().o1();
        qg8VarO1.getClass();
        return qg8VarO1.d(i);
    }

    @Override // defpackage.an
    public final void d0() {
        ci7.X(this.x.a, false, 7);
    }

    @Override // defpackage.sa9
    public final int e0(int i) {
        G0();
        qg8 qg8VarO1 = this.x.a().o1();
        qg8VarO1.getClass();
        return qg8VarO1.e0(i);
    }

    @Override // defpackage.lib
    public final int f0(vm vmVar) {
        gi7 gi7Var = this.x;
        ci7 ci7VarV = gi7Var.a.v();
        yh7 yh7Var = ci7VarV != null ? ci7VarV.Z.d : null;
        yh7 yh7Var2 = yh7.t;
        di7 di7Var = this.K;
        if (yh7Var == yh7Var2) {
            di7Var.c = true;
        } else {
            ci7 ci7VarV2 = gi7Var.a.v();
            if ((ci7VarV2 != null ? ci7VarV2.Z.d : null) == yh7.v) {
                di7Var.d = true;
            }
        }
        this.C = true;
        qg8 qg8VarO1 = gi7Var.a().o1();
        qg8VarO1.getClass();
        int iF0 = qg8VarO1.f0(vmVar);
        this.C = false;
        return iF0;
    }

    @Override // defpackage.an
    public final void g(boolean z) {
        a27 a27Var = k().x0;
        if (a27Var != null) {
            a27Var.G = z;
        }
    }

    @Override // defpackage.lib
    public final int g0() {
        qg8 qg8VarO1 = this.x.a().o1();
        qg8VarO1.getClass();
        return qg8VarO1.g0();
    }

    @Override // defpackage.an
    public final boolean h() {
        a27 a27Var = k().x0;
        return a27Var != null && a27Var.G;
    }

    @Override // defpackage.lib
    public final int i0() {
        qg8 qg8VarO1 = this.x.a().o1();
        qg8VarO1.getClass();
        return qg8VarO1.i0();
    }

    @Override // defpackage.an
    public final b27 k() {
        return (b27) this.x.a.Y.d;
    }

    @Override // defpackage.an
    public final an p() {
        gi7 gi7Var;
        ci7 ci7VarV = this.x.a.v();
        if (ci7VarV == null || (gi7Var = ci7VarV.Z) == null) {
            return null;
        }
        return gi7Var.q;
    }

    @Override // defpackage.lib
    public final void p0(long j, float f, gt5 gt5Var) throws Throwable {
        J0(j, gt5Var, null);
    }

    @Override // defpackage.lib
    public final void q0(long j, float f, j56 j56Var) throws Throwable {
        J0(j, null, j56Var);
    }

    @Override // defpackage.an
    public final void requestLayout() {
        this.x.a.W(false);
    }

    @Override // defpackage.sa9
    public final int u(int i) {
        G0();
        qg8 qg8VarO1 = this.x.a().o1();
        qg8VarO1.getClass();
        return qg8VarO1.u(i);
    }

    @Override // defpackage.an
    public final int v() {
        return this.A;
    }
}
