package defpackage;

import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class hna {
    public static final List E = ohk.j(new dgc[]{dgc.x, dgc.v});
    public static final List F = ohk.j(new a53[]{a53.e, a53.f});
    public final short A;
    public final vgl B;
    public final oyg C;
    public final vgl D;
    public final rc4 a;
    public final List b;
    public final List c;
    public final vbd d;
    public final boolean e;
    public final boolean f;
    public final ya6 g;
    public final boolean h;
    public final boolean i;
    public final akd j;
    public final hu1 k;
    public final wd4 l;
    public final ProxySelector m;
    public final ya6 n;
    public final SocketFactory o;
    public final SSLSocketFactory p;
    public final X509TrustManager q;
    public final List r;
    public final List s;
    public final HostnameVerifier t;
    public final m32 u;
    public final bf3 v;
    public final int w;
    public final int x;
    public final int y;
    public final char z;

    /* JADX WARN: Type inference failed for: r1v8, types: [int, short] */
    public hna(gna gnaVar) throws NoSuchAlgorithmException, KeyStoreException {
        bf3 bf3VarC;
        this.a = gnaVar.a;
        this.b = ohk.i(gnaVar.c);
        this.c = ohk.i(gnaVar.d);
        this.d = gnaVar.e;
        this.e = gnaVar.f;
        this.f = gnaVar.g;
        this.g = gnaVar.h;
        this.h = gnaVar.i;
        this.i = gnaVar.j;
        this.j = gnaVar.k;
        this.k = gnaVar.l;
        this.l = gnaVar.m;
        ProxySelector proxySelector = gnaVar.n;
        if (proxySelector == null && (proxySelector = ProxySelector.getDefault()) == null) {
            proxySelector = xja.a;
        }
        this.m = proxySelector;
        this.n = gnaVar.o;
        this.o = gnaVar.p;
        List list = gnaVar.s;
        this.r = list;
        this.s = gnaVar.t;
        this.t = gnaVar.u;
        this.w = gnaVar.x;
        this.x = gnaVar.y;
        this.y = gnaVar.z;
        this.z = gnaVar.A;
        this.A = gnaVar.B;
        vgl vglVar = gnaVar.C;
        this.B = vglVar == null ? new vgl((byte) 24) : vglVar;
        oyg oygVar = gnaVar.D;
        this.C = oygVar == null ? oyg.l : oygVar;
        vgl vglVar2 = gnaVar.b;
        if (vglVar2 == null) {
            vglVar2 = new vgl((byte) 6);
            gnaVar.b = vglVar2;
        }
        this.D = vglVar2;
        if (list != null && list.isEmpty()) {
            this.p = null;
            this.v = null;
            this.q = null;
            this.u = m32.c;
            bf3VarC = null;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.p = null;
                this.v = null;
                this.q = null;
                this.u = m32.c;
                bf3VarC = null;
                break;
            }
            if (((a53) it.next()).a) {
                SSLSocketFactory sSLSocketFactory = gnaVar.q;
                if (sSLSocketFactory != null) {
                    this.p = sSLSocketFactory;
                    bf3VarC = gnaVar.w;
                    bf3VarC.getClass();
                    this.v = bf3VarC;
                    X509TrustManager x509TrustManager = gnaVar.r;
                    x509TrustManager.getClass();
                    this.q = x509TrustManager;
                    m32 m32Var = gnaVar.v;
                    m32Var.getClass();
                    this.u = e77.i(m32Var.b, bf3VarC) ? m32Var : new m32(m32Var.a, bf3VarC);
                    break;
                }
                yib yibVar = yib.a;
                yib.a.getClass();
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                trustManagers.getClass();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager2 = (X509TrustManager) trustManager;
                        this.q = x509TrustManager2;
                        yib yibVar2 = yib.a;
                        yibVar2.getClass();
                        try {
                            SSLContext sSLContextL = yibVar2.l();
                            sSLContextL.init(null, new TrustManager[]{x509TrustManager2}, null);
                            SSLSocketFactory socketFactory = sSLContextL.getSocketFactory();
                            socketFactory.getClass();
                            this.p = socketFactory;
                            bf3VarC = yib.a.c(x509TrustManager2);
                            this.v = bf3VarC;
                            m32 m32Var2 = gnaVar.v;
                            m32Var2.getClass();
                            this.u = e77.i(m32Var2.b, bf3VarC) ? m32Var2 : new m32(m32Var2.a, bf3VarC);
                            break;
                        } catch (GeneralSecurityException e) {
                            throw new AssertionError("No System TLS: " + e, e);
                        }
                    }
                }
                String string = Arrays.toString(trustManagers);
                string.getClass();
                w46.h("Unexpected default trust managers: ".concat(string));
                throw null;
            }
        }
        X509TrustManager x509TrustManager3 = this.q;
        SSLSocketFactory sSLSocketFactory2 = this.p;
        List list2 = this.c;
        List list3 = this.b;
        list3.getClass();
        if (list3.contains(null)) {
            w46.r("Null interceptor: ", list3);
            throw null;
        }
        list2.getClass();
        if (list2.contains(null)) {
            w46.r("Null network interceptor: ", list2);
            throw null;
        }
        List list4 = this.r;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((a53) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        ds.r("sslSocketFactory == null");
                        throw null;
                    }
                    if (bf3VarC == null) {
                        ds.r("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManager3 == null) {
                        ds.r("x509TrustManager == null");
                        throw null;
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            ds.r("Check failed.");
            throw null;
        }
        if (bf3VarC != null) {
            ds.r("Check failed.");
            throw null;
        }
        if (x509TrustManager3 != null) {
            ds.r("Check failed.");
            throw null;
        }
        if (e77.i(this.u, m32.c)) {
            return;
        }
        ds.r("Check failed.");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v29, types: [int, short] */
    public final gna a() {
        gna gnaVar = new gna();
        gnaVar.a = this.a;
        gnaVar.b = this.D;
        vl2.x0(gnaVar.c, this.b);
        vl2.x0(gnaVar.d, this.c);
        gnaVar.e = this.d;
        gnaVar.f = this.e;
        gnaVar.g = this.f;
        gnaVar.h = this.g;
        gnaVar.i = this.h;
        gnaVar.j = this.i;
        gnaVar.k = this.j;
        gnaVar.l = this.k;
        gnaVar.m = this.l;
        gnaVar.n = this.m;
        gnaVar.o = this.n;
        gnaVar.p = this.o;
        gnaVar.q = this.p;
        gnaVar.r = this.q;
        gnaVar.s = this.r;
        gnaVar.t = this.s;
        gnaVar.u = this.t;
        gnaVar.v = this.u;
        gnaVar.w = this.v;
        gnaVar.x = this.w;
        gnaVar.y = this.x;
        gnaVar.z = this.y;
        gnaVar.A = this.z;
        gnaVar.B = this.A;
        gnaVar.C = this.B;
        gnaVar.D = this.C;
        return gnaVar;
    }
}
