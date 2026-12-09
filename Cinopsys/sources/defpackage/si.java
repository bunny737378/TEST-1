package defpackage;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class si {
    public final zd4 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final m32 e;
    public final ya6 f;
    public final ProxySelector g;
    public final br6 h;
    public final List i;
    public final List j;

    public si(String str, int i, zd4 zd4Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, m32 m32Var, ya6 ya6Var, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        zd4Var.getClass();
        socketFactory.getClass();
        ya6Var.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = zd4Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = m32Var;
        this.f = ya6Var;
        this.g = proxySelector;
        ar6 ar6Var = new ar6();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            ar6Var.a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                ds.i("unexpected scheme: ".concat(str2));
                throw null;
            }
            ar6Var.a = "https";
        }
        String strB = jhk.b(ual.U(0, 0, 7, str));
        if (strB == null) {
            ds.i("unexpected host: ".concat(str));
            throw null;
        }
        ar6Var.d = strB;
        if (1 > i || i >= 65536) {
            ds.g(bjb.C(i, "unexpected port: "));
            throw null;
        }
        ar6Var.e = i;
        this.h = ar6Var.a();
        this.i = ohk.i(list);
        this.j = ohk.i(list2);
    }

    public final boolean a(si siVar) {
        return e77.i(this.a, siVar.a) && e77.i(this.f, siVar.f) && this.i.equals(siVar.i) && this.j.equals(siVar.j) && e77.i(this.g, siVar.g) && e77.i(this.c, siVar.c) && e77.i(this.d, siVar.d) && e77.i(this.e, siVar.e) && this.h.e == siVar.h.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof si)) {
            return false;
        }
        si siVar = (si) obj;
        return this.h.equals(siVar.h) && a(siVar);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((this.g.hashCode() + bjb.f(bjb.f((this.f.hashCode() + ((this.a.hashCode() + bjb.e(527, 31, this.h.h)) * 31)) * 31, 31, this.i), 31, this.j)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        br6 br6Var = this.h;
        sb.append(br6Var.d);
        sb.append(':');
        sb.append(br6Var.e);
        sb.append(", ");
        sb.append("proxySelector=" + this.g);
        sb.append('}');
        return sb.toString();
    }
}
