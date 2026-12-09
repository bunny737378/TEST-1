package defpackage;

import java.net.ProxySelector;
import java.util.ArrayList;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class dzc {
    public final uyc a;
    public final ArrayList b;
    public final int c;
    public final b05 d;
    public final bad e;
    public final int f;
    public final int g;
    public final int h;
    public final ya6 i;
    public final hu1 j;
    public final m32 k;
    public final vgl l;
    public final akd m;
    public final zd4 n;
    public final HostnameVerifier o;
    public final ya6 p;
    public final ProxySelector q;
    public final boolean r;
    public final SocketFactory s;
    public final SSLSocketFactory t;
    public final X509TrustManager u;
    public final bf3 v;
    public int w;

    public dzc(uyc uycVar, ArrayList arrayList, int i, b05 b05Var, bad badVar, int i2, int i3, int i4, ya6 ya6Var, hu1 hu1Var, m32 m32Var, vgl vglVar, akd akdVar, zd4 zd4Var, HostnameVerifier hostnameVerifier, ya6 ya6Var2, ProxySelector proxySelector, boolean z, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager, bf3 bf3Var) {
        badVar.getClass();
        ya6Var.getClass();
        m32Var.getClass();
        vglVar.getClass();
        akdVar.getClass();
        zd4Var.getClass();
        hostnameVerifier.getClass();
        ya6Var2.getClass();
        proxySelector.getClass();
        socketFactory.getClass();
        this.a = uycVar;
        this.b = arrayList;
        this.c = i;
        this.d = b05Var;
        this.e = badVar;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = ya6Var;
        this.j = hu1Var;
        this.k = m32Var;
        this.l = vglVar;
        this.m = akdVar;
        this.n = zd4Var;
        this.o = hostnameVerifier;
        this.p = ya6Var2;
        this.q = proxySelector;
        this.r = z;
        this.s = socketFactory;
        this.t = sSLSocketFactory;
        this.u = x509TrustManager;
        this.v = bf3Var;
    }

    public static dzc a(dzc dzcVar, int i, b05 b05Var, bad badVar, int i2) {
        int i3 = (i2 & 1) != 0 ? dzcVar.c : i;
        b05 b05Var2 = (i2 & 2) != 0 ? dzcVar.d : b05Var;
        bad badVar2 = (i2 & 4) != 0 ? dzcVar.e : badVar;
        int i4 = dzcVar.f;
        int i5 = dzcVar.g;
        int i6 = dzcVar.h;
        ya6 ya6Var = dzcVar.i;
        hu1 hu1Var = dzcVar.j;
        m32 m32Var = dzcVar.k;
        vgl vglVar = dzcVar.l;
        akd akdVar = dzcVar.m;
        zd4 zd4Var = dzcVar.n;
        HostnameVerifier hostnameVerifier = dzcVar.o;
        ya6 ya6Var2 = dzcVar.p;
        ProxySelector proxySelector = dzcVar.q;
        boolean z = dzcVar.r;
        SocketFactory socketFactory = dzcVar.s;
        SSLSocketFactory sSLSocketFactory = dzcVar.t;
        X509TrustManager x509TrustManager = dzcVar.u;
        bf3 bf3Var = dzcVar.v;
        badVar2.getClass();
        ya6Var.getClass();
        m32Var.getClass();
        vglVar.getClass();
        akdVar.getClass();
        zd4Var.getClass();
        hostnameVerifier.getClass();
        ya6Var2.getClass();
        proxySelector.getClass();
        socketFactory.getClass();
        return new dzc(dzcVar.a, dzcVar.b, i3, b05Var2, badVar2, i4, i5, i6, ya6Var, hu1Var, m32Var, vglVar, akdVar, zd4Var, hostnameVerifier, ya6Var2, proxySelector, z, socketFactory, sSLSocketFactory, x509TrustManager, bf3Var);
    }

    public final obd b(bad badVar) {
        badVar.getClass();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = this.c;
        if (i >= size) {
            ds.r("Check failed.");
            return null;
        }
        this.w++;
        b05 b05Var = this.d;
        if (b05Var != null) {
            hzc hzcVarC = ((e05) b05Var.d).c();
            br6 br6Var = badVar.a;
            hzcVarC.getClass();
            br6Var.getClass();
            br6 br6Var2 = hzcVarC.i.h;
            if (br6Var.e != br6Var2.e || !e77.i(br6Var.d, br6Var2.d)) {
                fn2.e(arrayList.get(i - 1), " must retain the same host and port", "network interceptor ");
                return null;
            }
            if (this.w != 1) {
                fn2.e(arrayList.get(i - 1), " must call proceed() exactly once", "network interceptor ");
                return null;
            }
        }
        int i2 = i + 1;
        dzc dzcVarA = a(this, i2, null, badVar, 2097146);
        a67 a67Var = (a67) arrayList.get(i);
        obd obdVarA = a67Var.a(dzcVarA);
        if (obdVarA == null) {
            throw new NullPointerException("interceptor " + a67Var + " returned null");
        }
        if (b05Var == null || i2 >= arrayList.size() || dzcVarA.w == 1) {
            return obdVarA;
        }
        fn2.e(a67Var, " must call proceed() exactly once", "network interceptor ");
        return null;
    }
}
