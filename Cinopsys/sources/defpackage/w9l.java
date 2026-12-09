package defpackage;

import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class w9l implements Runnable {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ vel v;
    public final /* synthetic */ eal w;
    public final /* synthetic */ Object x;

    public w9l(eal ealVar, String str, String str2, vel velVar, pvk pvkVar) {
        this.t = str;
        this.u = str2;
        this.v = velVar;
        this.x = pvkVar;
        this.w = ealVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        gcl gclVar;
        switch (this.q) {
            case 0:
                AtomicReference atomicReference2 = (AtomicReference) this.x;
                synchronized (atomicReference2) {
                    try {
                        try {
                            eal ealVar = this.w;
                            f1l f1lVar = ealVar.v;
                            if (f1lVar == null) {
                                k2l k2lVar = ((f4l) ealVar.q).x;
                                f4l.m(k2lVar);
                                k2lVar.x.d("(legacy) Failed to get conditional properties; not connected to service", null, this.t, this.u);
                                atomicReference2.set(Collections.EMPTY_LIST);
                                atomicReference2.notify();
                                return;
                            }
                            atomicReference2.set(f1lVar.r(this.t, this.u, this.v));
                            ealVar.n0();
                            atomicReference = (AtomicReference) this.x;
                            atomicReference.notify();
                            return;
                        } catch (Throwable th) {
                            ((AtomicReference) this.x).notify();
                            throw th;
                        }
                    } catch (RemoteException e) {
                        k2l k2lVar2 = ((f4l) this.w.q).x;
                        f4l.m(k2lVar2);
                        k2lVar2.x.d("(legacy) Failed to get conditional properties; remote exception", null, this.t, e);
                        ((AtomicReference) this.x).set(Collections.EMPTY_LIST);
                        atomicReference = (AtomicReference) this.x;
                    }
                }
                break;
            default:
                pvk pvkVar = (pvk) this.x;
                String str = this.u;
                String str2 = this.t;
                eal ealVar2 = this.w;
                f4l f4lVar = (f4l) ealVar2.q;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        f1l f1lVar2 = ealVar2.v;
                        if (f1lVar2 == null) {
                            k2l k2lVar3 = f4lVar.x;
                            f4l.m(k2lVar3);
                            k2lVar3.x.c(str2, str, "Failed to get conditional properties; not connected to service");
                            gclVar = f4lVar.A;
                        } else {
                            arrayList = gcl.W0(f1lVar2.r(str2, str, this.v));
                            ealVar2.n0();
                            gclVar = f4lVar.A;
                        }
                    } catch (RemoteException e2) {
                        k2l k2lVar4 = f4lVar.x;
                        f4l.m(k2lVar4);
                        k2lVar4.x.d("Failed to get conditional properties; remote exception", str2, str, e2);
                    }
                    f4l.k(gclVar);
                    gclVar.V0(pvkVar, arrayList);
                    return;
                } catch (Throwable th2) {
                    gcl gclVar2 = f4lVar.A;
                    f4l.k(gclVar2);
                    gclVar2.V0(pvkVar, arrayList);
                    throw th2;
                }
        }
    }

    public w9l(eal ealVar, AtomicReference atomicReference, String str, String str2, vel velVar) {
        this.x = atomicReference;
        this.t = str;
        this.u = str2;
        this.v = velVar;
        this.w = ealVar;
    }
}
