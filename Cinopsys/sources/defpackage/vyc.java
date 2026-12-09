package defpackage;

import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes.dex */
public final class vyc extends om6 implements c05 {
    public final oyg b;
    public final mhd c;
    public final Socket d;
    public final Socket e;
    public final i76 f;
    public final dgc g;
    public final ai2 h;
    public pm6 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public vyc(oyg oygVar, kn4 kn4Var, mhd mhdVar, Socket socket, Socket socket2, i76 i76Var, dgc dgcVar, ai2 ai2Var) {
        mhdVar.getClass();
        socket.getClass();
        socket2.getClass();
        dgcVar.getClass();
        ai2Var.getClass();
        this.b = oygVar;
        this.c = mhdVar;
        this.d = socket;
        this.e = socket2;
        this.f = i76Var;
        this.g = dgcVar;
        this.h = ai2Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void c(hna hnaVar, mhd mhdVar, IOException iOException) {
        mhdVar.getClass();
        iOException.getClass();
        if (mhdVar.b.type() != Proxy.Type.DIRECT) {
            si siVar = mhdVar.a;
            siVar.g.connectFailed(siVar.h.i(), mhdVar.b.address(), iOException);
        }
        vgl vglVar = hnaVar.B;
        synchronized (vglVar) {
            ((LinkedHashSet) vglVar.t).add(mhdVar);
        }
    }

    @Override // defpackage.om6
    public final void a(pm6 pm6Var, lce lceVar) {
        lceVar.getClass();
        synchronized (this) {
            this.o = (lceVar.a & 8) != 0 ? lceVar.b[3] : Integer.MAX_VALUE;
        }
    }

    @Override // defpackage.c05
    public final void cancel() {
        ohk.c(this.d);
    }

    public final boolean d(si siVar, ArrayList arrayList) {
        br6 br6Var = siVar.h;
        String str = br6Var.d;
        TimeZone timeZone = ohk.a;
        if (this.p.size() < this.o && !this.j) {
            mhd mhdVar = this.c;
            si siVar2 = mhdVar.a;
            si siVar3 = mhdVar.a;
            if (siVar2.a(siVar)) {
                if (!e77.i(str, siVar3.h.d)) {
                    if (this.i != null && arrayList != null && !arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            mhd mhdVar2 = (mhd) obj;
                            Proxy.Type type = mhdVar2.b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && mhdVar.b.type() == type2 && e77.i(mhdVar.c, mhdVar2.c)) {
                                if (siVar.d != fna.a) {
                                    break;
                                }
                                TimeZone timeZone2 = ohk.a;
                                br6 br6Var2 = siVar3.h;
                                if (br6Var.e != br6Var2.e) {
                                    break;
                                }
                                boolean zI = e77.i(str, br6Var2.d);
                                i76 i76Var = this.f;
                                if (!zI) {
                                    if (!this.k && i76Var != null) {
                                        List listA = i76Var.a();
                                        if (!listA.isEmpty()) {
                                            Object obj2 = listA.get(0);
                                            obj2.getClass();
                                            if (!fna.c(str, (X509Certificate) obj2)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    m32 m32Var = siVar.e;
                                    m32Var.getClass();
                                    i76Var.getClass();
                                    List listA2 = i76Var.a();
                                    str.getClass();
                                    listA2.getClass();
                                    Iterator it = m32Var.a.iterator();
                                    if (!it.hasNext()) {
                                        return true;
                                    }
                                    lra.z(it.next());
                                    throw null;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.c05
    public final void e() {
        synchronized (this) {
            this.j = true;
        }
    }

    @Override // defpackage.c05
    public final void f(uyc uycVar, IOException iOException) {
        synchronized (this) {
            if (!(iOException instanceof sbg)) {
                if (!(this.i != null) || (iOException instanceof y43)) {
                    this.j = true;
                    if (this.m == 0) {
                        if (iOException != null) {
                            c(uycVar.q, this.c, iOException);
                        }
                        this.l++;
                    }
                }
            } else if (((sbg) iOException).q == zx4.y) {
                int i = this.n + 1;
                this.n = i;
                if (i > 1) {
                    this.j = true;
                    this.l++;
                }
            } else if (((sbg) iOException).q != zx4.z || !uycVar.J) {
                this.j = true;
                this.l++;
            }
        }
    }

    public final boolean g(boolean z) {
        long j;
        TimeZone timeZone = ohk.a;
        long jNanoTime = System.nanoTime();
        if (this.d.isClosed() || this.e.isClosed() || this.e.isInputShutdown() || this.e.isOutputShutdown()) {
            return false;
        }
        pm6 pm6Var = this.i;
        if (pm6Var != null) {
            synchronized (pm6Var) {
                return !pm6Var.x && (pm6Var.F >= pm6Var.E || jNanoTime < pm6Var.G);
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        Socket socket = this.e;
        qyc qycVar = (qyc) this.h.u;
        socket.getClass();
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !qycVar.t();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    @Override // defpackage.c05
    public final mhd h() {
        return this.c;
    }

    public final void i() throws SocketException {
        this.q = System.nanoTime();
        dgc dgcVar = this.g;
        if (dgcVar == dgc.x || dgcVar == dgc.y) {
            this.e.setSoTimeout(0);
            ya6 ya6Var = ya6.v;
            tg5 tg5Var = tg5.a;
            bm2 bm2Var = new bm2(this.b);
            ai2 ai2Var = this.h;
            String str = this.c.a.h.d;
            ai2Var.getClass();
            str.getClass();
            bm2Var.u = ai2Var;
            bm2Var.v = ohk.b + ' ' + str;
            bm2Var.w = this;
            bm2Var.x = tg5Var;
            pm6 pm6Var = new pm6(bm2Var);
            this.i = pm6Var;
            lce lceVar = pm6.R;
            this.o = (lceVar.a & 8) != 0 ? lceVar.b[3] : Integer.MAX_VALUE;
            xm6 xm6Var = pm6Var.O;
            synchronized (xm6Var) {
                if (xm6Var.v) {
                    throw new IOException("closed");
                }
                Logger logger = xm6.x;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(ohk.d(">> CONNECTION " + im6.a.e(), new Object[0]));
                }
                xm6Var.q.X(im6.a);
                xm6Var.q.flush();
            }
            xm6 xm6Var2 = pm6Var.O;
            lce lceVar2 = pm6Var.I;
            xm6Var2.getClass();
            lceVar2.getClass();
            synchronized (xm6Var2) {
                if (xm6Var2.v) {
                    throw new IOException("closed");
                }
                xm6Var2.i(0, Integer.bitCount(lceVar2.a) * 6, 4, 0);
                for (int i = 0; i < 10; i++) {
                    if ((lceVar2.a & (1 << i)) != 0) {
                        pyc pycVar = xm6Var2.q;
                        if (pycVar.u) {
                            throw new IllegalStateException("closed");
                        }
                        pycVar.t.n0(i);
                        pycVar.c();
                        xm6Var2.q.g(lceVar2.b[i]);
                    }
                }
                xm6Var2.q.flush();
            }
            int iA = pm6Var.I.a();
            if (iA != 65535) {
                pm6Var.O.v(0, iA - 65535);
            }
            nyg.c(pm6Var.y.d(), pm6Var.u, 0L, pm6Var.P, 6);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        mhd mhdVar = this.c;
        sb.append(mhdVar.a.h.d);
        sb.append(':');
        sb.append(mhdVar.a.h.e);
        sb.append(", proxy=");
        sb.append(mhdVar.b);
        sb.append(" hostAddress=");
        sb.append(mhdVar.c);
        sb.append(" cipherSuite=");
        i76 i76Var = this.f;
        sb.append(i76Var != null ? i76Var.b : "none");
        sb.append(" protocol=");
        sb.append(this.g);
        sb.append('}');
        return sb.toString();
    }
}
