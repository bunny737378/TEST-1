package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class qm6 implements d05 {
    public static final List g = ohk.j(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});
    public static final List h = ohk.j(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});
    public final vyc a;
    public final dzc b;
    public final pm6 c;
    public volatile wm6 d;
    public final dgc e;
    public volatile boolean f;

    public qm6(hna hnaVar, vyc vycVar, dzc dzcVar, pm6 pm6Var) {
        pm6Var.getClass();
        this.a = vycVar;
        this.b = dzcVar;
        this.c = pm6Var;
        List list = hnaVar.s;
        dgc dgcVar = dgc.y;
        this.e = list.contains(dgcVar) ? dgcVar : dgc.x;
    }

    @Override // defpackage.d05
    public final l1g a(obd obdVar) {
        wm6 wm6Var = this.d;
        wm6Var.getClass();
        return wm6Var.z;
    }

    @Override // defpackage.d05
    public final void b() {
        wm6 wm6Var = this.d;
        wm6Var.getClass();
        wm6Var.A.close();
    }

    @Override // defpackage.d05
    public final boolean c() {
        boolean z;
        wm6 wm6Var = this.d;
        if (wm6Var != null) {
            synchronized (wm6Var) {
                um6 um6Var = wm6Var.z;
                z = um6Var.t && um6Var.v.t();
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.d05
    public final void cancel() {
        this.f = true;
        wm6 wm6Var = this.d;
        if (wm6Var != null) {
            wm6Var.f(zx4.z);
        }
    }

    @Override // defpackage.d05
    public final ssf d(bad badVar, long j) {
        badVar.getClass();
        wm6 wm6Var = this.d;
        wm6Var.getClass();
        return wm6Var.A;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    @Override // defpackage.d05
    public final nbd e(boolean z) throws IOException {
        pa6 pa6Var;
        boolean z2;
        wm6 wm6Var = this.d;
        if (wm6Var == null) {
            w46.k("stream wasn't created");
            return null;
        }
        synchronized (wm6Var) {
            while (true) {
                if (!wm6Var.x.isEmpty() || wm6Var.g() != null) {
                    break;
                }
                if (!z) {
                    wm6Var.t.getClass();
                    tm6 tm6Var = wm6Var.A;
                    z2 = tm6Var.u || tm6Var.q;
                }
                if (z2) {
                    wm6Var.B.h();
                }
                try {
                    try {
                        wm6Var.wait();
                        if (z2) {
                            wm6Var.B.k();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    if (z2) {
                        wm6Var.B.k();
                    }
                    throw th;
                }
            }
            if (wm6Var.x.isEmpty()) {
                IOException iOException = wm6Var.E;
                if (iOException != null) {
                    throw iOException;
                }
                zx4 zx4VarG = wm6Var.g();
                zx4VarG.getClass();
                throw new sbg(zx4VarG);
            }
            Object objRemoveFirst = wm6Var.x.removeFirst();
            objRemoveFirst.getClass();
            pa6Var = (pa6) objRemoveFirst;
        }
        dgc dgcVar = this.e;
        ArrayList arrayList = new ArrayList(20);
        int size = pa6Var.size();
        px6 px6VarY = null;
        for (int i = 0; i < size; i++) {
            String strL = i53.l(pa6Var, i);
            String strN = i53.n(pa6Var, i);
            if (strL.equals(":status")) {
                px6VarY = e9e.y("HTTP/1.1 ".concat(strN));
            } else if (!h.contains(strL)) {
                arrayList.add(strL);
                arrayList.add(xcg.y1(strN).toString());
            }
        }
        if (px6VarY == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        nbd nbdVar = new nbd();
        nbdVar.b = dgcVar;
        nbdVar.c = px6VarY.b;
        nbdVar.d = (String) px6VarY.d;
        nbdVar.f = i53.m(new pa6((String[]) arrayList.toArray(new String[0])));
        if (z && nbdVar.c == 100) {
            return null;
        }
        return nbdVar;
    }

    @Override // defpackage.d05
    public final long f(obd obdVar) {
        if (eo6.a(obdVar)) {
            return ohk.e(obdVar);
        }
        return 0L;
    }

    @Override // defpackage.d05
    public final void g(bad badVar) throws IOException {
        int i;
        wm6 wm6Var;
        boolean z;
        badVar.getClass();
        if (this.d != null) {
            return;
        }
        boolean z2 = badVar.d != null;
        pa6 pa6Var = badVar.c;
        ArrayList arrayList = new ArrayList(pa6Var.size() + 4);
        arrayList.add(new ga6(ga6.f, badVar.b));
        xt1 xt1Var = ga6.g;
        br6 br6Var = badVar.a;
        br6Var.getClass();
        String strB = br6Var.b();
        String strD = br6Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new ga6(xt1Var, strB));
        String strB2 = pa6Var.b("Host");
        if (strB2 != null) {
            arrayList.add(new ga6(ga6.i, strB2));
        }
        arrayList.add(new ga6(ga6.h, br6Var.a));
        int size = pa6Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strL = i53.l(pa6Var, i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strL.toLowerCase(locale);
            lowerCase.getClass();
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && i53.n(pa6Var, i2).equals("trailers"))) {
                arrayList.add(new ga6(lowerCase, i53.n(pa6Var, i2)));
            }
        }
        pm6 pm6Var = this.c;
        pm6Var.getClass();
        boolean z3 = !z2;
        synchronized (pm6Var.O) {
            synchronized (pm6Var) {
                if (pm6Var.w > 1073741823) {
                    pm6Var.l(zx4.y);
                }
                if (pm6Var.x) {
                    throw new y43();
                }
                i = pm6Var.w;
                pm6Var.w = i + 2;
                wm6Var = new wm6(i, pm6Var, z3, false, null);
                z = !z2 || pm6Var.L >= pm6Var.M || wm6Var.v >= wm6Var.w;
                if (wm6Var.i()) {
                    pm6Var.t.put(Integer.valueOf(i), wm6Var);
                }
            }
            pm6Var.O.m(z3, i, arrayList);
        }
        if (z) {
            pm6Var.O.flush();
        }
        this.d = wm6Var;
        boolean z4 = this.f;
        wm6 wm6Var2 = this.d;
        if (z4) {
            wm6Var2.getClass();
            wm6Var2.f(zx4.z);
            w46.k("Canceled");
            return;
        }
        wm6Var2.getClass();
        vm6 vm6Var = wm6Var2.B;
        long j = this.b.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vm6Var.g(j, timeUnit);
        wm6 wm6Var3 = this.d;
        wm6Var3.getClass();
        wm6Var3.C.g(this.b.h, timeUnit);
    }

    @Override // defpackage.d05
    public final void h() {
        this.c.O.flush();
    }

    @Override // defpackage.d05
    public final a1g i() {
        wm6 wm6Var = this.d;
        wm6Var.getClass();
        return wm6Var;
    }

    @Override // defpackage.d05
    public final c05 j() {
        return this.a;
    }
}
