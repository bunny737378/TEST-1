package defpackage;

import android.os.RemoteException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class u7h implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public u7h(eal ealVar, AtomicReference atomicReference, vel velVar) {
        this.q = (byte) 1;
        this.t = atomicReference;
        this.u = velVar;
        Objects.requireNonNull(ealVar);
        this.v = ealVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        switch (this.q) {
            case 0:
                fy1 fy1Var = (fy1) this.t;
                try {
                    bf3.b0(fy1Var.w.E(xe8.L), new ub2((tgd) this.u, fy1Var, (vt) this.v, null, (byte) 8));
                    return;
                } catch (Throwable th) {
                    fy1Var.a(th);
                    return;
                }
            case 1:
                AtomicReference atomicReference2 = (AtomicReference) this.t;
                synchronized (atomicReference2) {
                    try {
                        try {
                            eal ealVar = (eal) this.v;
                            f4l f4lVar = (f4l) ealVar.q;
                            h3l h3lVar = f4lVar.w;
                            f4l.k(h3lVar);
                            if (h3lVar.g0().i(kzk.u)) {
                                f1l f1lVar = ealVar.v;
                                if (f1lVar != null) {
                                    atomicReference2.set(f1lVar.w((vel) this.u));
                                    String str = (String) atomicReference2.get();
                                    if (str != null) {
                                        u8l u8lVar = ((f4l) ealVar.q).E;
                                        f4l.l(u8lVar);
                                        u8lVar.y.set(str);
                                        h3l h3lVar2 = f4lVar.w;
                                        f4l.k(h3lVar2);
                                        h3lVar2.y.i(str);
                                    }
                                    ealVar.n0();
                                    atomicReference = (AtomicReference) this.t;
                                    atomicReference.notify();
                                    return;
                                }
                                k2l k2lVar = f4lVar.x;
                                f4l.m(k2lVar);
                                k2lVar.x.a("Failed to get app instance id");
                            } else {
                                k2l k2lVar2 = f4lVar.x;
                                f4l.m(k2lVar2);
                                k2lVar2.C.a("Analytics storage consent denied; will not get app instance id");
                                u8l u8lVar2 = ((f4l) ealVar.q).E;
                                f4l.l(u8lVar2);
                                u8lVar2.y.set(null);
                                h3l h3lVar3 = f4lVar.w;
                                f4l.k(h3lVar3);
                                h3lVar3.y.i(null);
                                atomicReference2.set(null);
                            }
                            atomicReference2.notify();
                            return;
                        } catch (Throwable th2) {
                            ((AtomicReference) this.t).notify();
                            throw th2;
                        }
                    } catch (RemoteException e) {
                        k2l k2lVar3 = ((f4l) ((eal) this.v).q).x;
                        f4l.m(k2lVar3);
                        k2lVar3.x.b("Failed to get app instance id", e);
                        atomicReference = (AtomicReference) this.t;
                    }
                }
                break;
            default:
                if (((o1d) this.t).q != null) {
                    w46.o();
                    return;
                }
                ufl uflVar = (ufl) this.u;
                mbl mblVar = (mbl) this.v;
                mgl mglVarC = agl.c();
                ufl uflVarB = agl.b(mglVarC, uflVar);
                try {
                    mblVar.run();
                    agl.b(mglVarC, uflVarB);
                    return;
                } catch (Throwable th3) {
                    try {
                        wfl.a(th3);
                        throw th3;
                    } catch (Throwable th4) {
                        agl.b(mglVarC, uflVarB);
                        throw th4;
                    }
                }
        }
    }

    public final String toString() {
        switch (this.q) {
            case 2:
                mbl mblVar = (mbl) this.v;
                StringBuilder sb = new StringBuilder(mblVar.toString().length() + 14);
                sb.append("propagating=[");
                sb.append(mblVar);
                sb.append(']');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ u7h(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
