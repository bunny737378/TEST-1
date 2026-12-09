package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class nik extends uik {
    public final sjk b;

    public nik(sjk sjkVar) {
        super(1);
        this.b = sjkVar;
    }

    @Override // defpackage.uik
    public final void a(Status status) {
        try {
            this.b.h(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // defpackage.uik
    public final void b(RuntimeException runtimeException) {
        try {
            this.b.h(new Status(10, lra.p(runtimeException.getClass().getSimpleName(), ": ", runtimeException.getLocalizedMessage()), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // defpackage.uik
    public final void c(xhk xhkVar) throws DeadObjectException {
        try {
            sjk sjkVar = this.b;
            try {
                try {
                    sjkVar.g(xhkVar.g);
                } catch (DeadObjectException e) {
                    sjkVar.h(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                sjkVar.h(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }

    @Override // defpackage.uik
    public final void d(y9e y9eVar, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) y9eVar.t;
        sjk sjkVar = this.b;
        map.put(sjkVar, boolValueOf);
        sjkVar.a(new thk(y9eVar, sjkVar));
    }
}
