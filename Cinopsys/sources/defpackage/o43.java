package defpackage;

import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class o43 implements ohd, c05 {
    public final oyg a;
    public final kn4 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final uyc h;
    public final hzc i;
    public final mhd j;
    public final ArrayList k;
    public final bad l;
    public final int m;
    public final boolean n;
    public final pl4 o;
    public volatile boolean p;
    public Socket q;
    public Socket r;
    public i76 s;
    public dgc t;
    public ai2 u;
    public vyc v;

    public o43(oyg oygVar, kn4 kn4Var, int i, int i2, int i3, int i4, boolean z, uyc uycVar, hzc hzcVar, mhd mhdVar, ArrayList arrayList, bad badVar, int i5, boolean z2, pl4 pl4Var) {
        mhdVar.getClass();
        this.a = oygVar;
        this.b = kn4Var;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = z;
        this.h = uycVar;
        this.i = hzcVar;
        this.j = mhdVar;
        this.k = arrayList;
        this.l = badVar;
        this.m = i5;
        this.n = z2;
        this.o = pl4Var;
    }

    public static o43 l(o43 o43Var, mhd mhdVar, int i, boolean z, pl4 pl4Var, int i2) {
        return new o43(o43Var.a, o43Var.b, o43Var.c, o43Var.d, o43Var.e, o43Var.f, o43Var.g, o43Var.h, o43Var.i, (i2 & 1) != 0 ? o43Var.j : mhdVar, o43Var.k, o43Var.l, (i2 & 8) != 0 ? o43Var.m : i, (i2 & 16) != 0 ? o43Var.n : z, (i2 & 32) != 0 ? o43Var.o : pl4Var);
    }

    @Override // defpackage.ohd
    public final ohd a() {
        return new o43(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
    }

    @Override // defpackage.ohd
    public final vyc b() {
        vgl vglVar = this.h.q.B;
        mhd mhdVar = this.j;
        synchronized (vglVar) {
            mhdVar.getClass();
            ((LinkedHashSet) vglVar.t).remove(mhdVar);
        }
        vyc vycVar = this.v;
        vycVar.getClass();
        this.j.getClass();
        ycd ycdVarD = this.i.d(this, this.k);
        if (ycdVarD != null) {
            return ycdVarD.a;
        }
        synchronized (vycVar) {
            kn4 kn4Var = this.b;
            TimeZone timeZone = ohk.a;
            ((ConcurrentLinkedQueue) kn4Var.v).add(vycVar);
            ((nyg) kn4Var.t).d((hc4) kn4Var.u, 0L);
            this.h.a(vycVar);
        }
        this.h.w.getClass();
        return vycVar;
    }

    @Override // defpackage.ohd
    public final boolean c() {
        return this.t != null;
    }

    @Override // defpackage.ohd
    public final void cancel() {
        this.p = true;
        Socket socket = this.q;
        if (socket != null) {
            ohk.c(socket);
        }
    }

    @Override // defpackage.ohd
    public final nhd d() {
        Socket socket;
        Socket socket2;
        if (this.q != null) {
            ds.r("TCP already connected");
            return null;
        }
        this.h.L.add(this);
        boolean z = false;
        try {
            try {
                dz4 dz4Var = this.h.w;
                mhd mhdVar = this.j;
                InetSocketAddress inetSocketAddress = mhdVar.c;
                Proxy proxy = mhdVar.b;
                dz4Var.getClass();
                inetSocketAddress.getClass();
                proxy.getClass();
                this.j.getClass();
                i();
                z = true;
                nhd nhdVar = new nhd(this, (Throwable) null, 6);
                this.h.L.remove(this);
                return nhdVar;
            } catch (IOException e) {
                mhd mhdVar2 = this.j;
                mhdVar2.a.getClass();
                if (mhdVar2.b.type() != Proxy.Type.DIRECT) {
                    si siVar = this.j.a;
                    siVar.g.connectFailed(siVar.h.i(), this.j.b.address(), e);
                }
                dz4 dz4Var2 = this.h.w;
                mhd mhdVar3 = this.j;
                InetSocketAddress inetSocketAddress2 = mhdVar3.c;
                Proxy proxy2 = mhdVar3.b;
                dz4Var2.getClass();
                inetSocketAddress2.getClass();
                proxy2.getClass();
                this.j.getClass();
                nhd nhdVar2 = new nhd(this, e, 2);
                this.h.L.remove(this);
                if (!z && (socket2 = this.q) != null) {
                    ohk.c(socket2);
                }
                return nhdVar2;
            }
        } catch (Throwable th) {
            this.h.L.remove(this);
            if (!z && (socket = this.q) != null) {
                ohk.c(socket);
            }
            throw th;
        }
    }

    @Override // defpackage.ohd
    public final nhd g() throws Throwable {
        Socket socket = this.q;
        if (socket == null) {
            ds.i("TCP not connected");
            return null;
        }
        if (c()) {
            ds.r("already connected");
            return null;
        }
        List list = this.j.a.j;
        this.h.L.add(this);
        boolean z = false;
        try {
            try {
                if (this.l != null) {
                    nhd nhdVarK = k();
                    if (nhdVarK.c != null) {
                        this.h.L.remove(this);
                        Socket socket2 = this.r;
                        if (socket2 != null) {
                            ohk.c(socket2);
                        }
                        ohk.c(socket);
                        return nhdVarK;
                    }
                }
                si siVar = this.j.a;
                if (siVar.c != null) {
                    ai2 ai2Var = this.u;
                    if (ai2Var == null) {
                        e77.X("socket");
                        throw null;
                    }
                    if (((qyc) ai2Var.u).t.t()) {
                        ai2 ai2Var2 = this.u;
                        if (ai2Var2 == null) {
                            e77.X("socket");
                            throw null;
                        }
                        if (((pyc) ai2Var2.v).t.t()) {
                            this.h.w.getClass();
                            si siVar2 = this.j.a;
                            SSLSocketFactory sSLSocketFactory = siVar2.c;
                            br6 br6Var = siVar2.h;
                            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, br6Var.d, br6Var.e, true);
                            socketCreateSocket.getClass();
                            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                            o43 o43VarO = o(list, sSLSocket);
                            a53 a53Var = (a53) list.get(o43VarO.m);
                            a53Var.a(sSLSocket, o43VarO.n);
                            try {
                                j(sSLSocket, a53Var);
                                this.h.w.getClass();
                            } catch (SSLException e) {
                                o43VarO.n(list, sSLSocket, e);
                                throw e;
                            }
                        }
                    }
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                this.r = socket;
                List list2 = siVar.i;
                dgc dgcVar = dgc.y;
                if (!list2.contains(dgcVar)) {
                    dgcVar = dgc.v;
                }
                this.t = dgcVar;
                oyg oygVar = this.a;
                kn4 kn4Var = this.b;
                mhd mhdVar = this.j;
                Socket socket3 = this.r;
                socket3.getClass();
                i76 i76Var = this.s;
                dgc dgcVar2 = this.t;
                dgcVar2.getClass();
                ai2 ai2Var3 = this.u;
                if (ai2Var3 == null) {
                    e77.X("socket");
                    throw null;
                }
                vyc vycVar = new vyc(oygVar, kn4Var, mhdVar, socket, socket3, i76Var, dgcVar2, ai2Var3);
                this.v = vycVar;
                vycVar.i();
                dz4 dz4Var = this.h.w;
                mhd mhdVar2 = this.j;
                InetSocketAddress inetSocketAddress = mhdVar2.c;
                Proxy proxy = mhdVar2.b;
                dz4Var.getClass();
                inetSocketAddress.getClass();
                proxy.getClass();
                try {
                    nhd nhdVar = new nhd(this, (Throwable) null, 6);
                    this.h.L.remove(this);
                    return nhdVar;
                } catch (IOException e2) {
                    e = e2;
                    z = true;
                    dz4 dz4Var2 = this.h.w;
                    mhd mhdVar3 = this.j;
                    InetSocketAddress inetSocketAddress2 = mhdVar3.c;
                    Proxy proxy2 = mhdVar3.b;
                    dz4Var2.getClass();
                    inetSocketAddress2.getClass();
                    proxy2.getClass();
                    this.j.getClass();
                    nhd nhdVar2 = new nhd(this, (o43) null, e);
                    this.h.L.remove(this);
                    if (!z) {
                        Socket socket4 = this.r;
                        if (socket4 != null) {
                            ohk.c(socket4);
                        }
                        ohk.c(socket);
                    }
                    return nhdVar2;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    this.h.L.remove(this);
                    if (!z) {
                        Socket socket5 = this.r;
                        if (socket5 != null) {
                            ohk.c(socket5);
                        }
                        ohk.c(socket);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    @Override // defpackage.c05
    public final mhd h() {
        return this.j;
    }

    public final void i() throws IOException {
        Socket socketCreateSocket;
        Proxy.Type type = this.j.b.type();
        int i = type == null ? -1 : n43.a[type.ordinal()];
        if (i == 1 || i == 2) {
            socketCreateSocket = this.j.a.b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(this.j.b);
        }
        this.q = socketCreateSocket;
        if (this.p) {
            w46.k("canceled");
            return;
        }
        socketCreateSocket.setSoTimeout(this.f);
        try {
            yib yibVar = yib.a;
            yib.a.e(socketCreateSocket, this.j.c, this.e);
            try {
                this.u = new ai2(new gy0(socketCreateSocket));
            } catch (NullPointerException e) {
                if (e77.i(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.j.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void j(SSLSocket sSLSocket, a53 a53Var) {
        dgc dgcVarP;
        si siVar = this.j.a;
        try {
            if (a53Var.b) {
                yib yibVar = yib.a;
                yib.a.d(sSLSocket, siVar.h.d, siVar.i, this.j.d);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            session.getClass();
            i76 i76VarV = i53.v(session);
            HostnameVerifier hostnameVerifier = siVar.d;
            hostnameVerifier.getClass();
            if (!hostnameVerifier.verify(siVar.h.d, session)) {
                List listA = i76VarV.a();
                if (listA.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + siVar.h.d + " not verified (no certificates)");
                }
                Object obj = listA.get(0);
                obj.getClass();
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n            |Hostname ");
                sb.append(siVar.h.d);
                sb.append(" not verified:\n            |    certificate: ");
                m32 m32Var = m32.c;
                xt1 xt1Var = xt1.v;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                encoded.getClass();
                sb.append("sha256/".concat(pp6.v(encoded).c("SHA-256").a()));
                sb.append("\n            |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n            |    subjectAltNames: ");
                sb.append(ql2.f1(fna.a(x509Certificate, 7), fna.a(x509Certificate, 2)));
                sb.append("\n            ");
                throw new SSLPeerUnverifiedException(ycg.n0(sb.toString()));
            }
            Set set = l32.a;
            List<Certificate> listA2 = i76VarV.a();
            if (listA2 == null || !listA2.isEmpty()) {
                for (Certificate certificate : listA2) {
                    m32 m32Var2 = m32.c;
                    certificate.getClass();
                    xt1 xt1Var2 = xt1.v;
                    byte[] encoded2 = ((X509Certificate) certificate).getPublicKey().getEncoded();
                    encoded2.getClass();
                    if (l32.a.contains(pp6.v(encoded2).c("SHA-256"))) {
                        throw new SSLPeerUnverifiedException("Hostname " + siVar.h.d + " not verified (blocklisted by OkHttp)");
                    }
                }
            }
            m32 m32Var3 = siVar.e;
            m32Var3.getClass();
            this.s = new i76(i76VarV.a, i76VarV.b, i76VarV.c, new ma0((Object) m32Var3, (Object) i76VarV, (Object) siVar, (byte) 3));
            siVar.h.d.getClass();
            Iterator it = m32Var3.a.iterator();
            String strG = null;
            if (it.hasNext()) {
                lra.z(it.next());
                throw null;
            }
            if (a53Var.b) {
                yib yibVar2 = yib.a;
                strG = yib.a.g(sSLSocket);
            }
            this.r = sSLSocket;
            this.u = new ai2(new gy0(sSLSocket));
            if (strG != null) {
                dgc.t.getClass();
                dgcVarP = xw2.p(strG);
            } else {
                dgcVarP = dgc.v;
            }
            this.t = dgcVarP;
            yib yibVar3 = yib.a;
            yib.a.getClass();
        } catch (Throwable th) {
            yib yibVar4 = yib.a;
            yib.a.getClass();
            ohk.c(sSLSocket);
            throw th;
        }
    }

    public final nhd k() throws IOException {
        bad badVar = this.l;
        badVar.getClass();
        mhd mhdVar = this.j;
        String str = "CONNECT " + ohk.h(mhdVar.a.h, true) + " HTTP/1.1";
        ai2 ai2Var = this.u;
        if (ai2Var == null) {
            e77.X("socket");
            throw null;
        }
        hm6 hm6Var = new hm6(null, this, ai2Var);
        ai2 ai2Var2 = this.u;
        if (ai2Var2 == null) {
            e77.X("socket");
            throw null;
        }
        kbh kbhVarD = ((qyc) ai2Var2.u).q.d();
        long j = this.c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        kbhVarD.g(j, timeUnit);
        ai2 ai2Var3 = this.u;
        if (ai2Var3 == null) {
            e77.X("socket");
            throw null;
        }
        ((pyc) ai2Var3.v).q.d().g(this.d, timeUnit);
        hm6Var.m(badVar.c, str);
        hm6Var.b();
        nbd nbdVarE = hm6Var.e(false);
        nbdVarE.getClass();
        nbdVarE.a = badVar;
        obd obdVarA = nbdVarE.a();
        int i = obdVarA.v;
        hm6Var.l(obdVarA);
        if (i == 200) {
            return new nhd(this, (Throwable) null, 6);
        }
        if (i != 407) {
            w46.k(bjb.C(i, "Unexpected response code for CONNECT: "));
            return null;
        }
        mhdVar.a.f.getClass();
        w46.k("Failed to authenticate with proxy");
        return null;
    }

    public final o43 m(List list, SSLSocket sSLSocket) {
        String[] strArr;
        String[] strArr2;
        int i = this.m;
        int size = list.size();
        for (int i2 = i + 1; i2 < size; i2++) {
            a53 a53Var = (a53) list.get(i2);
            a53Var.getClass();
            if (a53Var.a && (((strArr = a53Var.d) == null || mhk.h(strArr, sSLSocket.getEnabledProtocols(), k5a.q)) && ((strArr2 = a53Var.c) == null || mhk.h(strArr2, sSLSocket.getEnabledCipherSuites(), cg2.c)))) {
                return l(this, null, i2, i != -1, null, 39);
            }
        }
        return null;
    }

    public final o43 n(List list, SSLSocket sSLSocket, SSLException sSLException) throws ql4 {
        if (this.o != null) {
            return null;
        }
        yib yibVar = yib.a;
        pl4 pl4VarF = yib.a.f(sSLException);
        if (pl4VarF == null) {
            if (this.g && q7b.A(sSLException)) {
                return m(list, sSLSocket);
            }
            return null;
        }
        HostnameVerifier hostnameVerifier = this.j.a.d;
        hostnameVerifier.getClass();
        if (hostnameVerifier.verify(pl4VarF.b(), sSLSocket.getSession())) {
            mhd mhdVar = this.j;
            return l(this, new mhd(mhdVar.a, mhdVar.b, mhdVar.c, pl4VarF.a()), 0, false, pl4VarF, 30);
        }
        throw new ql4("public_name '" + pl4VarF.b() + "' not verified", sSLException);
    }

    public final o43 o(List list, SSLSocket sSLSocket) throws UnknownServiceException {
        if (this.m != -1) {
            return this;
        }
        o43 o43VarM = m(list, sSLSocket);
        if (o43VarM != null) {
            return o43VarM;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.n);
        sb.append(", modes=");
        sb.append(list);
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        enabledProtocols.getClass();
        String string = Arrays.toString(enabledProtocols);
        string.getClass();
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    @Override // defpackage.c05
    public final void e() {
    }

    @Override // defpackage.c05
    public final void f(uyc uycVar, IOException iOException) {
    }
}
