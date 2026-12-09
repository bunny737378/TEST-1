package defpackage;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes.dex */
public final class mhd {
    public final si a;
    public final Proxy b;
    public final InetSocketAddress c;
    public final xt1 d;

    public mhd(si siVar, Proxy proxy, InetSocketAddress inetSocketAddress, xt1 xt1Var) {
        siVar.getClass();
        proxy.getClass();
        inetSocketAddress.getClass();
        this.a = siVar;
        this.b = proxy;
        this.c = inetSocketAddress;
        this.d = xt1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mhd)) {
            return false;
        }
        mhd mhdVar = (mhd) obj;
        return e77.i(mhdVar.a, this.a) && e77.i(mhdVar.b, this.b) && e77.i(mhdVar.c, this.c) && e77.i(mhdVar.d, this.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31)) * 31;
        xt1 xt1Var = this.d;
        return iHashCode + (xt1Var != null ? xt1Var.hashCode() : 0);
    }

    public final String toString() {
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        si siVar = this.a;
        br6 br6Var = siVar.h;
        br6 br6Var2 = siVar.h;
        String str = br6Var.d;
        InetSocketAddress inetSocketAddress = this.c;
        InetAddress address = inetSocketAddress.getAddress();
        String strB = (address == null || (hostAddress = address.getHostAddress()) == null) ? null : jhk.b(hostAddress);
        if (xcg.L0(str, ':')) {
            sb.append("[");
            sb.append(str);
            sb.append("]");
        } else {
            sb.append(str);
        }
        if (br6Var2.e != inetSocketAddress.getPort() || str.equals(strB)) {
            sb.append(":");
            sb.append(br6Var2.e);
        }
        if (!str.equals(strB)) {
            if (e77.i(this.b, Proxy.NO_PROXY)) {
                sb.append(" at ");
            } else {
                sb.append(" via proxy ");
            }
            if (strB == null) {
                sb.append("<unresolved>");
            } else if (xcg.L0(strB, ':')) {
                sb.append("[");
                sb.append(strB);
                sb.append("]");
            } else {
                sb.append(strB);
            }
            sb.append(":");
            sb.append(inetSocketAddress.getPort());
        }
        if (this.d != null) {
            sb.append(" with ECH");
        }
        return sb.toString();
    }
}
