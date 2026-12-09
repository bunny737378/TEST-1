package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class da7 implements u97 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(da7.class, Object.class, "_state$volatile");
    public static final /* synthetic */ long t;
    public static final /* synthetic */ long u;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = gf0.a;
        u = unsafe.objectFieldOffset(da7.class.getDeclaredField("_state$volatile"));
        t = unsafe.objectFieldOffset(da7.class.getDeclaredField("_parentHandle$volatile"));
    }

    public da7(boolean z) {
        this._state$volatile = z ? ea7.g : ea7.f;
    }

    public static aa2 j0(he8 he8Var) {
        while (he8Var.k()) {
            he8Var = he8Var.j();
        }
        while (true) {
            he8Var = he8Var.i();
            if (!he8Var.k()) {
                if (he8Var instanceof aa2) {
                    return (aa2) he8Var;
                }
                if (he8Var instanceof ica) {
                    return null;
                }
            }
        }
    }

    public static String p0(Object obj) {
        if (!(obj instanceof ba7)) {
            if (obj instanceof qy6) {
                return ((qy6) obj).c() ? "Active" : "New";
            }
            return obj instanceof vv2 ? "Cancelled" : "Completed";
        }
        ba7 ba7Var = (ba7) obj;
        if (ba7Var.e()) {
            return "Cancelling";
        }
        return ba7Var.f() ? "Completing" : "Active";
    }

    public void A(Object obj) {
        k(obj);
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    public final Object C(ja3 ja3Var) throws Throwable {
        Object objA0;
        do {
            objA0 = a0();
            if (!(objA0 instanceof qy6)) {
                if (objA0 instanceof vv2) {
                    throw ((vv2) objA0).a;
                }
                return ea7.a(objA0);
            }
        } while (o0(objA0) < 0);
        z97 z97Var = new z97(ayc.J(ja3Var), this);
        z97Var.w();
        z97Var.z(new zx1(ick.e0(this, new pcd(z97Var)), (byte) 1));
        return z97Var.t();
    }

    @Override // defpackage.yb3
    public final yb3 E(xb3 xb3Var) {
        return i53.D(this, xb3Var);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[PHI: r0
      0x0037: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0055 A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {, blocks: (B:22:0x0046, B:24:0x0055, B:27:0x005c, B:29:0x0065, B:30:0x0069), top: B:77:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c A[Catch: all -> 0x0086, TRY_ENTER, TryCatch #0 {, blocks: (B:22:0x0046, B:24:0x0055, B:27:0x005c, B:29:0x0065, B:30:0x0069), top: B:77:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0065 A[Catch: all -> 0x0086, TryCatch #0 {, blocks: (B:22:0x0046, B:24:0x0055, B:27:0x005c, B:29:0x0065, B:30:0x0069), top: B:77:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c2 A[LOOP:2: B:51:0x00aa->B:57:0x00c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x003b, please report this as an issue */
    public final boolean F(Object obj) {
        da7 da7Var;
        Throwable thQ;
        Object objA0;
        Throwable thB;
        mu5 mu5Var;
        Object objQ0;
        qy6 qy6Var;
        ica icaVarZ;
        ba7 ba7Var;
        Unsafe unsafe;
        long j;
        Object objQ1 = ea7.a;
        if (Y()) {
            do {
                Object objA1 = a0();
                if (!(objA1 instanceof qy6) || ((objA1 instanceof ba7) && ((ba7) objA1).f())) {
                    objQ1 = ea7.a;
                    break;
                }
                objQ1 = q0(objA1, new vv2(Q(obj), false));
            } while (objQ1 == ea7.c);
            if (objQ1 != ea7.b) {
                if (objQ1 == ea7.a) {
                    thQ = null;
                    loop1: while (true) {
                        objA0 = this.a0();
                        if (objA0 instanceof ba7) {
                            if (objA0 instanceof qy6) {
                                if (thQ == null) {
                                    thQ = this.Q(obj);
                                }
                                qy6Var = (qy6) objA0;
                                if (qy6Var.c()) {
                                    icaVarZ = this.Z(qy6Var);
                                    if (icaVarZ == null) {
                                        da7Var = this;
                                    } else {
                                        ba7Var = new ba7(icaVarZ, thQ);
                                        while (true) {
                                            unsafe = gf0.a;
                                            j = u;
                                            da7Var = this;
                                            if (unsafe.compareAndSwapObject(da7Var, j, qy6Var, ba7Var)) {
                                                da7Var.k0(icaVarZ, thQ);
                                                objQ0 = ea7.a;
                                            } else if (unsafe.getObjectVolatile(da7Var, j) == qy6Var) {
                                                this = da7Var;
                                            }
                                        }
                                    }
                                    this = da7Var;
                                } else {
                                    da7Var = this;
                                    objQ0 = da7Var.q0(objA0, new vv2(thQ, false));
                                    if (objQ0 != ea7.a) {
                                        qp3.i("Cannot happen in ", objA0);
                                        return false;
                                    }
                                    if (objQ0 == ea7.c) {
                                        this = da7Var;
                                    }
                                }
                            } else {
                                da7Var = this;
                                objQ0 = ea7.d;
                            }
                            objQ1 = objQ0;
                            break;
                        }
                        synchronized (objA0) {
                            if (gf0.a.getObjectVolatile((ba7) objA0, ba7.t) == ea7.e) {
                                mu5Var = ea7.d;
                            } else {
                                boolean zE = ((ba7) objA0).e();
                                if (thQ == null) {
                                    thQ = this.Q(obj);
                                }
                                ((ba7) objA0).a(thQ);
                                thB = zE ? null : ((ba7) objA0).b();
                                if (thB != null) {
                                    this.k0(((ba7) objA0).q, thB);
                                }
                                mu5Var = ea7.a;
                            }
                        }
                        da7Var = this;
                        objQ1 = mu5Var;
                        break;
                    }
                }
                da7Var = this;
                if (objQ1 != ea7.a && objQ1 != ea7.b) {
                    if (objQ1 == ea7.d) {
                        return false;
                    }
                    da7Var.k(objQ1);
                    return true;
                }
            }
        } else {
            if (objQ1 == ea7.a) {
                thQ = null;
                loop1: while (true) {
                    objA0 = this.a0();
                    if (objA0 instanceof ba7) {
                        if (objA0 instanceof qy6) {
                            if (thQ == null) {
                                thQ = this.Q(obj);
                            }
                            qy6Var = (qy6) objA0;
                            if (qy6Var.c()) {
                                icaVarZ = this.Z(qy6Var);
                                if (icaVarZ == null) {
                                    da7Var = this;
                                } else {
                                    ba7Var = new ba7(icaVarZ, thQ);
                                    while (true) {
                                        unsafe = gf0.a;
                                        j = u;
                                        da7Var = this;
                                        if (unsafe.compareAndSwapObject(da7Var, j, qy6Var, ba7Var)) {
                                            da7Var.k0(icaVarZ, thQ);
                                            objQ0 = ea7.a;
                                        } else if (unsafe.getObjectVolatile(da7Var, j) == qy6Var) {
                                            this = da7Var;
                                        }
                                    }
                                }
                                this = da7Var;
                            } else {
                                da7Var = this;
                                objQ0 = da7Var.q0(objA0, new vv2(thQ, false));
                                if (objQ0 != ea7.a) {
                                    qp3.i("Cannot happen in ", objA0);
                                    return false;
                                }
                                if (objQ0 == ea7.c) {
                                    this = da7Var;
                                }
                            }
                        } else {
                            da7Var = this;
                            objQ0 = ea7.d;
                        }
                        objQ1 = objQ0;
                        break;
                    }
                    synchronized (objA0) {
                        if (gf0.a.getObjectVolatile((ba7) objA0, ba7.t) == ea7.e) {
                            mu5Var = ea7.d;
                        } else {
                            boolean zE2 = ((ba7) objA0).e();
                            if (thQ == null) {
                                thQ = this.Q(obj);
                            }
                            ((ba7) objA0).a(thQ);
                            if (zE2) {
                            }
                            if (thB != null) {
                                this.k0(((ba7) objA0).q, thB);
                            }
                            mu5Var = ea7.a;
                        }
                        da7Var = this;
                        objQ1 = mu5Var;
                        break;
                    }
                }
            }
            da7Var = this;
            if (objQ1 != ea7.a) {
                if (objQ1 == ea7.d) {
                    return false;
                }
                da7Var.k(objQ1);
                return true;
            }
        }
        return true;
    }

    public void H(CancellationException cancellationException) {
        F(cancellationException);
    }

    public final boolean I(Throwable th) {
        if (f0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        z92 z92Var = (z92) gf0.a.getObjectVolatile(this, t);
        if (z92Var == null || z92Var == qca.q) {
            return z;
        }
        return z92Var.b(th) || z;
    }

    public String J() {
        return "Job was cancelled";
    }

    public boolean L(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return F(th) && X();
    }

    @Override // defpackage.u97
    public final md4 M(boolean z, gt5 gt5Var, boolean z2) {
        return e0(z2, z ? new z87(gt5Var) : new a97(gt5Var));
    }

    @Override // defpackage.yb3
    public final yb3 O(yb3 yb3Var) {
        return i53.G(this, yb3Var);
    }

    public final void P(qy6 qy6Var, Object obj) {
        Unsafe unsafe = gf0.a;
        long j = t;
        z92 z92Var = (z92) unsafe.getObjectVolatile(this, j);
        if (z92Var != null) {
            z92Var.a();
            unsafe.putObjectVolatile(this, j, qca.q);
        }
        wv2 wv2Var = null;
        vv2 vv2Var = obj instanceof vv2 ? (vv2) obj : null;
        Throwable th = vv2Var != null ? vv2Var.a : null;
        if (qy6Var instanceof x97) {
            try {
                ((x97) qy6Var).n(th);
                return;
            } catch (Throwable th2) {
                c0(new wv2("Exception in completion handler " + qy6Var + " for " + this, th2));
                return;
            }
        }
        ica icaVarD = qy6Var.d();
        if (icaVarD != null) {
            icaVarD.e(new sw7(1), 1);
            Object objH = icaVarD.h();
            objH.getClass();
            for (he8 he8VarI = (he8) objH; !he8VarI.equals(icaVarD); he8VarI = he8VarI.i()) {
                if (he8VarI instanceof x97) {
                    try {
                        ((x97) he8VarI).n(th);
                    } catch (Throwable th3) {
                        if (wv2Var != null) {
                            gq4.G(wv2Var, th3);
                        } else {
                            wv2Var = new wv2("Exception in completion handler " + he8VarI + " for " + this, th3);
                        }
                    }
                }
            }
            if (wv2Var != null) {
                c0(wv2Var);
            }
        }
    }

    public final Throwable Q(Object obj) {
        Throwable thB;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        da7 da7Var = (da7) obj;
        Object objA0 = da7Var.a0();
        if (objA0 instanceof ba7) {
            thB = ((ba7) objA0).b();
        } else if (objA0 instanceof vv2) {
            thB = ((vv2) objA0).a;
        } else {
            if (objA0 instanceof qy6) {
                qp3.i("Cannot be cancelling child in this state: ", objA0);
                return null;
            }
            thB = null;
        }
        CancellationException cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        return cancellationException == null ? new v97("Parent job is ".concat(p0(objA0)), thB, da7Var) : cancellationException;
    }

    @Override // defpackage.yb3
    public final wb3 R(xb3 xb3Var) {
        return i53.u(this, xb3Var);
    }

    public final Object S(ba7 ba7Var, Object obj) throws Throwable {
        Throwable th;
        da7 da7Var;
        ba7 ba7Var2;
        vv2 vv2Var = obj instanceof vv2 ? (vv2) obj : null;
        Throwable th2 = vv2Var != null ? vv2Var.a : null;
        synchronized (ba7Var) {
            try {
                ba7Var.e();
                ArrayList arrayListG = ba7Var.g(th2);
                Throwable thV = V(ba7Var, arrayListG);
                if (thV != null) {
                    try {
                        if (arrayListG.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                            int size = arrayListG.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayListG.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != thV && th3 != thV && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    gq4.G(thV, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (thV != null && thV != th2) {
                    obj = new vv2(thV, false);
                }
                if (thV != null && (I(thV) || b0(thV))) {
                    obj.getClass();
                    gf0.a.compareAndSwapInt((vv2) obj, vv2.b, 0, 1);
                }
                l0(obj);
                Object uy6Var = obj instanceof qy6 ? new uy6((qy6) obj) : obj;
                while (true) {
                    Unsafe unsafe = gf0.a;
                    long j = u;
                    da7Var = this;
                    ba7Var2 = ba7Var;
                    if (unsafe.compareAndSwapObject(da7Var, j, ba7Var2, uy6Var) || unsafe.getObjectVolatile(da7Var, j) != ba7Var2) {
                        break;
                    }
                    this = da7Var;
                    ba7Var = ba7Var2;
                }
                da7Var.P(ba7Var2, obj);
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public final Object U() throws Throwable {
        Object objA0 = a0();
        if (objA0 instanceof qy6) {
            ds.r("This job has not completed yet");
            return null;
        }
        if (objA0 instanceof vv2) {
            throw ((vv2) objA0).a;
        }
        return ea7.a(objA0);
    }

    public final Throwable V(ba7 ba7Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (ba7Var.e()) {
                return new v97(J(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof lbh) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof lbh)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // defpackage.u97
    public final md4 W(gt5 gt5Var) {
        return e0(true, new a97(gt5Var));
    }

    public boolean X() {
        return true;
    }

    public boolean Y() {
        return this instanceof sv2;
    }

    public final ica Z(qy6 qy6Var) {
        ica icaVarD = qy6Var.d();
        if (icaVarD != null) {
            return icaVarD;
        }
        if (qy6Var instanceof cp4) {
            return new ica();
        }
        if (qy6Var instanceof x97) {
            n0((x97) qy6Var);
            return null;
        }
        qp3.i("State should have list: ", qy6Var);
        return null;
    }

    public final Object a0() {
        return gf0.a.getObjectVolatile(this, u);
    }

    public boolean b0(Throwable th) {
        return false;
    }

    @Override // defpackage.u97
    public final boolean c() {
        Object objA0 = a0();
        return (objA0 instanceof qy6) && ((qy6) objA0).c();
    }

    public final void d0(u97 u97Var) {
        long j = t;
        qca qcaVar = qca.q;
        if (u97Var == null) {
            gf0.a.putObjectVolatile(this, j, qcaVar);
            return;
        }
        u97Var.start();
        z92 z92VarR = u97Var.r(this);
        Unsafe unsafe = gf0.a;
        unsafe.putObjectVolatile(this, j, z92VarR);
        if (a0() instanceof qy6) {
            return;
        }
        z92VarR.a();
        unsafe.putObjectVolatile(this, j, qcaVar);
    }

    public final md4 e0(boolean z, x97 x97Var) {
        x97 x97Var2;
        da7 da7Var;
        boolean zE;
        x97Var.x = this;
        loop0: while (true) {
            Object objA0 = this.a0();
            if (!(objA0 instanceof cp4)) {
                x97Var2 = x97Var;
                da7Var = this;
                boolean z2 = objA0 instanceof qy6;
                qca qcaVar = qca.q;
                if (z2) {
                    qy6 qy6Var = (qy6) objA0;
                    ica icaVarD = qy6Var.d();
                    if (icaVarD == null) {
                        da7Var.n0((x97) objA0);
                    } else {
                        if (x97Var2.m()) {
                            ba7 ba7Var = qy6Var instanceof ba7 ? (ba7) qy6Var : null;
                            Throwable thB = ba7Var != null ? ba7Var.b() : null;
                            if (thB == null) {
                                zE = icaVarD.e(x97Var2, 5);
                            } else if (z) {
                                x97Var2.n(thB);
                                return qcaVar;
                            }
                        } else {
                            zE = icaVarD.e(x97Var2, 1);
                        }
                        if (zE) {
                            break;
                        }
                    }
                    this = da7Var;
                    x97Var = x97Var2;
                } else if (z) {
                    Object objA1 = da7Var.a0();
                    vv2 vv2Var = objA1 instanceof vv2 ? (vv2) objA1 : null;
                    x97Var2.n(vv2Var != null ? vv2Var.a : null);
                }
                return qcaVar;
            }
            cp4 cp4Var = (cp4) objA0;
            boolean z3 = cp4Var.q;
            if (z3) {
                while (true) {
                    Unsafe unsafe = gf0.a;
                    long j = u;
                    da7 da7Var2 = this;
                    x97Var2 = x97Var;
                    da7Var = da7Var2;
                    if (!unsafe.compareAndSwapObject(da7Var2, j, objA0, x97Var2)) {
                        if (unsafe.getObjectVolatile(da7Var, j) != objA0) {
                            break;
                        }
                        this = da7Var;
                        x97Var = x97Var2;
                    } else {
                        break loop0;
                    }
                }
            } else {
                x97Var2 = x97Var;
                da7Var = this;
                ica icaVar = new ica();
                qy6 py6Var = icaVar;
                if (!z3) {
                    py6Var = new py6(icaVar);
                }
                ee6.l(da7Var, cp4Var, py6Var);
            }
            this = da7Var;
            x97Var = x97Var2;
        }
        return x97Var2;
    }

    public boolean f0() {
        return this instanceof ak1;
    }

    public final boolean g0(Object obj) {
        Object objQ0;
        do {
            objQ0 = q0(a0(), obj);
            if (objQ0 == ea7.a) {
                return false;
            }
            if (objQ0 == ea7.b) {
                return true;
            }
        } while (objQ0 == ea7.c);
        k(objQ0);
        return true;
    }

    @Override // defpackage.wb3
    public final xb3 getKey() {
        return akd.H;
    }

    public final Object h0(Object obj) {
        Object objQ0;
        do {
            objQ0 = q0(a0(), obj);
            if (objQ0 == ea7.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                vv2 vv2Var = obj instanceof vv2 ? (vv2) obj : null;
                throw new IllegalStateException(str, vv2Var != null ? vv2Var.a : null);
            }
        } while (objQ0 == ea7.c);
        return objQ0;
    }

    public String i0() {
        return getClass().getSimpleName();
    }

    @Override // defpackage.u97
    public final boolean isCancelled() {
        Object objA0 = a0();
        if (objA0 instanceof vv2) {
            return true;
        }
        return (objA0 instanceof ba7) && ((ba7) objA0).e();
    }

    public final void k0(ica icaVar, Throwable th) {
        icaVar.e(new sw7(4), 4);
        Object objH = icaVar.h();
        objH.getClass();
        wv2 wv2Var = null;
        for (he8 he8VarI = (he8) objH; !he8VarI.equals(icaVar); he8VarI = he8VarI.i()) {
            if ((he8VarI instanceof x97) && ((x97) he8VarI).m()) {
                try {
                    ((x97) he8VarI).n(th);
                } catch (Throwable th2) {
                    if (wv2Var != null) {
                        gq4.G(wv2Var, th2);
                    } else {
                        wv2Var = new wv2("Exception in completion handler " + he8VarI + " for " + this, th2);
                    }
                }
            }
        }
        if (wv2Var != null) {
            c0(wv2Var);
        }
        I(th);
    }

    @Override // defpackage.u97
    public void l(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new v97(J(), null, this);
        }
        H(cancellationException);
    }

    public final Object m() {
        return U();
    }

    public final void n0(x97 x97Var) {
        x97 x97Var2;
        da7 da7Var;
        ica icaVar = new ica();
        Unsafe unsafe = gf0.a;
        unsafe.putObjectVolatile(icaVar, he8.v, x97Var);
        long j = he8.u;
        unsafe.putObjectVolatile(icaVar, j, x97Var);
        loop0: while (true) {
            if (x97Var.h() != x97Var) {
                x97Var2 = x97Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = gf0.a;
                x97Var2 = x97Var;
                if (unsafe2.compareAndSwapObject(x97Var2, he8.u, x97Var, icaVar)) {
                    icaVar.g(x97Var2);
                    break loop0;
                }
                da7Var = this;
                x97Var = x97Var2;
                if (unsafe2.getObjectVolatile(x97Var2, j) != x97Var2) {
                    break;
                } else {
                    this = da7Var;
                }
            }
            this = da7Var;
        }
        he8 he8VarI = x97Var2.i();
        while (true) {
            Unsafe unsafe3 = gf0.a;
            long j2 = u;
            da7 da7Var2 = this;
            if (unsafe3.compareAndSwapObject(da7Var2, j2, x97Var2, he8VarI) || unsafe3.getObjectVolatile(da7Var2, j2) != x97Var2) {
                return;
            } else {
                this = da7Var2;
            }
        }
    }

    public final int o0(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof cp4;
        long j = u;
        if (!z) {
            da7 da7Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof py6)) {
                return 0;
            }
            ica icaVar = ((py6) obj2).q;
            do {
                da7 da7Var2 = da7Var;
                unsafe = gf0.a;
                Object obj3 = obj2;
                boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(da7Var2, u, obj3, icaVar);
                da7Var = da7Var2;
                obj2 = obj3;
                if (zCompareAndSwapObject) {
                    da7Var.m0();
                    return 1;
                }
            } while (unsafe.getObjectVolatile(da7Var, j) == obj2);
            return -1;
        }
        if (((cp4) obj).q) {
            return 0;
        }
        while (true) {
            Unsafe unsafe2 = gf0.a;
            da7 da7Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(da7Var3, u, obj4, ea7.g)) {
                da7Var3.m0();
                return 1;
            }
            if (unsafe2.getObjectVolatile(da7Var3, j) != obj4) {
                return -1;
            }
            this = da7Var3;
            obj = obj4;
        }
    }

    @Override // defpackage.u97
    public final b9e p() {
        return new df0(new ca7(null, this), (byte) 2);
    }

    public final Object q0(Object obj, Object obj2) {
        da7 da7Var;
        mu5 mu5Var;
        if (!(obj instanceof qy6)) {
            return ea7.a;
        }
        if (((obj instanceof cp4) || (obj instanceof x97)) && !(obj instanceof aa2) && !(obj2 instanceof vv2)) {
            qy6 qy6Var = (qy6) obj;
            if (!ee6.u(this, qy6Var, obj2 instanceof qy6 ? new uy6((qy6) obj2) : obj2)) {
                return ea7.c;
            }
            l0(obj2);
            P(qy6Var, obj2);
            return obj2;
        }
        qy6 qy6Var2 = (qy6) obj;
        ica icaVarZ = Z(qy6Var2);
        if (icaVarZ == null) {
            return ea7.c;
        }
        ba7 ba7Var = qy6Var2 instanceof ba7 ? (ba7) qy6Var2 : null;
        if (ba7Var == null) {
            ba7Var = new ba7(icaVarZ, null);
        }
        ba7 ba7Var2 = ba7Var;
        synchronized (ba7Var2) {
            if (!ba7Var2.f()) {
                gf0.a.putIntVolatile(ba7Var2, ba7.u, 1);
                if (ba7Var2 != qy6Var2) {
                    while (true) {
                        Unsafe unsafe = gf0.a;
                        long j = u;
                        da7Var = this;
                        if (unsafe.compareAndSwapObject(da7Var, j, qy6Var2, ba7Var2)) {
                            break;
                        }
                        if (unsafe.getObjectVolatile(da7Var, j) != qy6Var2) {
                            mu5Var = ea7.c;
                        } else {
                            this = da7Var;
                        }
                    }
                } else {
                    da7Var = this;
                }
                boolean zE = ba7Var2.e();
                vv2 vv2Var = obj2 instanceof vv2 ? (vv2) obj2 : null;
                if (vv2Var != null) {
                    ba7Var2.a(vv2Var.a);
                }
                Throwable thB = zE ? null : ba7Var2.b();
                if (thB != null) {
                    da7Var.k0(icaVarZ, thB);
                }
                aa2 aa2VarJ0 = j0(icaVarZ);
                if (aa2VarJ0 != null && da7Var.r0(ba7Var2, aa2VarJ0, obj2)) {
                    return ea7.b;
                }
                icaVarZ.e(new sw7(2), 2);
                aa2 aa2VarJ1 = j0(icaVarZ);
                return (aa2VarJ1 == null || !da7Var.r0(ba7Var2, aa2VarJ1, obj2)) ? da7Var.S(ba7Var2, obj2) : ea7.b;
            }
            mu5Var = ea7.a;
            return mu5Var;
        }
    }

    @Override // defpackage.u97
    public final z92 r(da7 da7Var) {
        da7 da7Var2;
        aa2 aa2Var = new aa2(da7Var);
        aa2Var.x = this;
        loop0: while (true) {
            Object objA0 = this.a0();
            if (objA0 instanceof cp4) {
                cp4 cp4Var = (cp4) objA0;
                boolean z = cp4Var.q;
                if (z) {
                    while (true) {
                        Unsafe unsafe = gf0.a;
                        long j = u;
                        da7Var2 = this;
                        if (!unsafe.compareAndSwapObject(da7Var2, j, objA0, aa2Var)) {
                            if (unsafe.getObjectVolatile(da7Var2, j) != objA0) {
                                break;
                            }
                            this = da7Var2;
                        } else {
                            break loop0;
                        }
                    }
                } else {
                    da7Var2 = this;
                    ica icaVar = new ica();
                    qy6 py6Var = icaVar;
                    if (!z) {
                        py6Var = new py6(icaVar);
                    }
                    ee6.l(da7Var2, cp4Var, py6Var);
                }
                this = da7Var2;
            } else {
                da7Var2 = this;
                boolean z2 = objA0 instanceof qy6;
                qca qcaVar = qca.q;
                Throwable thB = null;
                if (!z2) {
                    Object objA1 = da7Var2.a0();
                    vv2 vv2Var = objA1 instanceof vv2 ? (vv2) objA1 : null;
                    aa2Var.n(vv2Var != null ? vv2Var.a : null);
                    return qcaVar;
                }
                ica icaVarD = ((qy6) objA0).d();
                if (icaVarD != null) {
                    if (icaVarD.e(aa2Var, 7)) {
                        break;
                    }
                    boolean zE = icaVarD.e(aa2Var, 3);
                    Object objA2 = da7Var2.a0();
                    if (objA2 instanceof ba7) {
                        thB = ((ba7) objA2).b();
                    } else {
                        vv2 vv2Var2 = objA2 instanceof vv2 ? (vv2) objA2 : null;
                        if (vv2Var2 != null) {
                            thB = vv2Var2.a;
                        }
                    }
                    aa2Var.n(thB);
                    if (zE) {
                        break;
                    }
                    return qcaVar;
                }
                da7Var2.n0((x97) objA0);
                this = da7Var2;
            }
        }
        return aa2Var;
    }

    public final boolean r0(ba7 ba7Var, aa2 aa2Var, Object obj) {
        while (aa2Var.y.e0(false, new aa7(this, ba7Var, aa2Var, obj)) == qca.q) {
            aa2Var = j0(aa2Var);
            if (aa2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.u97
    public final boolean start() {
        int iO0;
        do {
            iO0 = o0(a0());
            if (iO0 == 0) {
                return false;
            }
        } while (iO0 != 1);
        return true;
    }

    public final String toString() {
        return (i0() + '{' + p0(a0()) + '}') + '@' + bv3.x(this);
    }

    @Override // defpackage.u97
    public final Object v(ja3 ja3Var) {
        Object objA0;
        woi woiVar;
        do {
            objA0 = a0();
            boolean z = objA0 instanceof qy6;
            woiVar = woi.a;
            if (!z) {
                ick.O(ja3Var.s());
                return woiVar;
            }
        } while (o0(objA0) < 0);
        fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
        fy1Var.w();
        fy1Var.z(new zx1(ick.e0(this, new qcd(fy1Var)), (byte) 1));
        Object objT = fy1Var.t();
        jc3 jc3Var = jc3.q;
        if (objT != jc3Var) {
            objT = woiVar;
        }
        return objT == jc3Var ? objT : woiVar;
    }

    @Override // defpackage.u97
    public final CancellationException z() {
        CancellationException cancellationException;
        Object objA0 = a0();
        if (objA0 instanceof ba7) {
            Throwable thB = ((ba7) objA0).b();
            if (thB == null) {
                qp3.i("Job is still new or active: ", this);
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
            return cancellationException == null ? new v97(strConcat, thB, this) : cancellationException;
        }
        if (objA0 instanceof qy6) {
            qp3.i("Job is still new or active: ", this);
            return null;
        }
        if (!(objA0 instanceof vv2)) {
            return new v97(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((vv2) objA0).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new v97(J(), th, this) : cancellationException;
    }

    public void m0() {
    }

    public void c0(wv2 wv2Var) {
        throw wv2Var;
    }

    public void k(Object obj) {
    }

    public void l0(Object obj) {
    }
}
