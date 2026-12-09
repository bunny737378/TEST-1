package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fp7 implements yqd {
    public static final pq6 w = rn3.H(new dp7(0), new et6(21));
    public boolean a;
    public yo7 b;
    public final bi4 c;
    public final f4b d = new f4b(zo7.a, pp6.H);
    public final f4b e;
    public final f4b f;
    public ci7 g;
    public final bo7 h;
    public final lu0 i;
    public final p26 j;
    public boolean k;
    public final dy3 l;
    public final boolean m;
    public final ym7 n;
    public float o;
    public final c3a p;
    public final vm7 q;
    public final im7 r;
    public final e4a s;
    public final iv t;
    public final e4a u;
    public final pq6 v;

    public fp7(int[] iArr, int[] iArr2) {
        this.c = new bi4(iArr, iArr2, new eb1(2, this, fp7.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0, (byte) 7));
        Boolean bool = Boolean.FALSE;
        this.e = tl8.B(bool);
        this.f = tl8.B(bool);
        this.h = new bo7(this, (byte) 1);
        this.i = new lu0();
        this.j = new p26((byte) 16);
        this.l = new dy3(new or4(this, (byte) 23));
        this.m = true;
        this.n = new ym7(null);
        a3a a3aVar = q47.a;
        new a3a();
        this.p = new c3a();
        this.q = new vm7();
        this.r = new im7();
        this.s = nal.h();
        this.t = new iv((byte) 4);
        this.u = nal.h();
        this.v = new pq6((byte) 3);
    }

    @Override // defpackage.yqd
    public final boolean a() {
        return this.l.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r6.l.b(r7, r8, r0) == r5) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.yqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.k4a r7, defpackage.ut5 r8, defpackage.ja3 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.ep7
            if (r0 == 0) goto L13
            r0 = r9
            ep7 r0 = (defpackage.ep7) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            ep7 r0 = new ep7
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.z
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r9)
            goto L69
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            ojg r7 = r0.w
            r8 = r7
            ut5 r8 = (defpackage.ut5) r8
            k4a r7 = r0.v
            defpackage.d26.N(r9)
            goto L5a
        L3c:
            defpackage.d26.N(r9)
            f4b r9 = r6.d
            java.lang.Object r9 = r9.getValue()
            yo7 r1 = defpackage.zo7.a
            if (r9 != r1) goto L5a
            r0.v = r7
            r9 = r8
            ojg r9 = (defpackage.ojg) r9
            r0.w = r9
            r0.z = r4
            lu0 r9 = r6.i
            java.lang.Object r9 = r9.g(r0)
            if (r9 == r5) goto L68
        L5a:
            r0.v = r2
            r0.w = r2
            r0.z = r3
            dy3 r6 = r6.l
            java.lang.Object r6 = r6.b(r7, r8, r0)
            if (r6 != r5) goto L69
        L68:
            return r5
        L69:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp7.b(k4a, ut5, ja3):java.lang.Object");
    }

    @Override // defpackage.yqd
    public final boolean c() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final boolean d() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final float e(float f) {
        return this.l.e(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [int[], java.io.Serializable] */
    public final void f(yo7 yo7Var, boolean z, boolean z2) {
        Object obj;
        gt5 gt5VarE;
        lo7 lo7Var;
        bi4 bi4Var = this.c;
        pq6 pq6Var = this.v;
        boolean z3 = true;
        if (z) {
            g();
            this.a = true;
        } else if (this.a) {
            this.b = yo7Var;
            syf syfVarR = xw2.r();
            gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                if (pq6Var.B() && Arrays.equals(yo7Var.a, (int[]) bi4Var.c) && Arrays.equals(yo7Var.b, (int[]) bi4Var.e)) {
                    pq6Var.K();
                }
                return;
            } finally {
                xw2.x(syfVarR, syfVarU, gt5VarE);
            }
        }
        float f = this.o;
        float f2 = yo7Var.c;
        int[] iArr = yo7Var.a;
        ?? r7 = yo7Var.b;
        this.o = f - f2;
        this.d.setValue(yo7Var);
        if (z2) {
            bi4Var.e = r7;
            ((c4b) bi4Var.f).i(bi4.c((int[]) bi4Var.c, r7));
        } else {
            bi4Var.getClass();
            int iB = bi4.b(iArr);
            List list = yo7Var.n;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = list.get(i);
                if (((ap7) obj).a == iB) {
                    break;
                } else {
                    i++;
                }
            }
            ap7 ap7Var = (ap7) obj;
            bi4Var.g = ap7Var != null ? ap7Var.b : null;
            ((qm7) bi4Var.h).b(iB);
            if (bi4Var.a || yo7Var.m > 0) {
                bi4Var.a = true;
                syf syfVarR2 = xw2.r();
                gt5VarE = syfVarR2 != null ? syfVarR2.e() : null;
                syf syfVarU2 = xw2.u(syfVarR2);
                try {
                    bi4Var.c = iArr;
                    ((c4b) bi4Var.d).i(bi4.b(iArr));
                    bi4Var.e = r7;
                    ((c4b) bi4Var.f).i(bi4.c(iArr, r7));
                    xw2.x(syfVarR2, syfVarU2, gt5VarE);
                } catch (Throwable th) {
                    xw2.x(syfVarR2, syfVarU2, gt5VarE);
                    throw th;
                }
            }
            if (this.m && (lo7Var = yo7Var.l) != null) {
                qv4 qv4Var = lo7Var.b;
                qv4Var.v = yo7Var;
                lo7Var.a.k(qv4Var);
            }
        }
        if (iArr[0] == 0 && r7[0] <= 0) {
            z3 = false;
        }
        this.f.setValue(Boolean.valueOf(z3));
        this.e.setValue(Boolean.valueOf(yo7Var.f));
        if (z) {
            pq6Var.M(yo7Var.e, yo7Var.k, yo7Var.u);
        }
    }

    public final lo7 g() {
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            return ((yo7) this.d.getValue()).l;
        } finally {
            xw2.x(syfVarR, syfVarU, gt5VarE);
        }
    }

    public final yo7 h() {
        return (yo7) this.d.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Type inference failed for: r3v8, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v7, types: [int[], java.io.Serializable] */
    public final void i(int i, int i2) {
        ap7 ap7Var;
        int i3;
        bi4 bi4Var = this.c;
        c4b c4bVar = (c4b) bi4Var.d;
        c4b c4bVar2 = (c4b) bi4Var.f;
        int i4 = 0;
        boolean z = (c4bVar.h() == i && c4bVar2.h() == i2) ? false : true;
        if (z) {
            im7 im7Var = this.r;
            im7Var.e();
            im7Var.b = null;
            im7Var.c = -1;
            lo7 lo7VarG = g();
            if (lo7VarG != null) {
                lo7VarG.h();
            }
        }
        yo7 yo7Var = (yo7) this.d.getValue();
        yo7 yo7Var2 = zo7.a;
        List list = yo7Var.n;
        if (list.isEmpty()) {
            ap7Var = null;
        } else {
            int i5 = ((ap7) ql2.K0(list)).a;
            if (i > ((ap7) ql2.S0(list)).a || i5 > i) {
                ap7Var = null;
            } else {
                List list2 = yo7Var.n;
                int size = list2.size();
                bn1.T(list2.size(), size);
                int i6 = size - 1;
                int i7 = 0;
                while (true) {
                    if (i7 > i6) {
                        i3 = -(i7 + 1);
                        break;
                    }
                    i3 = (i7 + i6) >>> 1;
                    int i8 = ((ap7) list2.get(i3)).a - i;
                    if (i8 >= 0) {
                        if (i8 <= 0) {
                            break;
                        } else {
                            i6 = i3 - 1;
                        }
                    } else {
                        i7 = i3 + 1;
                    }
                }
                ap7Var = (ap7) ql2.N0(i3, list);
            }
        }
        if (ap7Var == null || !z) {
            int[] iArr = (int[]) ((eb1) bi4Var.b).p(Integer.valueOf(i), Integer.valueOf(((int[]) bi4Var.c).length));
            int length = iArr.length;
            ?? r6 = new int[length];
            while (i4 < length) {
                r6[i4] = i2;
                i4++;
            }
            bi4Var.c = iArr;
            ((c4b) bi4Var.d).i(bi4.b(iArr));
            bi4Var.e = r6;
            c4bVar2.i(bi4.c(iArr, r6));
            ((qm7) bi4Var.h).b(i);
            bi4Var.g = null;
        } else {
            dsa dsaVar = yo7Var.v;
            int[] iArr2 = yo7Var.b;
            long j = ap7Var.w;
            int i9 = ((int) (dsaVar == dsa.q ? j & 4294967295L : j >> 32)) + i2;
            int length2 = iArr2.length;
            ?? r3 = new int[length2];
            while (i4 < length2) {
                r3[i4] = iArr2[i4] + i9;
                i4++;
            }
            bi4Var.e = r3;
            c4bVar2.i(bi4.c((int[]) bi4Var.c, r3));
        }
        ci7 ci7Var = this.g;
        if (ci7Var != null) {
            ci7Var.l();
        }
    }
}
