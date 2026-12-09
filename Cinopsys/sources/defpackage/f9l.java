package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class f9l implements Runnable {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ vel v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ eal x;
    public final /* synthetic */ Object y;

    public f9l(eal ealVar, String str, String str2, vel velVar, boolean z, pvk pvkVar) {
        this.t = str;
        this.u = str2;
        this.v = velVar;
        this.w = z;
        this.y = pvkVar;
        this.x = ealVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        gcl gclVar;
        AtomicReference atomicReference;
        switch (this.q) {
            case 0:
                String str = this.u;
                String str2 = this.t;
                pvk pvkVar = (pvk) this.y;
                eal ealVar = this.x;
                f4l f4lVar = (f4l) ealVar.q;
                Bundle bundle = new Bundle();
                try {
                    try {
                        f1l f1lVar = ealVar.v;
                        if (f1lVar == null) {
                            k2l k2lVar = f4lVar.x;
                            f4l.m(k2lVar);
                            k2lVar.x.c(str2, str, "Failed to get user properties; not connected to service");
                            gclVar = f4lVar.A;
                            f4l.k(gclVar);
                            gclVar.U0(pvkVar, bundle);
                            return;
                        }
                        List<acl> listX = f1lVar.x(str2, str, this.w, this.v);
                        String[] strArr = gcl.y;
                        Bundle bundle2 = new Bundle();
                        if (listX != null) {
                            for (acl aclVar : listX) {
                                String str3 = aclVar.w;
                                String str4 = aclVar.t;
                                if (str3 != null) {
                                    bundle2.putString(str4, str3);
                                } else {
                                    Long l = aclVar.v;
                                    if (l != null) {
                                        bundle2.putLong(str4, l.longValue());
                                    } else {
                                        Double d = aclVar.y;
                                        if (d != null) {
                                            bundle2.putDouble(str4, d.doubleValue());
                                        }
                                    }
                                }
                            }
                        }
                        try {
                            ealVar.n0();
                            gcl gclVar2 = f4lVar.A;
                            f4l.k(gclVar2);
                            gclVar2.U0(pvkVar, bundle2);
                            return;
                        } catch (RemoteException e) {
                            e = e;
                            bundle = bundle2;
                            k2l k2lVar2 = f4lVar.x;
                            f4l.m(k2lVar2);
                            k2lVar2.x.c(str2, e, "Failed to get user properties; remote exception");
                            gclVar = f4lVar.A;
                            f4l.k(gclVar);
                            gclVar.U0(pvkVar, bundle);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            bundle = bundle2;
                            gcl gclVar3 = f4lVar.A;
                            f4l.k(gclVar3);
                            gclVar3.U0(pvkVar, bundle);
                            throw th;
                        }
                    } catch (RemoteException e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            default:
                AtomicReference atomicReference2 = (AtomicReference) this.y;
                synchronized (atomicReference2) {
                    try {
                        try {
                            eal ealVar2 = this.x;
                            f1l f1lVar2 = ealVar2.v;
                            if (f1lVar2 == null) {
                                k2l k2lVar3 = ((f4l) ealVar2.q).x;
                                f4l.m(k2lVar3);
                                k2lVar3.x.d("(legacy) Failed to get user properties; not connected to service", null, this.t, this.u);
                                atomicReference2.set(Collections.EMPTY_LIST);
                                atomicReference2.notify();
                                return;
                            }
                            atomicReference2.set(f1lVar2.x(this.t, this.u, this.w, this.v));
                            ealVar2.n0();
                            atomicReference = (AtomicReference) this.y;
                            atomicReference.notify();
                            return;
                        } catch (RemoteException e3) {
                            k2l k2lVar4 = ((f4l) this.x.q).x;
                            f4l.m(k2lVar4);
                            k2lVar4.x.d("(legacy) Failed to get user properties; remote exception", null, this.t, e3);
                            ((AtomicReference) this.y).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.y;
                        }
                    } catch (Throwable th3) {
                        ((AtomicReference) this.y).notify();
                        throw th3;
                    }
                }
                break;
        }
    }

    public f9l(eal ealVar, AtomicReference atomicReference, String str, String str2, vel velVar, boolean z) {
        this.y = atomicReference;
        this.t = str;
        this.u = str2;
        this.v = velVar;
        this.w = z;
        this.x = ealVar;
    }
}
