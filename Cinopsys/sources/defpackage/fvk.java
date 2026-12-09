package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class fvk extends qtk implements pvk {
    public final AtomicReference f;
    public boolean g;

    public fvk() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        this.f = new AtomicReference();
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0002, code lost:
    
        r3 = r3.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object I(android.os.Bundle r3, java.lang.Class r4) {
        /*
            if (r3 == 0) goto L2a
            java.lang.String r0 = "r"
            java.lang.Object r3 = r3.get(r0)
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> Lf
            return r3
        Lf:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            java.lang.String r1 = "Unexpected object type. Expected, Received: "
            java.lang.String r2 = ", "
            java.lang.String r3 = defpackage.cg5.n(r1, r4, r2, r3)
            java.lang.String r4 = "AM"
            android.util.Log.w(r4, r3, r0)
            throw r0
        L2a:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fvk.I(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    public final Bundle H(long j) {
        Bundle bundle;
        AtomicReference atomicReference = this.f;
        synchronized (atomicReference) {
            if (!this.g) {
                try {
                    atomicReference.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f.get();
        }
        return bundle;
    }

    @Override // defpackage.qtk
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) stk.a(parcel, Bundle.CREATOR);
        stk.d(parcel);
        y(bundle);
        parcel2.writeNoException();
        return true;
    }

    public final String f(long j) {
        return (String) I(H(j), String.class);
    }

    public final Long g() {
        return (Long) I(H(500L), Long.class);
    }

    @Override // defpackage.pvk
    public final void y(Bundle bundle) {
        AtomicReference atomicReference = this.f;
        synchronized (atomicReference) {
            try {
                atomicReference.set(bundle);
                this.g = true;
                this.f.notify();
            } catch (Throwable th) {
                this.f.notify();
                throw th;
            }
        }
    }
}
