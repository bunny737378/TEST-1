package defpackage;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public final class xhk implements f36, g36 {
    public final f50 g;
    public final i60 h;
    public final y9e i;
    public final int l;
    public final jik m;
    public boolean n;
    public final /* synthetic */ h36 r;
    public final LinkedList f = new LinkedList();
    public final HashSet j = new HashSet();
    public final HashMap k = new HashMap();
    public final ArrayList o = new ArrayList();
    public x43 p = null;
    public int q = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public xhk(h36 h36Var, b36 b36Var) {
        this.r = h36Var;
        Looper looper = h36Var.E.getLooper();
        ai2 ai2VarA = b36Var.a();
        bm2 bm2Var = new bm2((String) ai2VarA.u, (String) ai2VarA.v, (xe0) ai2VarA.t);
        f50 f50VarV = ((ick) b36Var.c.q).v(b36Var.a, looper, bm2Var, b36Var.d, this, this);
        String str = b36Var.b;
        if (str != null && (f50VarV instanceof nd1)) {
            ((nd1) f50VarV).K = str;
        }
        if (str != null && (f50VarV instanceof rca)) {
            lra.z(f50VarV);
            throw null;
        }
        this.g = f50VarV;
        this.h = b36Var.e;
        this.i = new y9e((byte) 16);
        this.l = b36Var.g;
        if (!f50VarV.l()) {
            this.m = null;
            return;
        }
        Context context = h36Var.w;
        cjk cjkVar = h36Var.E;
        ai2 ai2VarA2 = b36Var.a();
        this.m = new jik(context, cjkVar, new bm2((String) ai2VarA2.u, (String) ai2VarA2.v, (xe0) ai2VarA2.t));
    }

    @Override // defpackage.g36
    public final void a(x43 x43Var) {
        p(x43Var, null);
    }

    public final a85 b(a85[] a85VarArr) {
        if (a85VarArr == null || a85VarArr.length == 0) {
            return null;
        }
        a85[] a85VarArrJ = this.g.j();
        if (a85VarArrJ == null) {
            a85VarArrJ = new a85[0];
        }
        ve0 ve0Var = new ve0(a85VarArrJ.length);
        for (a85 a85Var : a85VarArrJ) {
            ve0Var.put(a85Var.q, Long.valueOf(a85Var.d()));
        }
        for (a85 a85Var2 : a85VarArr) {
            Long l = (Long) ve0Var.get(a85Var2.q);
            if (l == null || l.longValue() < a85Var2.d()) {
                return a85Var2;
            }
        }
        return null;
    }

    public final void c(x43 x43Var) {
        HashSet hashSet = this.j;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else if (it.next() != null) {
            w46.o();
        } else {
            if (dtk.i(x43Var, x43.x)) {
                this.g.e();
            }
            throw null;
        }
    }

    public final void d(Status status) {
        ual.l(this.r.E);
        e(status, null, false);
    }

    public final void e(Status status, RuntimeException runtimeException, boolean z) {
        ual.l(this.r.E);
        if ((status == null) == (runtimeException == null)) {
            ds.i("Status XOR exception should be null");
            return;
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            uik uikVar = (uik) it.next();
            if (!z || uikVar.a == 2) {
                if (status != null) {
                    uikVar.a(status);
                } else {
                    uikVar.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    @Override // defpackage.f36
    public final void f(int i) {
        Looper looperMyLooper = Looper.myLooper();
        cjk cjkVar = this.r.E;
        if (looperMyLooper == cjkVar.getLooper()) {
            j(i);
        } else {
            cjkVar.post(new px1(this, i, (byte) 1));
        }
    }

    @Override // defpackage.f36
    public final void g() {
        Looper looperMyLooper = Looper.myLooper();
        cjk cjkVar = this.r.E;
        if (looperMyLooper == cjkVar.getLooper()) {
            i();
        } else {
            cjkVar.post(new m70((Object) this, (byte) 9));
        }
    }

    public final void h() {
        LinkedList linkedList = this.f;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            uik uikVar = (uik) arrayList.get(i);
            if (!this.g.g()) {
                return;
            }
            if (l(uikVar)) {
                linkedList.remove(uikVar);
            }
        }
    }

    public final void i() {
        f50 f50Var = this.g;
        h36 h36Var = this.r;
        ual.l(h36Var.E);
        this.p = null;
        c(x43.x);
        cjk cjkVar = h36Var.E;
        if (this.n) {
            i60 i60Var = this.h;
            cjkVar.removeMessages(11, i60Var);
            cjkVar.removeMessages(9, i60Var);
            this.n = false;
        }
        Iterator it = this.k.values().iterator();
        while (it.hasNext()) {
            gik gikVar = (gik) it.next();
            if (b(gikVar.a.c()) != null) {
                it.remove();
            } else {
                try {
                    gikVar.a.d(f50Var, new jyg());
                } catch (DeadObjectException unused) {
                    f(3);
                    f50Var.b("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        h();
        k();
    }

    public final void j(int i) {
        h36 h36Var = this.r;
        cjk cjkVar = h36Var.E;
        ual.l(h36Var.E);
        this.p = null;
        this.n = true;
        String strK = this.g.k();
        y9e y9eVar = this.i;
        y9eVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strK != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strK);
        }
        y9eVar.B(true, new Status(20, sb.toString(), null, null));
        i60 i60Var = this.h;
        cjkVar.sendMessageDelayed(Message.obtain(cjkVar, 9, i60Var), 5000L);
        cjkVar.sendMessageDelayed(Message.obtain(cjkVar, 11, i60Var), 120000L);
        ((SparseIntArray) h36Var.y.q).clear();
        Iterator it = this.k.values().iterator();
        while (it.hasNext()) {
            ((gik) it.next()).getClass();
        }
    }

    public final void k() {
        h36 h36Var = this.r;
        cjk cjkVar = h36Var.E;
        i60 i60Var = this.h;
        cjkVar.removeMessages(12, i60Var);
        cjkVar.sendMessageDelayed(cjkVar.obtainMessage(12, i60Var), h36Var.q);
    }

    public final boolean l(uik uikVar) {
        if (!(uikVar instanceof aik)) {
            y9e y9eVar = this.i;
            f50 f50Var = this.g;
            uikVar.d(y9eVar, f50Var.l());
            try {
                uikVar.c(this);
                return true;
            } catch (DeadObjectException unused) {
                f(1);
                f50Var.b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        aik aikVar = (aik) uikVar;
        a85 a85VarB = b(aikVar.g(this));
        if (a85VarB == null) {
            y9e y9eVar2 = this.i;
            f50 f50Var2 = this.g;
            uikVar.d(y9eVar2, f50Var2.l());
            try {
                uikVar.c(this);
                return true;
            } catch (DeadObjectException unused2) {
                f(1);
                f50Var2.b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.g.getClass().getName() + " could not execute call because it requires feature (" + a85VarB.q + ", " + a85VarB.d() + ").");
        if (!this.r.F || !aikVar.f(this)) {
            aikVar.b(new lqi(a85VarB));
            return true;
        }
        yhk yhkVar = new yhk(this.h, a85VarB);
        int iIndexOf = this.o.indexOf(yhkVar);
        ArrayList arrayList = this.o;
        if (iIndexOf >= 0) {
            yhk yhkVar2 = (yhk) arrayList.get(iIndexOf);
            this.r.E.removeMessages(15, yhkVar2);
            cjk cjkVar = this.r.E;
            cjkVar.sendMessageDelayed(Message.obtain(cjkVar, 15, yhkVar2), 5000L);
            return false;
        }
        arrayList.add(yhkVar);
        cjk cjkVar2 = this.r.E;
        cjkVar2.sendMessageDelayed(Message.obtain(cjkVar2, 15, yhkVar), 5000L);
        cjk cjkVar3 = this.r.E;
        cjkVar3.sendMessageDelayed(Message.obtain(cjkVar3, 16, yhkVar), 120000L);
        x43 x43Var = new x43(2, null, null);
        if (m(x43Var)) {
            return false;
        }
        this.r.b(x43Var, this.l);
        return false;
    }

    public final boolean m(x43 x43Var) {
        synchronized (h36.I) {
        }
        return false;
    }

    public final void n() {
        h36 h36Var = this.r;
        ual.l(h36Var.E);
        f50 f50Var = this.g;
        if (f50Var.g() || f50Var.d()) {
            return;
        }
        try {
            ehd ehdVar = h36Var.y;
            Context context = h36Var.w;
            SparseIntArray sparseIntArray = (SparseIntArray) ehdVar.q;
            ual.p(context);
            f50Var.h();
            int i = f50Var.i();
            int iB = ((SparseIntArray) ehdVar.q).get(i, -1);
            if (iB == -1) {
                iB = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= sparseIntArray.size()) {
                        iB = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i2);
                    if (iKeyAt > i && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (iB == -1) {
                    iB = d36.d.b(context, i);
                }
                sparseIntArray.put(i, iB);
            }
            if (iB == 0) {
                m2b m2bVar = new m2b(h36Var, f50Var, this.h);
                if (f50Var.l()) {
                    jik jikVar = this.m;
                    ual.p(jikVar);
                    jikVar.M(m2bVar);
                }
                try {
                    f50Var.f(m2bVar);
                    return;
                } catch (SecurityException e) {
                    p(new x43(10, null, null), e);
                    return;
                }
            }
            x43 x43Var = new x43(iB, null, null);
            Log.w("GoogleApiManager", "The service for " + f50Var.getClass().getName() + " is not available: " + x43Var.toString());
            p(x43Var, null);
        } catch (IllegalStateException e2) {
            p(new x43(10, null, null), e2);
        }
    }

    public final void o(uik uikVar) {
        ual.l(this.r.E);
        boolean zG = this.g.g();
        LinkedList linkedList = this.f;
        if (zG) {
            if (l(uikVar)) {
                k();
                return;
            } else {
                linkedList.add(uikVar);
                return;
            }
        }
        linkedList.add(uikVar);
        x43 x43Var = this.p;
        if (x43Var == null || x43Var.t == 0 || x43Var.u == null) {
            n();
        } else {
            p(x43Var, null);
        }
    }

    public final void p(x43 x43Var, RuntimeException runtimeException) {
        ual.l(this.r.E);
        jik jikVar = this.m;
        if (jikVar != null) {
            jikVar.N();
        }
        ual.l(this.r.E);
        this.p = null;
        ((SparseIntArray) this.r.y.q).clear();
        c(x43Var);
        if ((this.g instanceof zik) && x43Var.t != 24) {
            h36 h36Var = this.r;
            h36Var.t = true;
            cjk cjkVar = h36Var.E;
            cjkVar.sendMessageDelayed(cjkVar.obtainMessage(19), 300000L);
        }
        if (x43Var.t == 4) {
            d(h36.H);
            return;
        }
        if (this.f.isEmpty()) {
            this.p = x43Var;
            return;
        }
        h36 h36Var2 = this.r;
        if (runtimeException != null) {
            ual.l(h36Var2.E);
            e(null, runtimeException, false);
            return;
        }
        boolean z = h36Var2.F;
        i60 i60Var = this.h;
        if (!z) {
            d(h36.c(i60Var, x43Var));
            return;
        }
        e(h36.c(i60Var, x43Var), null, true);
        if (this.f.isEmpty() || m(x43Var) || this.r.b(x43Var, this.l)) {
            return;
        }
        if (x43Var.t == 18) {
            this.n = true;
        }
        if (!this.n) {
            d(h36.c(this.h, x43Var));
            return;
        }
        h36 h36Var3 = this.r;
        i60 i60Var2 = this.h;
        cjk cjkVar2 = h36Var3.E;
        cjkVar2.sendMessageDelayed(Message.obtain(cjkVar2, 9, i60Var2), 5000L);
    }

    public final void q(x43 x43Var) {
        ual.l(this.r.E);
        f50 f50Var = this.g;
        f50Var.b("onSignInFailed for " + f50Var.getClass().getName() + " with " + String.valueOf(x43Var));
        p(x43Var, null);
    }

    public final void r() {
        ual.l(this.r.E);
        Status status = h36.G;
        d(status);
        this.i.B(false, status);
        for (t78 t78Var : (t78[]) this.k.keySet().toArray(new t78[0])) {
            o(new pik(t78Var, new jyg()));
        }
        c(new x43(4, null, null));
        f50 f50Var = this.g;
        if (f50Var.g()) {
            f50Var.c(new z8a(this, (byte) 15));
        }
    }
}
