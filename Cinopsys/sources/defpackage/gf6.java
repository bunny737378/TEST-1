package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gf6 {
    public final dh7 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final p3a f = new p3a();
    public final lca g = new lca();
    public final f3a h = new f3a(10);

    public gf6(dh7 dh7Var) {
        this.a = dh7Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    public final void a(long j, List list, boolean z) {
        f3a f3aVar;
        long[] jArr;
        yba ybaVar;
        Object objD;
        Object obj;
        int size = list.size();
        lca lcaVar = this.g;
        lca lcaVar2 = lcaVar;
        boolean z2 = true;
        int i = 0;
        while (true) {
            f3aVar = this.h;
            if (i >= size) {
                break;
            }
            rr9 rr9Var = (rr9) list.get(i);
            if (rr9Var.F) {
                rr9Var.E = new ik5(this, rr9Var, (byte) 6);
                if (z2) {
                    h4a h4aVar = lcaVar2.a;
                    Object[] objArr = h4aVar.q;
                    int i2 = h4aVar.u;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i3];
                        if (((yba) obj).c.equals(rr9Var)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    ybaVar = (yba) obj;
                    if (ybaVar != null) {
                        ybaVar.j = true;
                        ybaVar.d.a(j);
                        if (z) {
                            Object objD2 = f3aVar.d(j);
                            if (objD2 == null) {
                                objD2 = new p3a();
                                f3aVar.g(j, objD2);
                            }
                            ((p3a) objD2).b(ybaVar);
                        }
                    } else {
                        z2 = false;
                        ybaVar = new yba(rr9Var);
                        ybaVar.d.a(j);
                        if (z) {
                            objD = f3aVar.d(j);
                            if (objD == null) {
                                objD = new p3a();
                                f3aVar.g(j, objD);
                            }
                            ((p3a) objD).b(ybaVar);
                        }
                        lcaVar2.a.b(ybaVar);
                    }
                } else {
                    ybaVar = new yba(rr9Var);
                    ybaVar.d.a(j);
                    if (z) {
                        objD = f3aVar.d(j);
                        if (objD == null) {
                            objD = new p3a();
                            f3aVar.g(j, objD);
                        }
                        ((p3a) objD).b(ybaVar);
                    }
                    lcaVar2.a.b(ybaVar);
                }
                lcaVar2 = ybaVar;
            }
            i++;
        }
        if (z) {
            long[] jArr2 = f3aVar.b;
            Object[] objArr2 = f3aVar.c;
            long[] jArr3 = f3aVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((255 & j2) < 128) {
                                int i8 = (i4 << 3) + i7;
                                long j3 = jArr2[i8];
                                p3a p3aVar = (p3a) objArr2[i8];
                                h4a h4aVar2 = lcaVar.a;
                                Object[] objArr3 = h4aVar2.q;
                                int i9 = h4aVar2.u;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ((yba) objArr3[i10]).f(j3, p3aVar);
                                }
                            }
                            j2 >>= i5;
                            i7++;
                            i5 = i5;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr2 = jArr;
                }
            }
        }
        f3aVar.a();
    }

    public final boolean b(q67 q67Var, boolean z) {
        lca lcaVar = this.g;
        h4a h4aVar = lcaVar.a;
        if (!lcaVar.a(q67Var.c(), this.a, q67Var, z)) {
            return false;
        }
        boolean z2 = true;
        this.b = true;
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((yba) objArr[i2]).e(q67Var, z) || z3;
        }
        Object[] objArr2 = h4aVar.q;
        int i3 = h4aVar.u;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((yba) objArr2[i4]).d(q67Var) || z4;
        }
        lcaVar.b(q67Var);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.b = false;
        if (this.e) {
            this.e = false;
            p3a p3aVar = this.f;
            int i5 = p3aVar.b;
            for (int i6 = 0; i6 < i5; i6++) {
                d((rr9) p3aVar.h(i6));
            }
            p3aVar.e();
        }
        if (this.c) {
            this.c = false;
            c();
        }
        if (this.d) {
            this.d = false;
            lcaVar.a.i();
        }
        return z2;
    }

    public final void c() {
        if (this.b) {
            this.c = true;
            return;
        }
        lca lcaVar = this.g;
        h4a h4aVar = lcaVar.a;
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            ((yba) objArr[i2]).c();
        }
        if (this.d) {
            this.d = true;
        } else {
            lcaVar.a.i();
        }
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
    public final void d(rr9 rr9Var) {
        if (this.b) {
            this.e = true;
            this.f.b(rr9Var);
            return;
        }
        lca lcaVar = this.g;
        p3a p3aVar = lcaVar.b;
        p3aVar.e();
        p3aVar.b(lcaVar);
        while (p3aVar.k()) {
            lca lcaVar2 = (lca) p3aVar.m(p3aVar.b - 1);
            int i = 0;
            while (true) {
                h4a h4aVar = lcaVar2.a;
                if (i < h4aVar.u) {
                    yba ybaVar = (yba) h4aVar.q[i];
                    if (ybaVar.c.equals(rr9Var)) {
                        lcaVar2.a.l(ybaVar);
                        ybaVar.c();
                    } else {
                        p3aVar.b(ybaVar);
                        i++;
                    }
                }
            }
        }
    }
}
