package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public class fy1 extends qc4 implements ey1, kc3, u0j {
    public static final /* synthetic */ long x;
    public static final /* synthetic */ long y;
    public static final /* synthetic */ long z;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final ja3 v;
    public final yb3 w;

    static {
        Unsafe unsafe = gf0.a;
        x = unsafe.objectFieldOffset(fy1.class.getDeclaredField("_decisionAndIndex$volatile"));
        z = unsafe.objectFieldOffset(fy1.class.getDeclaredField("_state$volatile"));
        y = unsafe.objectFieldOffset(fy1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public fy1(int i, ja3 ja3Var) {
        super(i);
        this.v = ja3Var;
        this.w = ja3Var.s();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = ye.q;
    }

    public static void B(yca ycaVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + ycaVar + ", already has " + obj).toString());
    }

    public static Object H(yca ycaVar, Object obj, int i, vt5 vt5Var) {
        if (obj instanceof vv2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (vt5Var != null || (ycaVar instanceof ay1)) {
            return new tv2(obj, ycaVar instanceof ay1 ? (ay1) ycaVar : null, vt5Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public final boolean A() {
        if (this.u == 2) {
            return gf0.a.getObjectVolatile((nc4) this.v, nc4.z) != null;
        }
        return false;
    }

    public String C() {
        return "CancellableContinuation";
    }

    @Override // defpackage.ey1
    public final void D(Object obj) throws mc4 {
        q(this.u);
    }

    public final void E() {
        fy1 fy1Var;
        ja3 ja3Var = this.v;
        Throwable th = null;
        nc4 nc4Var = ja3Var instanceof nc4 ? (nc4) ja3Var : null;
        if (nc4Var != null) {
            long j = nc4.z;
            loop0: while (true) {
                Object objectVolatile = gf0.a.getObjectVolatile(nc4Var, j);
                mu5 mu5Var = oc4.b;
                if (objectVolatile == mu5Var) {
                    while (true) {
                        Unsafe unsafe = gf0.a;
                        fy1 fy1Var2 = this;
                        fy1Var = fy1Var2;
                        if (unsafe.compareAndSwapObject(nc4Var, nc4.z, mu5Var, fy1Var2)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(nc4Var, j) != mu5Var) {
                            break;
                        } else {
                            this = fy1Var;
                        }
                    }
                    this = fy1Var;
                } else {
                    fy1Var = this;
                    if (!(objectVolatile instanceof Throwable)) {
                        qp3.i("Inconsistent state ", objectVolatile);
                        return;
                    }
                    while (true) {
                        Unsafe unsafe2 = gf0.a;
                        if (unsafe2.compareAndSwapObject(nc4Var, nc4.z, objectVolatile, (Object) null)) {
                            th = (Throwable) objectVolatile;
                            break;
                        } else if (unsafe2.getObjectVolatile(nc4Var, j) != objectVolatile) {
                            ds.i("Failed requirement.");
                            return;
                        }
                    }
                }
            }
            if (th != null) {
                fy1Var.p();
                fy1Var.a(th);
            }
        }
    }

    public final void F(Object obj, int i, vt5 vt5Var) throws mc4 {
        fy1 fy1Var;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = z;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof yca)) {
                fy1 fy1Var2 = this;
                if (objectVolatile instanceof iy1) {
                    iy1 iy1Var = (iy1) objectVolatile;
                    if (unsafe.compareAndSwapInt(iy1Var, iy1.c, 0, 1)) {
                        if (vt5Var != null) {
                            fy1Var2.n(vt5Var, iy1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                qp3.i("Already resumed, but proposed with update ", obj);
                return;
            }
            Object objH = H((yca) objectVolatile, obj, i, vt5Var);
            while (true) {
                Unsafe unsafe2 = gf0.a;
                fy1Var = this;
                if (unsafe2.compareAndSwapObject(fy1Var, z, objectVolatile, objH)) {
                    if (!fy1Var.A()) {
                        fy1Var.p();
                    }
                    fy1Var.q(i);
                    return;
                } else if (unsafe2.getObjectVolatile(fy1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = fy1Var;
                }
            }
            this = fy1Var;
        }
    }

    public final void G(ac3 ac3Var) throws mc4 {
        ja3 ja3Var = this.v;
        nc4 nc4Var = ja3Var instanceof nc4 ? (nc4) ja3Var : null;
        F(woi.a, (nc4Var != null ? nc4Var.v : null) == ac3Var ? 4 : this.u, null);
    }

    public final mu5 I(Object obj, vt5 vt5Var) {
        fy1 fy1Var;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = z;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof yca)) {
                return null;
            }
            Object objH = H((yca) objectVolatile, obj, this.u, vt5Var);
            while (true) {
                Unsafe unsafe2 = gf0.a;
                fy1Var = this;
                if (unsafe2.compareAndSwapObject(fy1Var, z, objectVolatile, objH)) {
                    boolean zA = fy1Var.A();
                    mu5 mu5Var = gy1.a;
                    if (!zA) {
                        fy1Var.p();
                    }
                    return mu5Var;
                }
                if (unsafe2.getObjectVolatile(fy1Var, j) != objectVolatile) {
                    break;
                }
                this = fy1Var;
            }
            this = fy1Var;
        }
    }

    @Override // defpackage.ey1
    public final boolean a(Throwable th) {
        Throwable cancellationException;
        fy1 fy1Var;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = z;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof yca)) {
                return false;
            }
            boolean z2 = (objectVolatile instanceof ay1) || (objectVolatile instanceof r5e);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            iy1 iy1Var = new iy1(cancellationException, z2);
            while (true) {
                Unsafe unsafe2 = gf0.a;
                fy1Var = this;
                if (unsafe2.compareAndSwapObject(fy1Var, z, objectVolatile, iy1Var)) {
                    yca ycaVar = (yca) objectVolatile;
                    if (ycaVar instanceof ay1) {
                        fy1Var.m((ay1) objectVolatile, th);
                    } else if (ycaVar instanceof r5e) {
                        fy1Var.o((r5e) objectVolatile, th);
                    }
                    if (!fy1Var.A()) {
                        fy1Var.p();
                    }
                    fy1Var.q(fy1Var.u);
                    return true;
                }
                if (unsafe2.getObjectVolatile(fy1Var, j) != objectVolatile) {
                    break;
                }
                this = fy1Var;
            }
            this = fy1Var;
        }
    }

    @Override // defpackage.u0j
    public final void b(r5e r5eVar, int i) {
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = x;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                ds.r("invokeOnCancellation should be called at most once");
                return;
            }
            fy1 fy1Var = this;
            if (unsafe.compareAndSwapInt(fy1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                fy1Var.z(r5eVar);
                return;
            }
            this = fy1Var;
        }
    }

    @Override // defpackage.ey1
    public final boolean c() {
        return v() instanceof yca;
    }

    @Override // defpackage.qc4
    public final void d(CancellationException cancellationException) {
        CancellationException cancellationException2;
        fy1 fy1Var;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = z;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof yca) {
                ds.r("Not completed");
                return;
            }
            if (objectVolatile instanceof vv2) {
                return;
            }
            if (objectVolatile instanceof tv2) {
                tv2 tv2Var = (tv2) objectVolatile;
                if (tv2Var.e != null) {
                    ds.r("Must be called at most once");
                    return;
                }
                tv2 tv2VarA = tv2.a(tv2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = gf0.a;
                    fy1 fy1Var2 = this;
                    if (unsafe2.compareAndSwapObject(fy1Var2, z, objectVolatile, tv2VarA)) {
                        ay1 ay1Var = tv2Var.b;
                        if (ay1Var != null) {
                            fy1Var2.m(ay1Var, cancellationException);
                        }
                        vt5 vt5Var = tv2Var.c;
                        if (vt5Var != null) {
                            fy1Var2.n(vt5Var, cancellationException, tv2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(fy1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        fy1Var = fy1Var2;
                        break;
                    }
                    this = fy1Var2;
                }
            } else {
                fy1 fy1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                tv2 tv2Var2 = new tv2(objectVolatile, (ay1) null, (vt5) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    tv2 tv2Var3 = tv2Var2;
                    Unsafe unsafe3 = gf0.a;
                    fy1Var = fy1Var3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(fy1Var, z, objectVolatile, tv2Var3);
                    tv2Var2 = tv2Var3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(fy1Var, j) != objectVolatile) {
                        break;
                    } else {
                        fy1Var3 = fy1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = fy1Var;
        }
    }

    @Override // defpackage.kc3
    public final kc3 e() {
        ja3 ja3Var = this.v;
        if (ja3Var instanceof kc3) {
            return (kc3) ja3Var;
        }
        return null;
    }

    @Override // defpackage.ja3
    public final void f(Object obj) {
        Throwable thA = dcd.a(obj);
        if (thA != null) {
            obj = new vv2(thA, false);
        }
        F(obj, this.u, null);
    }

    @Override // defpackage.qc4
    public final ja3 g() {
        return this.v;
    }

    @Override // defpackage.ey1
    public final mu5 h(Object obj, vt5 vt5Var) {
        return I(obj, vt5Var);
    }

    @Override // defpackage.qc4
    public final Throwable i(Object obj) {
        Throwable thI = super.i(obj);
        if (thI != null) {
            return thI;
        }
        return null;
    }

    @Override // defpackage.qc4
    public final Object j(Object obj) {
        return obj instanceof tv2 ? ((tv2) obj).a : obj;
    }

    @Override // defpackage.qc4
    public final Object l() {
        return v();
    }

    public final void m(ay1 ay1Var, Throwable th) {
        try {
            ay1Var.a(th);
        } catch (Throwable th2) {
            rn3.D(this.w, new wv2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n(vt5 vt5Var, Throwable th, Object obj) {
        yb3 yb3Var = this.w;
        try {
            vt5Var.g(th, obj, yb3Var);
        } catch (Throwable th2) {
            rn3.D(yb3Var, new wv2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void o(r5e r5eVar, Throwable th) {
        yb3 yb3Var = this.w;
        int intVolatile = gf0.a.getIntVolatile(this, x) & 536870911;
        if (intVolatile == 536870911) {
            ds.r("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            r5eVar.h(intVolatile, yb3Var);
        } catch (Throwable th2) {
            rn3.D(yb3Var, new wv2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void p() {
        Unsafe unsafe = gf0.a;
        long j = y;
        md4 md4Var = (md4) unsafe.getObjectVolatile(this, j);
        if (md4Var == null) {
            return;
        }
        md4Var.a();
        unsafe.putObjectVolatile(this, j, qca.q);
    }

    public final void q(int i) throws mc4 {
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = x;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    ds.r("Already resumed");
                    return;
                }
                boolean z2 = i == 4;
                ja3 ja3Var = this.v;
                if (!z2 && (ja3Var instanceof nc4)) {
                    boolean z3 = i == 1 || i == 2;
                    int i3 = this.u;
                    if (z3 == (i3 == 1 || i3 == 2)) {
                        nc4 nc4Var = (nc4) ja3Var;
                        ac3 ac3Var = nc4Var.v;
                        yb3 yb3VarS = nc4Var.w.s();
                        if (oc4.c(ac3Var, yb3VarS)) {
                            oc4.b(ac3Var, yb3VarS, this);
                            return;
                        }
                        ez4 ez4VarA = a8h.a();
                        if (ez4VarA.u >= 4294967296L) {
                            ez4VarA.k0(this);
                            return;
                        }
                        ez4VarA.l0(true);
                        try {
                            e77.T(this, ja3Var, true);
                            do {
                            } while (ez4VarA.n0());
                        } catch (Throwable th) {
                            try {
                                this.k(th);
                            } finally {
                                ez4VarA.j0(true);
                            }
                        }
                        return;
                    }
                }
                e77.T(this, ja3Var, z2);
                return;
            }
            fy1 fy1Var = this;
            if (unsafe.compareAndSwapInt(fy1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            } else {
                this = fy1Var;
            }
        }
    }

    public Throwable r(da7 da7Var) {
        return da7Var.z();
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        return this.w;
    }

    public final Object t() {
        u97 u97Var;
        boolean zA = A();
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = x;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    ds.r("Already suspended");
                    return null;
                }
                if (zA) {
                    this.E();
                }
                Object objV = this.v();
                if (objV instanceof vv2) {
                    throw ((vv2) objV).a;
                }
                int i2 = this.u;
                if ((i2 != 1 && i2 != 2) || (u97Var = (u97) this.w.R(akd.H)) == null || u97Var.c()) {
                    return this.j(objV);
                }
                CancellationException cancellationExceptionZ = u97Var.z();
                this.d(cancellationExceptionZ);
                throw cancellationExceptionZ;
            }
            fy1 fy1Var = this;
            if (unsafe.compareAndSwapInt(fy1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((md4) unsafe.getObjectVolatile(fy1Var, y)) == null) {
                    fy1Var.x();
                }
                if (zA) {
                    fy1Var.E();
                }
                return jc3.q;
            }
            this = fy1Var;
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(C());
        sb.append('(');
        sb.append(bv3.R(this.v));
        sb.append("){");
        Object objV = v();
        if (objV instanceof yca) {
            str = "Active";
        } else {
            str = objV instanceof iy1 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(bv3.x(this));
        return sb.toString();
    }

    @Override // defpackage.ey1
    public final void u(Object obj, vt5 vt5Var) {
        F(obj, this.u, vt5Var);
    }

    public final Object v() {
        return gf0.a.getObjectVolatile(this, z);
    }

    public final void w() {
        md4 md4VarX = x();
        if (md4VarX == null || (v() instanceof yca)) {
            return;
        }
        md4VarX.a();
        gf0.a.putObjectVolatile(this, y, qca.q);
    }

    public final md4 x() {
        u97 u97Var = (u97) this.w.R(akd.H);
        if (u97Var == null) {
            return null;
        }
        md4 md4VarE0 = ick.e0(u97Var, new y92(this));
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = y;
            fy1 fy1Var = this;
            if (unsafe.compareAndSwapObject(fy1Var, j, (Object) null, md4VarE0) || unsafe.getObjectVolatile(fy1Var, j) != null) {
                break;
            }
            this = fy1Var;
        }
        return md4VarE0;
    }

    public final void y(gt5 gt5Var) {
        z(new zx1(gt5Var, (byte) 0));
    }

    public final void z(yca ycaVar) {
        yca ycaVar2;
        fy1 fy1Var;
        fy1 fy1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = gf0.a;
            long j = z;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof ye) {
                while (true) {
                    Unsafe unsafe3 = gf0.a;
                    fy1 fy1Var3 = this;
                    yca ycaVar3 = ycaVar;
                    fy1Var = fy1Var3;
                    ycaVar2 = ycaVar3;
                    if (!unsafe3.compareAndSwapObject(fy1Var3, z, objectVolatile, ycaVar3)) {
                        if (unsafe3.getObjectVolatile(fy1Var, j) != objectVolatile) {
                            break;
                        }
                        this = fy1Var;
                        ycaVar = ycaVar2;
                    } else {
                        return;
                    }
                }
            } else {
                ycaVar2 = ycaVar;
                fy1Var = this;
                if ((objectVolatile instanceof ay1) || (objectVolatile instanceof r5e)) {
                    B(ycaVar2, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof vv2) {
                    vv2 vv2Var = (vv2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(vv2Var, vv2.b, 0, 1)) {
                        B(ycaVar2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof iy1) {
                        Throwable th = vv2Var.a;
                        if (ycaVar2 instanceof ay1) {
                            fy1Var.m((ay1) ycaVar2, th);
                            return;
                        } else {
                            fy1Var.o((r5e) ycaVar2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof tv2) {
                    tv2 tv2Var = (tv2) objectVolatile;
                    if (tv2Var.b != null) {
                        B(ycaVar2, objectVolatile);
                        throw null;
                    }
                    if (ycaVar2 instanceof r5e) {
                        return;
                    }
                    ay1 ay1Var = (ay1) ycaVar2;
                    Throwable th2 = tv2Var.e;
                    if (th2 != null) {
                        fy1Var.m(ay1Var, th2);
                        return;
                    }
                    tv2 tv2VarA = tv2.a(tv2Var, ay1Var, null, 29);
                    do {
                        unsafe = gf0.a;
                        if (unsafe.compareAndSwapObject(fy1Var, z, objectVolatile, tv2VarA)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(fy1Var, j) == objectVolatile);
                } else {
                    if (ycaVar2 instanceof r5e) {
                        return;
                    }
                    tv2 tv2Var2 = new tv2(objectVolatile, (ay1) ycaVar2, (vt5) null, (CancellationException) null, 28);
                    while (true) {
                        tv2 tv2Var3 = tv2Var2;
                        Unsafe unsafe4 = gf0.a;
                        fy1Var2 = fy1Var;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(fy1Var2, z, objectVolatile, tv2Var3);
                        tv2Var2 = tv2Var3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(fy1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            fy1Var = fy1Var2;
                        }
                    }
                }
                this = fy1Var2;
                ycaVar = ycaVar2;
            }
            fy1Var2 = fy1Var;
            this = fy1Var2;
            ycaVar = ycaVar2;
        }
    }
}
