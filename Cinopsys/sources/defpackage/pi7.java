package defpackage;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class pi7 implements g03 {
    public final hi7 A;
    public final y3a B;
    public final ydg C;
    public final y3a D;
    public final h4a E;
    public int F;
    public int G;
    public final String H;
    public final ci7 q;
    public l13 t;
    public zdg u;
    public int v;
    public int w;
    public final y3a x;
    public final y3a y;
    public final ki7 z;

    public pi7(ci7 ci7Var, zdg zdgVar) {
        this.q = ci7Var;
        this.u = zdgVar;
        long[] jArr = cod.a;
        this.x = new y3a();
        this.y = new y3a();
        this.z = new ki7(this);
        this.A = new hi7(this);
        this.B = new y3a();
        this.C = new ydg();
        this.D = new y3a();
        this.E = new h4a(0, new Object[16]);
        this.H = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void d(ii7 ii7Var) {
        r7b r7bVar = ii7Var.f;
        if (r7bVar != null) {
            r7bVar.c();
            ii7Var.f = null;
            r13 r13Var = ii7Var.c;
            if (r13Var != null) {
                r13Var.a();
            }
            ii7Var.c = null;
        }
    }

    public final void a(ii7 ii7Var, boolean z) {
        r7b r7bVar = ii7Var.f;
        if (r7bVar != null) {
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                ci7 ci7Var = this.q;
                ci7Var.J = true;
                if (z) {
                    while (!r7bVar.f()) {
                        r7bVar.j(new vm4((byte) 3));
                    }
                }
                r7bVar.a();
                ii7Var.f = null;
                ci7Var.J = false;
                xw2.x(syfVarR, syfVarU, gt5VarE);
            } catch (Throwable th) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:5:0x0014->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:18:0x0052 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004f], SYNTHETIC] */
    @Override // defpackage.g03
    public final void b() {
        r13 r13Var;
        ci7 ci7Var = this.q;
        ci7Var.J = true;
        y3a y3aVar = this.x;
        Object[] objArr = y3aVar.c;
        long[] jArr = y3aVar.a;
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
                        if ((255 & j) < 128 && (r13Var = ((ii7) objArr[(i << 3) + i3]).c) != null) {
                            r13Var.a();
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
        ci7Var.T();
        ci7Var.J = false;
        y3aVar.a();
        this.y.a();
        this.G = 0;
        this.F = 0;
        this.B.a();
        h();
    }

    @Override // defpackage.g03
    public final void c() {
        j(true);
    }

    public final vdg e(Object obj) {
        return !this.q.J() ? new ni7() : new oi7(this, obj);
    }

    public final void f(int i) {
        boolean z;
        boolean z2 = false;
        this.F = 0;
        List listP = this.q.p();
        g4a g4aVar = (g4a) listP;
        int i2 = (g4aVar.q.u - this.G) - 1;
        if (i <= i2) {
            this.C.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object objG = this.x.g((ci7) g4aVar.get(i3));
                    objG.getClass();
                    this.C.q.a(((ii7) objG).a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.u.b(this.C);
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            z = false;
            while (i2 >= i) {
                try {
                    ci7 ci7Var = (ci7) ((g4a) listP).get(i2);
                    Object objG2 = this.x.g(ci7Var);
                    objG2.getClass();
                    ii7 ii7Var = (ii7) objG2;
                    Object obj = ii7Var.a;
                    if (this.C.q.c(obj)) {
                        this.F++;
                        if (((Boolean) ii7Var.g.getValue()).booleanValue()) {
                            gi7 gi7Var = ci7Var.Z;
                            va9 va9Var = gi7Var.p;
                            ai7 ai7Var = ai7.u;
                            va9Var.D = ai7Var;
                            ug8 ug8Var = gi7Var.q;
                            if (ug8Var != null) {
                                ug8Var.B = ai7Var;
                            }
                            m(ii7Var, false);
                            if (ii7Var.h) {
                                z = true;
                            }
                        }
                    } else {
                        ci7 ci7Var2 = this.q;
                        ci7Var2.J = true;
                        this.x.k(ci7Var);
                        r13 r13Var = ii7Var.c;
                        if (r13Var != null) {
                            r13Var.a();
                        }
                        this.q.U(i2, 1);
                        ci7Var2.J = false;
                    }
                    this.y.k(obj);
                    i2--;
                } catch (Throwable th) {
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    throw th;
                }
            }
            xw2.x(syfVarR, syfVarU, gt5VarE);
        } else {
            z = false;
        }
        if (z) {
            synchronized (xyf.d) {
                z3a z3aVar = xyf.k.h;
                if (z3aVar != null && z3aVar.h()) {
                    z2 = true;
                }
            }
            if (z2) {
                xyf.c();
            }
        }
        h();
    }

    public final void g(Object obj) {
        h();
        ci7 ci7Var = (ci7) this.B.k(obj);
        ci7 ci7Var2 = this.q;
        if (ci7Var != null) {
            if (this.G <= 0) {
                j17.c("No pre-composed items to dispose");
            }
            int iK = ((g4a) ci7Var2.p()).q.k(ci7Var);
            if (iK < ((g4a) ci7Var2.p()).q.u - this.G) {
                j17.c("Item is not in pre-composed item range");
            }
            this.F++;
            this.G--;
            ii7 ii7Var = (ii7) this.x.g(ci7Var);
            if (ii7Var != null) {
                d(ii7Var);
            }
            int i = (((g4a) ci7Var2.p()).q.u - this.G) - this.F;
            k(iK, i);
            f(i);
        }
        if (this.E.j(obj)) {
            ci7.Z(ci7Var2, true, 6);
        }
    }

    public final void h() {
        int i = ((g4a) this.q.p()).q.u;
        int i2 = this.x.e;
        if (i2 != i) {
            j17.a("Inconsistency between the count of nodes tracked by the state (" + i2 + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        int i3 = this.F;
        int i4 = this.G;
        if ((i - i3) - i4 < 0) {
            StringBuilder sbS = cg5.s(i, i3, "Incorrect state. Total children ", ". Reusable children ", ". Precomposed children ");
            sbS.append(i4);
            j17.a(sbS.toString());
        }
        int i5 = this.B.e;
        int i6 = this.G;
        if (i5 == i6) {
            return;
        }
        j17.a("Incorrect state. Precomposed children " + i6 + ". Map size " + i5);
    }

    @Override // defpackage.g03
    public final void i() {
        j(false);
    }

    public final void j(boolean z) {
        this.G = 0;
        this.B.a();
        List listP = this.q.p();
        int i = ((g4a) listP).q.u;
        if (this.F != i) {
            this.F = i;
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    ci7 ci7Var = (ci7) ((g4a) listP).get(i2);
                    ii7 ii7Var = (ii7) this.x.g(ci7Var);
                    if (ii7Var != null && ((Boolean) ii7Var.g.getValue()).booleanValue()) {
                        gi7 gi7Var = ci7Var.Z;
                        va9 va9Var = gi7Var.p;
                        ai7 ai7Var = ai7.u;
                        va9Var.D = ai7Var;
                        ug8 ug8Var = gi7Var.q;
                        if (ug8Var != null) {
                            ug8Var.B = ai7Var;
                        }
                        m(ii7Var, z);
                        ii7Var.a = v7h.c;
                    }
                } catch (Throwable th) {
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    throw th;
                }
            }
            xw2.x(syfVarR, syfVarU, gt5VarE);
            this.y.a();
        }
        h();
    }

    public final void k(int i, int i2) {
        ci7 ci7Var = this.q;
        ci7Var.J = true;
        ci7Var.N(i, i2, 1);
        ci7Var.J = false;
    }

    public final void l(Object obj, ut5 ut5Var, boolean z) {
        ci7 ci7Var = this.q;
        if (ci7Var.J()) {
            h();
            if (this.y.c(obj)) {
                return;
            }
            this.D.k(obj);
            y3a y3aVar = this.B;
            Object objG = y3aVar.g(obj);
            if (objG == null) {
                objG = o(obj);
                if (objG != null) {
                    k(((g4a) ci7Var.p()).q.k(objG), ((g4a) ci7Var.p()).q.u);
                    this.G++;
                } else {
                    int i = ((g4a) ci7Var.p()).q.u;
                    ci7 ci7Var2 = new ci7(2);
                    ci7Var.J = true;
                    ci7Var.C(i, ci7Var2);
                    ci7Var.J = false;
                    this.G++;
                    objG = ci7Var2;
                }
                y3aVar.m(obj, objG);
            }
            n((ci7) objG, obj, z, ut5Var);
        }
    }

    public final void m(ii7 ii7Var, boolean z) {
        r13 r13Var;
        if (z || !ii7Var.h) {
            ii7Var.g = tl8.B(Boolean.FALSE);
        } else {
            ii7Var.g.setValue(Boolean.FALSE);
        }
        if (ii7Var.f != null) {
            d(ii7Var);
            return;
        }
        if (z) {
            r13 r13Var2 = ii7Var.c;
            if (r13Var2 != null) {
                r13Var2.p();
                return;
            }
            return;
        }
        gua guaVarM18getOutOfFrameExecutor = ((gt) fi7.a(this.q)).m18getOutOfFrameExecutor();
        if (guaVarM18getOutOfFrameExecutor != null) {
            ((gt) guaVarM18getOutOfFrameExecutor).H(new ok5((Object) ii7Var, (byte) 10));
        } else {
            if (ii7Var.h || (r13Var = ii7Var.c) == null) {
                return;
            }
            r13Var.p();
        }
    }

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
    public final void n(ci7 ci7Var, Object obj, boolean z, ut5 ut5Var) {
        boolean z2;
        y3a y3aVar = this.x;
        Object objG = y3aVar.g(ci7Var);
        Object obj2 = objG;
        if (objG == null) {
            cz2 cz2Var = nal.c;
            ii7 ii7Var = new ii7();
            ii7Var.a = obj;
            ii7Var.b = cz2Var;
            ii7Var.c = null;
            ii7Var.g = tl8.B(Boolean.TRUE);
            y3aVar.m(ci7Var, ii7Var);
            obj2 = ii7Var;
        }
        ii7 ii7Var2 = (ii7) obj2;
        boolean z3 = ii7Var2.b != ut5Var;
        if (ii7Var2.f != null) {
            if (z3) {
                d(ii7Var2);
            } else if (z) {
                return;
            } else {
                a(ii7Var2, true);
            }
        }
        r13 r13Var = ii7Var2.c;
        if (r13Var != null) {
            synchronized (r13Var.v) {
                z2 = r13Var.G.e > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || ii7Var2.d) {
            ii7Var2.b = ut5Var;
            if (ii7Var2.f != null) {
                j17.a("new subcompose call while paused composition is still active");
            }
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                ci7 ci7Var2 = this.q;
                ci7Var2.J = true;
                r13 r13Var2 = ii7Var2.c;
                l13 l13Var = this.t;
                if (l13Var == null) {
                    j17.d("parent composition reference not set");
                    throw new wv2();
                }
                if (r13Var2 == null || r13Var2.x()) {
                    if (z) {
                        ViewGroup.LayoutParams layoutParams = tfk.a;
                        r13Var2 = n7b.o(new xli(ci7Var), l13Var);
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = tfk.a;
                        r13Var2 = new r13(l13Var, new xli(ci7Var));
                    }
                }
                ii7Var2.c = r13Var2;
                ut5 cz2Var2 = ii7Var2.b;
                if (((gt) fi7.a(this.q)).m18getOutOfFrameExecutor() != null) {
                    ii7Var2.h = false;
                } else {
                    ii7Var2.h = true;
                    cz2Var2 = new cz2(1524156494, true, new oa0(ii7Var2, cz2Var2, (byte) 9));
                }
                if (z) {
                    if (ii7Var2.e) {
                        r13Var2.m();
                        r13Var2.t();
                        ii7Var2.f = r13Var2.o(true, cz2Var2);
                    } else {
                        ii7Var2.f = r13Var2.o(r13Var2.m(), cz2Var2);
                    }
                } else if (ii7Var2.e) {
                    r13Var2.m();
                    r13Var2.t();
                    uu5 uu5Var = r13Var2.O;
                    uu5Var.z = 0;
                    uu5Var.y = true;
                    r13Var2.q.a(r13Var2, cz2Var2);
                    if (uu5Var.G || uu5Var.z != 0) {
                        gpb.a("Cannot disable reuse from root if it was caused by other groups");
                    }
                    uu5Var.z = -1;
                    uu5Var.y = false;
                } else {
                    r13Var2.C(cz2Var2);
                }
                ii7Var2.e = false;
                ci7Var2.J = false;
                xw2.x(syfVarR, syfVarU, gt5VarE);
                ii7Var2.d = false;
            } catch (Throwable th) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                throw th;
            }
        }
    }

    public final ci7 o(Object obj) {
        y3a y3aVar;
        int i;
        if (this.F == 0) {
            return null;
        }
        g4a g4aVar = (g4a) this.q.p();
        int i2 = g4aVar.q.u - this.G;
        int i3 = i2 - this.F;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            y3aVar = this.x;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object objG = y3aVar.g((ci7) g4aVar.get(i5));
            objG.getClass();
            if (e77.i(((ii7) objG).a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                Object objG2 = y3aVar.g((ci7) g4aVar.get(i4));
                objG2.getClass();
                ii7 ii7Var = (ii7) objG2;
                Object obj2 = ii7Var.a;
                if (obj2 == v7h.c || this.u.j(obj, obj2)) {
                    ii7Var.a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            k(i5, i3);
        }
        this.F--;
        ci7 ci7Var = (ci7) g4aVar.get(i3);
        Object objG3 = y3aVar.g(ci7Var);
        objG3.getClass();
        ii7 ii7Var2 = (ii7) objG3;
        ii7Var2.g = tl8.B(Boolean.TRUE);
        ii7Var2.e = true;
        ii7Var2.d = true;
        return ci7Var;
    }
}
