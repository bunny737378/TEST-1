package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w43 implements t43 {
    public final ymb q;
    public final ymb t;
    public final ae0 u = new ae0((byte) 13);
    public final ThreadLocal v = new ThreadLocal();
    public volatile boolean w;
    public final long x;

    public w43(wd1 wd1Var, int i) {
        xw2 xw2Var = uk4.t;
        this.x = bki.d0(30, yk4.SECONDS);
        this.q = new ymb(4, new il2(wd1Var, null, (byte) 1));
        this.t = new ymb(1, wd1Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.w) {
            return;
        }
        this.w = true;
        this.q.c();
        this.t.c();
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0146  */
    /* JADX WARN: Code duplicated, block: B:63:0x0152 A[Catch: all -> 0x01ac, TRY_LEAVE, TryCatch #2 {all -> 0x01ac, blocks: (B:57:0x012d, B:61:0x0147, B:63:0x0152, B:69:0x01a0, B:70:0x01a7), top: B:90:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0184  */
    /* JADX WARN: Code duplicated, block: B:68:0x019f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a0 A[Catch: all -> 0x01ac, TRY_ENTER, TryCatch #2 {all -> 0x01ac, blocks: (B:57:0x012d, B:61:0x0147, B:63:0x0152, B:69:0x01a0, B:70:0x01a7), top: B:90:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // defpackage.t43
    public final Object s(boolean z, ut5 ut5Var, la3 la3Var) throws Throwable {
        v43 v43Var;
        o1d o1dVar;
        o1d o1dVar2;
        o1d o1dVar3;
        ymb ymbVar;
        Object objB;
        ut5 ut5Var2;
        ae0 ae0Var;
        yb3 yb3Var;
        ymb ymbVar2;
        o1d o1dVar4;
        o1d o1dVar5;
        Object obj;
        Object objT;
        o1d o1dVar6;
        ymb ymbVar3;
        o1d o1dVar7;
        oca ocaVar;
        ha haVar;
        boolean z2 = z;
        if (la3Var instanceof v43) {
            v43Var = (v43) la3Var;
            int i = v43Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                v43Var.F = i - Integer.MIN_VALUE;
            } else {
                v43Var = new v43(this, la3Var);
            }
        } else {
            v43Var = new v43(this, la3Var);
        }
        Object obj2 = v43Var.D;
        jc3 jc3Var = jc3.q;
        char c = 1;
        ja3 ja3Var = null;
        switch (v43Var.F) {
            case 0:
                d26.N(obj2);
                if (this.w) {
                    q7b.j0(21, "Connection pool is closed");
                    throw null;
                }
                inb inbVar = (inb) this.v.get();
                if (inbVar == null) {
                    yb3 yb3Var2 = v43Var.t;
                    yb3Var2.getClass();
                    q43 q43Var = (q43) yb3Var2.R(this.u);
                    inbVar = q43Var != null ? q43Var.t : null;
                }
                if (inbVar == null) {
                    ymb ymbVar4 = z2 ? this.q : this.t;
                    o1dVar = new o1d();
                    o1dVar2 = new o1d();
                    try {
                        yb3 yb3Var3 = v43Var.t;
                        yb3Var3.getClass();
                        ae0 ae0Var2 = this.u;
                        long j = this.x;
                        w10 w10Var = new w10((Object) this, z2, (Object) yb3Var3, (byte) (c == true ? 1 : 0));
                        v43Var.w = ut5Var;
                        v43Var.x = ymbVar4;
                        v43Var.y = o1dVar;
                        v43Var.z = o1dVar2;
                        v43Var.A = yb3Var3;
                        v43Var.B = o1dVar2;
                        v43Var.C = ae0Var2;
                        v43Var.v = z2;
                        v43Var.F = 3;
                        objB = ymbVar4.b(j, w10Var, v43Var);
                        if (objB != jc3Var) {
                            ut5Var2 = ut5Var;
                            ae0Var = ae0Var2;
                            yb3Var = yb3Var3;
                            ymbVar2 = ymbVar4;
                            o1dVar4 = o1dVar2;
                            try {
                                e53 e53Var = (e53) objB;
                                e53Var.getClass();
                                yb3Var.getClass();
                                e53Var.u = yb3Var;
                                e53Var.v = new Throwable();
                                o1dVar4.q = new inb(ae0Var, e53Var, this.q == this.t && z2);
                                obj = o1dVar2.q;
                                if (obj != null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                inb inbVar2 = (inb) obj;
                                yb3 yb3VarG = i53.G(new q43(this.u, inbVar2), new z7h(inbVar2, this.v));
                                a0 a0Var = new a0((byte) 29, ja3Var, (Object) ut5Var2, (Object) o1dVar2);
                                v43Var.w = ymbVar2;
                                v43Var.x = o1dVar;
                                v43Var.y = o1dVar2;
                                v43Var.z = null;
                                v43Var.A = null;
                                v43Var.B = null;
                                v43Var.C = null;
                                v43Var.F = 4;
                                objT = i53.T(yb3VarG, a0Var, v43Var);
                                if (objT != jc3Var) {
                                    o1dVar6 = o1dVar;
                                    ymbVar3 = ymbVar2;
                                    obj2 = objT;
                                    o1dVar7 = o1dVar2;
                                    ocaVar = oca.t;
                                    haVar = new ha(o1dVar7, o1dVar6, ymbVar3, ja3Var, (byte) 7);
                                    v43Var.w = obj2;
                                    v43Var.x = null;
                                    v43Var.y = null;
                                    v43Var.F = 5;
                                    if (i53.T(ocaVar, haVar, v43Var) != jc3Var) {
                                        return obj2;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                o1dVar3 = o1dVar;
                                ymbVar = ymbVar2;
                                o1dVar5 = o1dVar2;
                                try {
                                    o1dVar3.q = th;
                                    throw th;
                                } catch (Throwable th2) {
                                    oca ocaVar2 = oca.t;
                                    ha haVar2 = new ha(o1dVar5, o1dVar3, ymbVar, ja3Var, (byte) 7);
                                    v43Var.w = th2;
                                    v43Var.x = null;
                                    v43Var.y = null;
                                    v43Var.z = null;
                                    v43Var.A = null;
                                    v43Var.B = null;
                                    v43Var.C = null;
                                    v43Var.F = 6;
                                    if (i53.T(ocaVar2, haVar2, v43Var) != jc3Var) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        o1dVar3 = o1dVar;
                        ymbVar = ymbVar4;
                        o1dVar5 = o1dVar2;
                        o1dVar3.q = th;
                        throw th;
                    }
                } else {
                    if (!z2 && inbVar.c) {
                        q7b.j0(1, "Cannot upgrade connection from reader to writer");
                        throw null;
                    }
                    yb3 yb3Var4 = v43Var.t;
                    yb3Var4.getClass();
                    if (yb3Var4.R(this.u) == null) {
                        yb3 yb3VarG2 = i53.G(new q43(this.u, inbVar), new z7h(inbVar, this.v));
                        a0 a0Var2 = new a0((byte) 28, ja3Var, (Object) ut5Var, (Object) inbVar);
                        v43Var.F = 1;
                        Object objT2 = i53.T(yb3VarG2, a0Var2, v43Var);
                        if (objT2 != jc3Var) {
                            return objT2;
                        }
                    } else {
                        v43Var.F = 2;
                        Object objP = ut5Var.p(inbVar, v43Var);
                        if (objP != jc3Var) {
                            return objP;
                        }
                    }
                }
                return jc3Var;
            case 1:
            case 2:
                d26.N(obj2);
                return obj2;
            case 3:
                z2 = v43Var.v;
                ae0Var = v43Var.C;
                o1dVar4 = v43Var.B;
                yb3 yb3Var5 = v43Var.A;
                o1dVar5 = v43Var.z;
                o1dVar3 = v43Var.y;
                ymbVar = (ymb) v43Var.x;
                ut5Var2 = (ut5) v43Var.w;
                try {
                    d26.N(obj2);
                    objB = obj2;
                    o1dVar = o1dVar3;
                    yb3Var = yb3Var5;
                    o1dVar2 = o1dVar5;
                    ymbVar2 = ymbVar;
                    e53 e53Var2 = (e53) objB;
                    e53Var2.getClass();
                    yb3Var.getClass();
                    e53Var2.u = yb3Var;
                    e53Var2.v = new Throwable();
                    o1dVar4.q = new inb(ae0Var, e53Var2, this.q == this.t && z2);
                    obj = o1dVar2.q;
                    if (obj != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    inb inbVar3 = (inb) obj;
                    yb3 yb3VarG3 = i53.G(new q43(this.u, inbVar3), new z7h(inbVar3, this.v));
                    a0 a0Var3 = new a0((byte) 29, ja3Var, (Object) ut5Var2, (Object) o1dVar2);
                    v43Var.w = ymbVar2;
                    v43Var.x = o1dVar;
                    v43Var.y = o1dVar2;
                    v43Var.z = null;
                    v43Var.A = null;
                    v43Var.B = null;
                    v43Var.C = null;
                    v43Var.F = 4;
                    objT = i53.T(yb3VarG3, a0Var3, v43Var);
                    if (objT != jc3Var) {
                        o1dVar6 = o1dVar;
                        ymbVar3 = ymbVar2;
                        obj2 = objT;
                        o1dVar7 = o1dVar2;
                        ocaVar = oca.t;
                        haVar = new ha(o1dVar7, o1dVar6, ymbVar3, ja3Var, (byte) 7);
                        v43Var.w = obj2;
                        v43Var.x = null;
                        v43Var.y = null;
                        v43Var.F = 5;
                        if (i53.T(ocaVar, haVar, v43Var) != jc3Var) {
                            return obj2;
                        }
                    }
                    return jc3Var;
                } catch (Throwable th4) {
                    th = th4;
                    o1dVar3.q = th;
                    throw th;
                }
            case 4:
                o1d o1dVar8 = v43Var.y;
                o1d o1dVar9 = (o1d) v43Var.x;
                ymb ymbVar5 = (ymb) v43Var.w;
                try {
                    d26.N(obj2);
                    o1dVar7 = o1dVar8;
                    o1dVar6 = o1dVar9;
                    ymbVar3 = ymbVar5;
                    ocaVar = oca.t;
                    haVar = new ha(o1dVar7, o1dVar6, ymbVar3, ja3Var, (byte) 7);
                    v43Var.w = obj2;
                    v43Var.x = null;
                    v43Var.y = null;
                    v43Var.F = 5;
                    if (i53.T(ocaVar, haVar, v43Var) != jc3Var) {
                        return obj2;
                    }
                    return jc3Var;
                } catch (Throwable th5) {
                    th = th5;
                    o1dVar5 = o1dVar8;
                    o1dVar3 = o1dVar9;
                    ymbVar = ymbVar5;
                    o1dVar3.q = th;
                    throw th;
                }
            case 5:
                Object obj3 = v43Var.w;
                d26.N(obj2);
                return obj3;
            case 6:
                Throwable th6 = (Throwable) v43Var.w;
                d26.N(obj2);
                throw th6;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public w43(wd1 wd1Var) {
        xw2 xw2Var = uk4.t;
        this.x = bki.d0(30, yk4.SECONDS);
        ymb ymbVar = new ymb(1, wd1Var);
        this.q = ymbVar;
        this.t = ymbVar;
    }
}
