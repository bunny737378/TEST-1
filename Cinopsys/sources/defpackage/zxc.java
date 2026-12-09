package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
public final class zxc implements zs1 {
    public static final /* synthetic */ long f = gf0.a.objectFieldOffset(zxc.class.getDeclaredField("closedToken"));
    public final r27 b;
    public final w97 d;
    public final yb3 e;
    private volatile /* synthetic */ Object closedToken = null;
    public final ep1 c = new ep1();

    public zxc(r27 r27Var, yb3 yb3Var) {
        this.b = r27Var;
        w97 w97Var = new w97((u97) yb3Var.R(akd.H));
        this.d = w97Var;
        this.e = yb3Var.O(w97Var).O(new dc3("RawSourceChannel"));
        w97Var.M(true, new njc(this, (byte) 8), true);
    }

    @Override // defpackage.zs1
    public final void a(Throwable th) {
        String message;
        if (this.closedToken != null) {
            return;
        }
        CancellationException cancellationExceptionB = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationExceptionB == null) {
            if (th == null || (message = th.getMessage()) == null) {
                message = "Channel was cancelled";
            }
            cancellationExceptionB = v76.b(message, th);
        }
        this.d.H(cancellationExceptionB);
        e(cancellationExceptionB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zs1
    public final Throwable b() {
        Throwable th;
        pi2 pi2Var = (pi2) this.closedToken;
        if (pi2Var == null || (th = pi2Var.a) == 0) {
            return null;
        }
        if (th instanceof ta3) {
            return ((ta3) th).a();
        }
        return th instanceof CancellationException ? v76.b(((CancellationException) th).getMessage(), pi2Var.a) : new si2(th);
    }

    public final void c() {
        pi2 pi2Var = v7h.a;
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = f;
            zxc zxcVar = this;
            if (unsafe.compareAndSwapObject(zxcVar, j, (Object) null, pi2Var)) {
                try {
                    zxcVar.b.close();
                    zxcVar.d.s0();
                    return;
                } catch (Throwable th) {
                    try {
                        zxcVar.closedToken = new pi2(th);
                        throw th;
                    } catch (Throwable th2) {
                        zxcVar.d.s0();
                        throw th2;
                    }
                }
            }
            if (unsafe.getObjectVolatile(zxcVar, j) != null) {
                return;
            } else {
                this = zxcVar;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.zs1
    public final Object d(int i, la3 la3Var) throws Throwable {
        yxc yxcVar;
        if (la3Var instanceof yxc) {
            yxcVar = (yxc) la3Var;
            int i2 = yxcVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yxcVar.y = i2 - Integer.MIN_VALUE;
            } else {
                yxcVar = new yxc(this, la3Var);
            }
        } else {
            yxcVar = new yxc(this, la3Var);
        }
        Object obj = yxcVar.w;
        jc3 jc3Var = jc3.q;
        int i3 = yxcVar.y;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            if (this.closedToken != null) {
                Throwable thB = b();
                if (thB == null) {
                    return Boolean.valueOf(this.c.u >= ((long) i));
                }
                throw thB;
            }
            yb3 yb3Var = this.e;
            b96 b96Var = new b96(this, i, ja3Var, (byte) 2);
            yxcVar.v = i;
            yxcVar.y = 1;
            if (i53.T(yb3Var, b96Var, yxcVar) == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = yxcVar.v;
            d26.N(obj);
        }
        return Boolean.valueOf(this.c.u >= ((long) i));
    }

    public final void e(CancellationException cancellationException) {
        pi2 pi2Var = new pi2(cancellationException);
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = f;
            zxc zxcVar = this;
            if (unsafe.compareAndSwapObject(zxcVar, j, (Object) null, pi2Var)) {
                i53.A(bv3.a(zxcVar.e.O(lyc.a)), null, lc3.u, new iw1((byte) 26, (ja3) null, (Object) zxcVar, (Object) cancellationException), 1);
                return;
            } else if (unsafe.getObjectVolatile(zxcVar, j) != null) {
                return;
            } else {
                this = zxcVar;
            }
        }
    }

    @Override // defpackage.zs1
    public final ep1 h() {
        return this.c;
    }

    @Override // defpackage.zs1
    public final boolean i() {
        return this.closedToken != null && this.c.t();
    }
}
