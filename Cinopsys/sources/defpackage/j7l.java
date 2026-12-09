package defpackage;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class j7l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ AtomicReference t;
    public final /* synthetic */ u8l u;

    public j7l(u8l u8lVar, AtomicReference atomicReference, byte b) {
        this.q = b;
        switch (b) {
            case 1:
                this.t = atomicReference;
                Objects.requireNonNull(u8lVar);
                this.u = u8lVar;
                break;
            case 2:
                this.t = atomicReference;
                Objects.requireNonNull(u8lVar);
                this.u = u8lVar;
                break;
            case 3:
                this.t = atomicReference;
                Objects.requireNonNull(u8lVar);
                this.u = u8lVar;
                break;
            case 4:
                this.t = atomicReference;
                Objects.requireNonNull(u8lVar);
                this.u = u8lVar;
                break;
            case 5:
                this.u = u8lVar;
                this.t = atomicReference;
                break;
            default:
                this.t = atomicReference;
                Objects.requireNonNull(u8lVar);
                this.u = u8lVar;
                break;
        }
    }

    private final void a() {
        AtomicReference atomicReference = this.t;
        synchronized (atomicReference) {
            try {
                f4l f4lVar = (f4l) this.u.q;
                atomicReference.set(Double.valueOf(f4lVar.v.i0(f4lVar.q().f0(), z0l.o0)));
                this.t.notify();
            } catch (Throwable th) {
                this.t.notify();
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.q) {
            case 0:
                AtomicReference atomicReference = this.t;
                synchronized (atomicReference) {
                    try {
                        f4l f4lVar = (f4l) this.u.q;
                        atomicReference.set(Boolean.valueOf(f4lVar.v.j0(f4lVar.q().f0(), z0l.k0)));
                        this.t.notify();
                    } catch (Throwable th) {
                        this.t.notify();
                        throw th;
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference2 = this.t;
                synchronized (atomicReference2) {
                    try {
                        f4l f4lVar2 = (f4l) this.u.q;
                        zrk zrkVar = f4lVar2.v;
                        String strF0 = f4lVar2.q().f0();
                        x0l x0lVar = z0l.l0;
                        zrkVar.getClass();
                        atomicReference2.set(TextUtils.isEmpty(strF0) ? (String) x0lVar.a(null) : (String) x0lVar.a(zrkVar.v.b(strF0, x0lVar.a)));
                        this.t.notify();
                    } catch (Throwable th2) {
                        this.t.notify();
                        throw th2;
                    }
                }
                return;
            case 2:
                AtomicReference atomicReference3 = this.t;
                synchronized (atomicReference3) {
                    try {
                        f4l f4lVar3 = (f4l) this.u.q;
                        atomicReference3.set(Long.valueOf(f4lVar3.v.g0(f4lVar3.q().f0(), z0l.m0)));
                        this.t.notify();
                    } catch (Throwable th3) {
                        this.t.notify();
                        throw th3;
                    }
                }
                return;
            case 3:
                AtomicReference atomicReference4 = this.t;
                synchronized (atomicReference4) {
                    try {
                        f4l f4lVar4 = (f4l) this.u.q;
                        atomicReference4.set(Integer.valueOf(f4lVar4.v.h0(f4lVar4.q().f0(), z0l.n0)));
                        this.t.notify();
                    } catch (Throwable th4) {
                        this.t.notify();
                        throw th4;
                    }
                }
                return;
            case 4:
                a();
                return;
            default:
                eal ealVarO = ((f4l) this.u.q).o();
                yal yalVarD = yal.d(g2l.w);
                AtomicReference atomicReference5 = this.t;
                ealVarO.P();
                ealVarO.a0();
                ealVarO.o0(new n02(ealVarO, atomicReference5, ealVarO.q0(false), yalVarD, false, (byte) 8));
                return;
        }
    }
}
