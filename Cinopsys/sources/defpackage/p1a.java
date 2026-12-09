package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p1a implements xu1 {
    public final am7 a;
    public final et5 b;
    public final a3a c;
    public final b3a d;
    public final y2a e;
    public final a3a f;
    public float g;
    public int h;
    public boolean i;
    public int j;
    public int[] k;
    public int[] l;
    public int[] m;
    public int[] n;
    public int[] o;
    public int[] p;
    public int[] q;
    public int[] r;
    public boolean s;
    public int t;

    public p1a(am7 am7Var, et5 et5Var) {
        this.a = am7Var;
        this.b = et5Var;
        a3a a3aVar = q47.a;
        this.c = new a3a();
        this.d = new b3a();
        int i = j47.a;
        this.e = new y2a();
        this.f = new a3a();
        this.h = -1;
        int iMax = Math.max(1, ((Number) et5Var.b()).intValue());
        this.j = iMax;
        int[] iArr = new int[iMax];
        for (int i2 = 0; i2 < iMax; i2++) {
            iArr[i2] = Integer.MAX_VALUE;
        }
        this.k = iArr;
        int i3 = this.j;
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr2[i4] = Integer.MIN_VALUE;
        }
        this.l = iArr2;
        int i5 = this.j;
        this.m = new int[i5];
        this.n = new int[i5];
        this.o = new int[i5];
        this.p = new int[i5];
        this.q = new int[i5];
        this.r = new int[i5];
    }

    public final int b(yu1 yu1Var, int i, boolean z, int i2) {
        List list;
        List list2;
        a3a a3aVar = this.f;
        if (a3aVar.a(i2)) {
            Object objB = a3aVar.b(i2);
            objB.getClass();
            return ((av1) objB).b;
        }
        a3a a3aVar2 = this.c;
        int i3 = 0;
        if (a3aVar2.a(i2)) {
            if (!z || (list2 = (List) a3aVar2.b(i2)) == null) {
                return -1;
            }
            int size = list2.size();
            while (i3 < size) {
                ((xm7) list2.get(i3)).a();
                i3++;
            }
            return -1;
        }
        a3aVar2.j(i2, yu1Var.L(i, i2, new xw4(this, yu1Var, i, i2, (byte) 5)));
        if (!z || (list = (List) a3aVar2.b(i2)) == null) {
            return -1;
        }
        int size2 = list.size();
        while (i3 < size2) {
            ((xm7) list.get(i3)).a();
            i3++;
        }
        return -1;
    }

    @Override // defpackage.xu1
    public final int[] c() {
        return this.l;
    }

    @Override // defpackage.xu1
    public final int[] d() {
        return this.k;
    }

    public final void e() {
        if (this.j != Math.max(1, ((Number) this.b.b()).intValue())) {
            h();
            this.s = true;
        }
    }

    @Override // defpackage.xu1
    public final boolean f() {
        e();
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            if (this.k[i] == Integer.MAX_VALUE || this.l[i] == Integer.MIN_VALUE) {
                return false;
            }
        }
        return true;
    }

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
    public final void g(yu1 yu1Var, int i, int i2, int i3) {
        int iC;
        int i4;
        a3a a3aVar = this.f;
        av1 av1Var = (av1) a3aVar.b(i2);
        ya6 ya6Var = av1.c;
        if (av1Var != null) {
            av1Var.b = i3;
            av1Var.a = ya6Var;
        } else {
            av1Var = new av1();
            av1Var.a = ya6Var;
            av1Var.b = i3;
        }
        a3aVar.j(i2, av1Var);
        if (i2 > this.l[i]) {
            m(yu1Var, i, i2, i3);
        } else if (i2 < this.k[i]) {
            n(yu1Var, i, i2, i3);
        }
        m1d m1dVar = new m1d();
        m1dVar.q = -1;
        if (Math.signum(this.g) <= 0.0f) {
            while (true) {
                int iA0 = dbg.a0(this.n);
                m1dVar.q = iA0;
                if (iA0 == -1 || this.n[iA0] <= 0) {
                    i4 = -1;
                } else {
                    iC = yu1Var.t(iA0, this.l[iA0]);
                    int iY = yu1Var.y(iC);
                    if (iY == -1 || iY >= this.t) {
                        this.n[m1dVar.q] = 0;
                    } else {
                        i4 = iC;
                    }
                }
            }
        } else {
            while (true) {
                int iA1 = dbg.a0(this.m);
                m1dVar.q = iA1;
                if (iA1 != -1) {
                    int[] iArr = this.m;
                    if (iArr[iA1] > 0) {
                        int i5 = this.k[iA1];
                        if (i5 <= 0) {
                            iArr[iA1] = 0;
                        } else {
                            iC = yu1Var.C(iA1, i5);
                            if (yu1Var.y(iC) == -1) {
                                this.m[m1dVar.q] = 0;
                            } else {
                                i4 = iC;
                            }
                        }
                    }
                }
                i4 = -1;
            }
        }
        if (i4 >= 0) {
            a3a a3aVar2 = this.c;
            if (a3aVar2.a(i4) || a3aVar.a(i4)) {
                return;
            }
            a3aVar2.j(i4, yu1Var.L(m1dVar.q, i4, new w6((Object) this, (Object) yu1Var, (Object) m1dVar, i4, (byte) 3)));
        }
    }

    @Override // defpackage.xu1
    public final void h() {
        int iMax = Math.max(1, ((Number) this.b.b()).intValue());
        this.j = iMax;
        int[] iArr = this.k;
        if (iArr.length != iMax) {
            int[] iArr2 = new int[iMax];
            for (int i = 0; i < iMax; i++) {
                iArr2[i] = Integer.MAX_VALUE;
            }
            this.k = iArr2;
            int[] iArr3 = new int[iMax];
            for (int i2 = 0; i2 < iMax; i2++) {
                iArr3[i2] = Integer.MIN_VALUE;
            }
            this.l = iArr3;
            this.m = new int[iMax];
            this.n = new int[iMax];
            this.o = new int[iMax];
            this.p = new int[iMax];
            this.q = new int[iMax];
            this.r = new int[iMax];
        } else {
            ze0.I0(Integer.MAX_VALUE, 0, 6, iArr);
            ze0.I0(Integer.MIN_VALUE, 0, 6, this.l);
            ze0.I0(0, 0, 6, this.m);
            ze0.I0(0, 0, 6, this.n);
        }
        this.s = false;
        this.e.a();
        this.f.c();
        a3a a3aVar = this.c;
        long[] jArr = a3aVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        int i6 = (i3 << 3) + i5;
                        int i7 = a3aVar.b[i6];
                        List list = (List) a3aVar.c[i6];
                        int size = list.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            ((xm7) list.get(i8)).cancel();
                        }
                        a3aVar.i(i6);
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void i(yu1 yu1Var, int i, float f, boolean z) {
        boolean z2 = Math.signum(f) == Math.signum(this.g);
        if (z) {
            yu1Var.K(this.p);
            yu1Var.z(this.r);
            int length = this.k.length;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i - this.r[i2];
                if (!z2 || this.s) {
                    this.l[i2] = this.p[i2];
                    this.n[i2] = i3;
                } else {
                    int[] iArr = this.n;
                    int iR = ul8.R(Math.abs(f)) + iArr[i2];
                    if (iR <= i3) {
                        i3 = iR;
                    }
                    iArr[i2] = i3;
                }
            }
            while (true) {
                int iA0 = dbg.a0(this.n);
                if (iA0 == -1 || this.n[iA0] <= 0) {
                    return;
                }
                int iY = yu1Var.y(this.l[iA0]);
                if (iY == -1 || iY >= this.t - 1) {
                    this.n[iA0] = 0;
                } else {
                    int iT = yu1Var.t(iA0, this.l[iA0]);
                    int iB = b(yu1Var, iA0, iT == yu1Var.t(iA0, this.p[iA0]) && f != 0.0f && Math.abs(f) >= ((float) this.r[iA0]), iT);
                    if (iB == -1) {
                        return;
                    } else {
                        m(yu1Var, iA0, iT, iB);
                    }
                }
            }
        } else {
            yu1Var.j(this.o);
            yu1Var.R(this.q);
            int length2 = this.k.length;
            for (int i4 = 0; i4 < length2; i4++) {
                int i5 = i - this.q[i4];
                if (!z2 || this.s) {
                    this.m[i4] = i5;
                    this.k[i4] = this.o[i4];
                } else {
                    int[] iArr2 = this.m;
                    int iR2 = ul8.R(Math.abs(f)) + iArr2[i4];
                    if (iR2 <= i5) {
                        i5 = iR2;
                    }
                    iArr2[i4] = i5;
                }
            }
            while (true) {
                int iA1 = dbg.a0(this.m);
                if (iA1 == -1) {
                    return;
                }
                int[] iArr3 = this.m;
                if (iArr3[iA1] <= 0) {
                    return;
                }
                int i6 = this.k[iA1];
                if (i6 <= 0) {
                    iArr3[iA1] = 0;
                } else {
                    int iC = yu1Var.C(iA1, i6);
                    int iB2 = b(yu1Var, iA1, iC == yu1Var.C(iA1, this.o[iA1]) && f != 0.0f && Math.abs(f) >= ((float) this.q[iA1]), iC);
                    if (iB2 == -1) {
                        return;
                    } else {
                        n(yu1Var, iA1, iC, iB2);
                    }
                }
            }
        }
    }

    public final void j(yu1 yu1Var, float f) {
        e();
        boolean zA = yu1Var.a();
        am7 am7Var = this.a;
        if (zA) {
            int iH = yu1Var.h();
            w04 w04VarB = yu1Var.b();
            int i = w04VarB != null ? am7Var.i(w04VarB, iH) : 0;
            this.t = yu1Var.n();
            int iN = yu1Var.n();
            a3a a3aVar = this.f;
            if (f <= 0.0f) {
                yu1Var.j(this.o);
                yu1Var.R(this.q);
                int length = this.k.length;
                for (int i2 = 0; i2 < length; i2++) {
                    this.m[i2] = i - this.q[i2];
                    this.k[i2] = this.o[i2];
                }
                while (true) {
                    int iA0 = dbg.a0(this.m);
                    if (iA0 == -1 || this.m[iA0] <= 0) {
                        break;
                    }
                    int iC = yu1Var.C(iA0, this.k[iA0]);
                    if (iC == -1) {
                        this.m[iA0] = 0;
                    } else if (a3aVar.a(iC)) {
                        Object objB = a3aVar.b(iC);
                        objB.getClass();
                        n(yu1Var, iA0, iC, ((av1) objB).b);
                    } else {
                        this.m[iA0] = 0;
                    }
                }
                l(0, ze0.a1(this.k) - 1);
            } else {
                yu1Var.K(this.p);
                yu1Var.z(this.r);
                int length2 = this.k.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    this.n[i3] = i - this.r[i3];
                    this.l[i3] = this.p[i3];
                }
                while (true) {
                    int iA1 = dbg.a0(this.n);
                    if (iA1 == -1 || this.n[iA1] <= 0) {
                        break;
                    }
                    int iT = yu1Var.t(iA1, this.l[iA1]);
                    if (iT == -1 || yu1Var.y(this.l[iA1]) >= iN - 1) {
                        this.n[iA1] = 0;
                    } else if (a3aVar.a(iT)) {
                        Object objB2 = a3aVar.b(iT);
                        objB2.getClass();
                        m(yu1Var, iA1, iT, ((av1) objB2).b);
                    } else {
                        this.n[iA1] = 0;
                    }
                }
                l(ze0.Y0(this.l) + 1, iN - 1);
            }
        }
        if (yu1Var.a()) {
            int iH2 = yu1Var.h();
            w04 w04VarB2 = yu1Var.b();
            i(yu1Var, w04VarB2 != null ? am7Var.k(w04VarB2, iH2) : 0, f, f <= 0.0f);
        }
        this.g = f;
    }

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
    public final void k(yu1 yu1Var) {
        int[] iArr;
        int[] iArr2;
        e();
        boolean z = this.i;
        am7 am7Var = this.a;
        if (!z) {
            if (am7Var.e()) {
                w04 w04VarB = yu1Var.b();
                if ((w04VarB != null ? am7Var.k(w04VarB, yu1Var.h()) : 0) != 0) {
                    this.s = true;
                }
            }
            this.i = true;
        }
        int i = this.h;
        if (i != -1 && i != yu1Var.n()) {
            this.s = true;
            if (yu1Var.a()) {
                int iE = yu1Var.e();
                int length = this.k.length;
                for (int i2 = 0; i2 < length; i2++) {
                    int[] iArr3 = this.k;
                    int i3 = iArr3[i2];
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    iArr3[i2] = i3;
                    if (iE != -1) {
                        int[] iArr4 = this.l;
                        int i4 = iArr4[i2];
                        if (i4 > iE) {
                            i4 = iE;
                        }
                        iArr4[i2] = i4;
                    }
                }
                if (this.g <= 0.0f) {
                    l(yu1Var.l() + 1, this.t - 1);
                } else {
                    l(0, yu1Var.W() - 1);
                }
            }
        }
        this.t = yu1Var.n();
        if (yu1Var.a()) {
            int iN = yu1Var.N();
            for (int i5 = 0; i5 < iN; i5++) {
                int iV = yu1Var.v(i5);
                Object objU = yu1Var.U(i5);
                int iG = yu1Var.g(i5);
                int iW = yu1Var.w(i5);
                if (iV != -1) {
                    a3a a3aVar = this.f;
                    if (a3aVar.a(iV)) {
                        Object objB = a3aVar.b(iV);
                        objB.getClass();
                        int i6 = ((av1) objB).b;
                        Object objB2 = a3aVar.b(iV);
                        objB2.getClass();
                        Object obj = ((av1) objB2).a;
                        if (i6 != iG || (obj != av1.c && !e77.i(obj, objU))) {
                            this.s = true;
                        }
                    }
                    av1 av1Var = (av1) a3aVar.b(iV);
                    if (av1Var != null) {
                        av1Var.b = iG;
                        av1Var.a = objU;
                    } else {
                        av1Var = new av1();
                        av1Var.a = objU;
                        av1Var.b = iG;
                    }
                    a3aVar.j(iV, av1Var);
                    int[] iArr5 = this.k;
                    iArr5[iW] = Math.min(iArr5[iW], iV);
                    int[] iArr6 = this.l;
                    iArr6[iW] = Math.max(iArr6[iW], iV);
                    List list = (List) this.c.h(iV);
                    if (list != null) {
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((xm7) list.get(i7)).cancel();
                        }
                    }
                }
            }
            if (this.s) {
                boolean zE = am7Var.e();
                float f = this.g;
                if (zE) {
                    boolean z2 = f <= 0.0f;
                    if (yu1Var.a()) {
                        int iH = yu1Var.h();
                        w04 w04VarB2 = yu1Var.b();
                        i(yu1Var, w04VarB2 != null ? am7Var.k(w04VarB2, iH) : 0, 0.0f, z2);
                    }
                } else {
                    boolean z3 = f <= 0.0f;
                    if (yu1Var.a()) {
                        w04 w04VarB3 = yu1Var.b();
                        int iK = w04VarB3 != null ? am7Var.k(w04VarB3, yu1Var.h()) : 0;
                        if (z3) {
                            yu1Var.K(this.p);
                            yu1Var.z(this.r);
                            int length2 = this.k.length;
                            int i8 = 0;
                            while (true) {
                                iArr2 = this.l;
                                if (i8 >= length2) {
                                    break;
                                }
                                iArr2[i8] = this.p[i8];
                                this.n[i8] = iK - this.r[i8];
                                i8++;
                            }
                            l(ze0.Y0(iArr2) + 1, this.t - 1);
                        } else {
                            yu1Var.j(this.o);
                            yu1Var.R(this.q);
                            int length3 = this.k.length;
                            int i9 = 0;
                            while (true) {
                                iArr = this.k;
                                if (i9 >= length3) {
                                    break;
                                }
                                iArr[i9] = this.o[i9];
                                this.m[i9] = iK - this.q[i9];
                                i9++;
                            }
                            l(0, ze0.a1(iArr) - 1);
                        }
                    }
                }
                this.s = false;
            }
        } else {
            h();
        }
        this.h = yu1Var.n();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00f5 A[EDGE_INSN: B:102:0x00f5->B:59:0x00f5 BREAK  A[LOOP:4: B:45:0x00c1->B:58:0x00f2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[LOOP:0: B:5:0x0020->B:18:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f2 A[LOOP:4: B:45:0x00c1->B:58:0x00f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0063 A[EDGE_INSN: B:88:0x0063->B:20:0x0063 BREAK  A[LOOP:0: B:5:0x0020->B:18:0x0056], SYNTHETIC] */
    public final void l(int i, int i2) {
        char c;
        long j;
        long j2;
        long j3;
        char c2;
        int[] iArr;
        long[] jArr;
        int i3;
        char c3;
        int i4;
        b3a b3aVar = this.d;
        b3aVar.b();
        a3a a3aVar = this.c;
        int[] iArr2 = a3aVar.b;
        long[] jArr2 = a3aVar.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i5 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j4 = jArr2[i5];
                c = 7;
                j3 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i5 != length) {
                        break;
                        break;
                    }
                    i5++;
                } else {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((j4 & 255) < 128 && i <= (i4 = iArr2[(i5 << 3) + i7]) && i4 <= i2) {
                            b3aVar.a(i4);
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    } else if (i5 != length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
        }
        y2a y2aVar = this.e;
        int[] iArr3 = y2aVar.b;
        long[] jArr3 = y2aVar.a;
        int length2 = jArr3.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j5 = jArr3[i8];
                if ((((~j5) << c) & j5 & j3) != j3) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j5 & j2) < j) {
                            c3 = c;
                            int i11 = iArr3[(i8 << 3) + i10];
                            if (i <= i11 && i11 <= i2) {
                                b3aVar.a(i11);
                            }
                        } else {
                            c3 = c;
                        }
                        j5 >>= 8;
                        i10++;
                        c = c3;
                    }
                    c2 = c;
                    if (i9 != 8) {
                        break;
                    }
                } else {
                    c2 = c;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                c = c2;
            }
        } else {
            c2 = c;
        }
        a3a a3aVar2 = this.f;
        int[] iArr4 = a3aVar2.b;
        long[] jArr4 = a3aVar2.a;
        int length3 = jArr4.length - 2;
        if (length3 >= 0) {
            int i12 = 0;
            while (true) {
                long j6 = jArr4[i12];
                if ((((~j6) << c2) & j6 & j3) == j3) {
                    if (i12 != length3) {
                        break;
                        break;
                    }
                    i12++;
                } else {
                    int i13 = 8 - ((~(i12 - length3)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((j6 & j2) < j && i <= (i3 = iArr4[(i12 << 3) + i14]) && i3 <= i2) {
                            b3aVar.a(i3);
                        }
                        j6 >>= 8;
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
        int[] iArr5 = b3aVar.b;
        long[] jArr5 = b3aVar.a;
        int length4 = jArr5.length - 2;
        if (length4 < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j7 = jArr5[i15];
            if ((((~j7) << c2) & j7 & j3) != j3) {
                int i16 = 8 - ((~(i15 - length4)) >>> 31);
                int i17 = 0;
                while (i17 < i16) {
                    if ((j7 & j2) < j) {
                        int i18 = iArr5[(i15 << 3) + i17];
                        List list = (List) a3aVar.h(i18);
                        if (list != null) {
                            int size = list.size();
                            for (int i19 = 0; i19 < size; i19++) {
                                ((xm7) list.get(i19)).cancel();
                            }
                        }
                        int iC = y2aVar.c(i18);
                        if (iC >= 0) {
                            y2aVar.e--;
                            long[] jArr6 = y2aVar.a;
                            int i20 = y2aVar.d;
                            int i21 = iC >> 3;
                            int i22 = (iC & 7) << 3;
                            long j8 = (jArr6[i21] & (~(j2 << i22))) | (254 << i22);
                            jArr6[i21] = j8;
                            jArr6[(((iC - 7) & i20) + (i20 & 7)) >> 3] = j8;
                        }
                        a3aVar2.h(i18);
                    } else {
                        iArr5 = iArr5;
                        jArr5 = jArr5;
                    }
                    j7 >>= 8;
                    i17++;
                    iArr5 = iArr5;
                    jArr5 = jArr5;
                }
                iArr = iArr5;
                jArr = jArr5;
                if (i16 != 8) {
                    return;
                }
            } else {
                iArr = iArr5;
                jArr = jArr5;
            }
            if (i15 == length4) {
                return;
            }
            i15++;
            iArr5 = iArr;
            jArr5 = jArr;
        }
    }

    public final void m(yu1 yu1Var, int i, int i2, int i3) {
        if (this.k.length <= 1 || !yu1Var.V(i2)) {
            this.l[i] = i2;
            int[] iArr = this.n;
            iArr[i] = iArr[i] - i3;
            return;
        }
        Integer numZ0 = ze0.Z0(this.n);
        int iIntValue = (numZ0 != null ? numZ0.intValue() : 0) - i3;
        int length = this.k.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.l[i4] = i2;
            this.n[i4] = iIntValue;
        }
    }

    public final void n(yu1 yu1Var, int i, int i2, int i3) {
        if (this.k.length <= 1 || !yu1Var.V(i2)) {
            this.k[i] = i2;
            int[] iArr = this.m;
            iArr[i] = iArr[i] - i3;
            return;
        }
        Integer numZ0 = ze0.Z0(this.m);
        int iIntValue = (numZ0 != null ? numZ0.intValue() : 0) - i3;
        int length = this.k.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.k[i4] = i2;
            this.m[i4] = iIntValue;
        }
    }

    @Override // defpackage.xu1
    public final void a() {
    }
}
