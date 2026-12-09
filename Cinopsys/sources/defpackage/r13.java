package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class r13 implements k13, g0d {
    public final z3a A;
    public final y3a B;
    public final q13 C;
    public final o32 D;
    public final o32 E;
    public final y3a F;
    public y3a G;
    public boolean H;
    public nre I;
    public r7b J;
    public r13 K;
    public int L;
    public final hi2 M;
    public final hta N;
    public final uu5 O;
    public byte P;
    public final l13 q;
    public final t t;
    public final AtomicReference u = new AtomicReference(null);
    public final Object v = new Object();
    public final b4a w;
    public final zuf x;
    public final y3a y;
    public final z3a z;

    public r13(l13 l13Var, t tVar) {
        this.q = l13Var;
        this.t = tVar;
        z3a z3aVar = new z3a();
        b4a b4aVar = z3aVar.e;
        if (b4aVar == null) {
            b4aVar = new b4a(z3aVar);
            z3aVar.e = b4aVar;
        }
        b4a b4aVar2 = b4aVar;
        this.w = b4aVar2;
        zuf zufVar = new zuf();
        if (l13Var.e()) {
            zufVar.C = new a3a();
        }
        if (l13Var.g()) {
            zufVar.d();
        }
        this.x = zufVar;
        this.y = d26.n();
        this.z = new z3a();
        this.A = new z3a();
        this.B = d26.n();
        this.C = new q13(this);
        o32 o32Var = new o32();
        this.D = o32Var;
        o32 o32Var2 = new o32();
        this.E = o32Var2;
        this.F = d26.n();
        this.G = d26.n();
        hi2 hi2Var = new hi2((byte) 1);
        this.M = hi2Var;
        this.N = new hta();
        uu5 uu5Var = new uu5(tVar, l13Var, bvf.a(zufVar), b4aVar2, o32Var, o32Var2, hi2Var, this);
        l13Var.s(uu5Var);
        this.O = uu5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(fod fodVar) {
        Object obj;
        while (true) {
            Object obj2 = this.u.get();
            if (obj2 == null || obj2.equals(qgl.a)) {
                obj = fodVar;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, fodVar};
            } else {
                if (!(obj2 instanceof Object[])) {
                    vbd.n("corrupt pendingModifications: ", this.u);
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = fodVar;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.u;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.v) {
                            r();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[Catch: all -> 0x0060, LOOP:0: B:11:0x001f->B:21:0x0056, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:18:0x004e, B:21:0x0056, B:22:0x0059), top: B:28:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x005e A[EDGE_INSN: B:30:0x005e->B:23:0x005e BREAK  A[LOOP:0: B:11:0x001f->B:21:0x0056], SYNTHETIC] */
    public final void B(Object obj) {
        synchronized (this.v) {
            w(obj);
            Object objG = this.B.g(obj);
            if (objG != null) {
                if (objG instanceof z3a) {
                    z3a z3aVar = (z3a) objG;
                    Object[] objArr = z3aVar.b;
                    long[] jArr = z3aVar.a;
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
                                        w((m14) objArr[(i << 3) + i3]);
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
                } else {
                    w((m14) objG);
                }
            }
        }
    }

    public final void C(ut5 ut5Var) {
        boolean zM = m();
        t();
        l13 l13Var = this.q;
        if (!zM) {
            l13Var.a(this, ut5Var);
            return;
        }
        uu5 uu5Var = this.O;
        uu5Var.z = 0;
        uu5Var.y = true;
        l13Var.a(this, ut5Var);
        if (uu5Var.G || uu5Var.z != 0) {
            gpb.a("Cannot disable reuse from root if it was caused by other groups");
        }
        uu5Var.z = -1;
        uu5Var.y = false;
    }

    @Override // defpackage.k13
    public final void a() {
        synchronized (this.v) {
            if (this.O.G) {
                gpb.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
            }
            if (this.P != 3) {
                this.P = (byte) 3;
                o32 o32Var = this.O.M;
                if (o32Var != null) {
                    i(o32Var);
                }
                boolean z = this.x.t == 0;
                if (!z || !this.w.q.g()) {
                    hta htaVar = this.N;
                    try {
                        htaVar.h(this.w, this.O.E());
                        if (!z) {
                            zuf zufVar = this.x;
                            hta htaVar2 = this.N;
                            cvf cvfVarO = zufVar.o();
                            try {
                                g13.d(cvfVarO, htaVar2);
                                cvfVarO.f(true);
                                this.t.c();
                                this.t.w();
                                htaVar.d();
                            } catch (Throwable th) {
                                cvfVarO.f(false);
                                throw th;
                            }
                        }
                        htaVar.c();
                        htaVar.a();
                    } catch (Throwable th2) {
                        htaVar.a();
                        throw th2;
                    }
                }
                this.F.a();
                uu5 uu5Var = this.O;
                uu5Var.getClass();
                Trace.beginSection("Compose:Composer.dispose");
                try {
                    uu5Var.b.x(uu5Var);
                    uu5Var.F.clear();
                    uu5Var.s.clear();
                    uu5Var.e.k0();
                    uu5Var.v = null;
                    uu5Var.a.c();
                    Trace.endSection();
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            }
        }
        this.q.y(this);
    }

    @Override // defpackage.g0d
    public final void b() {
        this.H = true;
        this.M.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7 A[LOOP:0: B:29:0x0077->B:44:0x00c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca A[EDGE_INSN: B:51:0x00ca->B:45:0x00ca BREAK  A[LOOP:0: B:29:0x0077->B:44:0x00c7], SYNTHETIC] */
    @Override // defpackage.g0d
    public final void c(Object obj) {
        f0d f0dVarC;
        boolean z;
        int i;
        uu5 uu5Var = this.O;
        if (uu5Var.A > 0 || (f0dVarC = uu5Var.C()) == null) {
            return;
        }
        f0dVarC.f();
        if ((f0dVarC.b & 32) != 0) {
            z = false;
        } else {
            l3a l3aVar = f0dVarC.f;
            if (l3aVar == null) {
                l3aVar = new l3a();
                f0dVarC.f = l3aVar;
            }
            int i2 = f0dVarC.e;
            int iC = l3aVar.c(obj);
            if (iC < 0) {
                iC = ~iC;
                i = -1;
            } else {
                i = l3aVar.c[iC];
            }
            l3aVar.b[iC] = obj;
            l3aVar.c[iC] = i2;
            if (i == f0dVarC.e) {
                z = true;
            } else {
                z = false;
            }
        }
        this.M.getClass();
        if (z) {
            return;
        }
        if (obj instanceof x5g) {
            ((x5g) obj).g(1);
        }
        d26.e(this.y, obj, f0dVarC);
        if (obj instanceof m14) {
            l14 l14VarI = ((m14) obj).i();
            y3a y3aVar = this.B;
            d26.I(y3aVar, obj);
            l3a l3aVar2 = l14VarI.e;
            Object[] objArr = l3aVar2.b;
            int[] iArr = l3aVar2.c;
            long[] jArr = l3aVar2.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8;
                        int i5 = 8 - ((~(i3 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j & 255) < 128) {
                                int i7 = (i3 << 3) + i6;
                                Object obj2 = objArr[i7];
                                int i8 = iArr[i7];
                                w5g w5gVar = (w5g) obj2;
                                if (w5gVar instanceof x5g) {
                                    ((x5g) w5gVar).g(1);
                                }
                                d26.e(y3aVar, w5gVar, obj);
                            }
                            j >>= i4;
                            i6++;
                            i4 = i4;
                        }
                        if (i5 != i4) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
            m14 m14Var = (m14) obj;
            Object obj3 = l14VarI.f;
            y3a y3aVar2 = f0dVarC.g;
            if (y3aVar2 == null) {
                y3aVar2 = new y3a();
                f0dVarC.g = y3aVar2;
            }
            y3aVar2.m(m14Var, obj3);
        }
    }

    @Override // defpackage.g0d
    public final u87 d(f0d f0dVar, Object obj) {
        r13 r13Var;
        int i = f0dVar.b;
        if ((i & 2) != 0) {
            f0dVar.b = i | 4;
        }
        nu5 nu5Var = f0dVar.c;
        if (nu5Var == null || !nu5Var.a()) {
            return u87.q;
        }
        zuf zufVar = this.x;
        zufVar.getClass();
        nu5 nu5Var2 = f0dVar.c;
        if (nu5Var2 != null && zufVar.p(v7h.J(nu5Var2))) {
            if (f0dVar.d == null) {
                return u87.q;
            }
            u87 u87VarV = v(f0dVar, nu5Var, obj);
            if (u87VarV != u87.q) {
                this.M.getClass();
            }
            return u87VarV;
        }
        synchronized (this.v) {
            r13Var = this.K;
        }
        if (r13Var != null) {
            uu5 uu5Var = r13Var.O;
            if (uu5Var.G && uu5Var.o0(f0dVar, obj)) {
                return u87.v;
            }
        }
        return u87.q;
    }

    public final void e() {
        this.u.set(null);
        this.D.k0();
        this.E.k0();
        b4a b4aVar = this.w;
        if (b4aVar.q.g()) {
            return;
        }
        hta htaVar = this.N;
        try {
            htaVar.h(b4aVar, this.O.E());
            htaVar.c();
        } finally {
            htaVar.a();
        }
    }

    public final void f(Object obj, boolean z) {
        Object objG = this.y.g(obj);
        if (objG == null) {
            return;
        }
        boolean z2 = objG instanceof z3a;
        u87 u87Var = u87.q;
        z3a z3aVar = this.z;
        z3a z3aVar2 = this.A;
        y3a y3aVar = this.F;
        if (!z2) {
            f0d f0dVar = (f0d) objG;
            if (d26.H(y3aVar, obj, f0dVar) || f0dVar.c(obj) == u87Var) {
                return;
            }
            if (f0dVar.g == null || z) {
                z3aVar.a(f0dVar);
                return;
            } else {
                z3aVar2.a(f0dVar);
                return;
            }
        }
        z3a z3aVar3 = (z3a) objG;
        Object[] objArr = z3aVar3.b;
        long[] jArr = z3aVar3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        f0d f0dVar2 = (f0d) objArr[(i << 3) + i3];
                        if (!d26.H(y3aVar, obj, f0dVar2) && f0dVar2.c(obj) != u87Var) {
                            if (f0dVar2.g == null || z) {
                                z3aVar.a(f0dVar2);
                            } else {
                                z3aVar2.a(f0dVar2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:219:0x0122 A[EDGE_INSN: B:219:0x0122->B:214:0x0122 BREAK  A[LOOP:13: B:63:0x0150->B:74:0x0184], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0184 A[LOOP:13: B:63:0x0150->B:74:0x0184, LOOP_END] */
    public final void g(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean zC;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean zG;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i;
        int i2;
        boolean z2 = set instanceof fod;
        y3a y3aVar = this.B;
        Object obj = null;
        int i3 = 8;
        if (z2) {
            z3a z3aVar = ((fod) set).q;
            Object[] objArr = z3aVar.b;
            long[] jArr9 = z3aVar.a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i4 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr9[i4];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i4 << 3) + i6];
                                c2 = c3;
                                if (obj2 instanceof f0d) {
                                    ((f0d) obj2).c(obj);
                                } else {
                                    f(obj2, z);
                                    Object objG = y3aVar.g(obj2);
                                    if (objG != null) {
                                        if (objG instanceof z3a) {
                                            z3a z3aVar2 = (z3a) objG;
                                            Object[] objArr2 = z3aVar2.b;
                                            long[] jArr10 = z3aVar2.a;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i7 = i3;
                                                i = length;
                                                int i8 = 0;
                                                while (true) {
                                                    long j10 = jArr10[i8];
                                                    j8 = j9;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                                        int i10 = 0;
                                                        while (i10 < i9) {
                                                            if ((j10 & 255) < 128) {
                                                                f((m14) objArr2[(i8 << 3) + i10], z);
                                                            }
                                                            j10 >>= i7;
                                                            i10++;
                                                            jArr9 = jArr9;
                                                        }
                                                        jArr8 = jArr9;
                                                        if (i9 != i7) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr9;
                                                    }
                                                    if (i8 == length2) {
                                                        break;
                                                    }
                                                    i8++;
                                                    jArr10 = jArr11;
                                                    j9 = j8;
                                                    jArr9 = jArr8;
                                                    i7 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr9;
                                            j8 = j9;
                                            i = length;
                                            f((m14) objG, z);
                                        }
                                    }
                                    i2 = 8;
                                }
                                jArr8 = jArr9;
                                j8 = j9;
                                i = length;
                                i2 = 8;
                            } else {
                                jArr8 = jArr9;
                                c2 = c3;
                                j8 = j9;
                                i = length;
                                i2 = i3;
                            }
                            j9 = j8 >> i2;
                            i6++;
                            length = i;
                            i3 = i2;
                            c3 = c2;
                            jArr9 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr9;
                        c = c3;
                        int i11 = length;
                        if (i5 != i3) {
                            break;
                        } else {
                            length = i11;
                        }
                    } else {
                        jArr7 = jArr9;
                        c = 7;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr9 = jArr7;
                    obj = null;
                    i3 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof f0d) {
                    ((f0d) obj3).c(null);
                } else {
                    f(obj3, z);
                    Object objG2 = y3aVar.g(obj3);
                    if (objG2 != null) {
                        if (objG2 instanceof z3a) {
                            z3a z3aVar3 = (z3a) objG2;
                            Object[] objArr3 = z3aVar3.b;
                            long[] jArr12 = z3aVar3.a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j11 = jArr12[i12];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length3) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                f((m14) objArr3[(i12 << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        } else if (i12 != length3) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                        } else {
                            f((m14) objG2, z);
                        }
                    }
                }
            }
        }
        y3a y3aVar2 = this.y;
        z3a z3aVar4 = this.z;
        if (z) {
            z3a z3aVar5 = this.A;
            if (z3aVar5.h()) {
                long[] jArr13 = y3aVar2.a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr13[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = y3aVar2.b[i18];
                                    Object obj5 = y3aVar2.c[i18];
                                    if (obj5 instanceof z3a) {
                                        z3a z3aVar6 = (z3a) obj5;
                                        Object[] objArr4 = z3aVar6.b;
                                        long[] jArr14 = z3aVar6.a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr14[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr15 = jArr14;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr13;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            f0d f0dVar = (f0d) objArr5[i22];
                                                            if (z3aVar5.c(f0dVar) || z3aVar4.c(f0dVar)) {
                                                                z3aVar6.m(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr13;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr13 = jArr6;
                                                    }
                                                    jArr5 = jArr13;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr13;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            j6 = j12;
                                        }
                                        zG = z3aVar6.g();
                                    } else {
                                        jArr5 = jArr13;
                                        j6 = j12;
                                        obj5.getClass();
                                        f0d f0dVar2 = (f0d) obj5;
                                        zG = z3aVar5.c(f0dVar2) || z3aVar4.c(f0dVar2);
                                    }
                                    if (zG) {
                                        y3aVar2.l(i18);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr13 = jArr4;
                    }
                }
                z3aVar5.b();
                l();
                return;
            }
        }
        if (z3aVar4.h()) {
            long[] jArr16 = y3aVar2.a;
            int length6 = jArr16.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr16[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = y3aVar2.b[i26];
                                Object obj7 = y3aVar2.c[i26];
                                if (obj7 instanceof z3a) {
                                    z3a z3aVar7 = (z3a) obj7;
                                    Object[] objArr6 = z3aVar7.b;
                                    long[] jArr17 = z3aVar7.a;
                                    int length7 = jArr17.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr17[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr18 = jArr17;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr16;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (z3aVar4.c((f0d) objArr7[i30])) {
                                                            z3aVar7.m(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr16;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr16 = jArr3;
                                                }
                                                jArr2 = jArr16;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr16;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr17 = jArr18;
                                            jArr16 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr16;
                                        j4 = j14;
                                    }
                                    zC = z3aVar7.g();
                                } else {
                                    jArr2 = jArr16;
                                    j4 = j14;
                                    obj7.getClass();
                                    zC = z3aVar4.c((f0d) obj7);
                                }
                                if (zC) {
                                    y3aVar2.l(i26);
                                }
                            } else {
                                jArr2 = jArr16;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr16 = jArr2;
                        }
                        jArr = jArr16;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr16;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr16 = jArr;
                }
            }
            l();
            z3aVar4.b();
        }
    }

    public final void h() {
        synchronized (this.v) {
            try {
                i(this.D);
                r();
            } catch (Throwable th) {
                try {
                    if (!this.w.q.g()) {
                        hta htaVar = this.N;
                        try {
                            htaVar.h(this.w, this.O.E());
                            htaVar.c();
                        } finally {
                            htaVar.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    e();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x012f A[EDGE_INSN: B:148:0x012f->B:71:0x012f BREAK  A[LOOP:2: B:137:0x00e5->B:69:0x0125], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0125 A[Catch: all -> 0x018e, LOOP:2: B:137:0x00e5->B:69:0x0125, LOOP_END, TryCatch #6 {all -> 0x018e, blocks: (B:55:0x00e5, B:57:0x00f4, B:59:0x00fe, B:61:0x0104, B:63:0x0114, B:65:0x011a, B:71:0x012f, B:77:0x014c, B:80:0x015f, B:69:0x0125, B:72:0x0134, B:86:0x017c, B:88:0x0187), top: B:137:0x00e5 }] */
    public final void i(o32 o32Var) throws Throwable {
        hta htaVar;
        long[] jArr;
        int i;
        long[] jArr2;
        hta htaVar2;
        long j;
        char c;
        long j2;
        int i2;
        boolean zG;
        long j3;
        o32 o32Var2 = this.E;
        uu5 uu5Var = this.O;
        o13 o13VarE = uu5Var.E();
        hta htaVar3 = this.N;
        htaVar3.h(this.w, o13VarE);
        try {
            try {
                if (o32Var.g.m0()) {
                    try {
                        if (o32Var2.g.m0() && this.J == null) {
                            htaVar3.c();
                        }
                        return;
                    } finally {
                        htaVar3.a();
                    }
                }
                r7b r7bVar = this.J;
                dd0 dd0VarD = r7bVar != null ? r7bVar.d() : this.t;
                r7b r7bVar2 = this.J;
                try {
                    Trace.beginSection(dd0VarD.equals(r7bVar2 != null ? r7bVar2.d() : null) ? "Compose:recordChanges" : "Compose:applyChanges");
                    try {
                        r7b r7bVar3 = this.J;
                        hta htaVarE = r7bVar3 != null ? r7bVar3.e() : htaVar3;
                        zuf zufVar = this.x;
                        o13 o13VarE2 = uu5Var.E();
                        cvf cvfVarO = bvf.a(zufVar).o();
                        int i3 = 0;
                        try {
                            o32Var.l0(dd0VarD, cvfVarO, htaVarE, o13VarE2);
                            cvfVarO.f(true);
                            dd0VarD.w();
                            Trace.endSection();
                            htaVar3.d();
                            htaVar3.e();
                            if (this.H) {
                                Trace.beginSection("Compose:unobserve");
                                try {
                                    this.H = false;
                                    y3a y3aVar = this.y;
                                    long[] jArr3 = y3aVar.a;
                                    int length = jArr3.length - 2;
                                    if (length >= 0) {
                                        int i4 = 0;
                                        while (true) {
                                            long j4 = jArr3[i4];
                                            char c2 = 7;
                                            long j5 = -9187201950435737472L;
                                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i5 = 8;
                                                int i6 = 8 - ((~(i4 - length)) >>> 31);
                                                int i7 = i3;
                                                while (i7 < i6) {
                                                    if ((j4 & 255) < 128) {
                                                        c = c2;
                                                        int i8 = (i4 << 3) + i7;
                                                        j2 = j5;
                                                        Object obj = y3aVar.b[i8];
                                                        Object obj2 = y3aVar.c[i8];
                                                        if (obj2 instanceof z3a) {
                                                            z3a z3aVar = (z3a) obj2;
                                                            Object[] objArr = z3aVar.b;
                                                            long[] jArr4 = z3aVar.a;
                                                            int i9 = i5;
                                                            int length2 = jArr4.length - 2;
                                                            i = i7;
                                                            jArr2 = jArr3;
                                                            htaVar2 = htaVar3;
                                                            if (length2 >= 0) {
                                                                int i10 = 0;
                                                                while (true) {
                                                                    try {
                                                                        long j6 = jArr4[i10];
                                                                        j = j4;
                                                                        long[] jArr5 = jArr4;
                                                                        if ((((~j6) << c) & j6 & j2) == j2) {
                                                                            if (i10 != length2) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            i10++;
                                                                            jArr4 = jArr5;
                                                                            j4 = j;
                                                                            i9 = 8;
                                                                        } else {
                                                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                            for (int i12 = 0; i12 < i11; i12++) {
                                                                                if ((j6 & 255) < 128) {
                                                                                    j3 = j6;
                                                                                    int i13 = (i10 << 3) + i12;
                                                                                    if (!((f0d) objArr[i13]).a()) {
                                                                                        z3aVar.m(i13);
                                                                                    }
                                                                                } else {
                                                                                    j3 = j6;
                                                                                }
                                                                                j6 = j3 >> i9;
                                                                            }
                                                                            if (i11 != i9) {
                                                                                break;
                                                                            }
                                                                            if (i10 != length2) {
                                                                                break;
                                                                            }
                                                                            i10++;
                                                                            jArr4 = jArr5;
                                                                            j4 = j;
                                                                            i9 = 8;
                                                                        }
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        Trace.endSection();
                                                                        throw th;
                                                                    }
                                                                }
                                                            } else {
                                                                j = j4;
                                                            }
                                                            zG = z3aVar.g();
                                                        } else {
                                                            i = i7;
                                                            jArr2 = jArr3;
                                                            htaVar2 = htaVar3;
                                                            j = j4;
                                                            obj2.getClass();
                                                            zG = !((f0d) obj2).a();
                                                        }
                                                        if (zG) {
                                                            y3aVar.l(i8);
                                                        }
                                                        i2 = 8;
                                                    } else {
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        htaVar2 = htaVar3;
                                                        j = j4;
                                                        c = c2;
                                                        j2 = j5;
                                                        i2 = i5;
                                                    }
                                                    j4 = j >> i2;
                                                    i7 = i + 1;
                                                    i5 = i2;
                                                    c2 = c;
                                                    j5 = j2;
                                                    htaVar3 = htaVar2;
                                                    jArr3 = jArr2;
                                                }
                                                jArr = jArr3;
                                                htaVar = htaVar3;
                                                if (i6 != i5) {
                                                    break;
                                                }
                                            } else {
                                                jArr = jArr3;
                                                htaVar = htaVar3;
                                            }
                                            if (i4 == length) {
                                                break;
                                            }
                                            i4++;
                                            htaVar3 = htaVar;
                                            jArr3 = jArr;
                                            i3 = 0;
                                        }
                                    } else {
                                        htaVar = htaVar3;
                                    }
                                    l();
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } else {
                                htaVar = htaVar3;
                            }
                            if (o32Var2.g.m0() && this.J == null) {
                                htaVar.c();
                            }
                            htaVar.a();
                            return;
                        } catch (Throwable th3) {
                            try {
                                cvfVarO.f(false);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                Trace.endSection();
                                throw th;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
        }
        if (o32Var2.g.m0() && this.J == null) {
            htaVar3.c();
        }
        htaVar3.a();
        throw th;
    }

    public final void j() {
        synchronized (this.v) {
            try {
                o32 o32Var = this.E;
                o32Var.getClass();
                if (!o32Var.g.m0()) {
                    i(this.E);
                }
            } catch (Throwable th) {
                try {
                    if (!this.w.q.g()) {
                        hta htaVar = this.N;
                        try {
                            htaVar.h(this.w, this.O.E());
                            htaVar.c();
                        } finally {
                            htaVar.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    e();
                    throw th2;
                }
            }
        }
    }

    public final void k() {
        synchronized (this.v) {
            try {
                this.O.v = null;
                if (!this.w.q.g()) {
                    hta htaVar = this.N;
                    try {
                        htaVar.h(this.w, this.O.E());
                        htaVar.c();
                        htaVar.a();
                    } catch (Throwable th) {
                        htaVar.a();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (!this.w.q.g()) {
                        hta htaVar2 = this.N;
                        try {
                            htaVar2.h(this.w, this.O.E());
                            htaVar2.c();
                        } finally {
                            htaVar2.a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    e();
                    throw th3;
                }
            }
        }
    }

    public final void l() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean zG;
        int i4;
        int i5;
        y3a y3aVar = this.B;
        long[] jArr3 = y3aVar.a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = y3aVar.b[i10];
                            Object obj2 = y3aVar.c[i10];
                            c2 = c3;
                            boolean z = obj2 instanceof z3a;
                            j5 = j8;
                            y3a y3aVar2 = this.y;
                            if (z) {
                                z3a z3aVar = (z3a) obj2;
                                Object[] objArr = z3aVar.b;
                                long[] jArr4 = z3aVar.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!y3aVar2.c((m14) objArr[i15])) {
                                                        z3aVar.m(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                zG = z3aVar.g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                obj2.getClass();
                                zG = !y3aVar2.c((m14) obj2);
                            }
                            if (zG) {
                                y3aVar.l(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        z3a z3aVar2 = this.A;
        if (!z3aVar2.h()) {
            return;
        }
        Object[] objArr2 = z3aVar2.b;
        long[] jArr5 = z3aVar2.a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((f0d) objArr2[i20]).g == null) {
                            z3aVar2.m(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final boolean m() {
        boolean z;
        synchronized (this.v) {
            z = this.P == 1;
            if (z) {
                this.P = (byte) 0;
            }
        }
        return z;
    }

    public final void n(ut5 ut5Var) {
        try {
            synchronized (this.v) {
                q();
                y3a y3aVar = this.G;
                this.G = d26.n();
                try {
                    q13 q13Var = this.C;
                    h4a h4aVarA = g07.a();
                    h4aVarA.b(q13Var);
                    try {
                        uu5 uu5Var = this.O;
                        nre nreVar = this.I;
                        if (!uu5Var.e.g.m0()) {
                            g13.a("Expected applyChanges() to have been called");
                        }
                        uu5Var.Q = nreVar;
                        try {
                            uu5Var.p(y3aVar, ut5Var);
                            uu5Var.Q = null;
                            h4aVarA.m(h4aVarA.u - 1);
                        } catch (Throwable th) {
                            uu5Var.Q = null;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        h4aVarA.m(h4aVarA.u - 1);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    this.G = y3aVar;
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                if (!this.w.q.g()) {
                    hta htaVar = this.N;
                    try {
                        htaVar.h(this.w, this.O.E());
                        htaVar.c();
                    } finally {
                        htaVar.a();
                    }
                }
                throw th4;
            } catch (Throwable th5) {
                e();
                throw th5;
            }
        }
    }

    public final r7b o(boolean z, ut5 ut5Var) {
        if (this.J != null) {
            gpb.b("A pausable composition is in progress");
        }
        r7b r7bVar = new r7b(this, this.q, this.O, this.w, ut5Var, z, this.t, this.v);
        this.J = r7bVar;
        return r7bVar;
    }

    public final void p() {
        synchronized (this.v) {
            if (this.J != null) {
                gpb.b("Deactivate is not supported while pausable composition is in progress");
            }
            boolean z = this.x.t == 0;
            if (!z || !this.w.q.g()) {
                Trace.beginSection("Compose:deactivate");
                try {
                    hta htaVar = this.N;
                    try {
                        htaVar.h(this.w, this.O.E());
                        if (!z) {
                            zuf zufVar = this.x;
                            hta htaVar2 = this.N;
                            cvf cvfVarO = zufVar.o();
                            try {
                                v7h.Q(cvfVarO, htaVar2);
                                cvfVarO.f(true);
                                this.t.w();
                                htaVar.d();
                            } catch (Throwable th) {
                                cvfVarO.f(false);
                                throw th;
                            }
                        }
                        htaVar.c();
                        htaVar.a();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        htaVar.a();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            }
            this.y.a();
            this.B.a();
            this.G.a();
            this.D.k0();
            this.E.k0();
            uu5 uu5Var = this.O;
            uu5Var.F.clear();
            uu5Var.s.clear();
            uu5Var.e.k0();
            uu5Var.v = null;
            this.P = (byte) 1;
        }
    }

    public final void q() {
        Object obj = qgl.a;
        AtomicReference atomicReference = this.u;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                throw tb2.f("pending composition has not been applied");
            }
            if (andSet instanceof Set) {
                g((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                g13.b("corrupt pendingModifications drain: " + atomicReference);
                qp3.j();
                return;
            }
            for (Set set : (Set[]) andSet) {
                g(set, true);
            }
        }
    }

    public final void r() {
        AtomicReference atomicReference = this.u;
        Object andSet = atomicReference.getAndSet(null);
        if (e77.i(andSet, qgl.a)) {
            return;
        }
        if (andSet instanceof Set) {
            g((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                g(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.J == null) {
                g13.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            g13.b("corrupt pendingModifications drain: " + atomicReference);
            qp3.j();
        }
    }

    public final void s() {
        tp4 tp4Var = tp4.q;
        AtomicReference atomicReference = this.u;
        Object andSet = atomicReference.getAndSet(tp4Var);
        if (e77.i(andSet, qgl.a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            g((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            g13.b("corrupt pendingModifications drain: " + atomicReference);
            qp3.j();
            return;
        }
        for (Set set : (Set[]) andSet) {
            g(set, false);
        }
    }

    public final void t() {
        String str;
        byte b = this.P;
        if (b != 0) {
            if (b == 1) {
                str = "The composition should be activated before setting content.";
            } else if (b != 2) {
                str = b != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            gpb.b(str);
        }
        if (this.J == null) {
            return;
        }
        gpb.b("A pausable composition is in progress");
    }

    public final void u(ArrayList arrayList) {
        b4a b4aVar = this.w;
        uu5 uu5Var = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((ut9) ((k3b) arrayList.get(i)).q).c.equals(this)) {
                g13.a("Check failed");
                break;
            }
        }
        try {
            q13 q13Var = this.C;
            h4a h4aVarA = g07.a();
            h4aVarA.b(q13Var);
            try {
                uu5Var.I(arrayList);
            } finally {
                h4aVarA.m(h4aVarA.u - 1);
            }
        } catch (Throwable th) {
            try {
                if (!b4aVar.q.g()) {
                    hta htaVar = this.N;
                    try {
                        htaVar.h(b4aVar, uu5Var.E());
                        htaVar.c();
                    } finally {
                        htaVar.a();
                    }
                }
                throw th;
            } catch (Throwable th2) {
                e();
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba A[Catch: all -> 0x00e1, LOOP:0: B:43:0x0084->B:54:0x00ba, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:13:0x0026, B:15:0x0030, B:12:0x0021, B:21:0x0043, B:23:0x0049, B:28:0x0054, B:32:0x005a, B:33:0x0062, B:35:0x0068, B:36:0x006e, B:38:0x0074, B:40:0x0078, B:43:0x0084, B:45:0x0094, B:47:0x00a0, B:49:0x00a9, B:51:0x00b2, B:54:0x00ba, B:55:0x00bd, B:57:0x00c1), top: B:71:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c1 A[Catch: all -> 0x00e1, EDGE_INSN: B:57:0x00c1->B:58:0x00c6 BREAK  A[LOOP:0: B:43:0x0084->B:54:0x00ba], TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:13:0x0026, B:15:0x0030, B:12:0x0021, B:21:0x0043, B:23:0x0049, B:28:0x0054, B:32:0x005a, B:33:0x0062, B:35:0x0068, B:36:0x006e, B:38:0x0074, B:40:0x0078, B:43:0x0084, B:45:0x0094, B:47:0x00a0, B:49:0x00a9, B:51:0x00b2, B:54:0x00ba, B:55:0x00bd, B:57:0x00c1), top: B:71:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c1 A[SYNTHETIC] */
    public final u87 v(f0d f0dVar, nu5 nu5Var, Object obj) {
        synchronized (this.v) {
            r13 r13Var = this.K;
            r13 r13Var2 = null;
            if (r13Var != null) {
                zuf zufVar = this.x;
                int i = this.L;
                if (zufVar.y) {
                    g13.a("Writer is active");
                }
                if (i < 0 || i >= zufVar.t) {
                    g13.a("Invalid group index");
                }
                nu5 nu5VarJ = v7h.J(nu5Var);
                if (zufVar.p(nu5VarJ)) {
                    int i2 = zufVar.q[(i * 5) + 3] + i;
                    int i3 = nu5VarJ.a;
                    if (i > i3 || i3 >= i2) {
                        r13Var = null;
                    }
                } else {
                    r13Var = null;
                }
                r13Var2 = r13Var;
            }
            if (r13Var2 == null) {
                uu5 uu5Var = this.O;
                if (uu5Var.G && uu5Var.o0(f0dVar, obj)) {
                    return u87.v;
                }
                if (obj != null) {
                    boolean z = obj instanceof m14;
                    y3a y3aVar = this.G;
                    if (z) {
                        Object objG = y3aVar.g(f0dVar);
                        if (objG == null) {
                            d26.e(this.G, f0dVar, obj);
                            break;
                        }
                        if (objG instanceof z3a) {
                            z3a z3aVar = (z3a) objG;
                            Object[] objArr = z3aVar.b;
                            long[] jArr = z3aVar.a;
                            int length = jArr.length - 2;
                            if (length < 0) {
                                d26.e(this.G, f0dVar, obj);
                                break;
                            }
                            int i4 = 0;
                            loop0: while (true) {
                                long j = jArr[i4];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                                    for (int i6 = 0; i6 < i5; i6++) {
                                        if ((255 & j) < 128 && objArr[(i4 << 3) + i6] == ya6.J) {
                                            break loop0;
                                        }
                                        j >>= 8;
                                    }
                                    if (i5 == 8) {
                                        if (i4 == length) {
                                            i4++;
                                        }
                                    }
                                    d26.e(this.G, f0dVar, obj);
                                    break;
                                }
                                if (i4 == length) {
                                    d26.e(this.G, f0dVar, obj);
                                    break;
                                }
                                i4++;
                            }
                        } else if (objG != ya6.J) {
                            d26.e(this.G, f0dVar, obj);
                            break;
                        }
                    } else {
                        y3aVar.m(f0dVar, ya6.J);
                    }
                } else {
                    this.G.m(f0dVar, ya6.J);
                }
            }
            if (r13Var2 != null) {
                return r13Var2.v(f0dVar, nu5Var, obj);
            }
            this.q.n(this);
            return this.O.G ? u87.u : u87.t;
        }
    }

    public final void w(Object obj) {
        Object objG = this.y.g(obj);
        if (objG == null) {
            return;
        }
        boolean z = objG instanceof z3a;
        u87 u87Var = u87.v;
        y3a y3aVar = this.F;
        if (!z) {
            f0d f0dVar = (f0d) objG;
            if (f0dVar.c(obj) != u87Var || (obj instanceof m14)) {
                return;
            }
            d26.e(y3aVar, obj, f0dVar);
            return;
        }
        z3a z3aVar = (z3a) objG;
        Object[] objArr = z3aVar.b;
        long[] jArr = z3aVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        f0d f0dVar2 = (f0d) objArr[(i << 3) + i3];
                        if (f0dVar2.c(obj) == u87Var && !(obj instanceof m14)) {
                            d26.e(y3aVar, obj, f0dVar2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean x() {
        return this.P == 3;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[LOOP:0: B:7:0x0013->B:20:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0070 A[SYNTHETIC] */
    public final boolean y(fod fodVar) {
        y3a y3aVar = this.B;
        y3a y3aVar2 = this.y;
        if (fodVar != null) {
            z3a z3aVar = fodVar.q;
            Object[] objArr = z3aVar.b;
            long[] jArr = z3aVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (y3aVar2.c(obj) || y3aVar.c(obj)) {
                                    return true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
            }
        } else {
            for (Object obj2 : fodVar) {
                if (y3aVar2.c(obj2) || y3aVar.c(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean z() {
        boolean z;
        synchronized (this.v) {
            r7b r7bVar = this.J;
            z = false;
            if (r7bVar == null || r7bVar.g()) {
                q();
                try {
                    y3a y3aVar = this.G;
                    this.G = d26.n();
                    try {
                        q13 q13Var = this.C;
                        h4a h4aVarA = g07.a();
                        h4aVarA.b(q13Var);
                        try {
                            uu5 uu5Var = this.O;
                            nre nreVar = this.I;
                            mra mraVar = uu5Var.e.g;
                            if (!mraVar.m0()) {
                                g13.a("Expected applyChanges() to have been called");
                            }
                            if (y3aVar.e > 0 || !uu5Var.s.isEmpty()) {
                                uu5Var.Q = nreVar;
                                try {
                                    uu5Var.p(y3aVar, null);
                                    uu5Var.Q = null;
                                    z = !mraVar.m0();
                                } catch (Throwable th) {
                                    uu5Var.Q = null;
                                    throw th;
                                }
                            }
                            if (!z) {
                                r();
                            }
                            h4aVarA.m(h4aVarA.u - 1);
                        } catch (Throwable th2) {
                            h4aVarA.m(h4aVarA.u - 1);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        this.G = y3aVar;
                        throw th3;
                    }
                } catch (Throwable th4) {
                    try {
                        if (!this.w.q.g()) {
                            hta htaVar = this.N;
                            try {
                                htaVar.h(this.w, this.O.E());
                                htaVar.c();
                            } finally {
                                htaVar.a();
                            }
                        }
                        throw th4;
                    } catch (Throwable th5) {
                        e();
                        throw th5;
                    }
                }
            } else {
                r7bVar.i();
                r7bVar.d().k0();
            }
        }
        return z;
    }
}
