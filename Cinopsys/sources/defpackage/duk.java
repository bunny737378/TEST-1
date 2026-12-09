package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class duk implements ServiceConnection {
    public final yg1 q;
    public final rtk t;
    public final rtk u;
    public final /* synthetic */ xg1 v;

    public duk(xg1 xg1Var, yg1 yg1Var) {
        this.v = xg1Var;
        ul8 ul8Var = xg1Var.E;
        this.t = new rtk(ul8Var);
        this.u = new rtk(ul8Var);
        this.q = yg1Var;
    }

    public final Long a(boolean z) {
        try {
            Object obj = this.v.a;
            if (!z) {
                synchronized (obj) {
                    rtk rtkVar = this.u;
                    if (!rtkVar.b) {
                        return null;
                    }
                    long jJ0 = rtkVar.a.j0();
                    if (!rtkVar.b) {
                        throw new IllegalStateException("This stopwatch is already stopped.");
                    }
                    rtkVar.b = false;
                    long j = (jJ0 - rtkVar.d) + rtkVar.c;
                    rtkVar.c = j;
                    return Long.valueOf(j / 1000000);
                }
            }
            synchronized (obj) {
                try {
                    rtk rtkVar2 = this.t;
                    if (!rtkVar2.b) {
                        return null;
                    }
                    long jJ1 = rtkVar2.a.j0();
                    if (!rtkVar2.b) {
                        throw new IllegalStateException("This stopwatch is already stopped.");
                    }
                    rtkVar2.b = false;
                    long j2 = (jJ1 - rtkVar2.d) + rtkVar2.c;
                    rtkVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            nuk.i("BillingClient", "Exception getting connection establishment duration.", th2);
            return null;
        }
        nuk.i("BillingClient", "Exception getting connection establishment duration.", th2);
        return null;
    }

    public final void b(ih1 ih1Var, int i, String str, boolean z, int i2) {
        try {
            e6l e6lVarR = l6l.r();
            e6lVarR.e(ih1Var.a);
            String str2 = ih1Var.c;
            e6lVarR.b();
            l6l.t((l6l) e6lVarR.t, str2);
            e6lVarR.d(i);
            e6lVarR.b();
            l6l.u((l6l) e6lVarR.t, i2);
            if (str != null) {
                e6lVarR.b();
                l6l.s((l6l) e6lVarR.t, str);
            }
            Long lA = a(z);
            xg1 xg1Var = this.v;
            if (!z) {
                q8l q8lVarQ = r8l.q();
                q8lVarQ.d(e6lVarR);
                if (lA != null) {
                    q8lVarQ.e(lA.longValue());
                }
                xg1Var.h.N((r8l) q8lVarQ.a());
                return;
            }
            z8l z8lVarQ = c9l.q();
            z8lVarQ.d(false);
            z8lVarQ.e();
            z8lVarQ.b();
            c9l.u((c9l) z8lVarQ.t, i2);
            if (lA != null) {
                long jLongValue = lA.longValue();
                z8lVarQ.b();
                c9l.t((c9l) z8lVarQ.t, jLongValue);
            }
            v5l v5lVarT = y5l.t();
            v5lVarT.d(e6lVarR);
            v5lVarT.f(6);
            v5lVarT.e(z8lVarQ);
            xg1Var.C((y5l) v5lVarT.a());
        } catch (Throwable th) {
            nuk.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(int i, boolean z) {
        try {
            Long lA = a(z);
            xg1 xg1Var = this.v;
            if (!z) {
                q8l q8lVarQ = r8l.q();
                e6l e6lVarR = l6l.r();
                e6lVarR.e(0);
                e6lVarR.b();
                l6l.u((l6l) e6lVarR.t, i);
                q8lVarQ.d(e6lVarR);
                if (lA != null) {
                    q8lVarQ.e(lA.longValue());
                }
                xg1Var.h.N((r8l) q8lVarQ.a());
                return;
            }
            b6l b6lVarR = d6l.r();
            b6lVarR.g(6);
            z8l z8lVarQ = c9l.q();
            z8lVarQ.d(false);
            z8lVarQ.e();
            z8lVarQ.b();
            c9l.u((c9l) z8lVarQ.t, i);
            if (lA != null) {
                long jLongValue = lA.longValue();
                z8lVarQ.b();
                c9l.t((c9l) z8lVarQ.t, jLongValue);
            }
            b6lVarR.f(z8lVarQ);
            xg1Var.D((d6l) b6lVarR.a());
        } catch (Throwable th) {
            nuk.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void d(ih1 ih1Var) {
        xg1 xg1Var = this.v;
        synchronized (xg1Var.a) {
            if (xg1Var.b == 3) {
                return;
            }
            try {
                this.q.d(ih1Var);
            } catch (Throwable th) {
                nuk.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    public final void e(Exception exc, boolean z, int i) {
        int i2;
        nuk.i("BillingClient", "Exception while invoking initialize AIDL method", exc);
        boolean z2 = exc instanceof DeadObjectException;
        if (z2) {
            i2 = 132;
        } else if (exc instanceof RemoteException) {
            i2 = 134;
        } else {
            i2 = exc instanceof SecurityException ? 133 : 131;
        }
        int i3 = i2;
        String strA = wwk.a(exc);
        this.v.F(0);
        b(z2 ? dxk.j : dxk.h, i3, strA, z, i);
        d(z2 ? dxk.j : dxk.h);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    public final void f(Exception exc, boolean z) {
        int i;
        int i2;
        String strA;
        ih1 ih1Var;
        ih1 ih1Var2;
        nuk.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", exc);
        boolean z2 = exc instanceof DeadObjectException;
        if (z2) {
            i2 = 91;
        } else {
            if (!(exc instanceof RemoteException)) {
                if (exc instanceof SecurityException) {
                    i2 = 92;
                } else {
                    i = 42;
                }
                if (lra.a(i, 42)) {
                    strA = wwk.a(exc);
                } else {
                    strA = null;
                }
                String str = strA;
                this.v.F(0);
                if (z2) {
                    ih1Var = dxk.j;
                } else {
                    ih1Var = dxk.h;
                }
                b(ih1Var, i, str, z, 0);
                if (z2) {
                    ih1Var2 = dxk.j;
                } else {
                    ih1Var2 = dxk.h;
                }
                d(ih1Var2);
            }
            i2 = 90;
        }
        i = i2;
        if (lra.a(i, 42)) {
            strA = wwk.a(exc);
        } else {
            strA = null;
        }
        String str2 = strA;
        this.v.F(0);
        if (z2) {
            ih1Var = dxk.j;
        } else {
            ih1Var = dxk.h;
        }
        b(ih1Var, i, str2, z, 0);
        if (z2) {
            ih1Var2 = dxk.j;
        } else {
            ih1Var2 = dxk.h;
        }
        d(ih1Var2);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        nuk.h("BillingClient", "Billing service died.");
        try {
            xg1 xg1Var = this.v;
            synchronized (xg1Var.a) {
                z = xg1Var.b == 1;
            }
            y9e y9eVar = xg1Var.h;
            if (z) {
                v5l v5lVarT = y5l.t();
                v5lVarT.f(6);
                e6l e6lVarR = l6l.r();
                e6lVarR.d(110);
                v5lVarT.d(e6lVarR);
                z8l z8lVarQ = c9l.q();
                z8lVarQ.d(false);
                z8lVarQ.e();
                v5lVarT.e(z8lVarQ);
                y9eVar.D((y5l) v5lVarT.a());
            } else {
                y9eVar.K(r6l.r());
            }
        } catch (Throwable th) {
            nuk.i("BillingClient", "Unable to log.", th);
        }
        xg1 xg1Var2 = this.v;
        synchronized (xg1Var2.a) {
            if (xg1Var2.b == 3 || xg1Var2.b == 0) {
                return;
            }
            xg1Var2.F(0);
            xg1Var2.H();
            try {
                this.q.f();
            } catch (Throwable th2) {
                nuk.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        nuk.g("BillingClient", "Billing service connected.");
        xg1 xg1Var = this.v;
        synchronized (xg1Var.a) {
            if (xg1Var.b == 3) {
                return;
            }
            xg1Var.i = hsk.M(iBinder);
            if (xg1.j(new nr9(this, (byte) 1), 30000L, new m70((Object) this, (byte) 12), xg1Var.k(), xg1Var.i()) == null) {
                ih1 ih1VarN = xg1Var.n();
                xg1Var.E(25, ih1VarN);
                d(ih1VarN);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        nuk.h("BillingClient", "Billing service disconnected.");
        try {
            xg1 xg1Var = this.v;
            synchronized (xg1Var.a) {
                z = xg1Var.b == 1;
            }
            y9e y9eVar = xg1Var.h;
            if (z) {
                v5l v5lVarT = y5l.t();
                v5lVarT.f(6);
                e6l e6lVarR = l6l.r();
                e6lVarR.d(109);
                v5lVarT.d(e6lVarR);
                z8l z8lVarQ = c9l.q();
                z8lVarQ.d(false);
                z8lVarQ.e();
                v5lVarT.e(z8lVarQ);
                y9eVar.D((y5l) v5lVarT.a());
            } else {
                y9eVar.O(x8l.r());
            }
        } catch (Throwable th) {
            nuk.i("BillingClient", "Unable to log.", th);
        }
        xg1 xg1Var2 = this.v;
        synchronized (xg1Var2.a) {
            if (!xuh.X()) {
                rtk rtkVar = this.u;
                rtkVar.c = 0L;
                rtkVar.b = false;
                rtkVar.a();
                if (xg1Var2.b == 3) {
                    return;
                }
            } else {
                if (xg1Var2.b == 3 || xg1Var2.b == 0) {
                    return;
                }
                rtk rtkVar2 = this.u;
                rtkVar2.c = 0L;
                rtkVar2.b = false;
                rtkVar2.a();
            }
            xg1Var2.F(0);
            try {
                this.q.f();
            } catch (Throwable th2) {
                nuk.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
