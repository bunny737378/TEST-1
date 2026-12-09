package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class pik extends aik {
    public final jyg b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pik(t78 t78Var, jyg jygVar) {
        this(4, jygVar);
        this.c = (byte) 1;
        this.d = t78Var;
    }

    @Override // defpackage.uik
    public final void a(Status status) {
        this.b.a(new h60(status));
    }

    @Override // defpackage.uik
    public final void b(RuntimeException runtimeException) {
        this.b.a(runtimeException);
    }

    @Override // defpackage.uik
    public final void c(xhk xhkVar) throws DeadObjectException {
        try {
            h(xhkVar);
        } catch (DeadObjectException e) {
            a(uik.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(uik.e(e2));
        } catch (RuntimeException e3) {
            this.b.a(e3);
        }
    }

    @Override // defpackage.uik
    public final /* bridge */ /* synthetic */ void d(y9e y9eVar, boolean z) {
        byte b = this.c;
    }

    @Override // defpackage.aik
    public final boolean f(xhk xhkVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gik) obj).a.a;
            default:
                gik gikVar = (gik) xhkVar.k.get((t78) obj);
                return gikVar != null && gikVar.a.a;
        }
    }

    @Override // defpackage.aik
    public final a85[] g(xhk xhkVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return (a85[]) ((gik) obj).a.c;
            default:
                gik gikVar = (gik) xhkVar.k.get((t78) obj);
                if (gikVar == null) {
                    return null;
                }
                return (a85[]) gikVar.a.c;
        }
    }

    public final void h(xhk xhkVar) {
        switch (this.c) {
            case 0:
                ((gik) this.d).a.d(xhkVar.g, this.b);
                t78 t78Var = ((u78) ((gik) this.d).a.b).c;
                if (t78Var != null) {
                    xhkVar.k.put(t78Var, (gik) this.d);
                }
                break;
            default:
                gik gikVar = (gik) xhkVar.k.remove((t78) this.d);
                if (gikVar == null) {
                    this.b.b(Boolean.FALSE);
                } else {
                    ((c3d) ((zn7) gikVar.b.t).c).accept(xhkVar.g, this.b);
                    u78 u78Var = (u78) gikVar.a.b;
                    u78Var.b = null;
                    u78Var.c = null;
                }
                break;
        }
    }

    public pik(int i, jyg jygVar) {
        super(i);
        this.b = jygVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pik(gik gikVar, jyg jygVar) {
        this(3, jygVar);
        this.c = (byte) 0;
        this.d = gikVar;
    }

    private final /* bridge */ /* synthetic */ void i(y9e y9eVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(y9e y9eVar, boolean z) {
    }
}
