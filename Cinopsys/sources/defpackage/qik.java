package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qik extends aik {
    public final iyg b;
    public final jyg c;
    public final xe8 d;

    public qik(int i, iyg iygVar, jyg jygVar, xe8 xe8Var) {
        super(i);
        this.c = jygVar;
        this.b = iygVar;
        this.d = xe8Var;
        if (i == 2 && iygVar.b) {
            ds.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // defpackage.uik
    public final void a(Status status) {
        this.d.getClass();
        this.c.a(e9e.n(status));
    }

    @Override // defpackage.uik
    public final void b(RuntimeException runtimeException) {
        this.c.a(runtimeException);
    }

    @Override // defpackage.uik
    public final void c(xhk xhkVar) throws DeadObjectException {
        jyg jygVar = this.c;
        try {
            iyg iygVar = this.b;
            ((c3d) ((iyg) iygVar.d).d).accept(xhkVar.g, jygVar);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(uik.e(e2));
        } catch (RuntimeException e3) {
            jygVar.a(e3);
        }
    }

    @Override // defpackage.uik
    public final void d(y9e y9eVar, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) y9eVar.u;
        jyg jygVar = this.c;
        map.put(jygVar, boolValueOf);
        jygVar.a.b(new y9e(y9eVar, jygVar));
    }

    @Override // defpackage.aik
    public final boolean f(xhk xhkVar) {
        return this.b.b;
    }

    @Override // defpackage.aik
    public final a85[] g(xhk xhkVar) {
        return this.b.a;
    }
}
