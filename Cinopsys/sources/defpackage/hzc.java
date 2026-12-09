package defpackage;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public final class hzc {
    public final oyg a;
    public final kn4 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final si i;
    public final vgl j;
    public final uyc k;
    public final boolean l;
    public xv2 m;
    public ezc n;
    public mhd o;
    public final je0 p;

    public hzc(oyg oygVar, kn4 kn4Var, int i, int i2, int i3, int i4, boolean z, boolean z2, si siVar, vgl vglVar, uyc uycVar, bad badVar) {
        oygVar.getClass();
        vglVar.getClass();
        this.a = oygVar;
        this.b = kn4Var;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = z;
        this.h = z2;
        this.i = siVar;
        this.j = vglVar;
        this.k = uycVar;
        this.l = !e77.i(badVar.b, "GET");
        this.p = new je0();
    }

    public final boolean a(vyc vycVar) {
        ezc ezcVar;
        mhd mhdVar;
        if (this.p.isEmpty() && this.o == null) {
            if (vycVar != null) {
                synchronized (vycVar) {
                    mhdVar = null;
                    if (vycVar.l == 0 && vycVar.j && ohk.a(vycVar.c.a.h, this.i.h)) {
                        mhdVar = vycVar.c;
                    }
                }
                if (mhdVar != null) {
                    this.o = mhdVar;
                    return true;
                }
            }
            xv2 xv2Var = this.m;
            if ((xv2Var == null || xv2Var.t >= ((ArrayList) xv2Var.u).size()) && (ezcVar = this.n) != null) {
                return ezcVar.c();
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042 A[Catch: all -> 0x03c3, TRY_LEAVE, TryCatch #1 {, blocks: (B:7:0x0012, B:9:0x0016, B:11:0x0021, B:13:0x0031, B:19:0x0042), top: B:183:0x0012 }] */
    public final ohd b() {
        Socket socketI;
        ycd ycdVar;
        o43 o43VarC;
        String hostAddress;
        int port;
        List<mhd> listN;
        boolean zContains;
        vyc vycVar = this.k.B;
        if (vycVar == null) {
            ycdVar = null;
        } else {
            boolean zG = vycVar.g(this.l);
            synchronized (vycVar) {
                boolean z = vycVar.j;
                if (!zG) {
                    vycVar.j = true;
                    socketI = this.k.i();
                } else if (z) {
                    socketI = this.k.i();
                } else {
                    br6 br6Var = vycVar.c.a.h;
                    br6 br6Var2 = this.i.h;
                    if (br6Var.e == br6Var2.e && e77.i(br6Var.d, br6Var2.d)) {
                        socketI = null;
                    } else {
                        socketI = this.k.i();
                    }
                }
            }
            if (this.k.B == null) {
                if (socketI != null) {
                    ohk.c(socketI);
                }
                this.k.w.getClass();
                ycdVar = null;
            } else {
                if (socketI != null) {
                    ds.r("Check failed.");
                    return null;
                }
                ycdVar = new ycd(vycVar);
            }
        }
        if (ycdVar != null) {
            return ycdVar;
        }
        ycd ycdVarD = d(null, null);
        if (ycdVarD != null) {
            return ycdVarD;
        }
        if (!this.p.isEmpty()) {
            return (ohd) this.p.removeFirst();
        }
        mhd mhdVar = this.o;
        if (mhdVar != null) {
            this.o = null;
            o43VarC = c(mhdVar, null);
        } else {
            xv2 xv2Var = this.m;
            if (xv2Var == null || xv2Var.t >= ((ArrayList) xv2Var.u).size()) {
                ezc ezcVar = this.n;
                if (ezcVar == null) {
                    ezcVar = new ezc(this.i, this.j, this.k, this.h);
                    this.n = ezcVar;
                }
                if (!ezcVar.c()) {
                    w46.k("exhausted all routes");
                    return null;
                }
                if (!ezcVar.c()) {
                    w46.b();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (ezcVar.c < ezcVar.b.size()) {
                    if (ezcVar.c >= ezcVar.b.size()) {
                        throw new SocketException("No route to " + ((si) ezcVar.d).h.d + "; exhausted proxy configurations: " + ezcVar.b);
                    }
                    List list = ezcVar.b;
                    int i = ezcVar.c;
                    ezcVar.c = i + 1;
                    Proxy proxy = (Proxy) list.get(i);
                    if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                        br6 br6Var3 = ((si) ezcVar.d).h;
                        hostAddress = br6Var3.d;
                        port = br6Var3.e;
                    } else {
                        SocketAddress socketAddressAddress = proxy.address();
                        if (!(socketAddressAddress instanceof InetSocketAddress)) {
                            vbd.w("Proxy.address() is not an InetSocketAddress: ", socketAddressAddress.getClass());
                            return null;
                        }
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        InetAddress address = inetSocketAddress.getAddress();
                        if (address == null) {
                            hostAddress = inetSocketAddress.getHostName();
                            hostAddress.getClass();
                        } else {
                            hostAddress = address.getHostAddress();
                            hostAddress.getClass();
                        }
                        port = inetSocketAddress.getPort();
                    }
                    if (1 > port || port >= 65536) {
                        throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                    }
                    if (proxy.type() == Proxy.Type.SOCKS) {
                        si siVar = (si) ezcVar.d;
                        InetSocketAddress inetSocketAddressCreateUnresolved = InetSocketAddress.createUnresolved(hostAddress, port);
                        inetSocketAddressCreateUnresolved.getClass();
                        listN = bn1.N(new mhd(siVar, proxy, inetSocketAddressCreateUnresolved, null));
                    } else {
                        z1d z1dVar = jhk.a;
                        hostAddress.getClass();
                        if (jhk.a.e(hostAddress)) {
                            listN = bn1.N(new mhd((si) ezcVar.d, proxy, new InetSocketAddress(InetAddress.getByName(hostAddress), port), null));
                        } else {
                            ((uyc) ezcVar.f).w.getClass();
                            ((si) ezcVar.d).a.b(new yd4(hostAddress, (((si) ezcVar.d).h.f() || port != 80) ? port : -1));
                            List listA = ((si) ezcVar.d).a.a(hostAddress);
                            ArrayList arrayList2 = new ArrayList(rl2.t0(listA, 10));
                            Iterator it = listA.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(new mhd((si) ezcVar.d, proxy, new InetSocketAddress((InetAddress) it.next(), port), null));
                            }
                            if (arrayList2.isEmpty()) {
                                throw new UnknownHostException(((si) ezcVar.d).a + " returned no addresses for " + hostAddress);
                            }
                            dz4 dz4Var = ((uyc) ezcVar.f).w;
                            ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                arrayList3.add(((mhd) obj).c.getAddress());
                            }
                            dz4Var.getClass();
                            ArrayList arrayList4 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size2) {
                                Object obj2 = arrayList2.get(i3);
                                i3++;
                                if (((mhd) obj2).d != null) {
                                    arrayList4.add(obj2);
                                }
                            }
                            boolean zIsEmpty = arrayList4.isEmpty();
                            ArrayList arrayList5 = arrayList4;
                            if (zIsEmpty) {
                                arrayList5 = arrayList2;
                            }
                            listN = arrayList5;
                            if (ezcVar.a) {
                                int size3 = arrayList5.size();
                                listN = arrayList5;
                                if (size3 >= 2) {
                                    ArrayList arrayList6 = new ArrayList();
                                    ArrayList arrayList7 = new ArrayList();
                                    int size4 = arrayList5.size();
                                    int i4 = 0;
                                    while (i4 < size4) {
                                        Object obj3 = arrayList5.get(i4);
                                        i4++;
                                        if (((mhd) obj3).c.getAddress() instanceof Inet6Address) {
                                            arrayList6.add(obj3);
                                        } else {
                                            arrayList7.add(obj3);
                                        }
                                    }
                                    listN = arrayList5;
                                    if (!arrayList6.isEmpty()) {
                                        listN = arrayList5;
                                        if (!arrayList7.isEmpty()) {
                                            byte[] bArr = mhk.a;
                                            Iterator it2 = arrayList6.iterator();
                                            Iterator it3 = arrayList7.iterator();
                                            pw7 pw7VarW = bn1.w();
                                            while (true) {
                                                if (!it2.hasNext() && !it3.hasNext()) {
                                                    break;
                                                }
                                                if (it2.hasNext()) {
                                                    pw7VarW.add(it2.next());
                                                }
                                                if (it3.hasNext()) {
                                                    pw7VarW.add(it3.next());
                                                }
                                            }
                                            listN = bn1.n(pw7VarW);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    for (mhd mhdVar2 : listN) {
                        vgl vglVar = (vgl) ezcVar.e;
                        synchronized (vglVar) {
                            mhdVar2.getClass();
                            zContains = ((LinkedHashSet) vglVar.t).contains(mhdVar2);
                        }
                        if (zContains) {
                            ((ArrayList) ezcVar.g).add(mhdVar2);
                        } else {
                            arrayList.add(mhdVar2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        break;
                    }
                }
                if (arrayList.isEmpty()) {
                    vl2.x0(arrayList, (ArrayList) ezcVar.g);
                    ((ArrayList) ezcVar.g).clear();
                }
                xv2 xv2Var2 = new xv2(arrayList);
                this.m = xv2Var2;
                if (this.k.J) {
                    w46.k("Canceled");
                    return null;
                }
                if (xv2Var2.t >= arrayList.size()) {
                    w46.b();
                    return null;
                }
                int i5 = xv2Var2.t;
                xv2Var2.t = i5 + 1;
                o43VarC = c((mhd) arrayList.get(i5), arrayList);
            } else {
                int i6 = xv2Var.t;
                ArrayList arrayList8 = (ArrayList) xv2Var.u;
                if (i6 >= arrayList8.size()) {
                    w46.b();
                    return null;
                }
                int i7 = xv2Var.t;
                xv2Var.t = i7 + 1;
                o43VarC = c((mhd) arrayList8.get(i7), null);
            }
        }
        ycd ycdVarD2 = d(o43VarC, o43VarC.k);
        return ycdVarD2 != null ? ycdVarD2 : o43VarC;
    }

    public final o43 c(mhd mhdVar, ArrayList arrayList) throws UnknownServiceException {
        dgc dgcVar = dgc.y;
        mhdVar.getClass();
        si siVar = mhdVar.a;
        if (siVar.c == null) {
            if (!siVar.j.contains(a53.f)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String str = mhdVar.a.h.d;
            yib yibVar = yib.a;
            if (!yib.a.i(str)) {
                throw new UnknownServiceException(lra.p("CLEARTEXT communication to ", str, " not permitted by network security policy"));
            }
        } else if (siVar.i.contains(dgcVar)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        bad badVar = null;
        if (mhdVar.b.type() == Proxy.Type.HTTP) {
            si siVar2 = mhdVar.a;
            if (siVar2.c != null || siVar2.i.contains(dgcVar)) {
                bm2 bm2Var = new bm2((byte) 12);
                bm2Var.t = mhdVar.a.h;
                bm2Var.l("CONNECT", null);
                si siVar3 = mhdVar.a;
                bm2Var.k("Host", ohk.h(siVar3.h, true));
                bm2Var.k("Proxy-Connection", "Keep-Alive");
                bm2Var.k("User-Agent", "okhttp/5.5.1");
                badVar = new bad(bm2Var);
                nbd nbdVar = new nbd();
                nbdVar.a = badVar;
                nbdVar.b = dgc.v;
                nbdVar.c = 407;
                nbdVar.d = "Preemptive Authenticate";
                nbdVar.l = -1L;
                nbdVar.m = -1L;
                nbdVar.c("Proxy-Authenticate", "OkHttp-Preemptive");
                nbdVar.a();
                siVar3.f.getClass();
            }
        }
        return new o43(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.k, this, mhdVar, arrayList, badVar, -1, false, null);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c A[Catch: all -> 0x0062, TryCatch #0 {, blocks: (B:14:0x0033, B:19:0x003c, B:22:0x0044), top: B:48:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0044 A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {, blocks: (B:14:0x0033, B:19:0x003c, B:22:0x0044), top: B:48:0x0033 }] */
    public final ycd d(o43 o43Var, ArrayList arrayList) {
        vyc vycVar;
        boolean z;
        Socket socketI;
        kn4 kn4Var = this.b;
        boolean z2 = this.l;
        si siVar = this.i;
        uyc uycVar = this.k;
        boolean z3 = o43Var != null && o43Var.c();
        Iterator it = ((ConcurrentLinkedQueue) kn4Var.v).iterator();
        it.getClass();
        while (true) {
            if (!it.hasNext()) {
                vycVar = null;
                break;
            }
            vycVar = (vyc) it.next();
            vycVar.getClass();
            synchronized (vycVar) {
                if (z3) {
                    if (!(vycVar.i != null)) {
                        z = false;
                    } else if (vycVar.d(siVar, arrayList)) {
                        uycVar.a(vycVar);
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (vycVar.d(siVar, arrayList)) {
                    z = false;
                } else {
                    uycVar.a(vycVar);
                    z = true;
                }
            }
            if (z) {
                if (vycVar.g(z2)) {
                    break;
                }
                synchronized (vycVar) {
                    vycVar.j = true;
                    socketI = uycVar.i();
                }
                if (socketI != null) {
                    ohk.c(socketI);
                }
            }
        }
        if (vycVar == null) {
            return null;
        }
        if (o43Var != null) {
            this.o = o43Var.j;
            Socket socket = o43Var.r;
            if (socket != null) {
                ohk.c(socket);
            }
        }
        this.k.w.getClass();
        return new ycd(vycVar);
    }
}
