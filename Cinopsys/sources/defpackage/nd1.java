package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class nd1 {
    public static final a85[] P = new a85[0];
    public lkk A;
    public md1 B;
    public IInterface C;
    public qxk E;
    public final kd1 G;
    public final ld1 H;
    public final short I;
    public final String J;
    public volatile String K;
    public b13 t;
    public final Context u;
    public final bdl v;
    public final e36 w;
    public final btk x;
    public volatile String q = null;
    public final Object y = new Object();
    public final Object z = new Object();
    public final ArrayList D = new ArrayList();
    public byte F = 1;
    public x43 L = null;
    public boolean M = false;
    public volatile e5l N = null;
    public final AtomicInteger O = new AtomicInteger(0);

    /* JADX WARN: Multi-variable type inference failed */
    public nd1(Context context, Looper looper, bdl bdlVar, e36 e36Var, int i, kd1 kd1Var, ld1 ld1Var, String str) {
        ual.q("Context must not be null", context);
        this.u = context;
        ual.q("Looper must not be null", looper);
        ual.q("Supervisor must not be null", bdlVar);
        this.v = bdlVar;
        ual.q("API availability must not be null", e36Var);
        this.w = e36Var;
        this.x = new btk(this, looper);
        this.I = i;
        this.G = kd1Var;
        this.H = ld1Var;
        this.J = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(int i, IInterface iInterface) {
        b13 b13Var;
        ual.k((i == 4) == (iInterface != null));
        synchronized (this.y) {
            this.F = i;
            this.C = iInterface;
            Bundle bundle = null;
            if (i == 1) {
                qxk qxkVar = this.E;
                if (qxkVar != null) {
                    bdl bdlVar = this.v;
                    String str = (String) this.t.b;
                    ual.p(str);
                    this.t.getClass();
                    if (this.J == null) {
                        this.u.getClass();
                    }
                    bdlVar.c(str, qxkVar, this.t.a);
                    this.E = null;
                }
            } else if (i == 2 || i == 3) {
                qxk qxkVar2 = this.E;
                if (qxkVar2 != null && (b13Var = this.t) != null) {
                    String str2 = (String) b13Var.b;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 92);
                    sb.append("Calling connect() while still connected, missing disconnect() for ");
                    sb.append(str2);
                    sb.append(" on com.google.android.gms");
                    Log.e("GmsClient", sb.toString());
                    bdl bdlVar2 = this.v;
                    String str3 = (String) this.t.b;
                    ual.p(str3);
                    this.t.getClass();
                    if (this.J == null) {
                        this.u.getClass();
                    }
                    bdlVar2.c(str3, qxkVar2, this.t.a);
                    this.O.incrementAndGet();
                }
                qxk qxkVar3 = new qxk(this, this.O.get());
                this.E = qxkVar3;
                String strW = w();
                boolean zX = x();
                b13 b13Var2 = new b13();
                b13Var2.b = strW;
                b13Var2.a = zX;
                this.t = b13Var2;
                if (zX && i() < 17895000) {
                    throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.t.b)));
                }
                bdl bdlVar3 = this.v;
                String str4 = (String) this.t.b;
                ual.p(str4);
                this.t.getClass();
                String name = this.J;
                if (name == null) {
                    name = this.u.getClass().getName();
                }
                x43 x43VarB = bdlVar3.b(new fal(str4, this.t.a), qxkVar3, name, null);
                if (!(x43VarB.t == 0)) {
                    String str5 = (String) this.t.b;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 56);
                    sb2.append("unable to connect to service: ");
                    sb2.append(str5);
                    sb2.append(" on com.google.android.gms");
                    Log.w("GmsClient", sb2.toString());
                    int i2 = x43VarB.t;
                    if (i2 == -1) {
                        i2 = 16;
                    }
                    if (x43VarB.u != null) {
                        bundle = new Bundle();
                        bundle.putParcelable("pendingIntent", x43VarB.u);
                    }
                    int i3 = this.O.get();
                    c0l c0lVar = new c0l(this, i2, bundle);
                    btk btkVar = this.x;
                    btkVar.sendMessage(btkVar.obtainMessage(7, i3, -1, c0lVar));
                }
            } else if (i == 4) {
                ual.p(iInterface);
                System.currentTimeMillis();
            }
        }
    }

    public final void b(String str) {
        this.q = str;
        p();
    }

    public final void c(z8a z8aVar) {
        z8aVar.n();
    }

    public final boolean d() {
        boolean z;
        synchronized (this.y) {
            byte b = this.F;
            z = true;
            if (b != 2 && b != 3) {
                z = false;
            }
        }
        return z;
    }

    public final void e() {
        if (!g() || this.t == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    public final void f(md1 md1Var) {
        this.B = md1Var;
        A(2, null);
    }

    public final boolean g() {
        boolean z;
        synchronized (this.y) {
            z = this.F == 4;
        }
        return z;
    }

    public int i() {
        return 12451000;
    }

    public final a85[] j() {
        e5l e5lVar = this.N;
        if (e5lVar == null) {
            return null;
        }
        return e5lVar.t;
    }

    public final String k() {
        return this.q;
    }

    public boolean l() {
        return false;
    }

    public final void m(gr6 gr6Var, Set set) {
        Bundle bundleS = s();
        String str = this.K;
        short s = this.I;
        int i = e36.a;
        Scope[] scopeArr = pw5.G;
        Bundle bundle = new Bundle();
        a85[] a85VarArr = pw5.H;
        pw5 pw5Var = new pw5(6, s, i, null, null, scopeArr, bundle, null, a85VarArr, a85VarArr, true, 0, false, str);
        pw5Var.v = this.u.getPackageName();
        pw5Var.y = bundleS;
        if (set != null) {
            pw5Var.x = (Scope[]) set.toArray(new Scope[0]);
        }
        if (l()) {
            Account accountQ = q();
            if (accountQ == null) {
                accountQ = new Account("<<default account>>", "com.google");
            }
            pw5Var.z = accountQ;
            if (gr6Var != null) {
                pw5Var.w = gr6Var.asBinder();
            }
        }
        pw5Var.A = P;
        pw5Var.B = r();
        if (y()) {
            pw5Var.E = true;
        }
        try {
            synchronized (this.z) {
                lkk lkkVar = this.A;
                if (lkkVar != null) {
                    lkkVar.a(new mwk(this, this.O.get()), pw5Var);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i2 = this.O.get();
            btk btkVar = this.x;
            btkVar.sendMessage(btkVar.obtainMessage(6, i2, 3));
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i3 = this.O.get();
            yyk yykVar = new yyk(this, 8, null, null);
            btk btkVar2 = this.x;
            btkVar2.sendMessage(btkVar2.obtainMessage(1, i3, -1, yykVar));
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i4 = this.O.get();
            yyk yykVar2 = new yyk(this, 8, null, null);
            btk btkVar3 = this.x;
            btkVar3.sendMessage(btkVar3.obtainMessage(1, i4, -1, yykVar2));
        }
    }

    public final void n() {
        int iB = this.w.b(this.u, i());
        if (iB == 0) {
            f(new vgl(this));
            return;
        }
        A(1, null);
        this.B = new vgl(this);
        int i = this.O.get();
        btk btkVar = this.x;
        btkVar.sendMessage(btkVar.obtainMessage(3, i, iB, null));
    }

    public IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof oik ? (oik) iInterfaceQueryLocalInterface : new oik(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 0);
    }

    public final void p() {
        this.O.incrementAndGet();
        ArrayList arrayList = this.D;
        synchronized (arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                fkk fkkVar = (fkk) arrayList.get(i);
                synchronized (fkkVar) {
                    try {
                        fkkVar.a = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            arrayList.clear();
        }
        synchronized (this.z) {
            this.A = null;
        }
        A(1, null);
    }

    public Account q() {
        return null;
    }

    public a85[] r() {
        return P;
    }

    public Bundle s() {
        return new Bundle();
    }

    public Set t() {
        return Collections.EMPTY_SET;
    }

    public final IInterface u() {
        IInterface iInterface;
        synchronized (this.y) {
            if (this.F == 5) {
                throw new DeadObjectException();
            }
            if (!g()) {
                throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
            }
            IInterface iInterface2 = this.C;
            ual.q("Client is connected but service is null", iInterface2);
            iInterface = iInterface2;
        }
        return iInterface;
    }

    public String v() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    public String w() {
        return "com.google.android.gms.signin.service.START";
    }

    public boolean x() {
        return i() >= 211700000;
    }

    public boolean y() {
        return this instanceof rjk;
    }

    public final /* synthetic */ boolean z(int i, int i2, IInterface iInterface) {
        synchronized (this.y) {
            if (this.F != i) {
                return false;
            }
            A(i2, iInterface);
            return true;
        }
    }

    public final void h() {
    }
}
