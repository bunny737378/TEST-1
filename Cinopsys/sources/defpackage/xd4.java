package defpackage;

import java.net.InetAddress;

/* JADX INFO: loaded from: classes2.dex */
public final class xd4 {
    public final InetAddress a;
    public final String b;

    public xd4(String str, InetAddress inetAddress) {
        inetAddress.getClass();
        this.a = inetAddress;
        String strB = jhk.b(str);
        if (strB != null) {
            this.b = strB;
        } else {
            ds.i("unexpected hostname: ".concat(str));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xd4)) {
            return false;
        }
        xd4 xd4Var = (xd4) obj;
        return xd4Var.b.equals(this.b) && e77.i(xd4Var.a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return this.b + '/' + this.a.getHostAddress();
    }
}
