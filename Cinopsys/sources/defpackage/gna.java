package defpackage;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class gna {
    public char A;
    public short B;
    public vgl C;
    public oyg D;
    public vgl b;
    public vbd e;
    public boolean f;
    public boolean g;
    public ya6 h;
    public boolean i;
    public boolean j;
    public akd k;
    public hu1 l;
    public wd4 m;
    public ProxySelector n;
    public ya6 o;
    public SocketFactory p;
    public SSLSocketFactory q;
    public X509TrustManager r;
    public List s;
    public List t;
    public HostnameVerifier u;
    public m32 v;
    public bf3 w;
    public int x;
    public int y;
    public int z;
    public rc4 a = new rc4();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    public gna() {
        TimeZone timeZone = ohk.a;
        this.e = new vbd((byte) 27);
        this.f = true;
        this.g = true;
        ya6 ya6Var = ya6.u;
        this.h = ya6Var;
        this.i = true;
        this.j = true;
        this.k = akd.B;
        this.m = zd4.a;
        this.o = ya6Var;
        yib yibVar = yib.a;
        yib.a.getClass();
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.p = socketFactory;
        this.s = hna.F;
        this.t = hna.E;
        this.u = fna.a;
        this.v = m32.c;
        this.x = 10000;
        this.y = 10000;
        this.z = 10000;
        this.A = (char) 60000;
        this.B = (short) 1024;
    }

    public final void a(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.x = ohk.b(j, timeUnit);
    }
}
