package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class va9 extends lib implements sa9, an, ft9 {
    public boolean B;
    public boolean C;
    public boolean E;
    public gt5 G;
    public j56 H;
    public float I;
    public Object K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean T;
    public final ua9 V;
    public final ua9 W;
    public float X;
    public boolean Y;
    public gt5 Z;
    public j56 a0;
    public float c0;
    public final ua9 d0;
    public boolean e0;
    public final gi7 x;
    public boolean y;
    public int z = Integer.MAX_VALUE;
    public int A = Integer.MAX_VALUE;
    public ai7 D = ai7.u;
    public long F = 0;
    public boolean J = true;
    public final di7 Q = new di7(this, (byte) 0);
    public final h4a R = new h4a(0, new va9[16]);
    public boolean S = true;
    public long U = h63.b(0, 0, 0, 0, 15);
    public long b0 = 0;

    /* JADX WARN: Type inference failed for: r2v3, types: [ua9] */
    /* JADX WARN: Type inference failed for: r2v4, types: [ua9] */
    /* JADX WARN: Type inference failed for: r7v4, types: [ua9] */
    public va9(gi7 gi7Var) {
        this.x = gi7Var;
        final byte b = 1;
        final byte b2 = 0;
        this.V = new et5(this) { // from class: ua9
            public final /* synthetic */ va9 t;

            {
                this.t = this;
            }

            /* JADX WARN: Code duplicated, block: B:43:0x0125  */
            @Override // defpackage.et5
            public final Object b() {
                boolean z;
                byte b3 = b2;
                p3a p3aVar = null;
                woi woiVar = woi.a;
                va9 va9Var = this.t;
                switch (b3) {
                    case 0:
                        va9Var.x.a().I(va9Var.U);
                        break;
                    case 1:
                        gi7 gi7Var2 = va9Var.x;
                        gi7Var2.i = 0;
                        ci7 ci7Var = gi7Var2.a;
                        h4a h4aVarA = ci7Var.A();
                        Object[] objArr = h4aVarA.q;
                        int i = h4aVarA.u;
                        for (int i2 = 0; i2 < i; i2++) {
                            va9 va9Var2 = ((ci7) objArr[i2]).Z.p;
                            va9Var2.z = va9Var2.A;
                            va9Var2.A = Integer.MAX_VALUE;
                            va9Var2.M = false;
                            if (va9Var2.D == ai7.t) {
                                va9Var2.D = ai7.u;
                            }
                        }
                        h4a h4aVarA2 = ci7Var.A();
                        Object[] objArr2 = h4aVarA2.q;
                        int i3 = h4aVarA2.u;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((ci7) objArr2[i4]).Z.p.Q.d = false;
                        }
                        if (va9Var.k().G) {
                            g4a g4aVar = (g4a) ci7Var.o();
                            int i5 = g4aVar.q.u;
                            for (int i6 = 0; i6 < i5; i6++) {
                                ci7 ci7Var2 = (ci7) g4aVar.get(i6);
                                if (((gca) ci7Var2.Y.e).G) {
                                    if (p3aVar == null) {
                                        p3aVar = new p3a();
                                    }
                                    p3aVar.b(ci7Var2);
                                }
                                ((gca) ci7Var2.Y.e).G = va9Var.k().G;
                            }
                        }
                        va9Var.k().L0().d();
                        if (va9Var.k().G) {
                            g4a g4aVar2 = (g4a) ci7Var.o();
                            int i7 = g4aVar2.q.u;
                            for (int i8 = 0; i8 < i7; i8++) {
                                ci7 ci7Var3 = (ci7) g4aVar2.get(i8);
                                if (p3aVar != null) {
                                    z = true;
                                    if (!p3aVar.f(ci7Var3)) {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                                ((gca) ci7Var3.Y.e).G = z;
                            }
                        }
                        h4a h4aVarA3 = ci7Var.A();
                        Object[] objArr3 = h4aVarA3.q;
                        int i9 = h4aVarA3.u;
                        for (int i10 = 0; i10 < i9; i10++) {
                            ci7 ci7Var4 = (ci7) objArr3[i10];
                            gi7 gi7Var3 = ci7Var4.Z;
                            if (gi7Var3.p.z != ci7Var4.w()) {
                                ci7Var.Q();
                                ci7Var.D();
                                if (ci7Var4.w() == Integer.MAX_VALUE) {
                                    if (gi7Var3.c || rn3.E(ci7Var4)) {
                                        ug8 ug8Var = gi7Var3.q;
                                        ug8Var.getClass();
                                        ug8Var.B0(false);
                                    }
                                    gi7Var3.p.D0();
                                }
                            }
                        }
                        h4a h4aVarA4 = ci7Var.A();
                        Object[] objArr4 = h4aVarA4.q;
                        int i11 = h4aVarA4.u;
                        for (int i12 = 0; i12 < i11; i12++) {
                            di7 di7Var = ((ci7) objArr4[i12]).Z.p.Q;
                            di7Var.e = di7Var.d;
                        }
                        break;
                    default:
                        gi7 gi7Var4 = va9Var.x;
                        gca gcaVar = gi7Var4.a().Q;
                        kib placementScope = gcaVar != null ? gcaVar.H : ((gt) fi7.a(gi7Var4.a)).getPlacementScope();
                        gt5 gt5Var = va9Var.Z;
                        j56 j56Var = va9Var.a0;
                        if (j56Var != null) {
                            gca gcaVarA = gi7Var4.a();
                            long j = va9Var.b0;
                            float f = va9Var.c0;
                            placementScope.f(gcaVarA);
                            gcaVarA.q0(r47.d(j, gcaVarA.w), f, j56Var);
                        } else if (gt5Var == null) {
                            gca gcaVarA2 = gi7Var4.a();
                            long j2 = va9Var.b0;
                            float f2 = va9Var.c0;
                            placementScope.f(gcaVarA2);
                            gcaVarA2.p0(r47.d(j2, gcaVarA2.w), f2, null);
                        } else {
                            gca gcaVarA3 = gi7Var4.a();
                            long j3 = va9Var.b0;
                            float f3 = va9Var.c0;
                            placementScope.f(gcaVarA3);
                            gcaVarA3.p0(r47.d(j3, gcaVarA3.w), f3, gt5Var);
                        }
                        break;
                }
                return woiVar;
            }
        };
        this.W = new et5(this) { // from class: ua9
            public final /* synthetic */ va9 t;

            {
                this.t = this;
            }

            /* JADX WARN: Code duplicated, block: B:43:0x0125  */
            @Override // defpackage.et5
            public final Object b() {
                boolean z;
                byte b3 = b;
                p3a p3aVar = null;
                woi woiVar = woi.a;
                va9 va9Var = this.t;
                switch (b3) {
                    case 0:
                        va9Var.x.a().I(va9Var.U);
                        break;
                    case 1:
                        gi7 gi7Var2 = va9Var.x;
                        gi7Var2.i = 0;
                        ci7 ci7Var = gi7Var2.a;
                        h4a h4aVarA = ci7Var.A();
                        Object[] objArr = h4aVarA.q;
                        int i = h4aVarA.u;
                        for (int i2 = 0; i2 < i; i2++) {
                            va9 va9Var2 = ((ci7) objArr[i2]).Z.p;
                            va9Var2.z = va9Var2.A;
                            va9Var2.A = Integer.MAX_VALUE;
                            va9Var2.M = false;
                            if (va9Var2.D == ai7.t) {
                                va9Var2.D = ai7.u;
                            }
                        }
                        h4a h4aVarA2 = ci7Var.A();
                        Object[] objArr2 = h4aVarA2.q;
                        int i3 = h4aVarA2.u;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((ci7) objArr2[i4]).Z.p.Q.d = false;
                        }
                        if (va9Var.k().G) {
                            g4a g4aVar = (g4a) ci7Var.o();
                            int i5 = g4aVar.q.u;
                            for (int i6 = 0; i6 < i5; i6++) {
                                ci7 ci7Var2 = (ci7) g4aVar.get(i6);
                                if (((gca) ci7Var2.Y.e).G) {
                                    if (p3aVar == null) {
                                        p3aVar = new p3a();
                                    }
                                    p3aVar.b(ci7Var2);
                                }
                                ((gca) ci7Var2.Y.e).G = va9Var.k().G;
                            }
                        }
                        va9Var.k().L0().d();
                        if (va9Var.k().G) {
                            g4a g4aVar2 = (g4a) ci7Var.o();
                            int i7 = g4aVar2.q.u;
                            for (int i8 = 0; i8 < i7; i8++) {
                                ci7 ci7Var3 = (ci7) g4aVar2.get(i8);
                                if (p3aVar != null) {
                                    z = true;
                                    if (!p3aVar.f(ci7Var3)) {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                                ((gca) ci7Var3.Y.e).G = z;
                            }
                        }
                        h4a h4aVarA3 = ci7Var.A();
                        Object[] objArr3 = h4aVarA3.q;
                        int i9 = h4aVarA3.u;
                        for (int i10 = 0; i10 < i9; i10++) {
                            ci7 ci7Var4 = (ci7) objArr3[i10];
                            gi7 gi7Var3 = ci7Var4.Z;
                            if (gi7Var3.p.z != ci7Var4.w()) {
                                ci7Var.Q();
                                ci7Var.D();
                                if (ci7Var4.w() == Integer.MAX_VALUE) {
                                    if (gi7Var3.c || rn3.E(ci7Var4)) {
                                        ug8 ug8Var = gi7Var3.q;
                                        ug8Var.getClass();
                                        ug8Var.B0(false);
                                    }
                                    gi7Var3.p.D0();
                                }
                            }
                        }
                        h4a h4aVarA4 = ci7Var.A();
                        Object[] objArr4 = h4aVarA4.q;
                        int i11 = h4aVarA4.u;
                        for (int i12 = 0; i12 < i11; i12++) {
                            di7 di7Var = ((ci7) objArr4[i12]).Z.p.Q;
                            di7Var.e = di7Var.d;
                        }
                        break;
                    default:
                        gi7 gi7Var4 = va9Var.x;
                        gca gcaVar = gi7Var4.a().Q;
                        kib placementScope = gcaVar != null ? gcaVar.H : ((gt) fi7.a(gi7Var4.a)).getPlacementScope();
                        gt5 gt5Var = va9Var.Z;
                        j56 j56Var = va9Var.a0;
                        if (j56Var != null) {
                            gca gcaVarA = gi7Var4.a();
                            long j = va9Var.b0;
                            float f = va9Var.c0;
                            placementScope.f(gcaVarA);
                            gcaVarA.q0(r47.d(j, gcaVarA.w), f, j56Var);
                        } else if (gt5Var == null) {
                            gca gcaVarA2 = gi7Var4.a();
                            long j2 = va9Var.b0;
                            float f2 = va9Var.c0;
                            placementScope.f(gcaVarA2);
                            gcaVarA2.p0(r47.d(j2, gcaVarA2.w), f2, null);
                        } else {
                            gca gcaVarA3 = gi7Var4.a();
                            long j3 = va9Var.b0;
                            float f3 = va9Var.c0;
                            placementScope.f(gcaVarA3);
                            gcaVarA3.p0(r47.d(j3, gcaVarA3.w), f3, gt5Var);
                        }
                        break;
                }
                return woiVar;
            }
        };
        final byte b3 = 2;
        this.d0 = new et5(this) { // from class: ua9
            public final /* synthetic */ va9 t;

            {
                this.t = this;
            }

            /* JADX WARN: Code duplicated, block: B:43:0x0125  */
            @Override // defpackage.et5
            public final Object b() {
                boolean z;
                byte b4 = b3;
                p3a p3aVar = null;
                woi woiVar = woi.a;
                va9 va9Var = this.t;
                switch (b4) {
                    case 0:
                        va9Var.x.a().I(va9Var.U);
                        break;
                    case 1:
                        gi7 gi7Var2 = va9Var.x;
                        gi7Var2.i = 0;
                        ci7 ci7Var = gi7Var2.a;
                        h4a h4aVarA = ci7Var.A();
                        Object[] objArr = h4aVarA.q;
                        int i = h4aVarA.u;
                        for (int i2 = 0; i2 < i; i2++) {
                            va9 va9Var2 = ((ci7) objArr[i2]).Z.p;
                            va9Var2.z = va9Var2.A;
                            va9Var2.A = Integer.MAX_VALUE;
                            va9Var2.M = false;
                            if (va9Var2.D == ai7.t) {
                                va9Var2.D = ai7.u;
                            }
                        }
                        h4a h4aVarA2 = ci7Var.A();
                        Object[] objArr2 = h4aVarA2.q;
                        int i3 = h4aVarA2.u;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((ci7) objArr2[i4]).Z.p.Q.d = false;
                        }
                        if (va9Var.k().G) {
                            g4a g4aVar = (g4a) ci7Var.o();
                            int i5 = g4aVar.q.u;
                            for (int i6 = 0; i6 < i5; i6++) {
                                ci7 ci7Var2 = (ci7) g4aVar.get(i6);
                                if (((gca) ci7Var2.Y.e).G) {
                                    if (p3aVar == null) {
                                        p3aVar = new p3a();
                                    }
                                    p3aVar.b(ci7Var2);
                                }
                                ((gca) ci7Var2.Y.e).G = va9Var.k().G;
                            }
                        }
                        va9Var.k().L0().d();
                        if (va9Var.k().G) {
                            g4a g4aVar2 = (g4a) ci7Var.o();
                            int i7 = g4aVar2.q.u;
                            for (int i8 = 0; i8 < i7; i8++) {
                                ci7 ci7Var3 = (ci7) g4aVar2.get(i8);
                                if (p3aVar != null) {
                                    z = true;
                                    if (!p3aVar.f(ci7Var3)) {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                                ((gca) ci7Var3.Y.e).G = z;
                            }
                        }
                        h4a h4aVarA3 = ci7Var.A();
                        Object[] objArr3 = h4aVarA3.q;
                        int i9 = h4aVarA3.u;
                        for (int i10 = 0; i10 < i9; i10++) {
                            ci7 ci7Var4 = (ci7) objArr3[i10];
                            gi7 gi7Var3 = ci7Var4.Z;
                            if (gi7Var3.p.z != ci7Var4.w()) {
                                ci7Var.Q();
                                ci7Var.D();
                                if (ci7Var4.w() == Integer.MAX_VALUE) {
                                    if (gi7Var3.c || rn3.E(ci7Var4)) {
                                        ug8 ug8Var = gi7Var3.q;
                                        ug8Var.getClass();
                                        ug8Var.B0(false);
                                    }
                                    gi7Var3.p.D0();
                                }
                            }
                        }
                        h4a h4aVarA4 = ci7Var.A();
                        Object[] objArr4 = h4aVarA4.q;
                        int i11 = h4aVarA4.u;
                        for (int i12 = 0; i12 < i11; i12++) {
                            di7 di7Var = ((ci7) objArr4[i12]).Z.p.Q;
                            di7Var.e = di7Var.d;
                        }
                        break;
                    default:
                        gi7 gi7Var4 = va9Var.x;
                        gca gcaVar = gi7Var4.a().Q;
                        kib placementScope = gcaVar != null ? gcaVar.H : ((gt) fi7.a(gi7Var4.a)).getPlacementScope();
                        gt5 gt5Var = va9Var.Z;
                        j56 j56Var = va9Var.a0;
                        if (j56Var != null) {
                            gca gcaVarA = gi7Var4.a();
                            long j = va9Var.b0;
                            float f = va9Var.c0;
                            placementScope.f(gcaVarA);
                            gcaVarA.q0(r47.d(j, gcaVarA.w), f, j56Var);
                        } else if (gt5Var == null) {
                            gca gcaVarA2 = gi7Var4.a();
                            long j2 = va9Var.b0;
                            float f2 = va9Var.c0;
                            placementScope.f(gcaVarA2);
                            gcaVarA2.p0(r47.d(j2, gcaVarA2.w), f2, null);
                        } else {
                            gca gcaVarA3 = gi7Var4.a();
                            long j3 = va9Var.b0;
                            float f3 = va9Var.c0;
                            placementScope.f(gcaVarA3);
                            gcaVarA3.p0(r47.d(j3, gcaVarA3.w), f3, gt5Var);
                        }
                        break;
                }
                return woiVar;
            }
        };
    }

    public final List A0() {
        gi7 gi7Var = this.x;
        gi7Var.a.j0();
        boolean z = this.S;
        h4a h4aVar = this.R;
        if (!z) {
            return h4aVar.h();
        }
        ci7 ci7Var = gi7Var.a;
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var2 = (ci7) objArr[i2];
            int i3 = h4aVar.u;
            va9 va9Var = ci7Var2.Z.p;
            if (i3 <= i2) {
                h4aVar.b(va9Var);
            } else {
                Object[] objArr2 = h4aVar.q;
                Object obj = objArr2[i2];
                objArr2[i2] = va9Var;
            }
        }
        h4aVar.o(((g4a) ci7Var.o()).q.u, h4aVar.u);
        this.S = false;
        return h4aVar.h();
    }

    public final void B0() {
        boolean z = this.L;
        this.L = true;
        gi7 gi7Var = this.x;
        ci7 ci7Var = gi7Var.a;
        aca acaVar = ci7Var.Y;
        if (!z) {
            ((b27) acaVar.d).C1();
            ((gt) fi7.a(ci7Var)).getRectManager().g(gi7Var.a);
            if (ci7Var.r()) {
                ci7.Z(ci7Var, true, 6);
            } else if (ci7Var.Z.e) {
                ci7.X(ci7Var, true, 6);
            }
        }
        gca gcaVar = ((b27) acaVar.d).P;
        for (gca gcaVar2 = (gca) acaVar.e; !e77.i(gcaVar2, gcaVar) && gcaVar2 != null; gcaVar2 = gcaVar2.P) {
            if (gcaVar2.m0) {
                gcaVar2.y1();
            }
        }
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var2 = (ci7) objArr[i2];
            if (ci7Var2.w() != Integer.MAX_VALUE) {
                ci7Var2.Z.p.B0();
                ci7.a0(ci7Var2);
            }
        }
    }

    @Override // defpackage.sa9
    public final int D(int i) {
        gi7 gi7Var = this.x;
        if (!rn3.E(gi7Var.a)) {
            F0();
            return gi7Var.a().D(i);
        }
        ug8 ug8Var = gi7Var.q;
        ug8Var.getClass();
        return ug8Var.D(i);
    }

    public final void D0() {
        if (this.L) {
            this.L = false;
            gi7 gi7Var = this.x;
            ci7 ci7Var = gi7Var.a;
            ci7 ci7Var2 = gi7Var.a;
            ((gt) fi7.a(ci7Var)).getRectManager().h(ci7Var2);
            aca acaVar = ci7Var2.Y;
            gca gcaVar = ((b27) acaVar.d).P;
            for (gca gcaVar2 = (gca) acaVar.e; !e77.i(gcaVar2, gcaVar) && gcaVar2 != null; gcaVar2 = gcaVar2.P) {
                gcaVar2.E1();
                gcaVar2.J1();
            }
            h4a h4aVarA = ci7Var2.A();
            Object[] objArr = h4aVarA.q;
            int i = h4aVarA.u;
            for (int i2 = 0; i2 < i; i2++) {
                ((ci7) objArr[i2]).Z.p.D0();
            }
        }
    }

    public final void F0() {
        ai7 ai7Var;
        gi7 gi7Var = this.x;
        ci7.Z(gi7Var.a, false, 7);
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

    public final void G0() {
        this.Y = true;
        gi7 gi7Var = this.x;
        ci7 ci7VarV = gi7Var.a.v();
        float f = k().a0;
        ci7 ci7Var = gi7Var.a;
        aca acaVar = ci7Var.Y;
        gca gcaVar = (gca) acaVar.e;
        b27 b27Var = (b27) acaVar.d;
        while (gcaVar != b27Var) {
            gcaVar.getClass();
            th7 th7Var = (th7) gcaVar;
            f += th7Var.a0;
            gcaVar = th7Var.P;
        }
        if (f != this.X) {
            this.X = f;
            if (ci7VarV != null) {
                ci7VarV.Q();
                ci7VarV.D();
            }
        }
        if (!k().G) {
            boolean z = this.L;
            if (!z || this.Q.d()) {
                B0();
            }
            if (z) {
                ((b27) ci7Var.Y.d).C1();
            } else {
                if (ci7VarV != null) {
                    ci7VarV.D();
                }
                if (this.y && ci7VarV != null) {
                    ci7VarV.Y(false);
                }
            }
        }
        if (ci7VarV != null) {
            gi7 gi7Var2 = ci7VarV.Z;
            if (!this.y && gi7Var2.d == yh7.u) {
                if (this.A != Integer.MAX_VALUE) {
                    j17.c("Place was called on a node which was placed already");
                }
                int i = gi7Var2.i;
                this.A = i;
                gi7Var2.i = i + 1;
            }
        } else {
            this.A = 0;
        }
        R();
    }

    @Override // defpackage.sa9
    public final lib I(long j) throws Throwable {
        ai7 ai7Var;
        gi7 gi7Var = this.x;
        ci7 ci7Var = gi7Var.a;
        ci7 ci7Var2 = gi7Var.a;
        ai7 ai7Var2 = ci7Var.V;
        ai7 ai7Var3 = ai7.u;
        if (ai7Var2 == ai7Var3) {
            ci7Var.e();
        }
        if (rn3.E(ci7Var2)) {
            ug8 ug8Var = gi7Var.q;
            ug8Var.getClass();
            ug8Var.B = ai7Var3;
            ug8Var.I(j);
        }
        ci7 ci7VarV = ci7Var2.v();
        if (ci7VarV != null) {
            gi7 gi7Var2 = ci7VarV.Z;
            if (this.D != ai7Var3 && !ci7Var2.X) {
                j17.c("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = gi7Var2.d.ordinal();
            if (iOrdinal == 0) {
                ai7Var = ai7.q;
            } else {
                if (iOrdinal != 2) {
                    w46.p("Measurable could be only measured from the parent's measure or layout block. Parents state is ", gi7Var2.d);
                    return null;
                }
                ai7Var = ai7.t;
            }
            this.D = ai7Var;
        } else {
            this.D = ai7Var3;
        }
        K0(j);
        return this;
    }

    public final void I0(long j, float f, gt5 gt5Var, j56 j56Var) {
        gi7 gi7Var = this.x;
        ci7 ci7Var = gi7Var.a;
        ci7 ci7Var2 = gi7Var.a;
        if (ci7Var.j0) {
            j17.a("place is called on a deactivated node");
        }
        gi7Var.d = yh7.u;
        this.F = j;
        this.I = f;
        this.G = gt5Var;
        this.H = j56Var;
        this.Y = false;
        t0b t0bVarA = fi7.a(ci7Var2);
        if (this.O || !this.L) {
            this.Q.g = false;
            gi7Var.f(false);
            this.Z = gt5Var;
            this.b0 = j;
            this.c0 = f;
            this.a0 = j56Var;
            v0b snapshotObserver = ((gt) t0bVarA).getSnapshotObserver();
            snapshotObserver.a.d(ci7Var2, snapshotObserver.f, this.d0);
        } else {
            gca gcaVarA = gi7Var.a();
            gcaVarA.H1(r47.d(j, gcaVarA.w), f, gt5Var, j56Var);
            G0();
        }
        gi7Var.d = yh7.w;
        if (gi7Var.a().G && (gi7Var.k || gi7Var.j)) {
            requestLayout();
        }
        this.C = true;
    }

    public final void J0(long j, float f, gt5 gt5Var, j56 j56Var) throws Throwable {
        gi7 gi7Var = this.x;
        ci7 ci7Var = gi7Var.a;
        ci7 ci7Var2 = gi7Var.a;
        try {
            this.M = true;
            if ((!r47.b(j, this.F) || gt5Var != this.G || this.e0) && (gi7Var.k || gi7Var.j || this.e0)) {
                this.O = true;
                this.e0 = false;
            }
            ug8 ug8Var = gi7Var.q;
            if (ug8Var != null) {
                gi7 gi7Var2 = ug8Var.x;
                if (ug8Var.J == tg8.u && !rn3.E(gi7Var2.a)) {
                    gi7Var2.c = true;
                }
            }
            ug8 ug8Var2 = gi7Var.q;
            if (ug8Var2 != null && ug8Var2.A0()) {
                gca gcaVar = gi7Var.a().Q;
                kib placementScope = gcaVar != null ? gcaVar.H : ((gt) fi7.a(ci7Var2)).getPlacementScope();
                ug8 ug8Var3 = gi7Var.q;
                ug8Var3.getClass();
                ci7 ci7VarV = ci7Var2.v();
                if (ci7VarV != null) {
                    ci7VarV.Z.h = 0;
                }
                ug8Var3.A = Integer.MAX_VALUE;
                placementScope.g(ug8Var3, (int) (j >> 32), (int) (4294967295L & j), 0.0f);
            }
            ug8 ug8Var4 = gi7Var.q;
            if (ug8Var4 != null && !ug8Var4.D) {
                j17.c("Error: Placement happened before lookahead.");
            }
            I0(j, f, gt5Var, j56Var);
        } catch (Throwable th) {
            ci7Var.c0(th);
            throw null;
        }
    }

    public final boolean K0(long j) throws Throwable {
        gi7 gi7Var = this.x;
        ci7 ci7Var = gi7Var.a;
        ci7 ci7Var2 = gi7Var.a;
        try {
            if (ci7Var.j0) {
                j17.a("measure is called on a deactivated node");
            }
            t0b t0bVarA = fi7.a(ci7Var2);
            ci7 ci7VarV = ci7Var2.v();
            boolean z = true;
            ci7Var2.X = ci7Var2.X || (ci7VarV != null && ci7VarV.X);
            if (!ci7Var2.r() && g63.b(this.v, j)) {
                ((gt) t0bVarA).i(ci7Var2, false);
                ci7Var2.b0();
                return false;
            }
            this.Q.f = false;
            h4a h4aVarA = ci7Var2.A();
            Object[] objArr = h4aVarA.q;
            int i = h4aVarA.u;
            for (int i2 = 0; i2 < i; i2++) {
                ((ci7) objArr[i2]).Z.p.Q.c = false;
            }
            this.B = true;
            long j2 = gi7Var.a().u;
            w0(j);
            yh7 yh7Var = gi7Var.d;
            yh7 yh7Var2 = yh7.w;
            if (yh7Var != yh7Var2) {
                j17.c("layout state is not idle before measure starts");
            }
            this.U = j;
            yh7 yh7Var3 = yh7.q;
            gi7Var.d = yh7Var3;
            this.N = false;
            v0b snapshotObserver = ((gt) fi7.a(ci7Var2)).getSnapshotObserver();
            snapshotObserver.a.d(ci7Var2, snapshotObserver.c, this.V);
            if (gi7Var.d == yh7Var3) {
                this.O = true;
                this.P = true;
                gi7Var.d = yh7Var2;
            }
            if (a57.b(gi7Var.a().u, j2) && gi7Var.a().q == this.q && gi7Var.a().t == this.t) {
                z = false;
            }
            s0((((long) gi7Var.a().q) << 32) | (((long) gi7Var.a().t) & 4294967295L));
            return z;
        } catch (Throwable th) {
            ci7Var.c0(th);
            throw null;
        }
    }

    public final void L0() {
        gi7 gi7Var = this.x;
        ci7 ci7Var = gi7Var.a;
        ci7 ci7Var2 = gi7Var.a;
        if (!ci7Var.K() || gi7Var.l <= 0) {
            return;
        }
        gi7 gi7Var2 = ci7Var2.Z;
        if ((gi7Var2.j || gi7Var2.k) && !gi7Var2.p.O) {
            ci7Var2.Y(false);
        }
        h4a h4aVarA = ci7Var2.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ((ci7) objArr[i2]).Z.p.L0();
        }
    }

    @Override // defpackage.an
    public final void M(j0 j0Var) {
        h4a h4aVarA = this.x.a.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            j0Var.j(((ci7) objArr[i2]).Z.p);
        }
    }

    @Override // defpackage.lib, defpackage.sa9
    public final Object O() {
        return this.K;
    }

    @Override // defpackage.ft9
    public final void Q(boolean z) {
        gi7 gi7Var = this.x;
        if (z != gi7Var.a().D) {
            gi7Var.a().D = z;
            this.e0 = true;
        }
    }

    @Override // defpackage.an
    public final void R() {
        this.T = true;
        di7 di7Var = this.Q;
        di7Var.h();
        boolean z = this.O;
        gi7 gi7Var = this.x;
        if (z) {
            h4a h4aVarA = gi7Var.a.A();
            Object[] objArr = h4aVarA.q;
            int i = h4aVarA.u;
            for (int i2 = 0; i2 < i; i2++) {
                ci7 ci7Var = (ci7) objArr[i2];
                if (ci7Var.r() && ci7Var.s() == ai7.q && ci7.S(ci7Var)) {
                    ci7.Z(gi7Var.a, false, 7);
                }
            }
        }
        if (this.P || (!this.E && !k().G && this.O)) {
            this.O = false;
            yh7 yh7Var = gi7Var.d;
            gi7Var.d = yh7.u;
            gi7Var.g(false);
            ci7 ci7Var2 = gi7Var.a;
            v0b snapshotObserver = ((gt) fi7.a(ci7Var2)).getSnapshotObserver();
            snapshotObserver.a.d(ci7Var2, snapshotObserver.e, this.W);
            gi7Var.d = yh7Var;
            this.P = false;
        }
        if (di7Var.d) {
            di7Var.e = true;
        }
        if (di7Var.b && di7Var.e()) {
            di7Var.g();
        }
        this.T = false;
    }

    @Override // defpackage.an
    public final di7 c() {
        return this.Q;
    }

    @Override // defpackage.sa9
    public final int d(int i) {
        gi7 gi7Var = this.x;
        if (!rn3.E(gi7Var.a)) {
            F0();
            return gi7Var.a().d(i);
        }
        ug8 ug8Var = gi7Var.q;
        ug8Var.getClass();
        return ug8Var.d(i);
    }

    @Override // defpackage.an
    public final void d0() {
        ci7.Z(this.x.a, false, 7);
    }

    @Override // defpackage.sa9
    public final int e0(int i) {
        gi7 gi7Var = this.x;
        if (!rn3.E(gi7Var.a)) {
            F0();
            return gi7Var.a().e0(i);
        }
        ug8 ug8Var = gi7Var.q;
        ug8Var.getClass();
        return ug8Var.e0(i);
    }

    @Override // defpackage.lib
    public final int f0(vm vmVar) {
        gi7 gi7Var = this.x;
        ci7 ci7VarV = gi7Var.a.v();
        yh7 yh7Var = ci7VarV != null ? ci7VarV.Z.d : null;
        yh7 yh7Var2 = yh7.q;
        di7 di7Var = this.Q;
        if (yh7Var == yh7Var2) {
            di7Var.c = true;
        } else {
            ci7 ci7VarV2 = gi7Var.a.v();
            if ((ci7VarV2 != null ? ci7VarV2.Z.d : null) == yh7.u) {
                di7Var.d = true;
            }
        }
        this.E = true;
        int iF0 = gi7Var.a().f0(vmVar);
        this.E = false;
        return iF0;
    }

    @Override // defpackage.an
    public final void g(boolean z) {
        k().G = z;
    }

    @Override // defpackage.lib
    public final int g0() {
        return this.x.a().g0();
    }

    @Override // defpackage.an
    public final boolean h() {
        return k().G;
    }

    @Override // defpackage.lib
    public final int i0() {
        return this.x.a().i0();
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
        return gi7Var.p;
    }

    @Override // defpackage.lib
    public final void p0(long j, float f, gt5 gt5Var) throws Throwable {
        J0(j, f, gt5Var, null);
    }

    @Override // defpackage.lib
    public final void q0(long j, float f, j56 j56Var) throws Throwable {
        J0(j, f, null, j56Var);
    }

    @Override // defpackage.an
    public final void requestLayout() {
        this.x.a.Y(false);
    }

    @Override // defpackage.sa9
    public final int u(int i) {
        gi7 gi7Var = this.x;
        if (!rn3.E(gi7Var.a)) {
            F0();
            return gi7Var.a().u(i);
        }
        ug8 ug8Var = gi7Var.q;
        ug8Var.getClass();
        return ug8Var.u(i);
    }

    @Override // defpackage.an
    public final int v() {
        return this.A;
    }
}
