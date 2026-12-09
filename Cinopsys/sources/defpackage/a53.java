package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class a53 {
    public static final a53 e;
    public static final a53 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        cg2 cg2Var = cg2.r;
        cg2 cg2Var2 = cg2.s;
        cg2 cg2Var3 = cg2.t;
        cg2 cg2Var4 = cg2.l;
        cg2 cg2Var5 = cg2.n;
        cg2 cg2Var6 = cg2.m;
        cg2 cg2Var7 = cg2.o;
        cg2 cg2Var8 = cg2.q;
        cg2 cg2Var9 = cg2.p;
        List listO = bn1.O(cg2Var, cg2Var2, cg2Var3, cg2Var4, cg2Var5, cg2Var6, cg2Var7, cg2Var8, cg2Var9);
        List listO2 = bn1.O(cg2Var, cg2Var2, cg2Var3, cg2Var4, cg2Var5, cg2Var6, cg2Var7, cg2Var8, cg2Var9, cg2.j, cg2.k, cg2.h, cg2.i, cg2.f, cg2.g, cg2.e);
        z43 z43Var = new z43();
        cg2[] cg2VarArr = (cg2[]) listO.toArray(new cg2[0]);
        z43Var.b((cg2[]) Arrays.copyOf(cg2VarArr, cg2VarArr.length));
        ceh cehVar = ceh.u;
        ceh cehVar2 = ceh.v;
        z43Var.c(cehVar, cehVar2);
        z43Var.d = true;
        z43Var.a();
        z43 z43Var2 = new z43();
        cg2[] cg2VarArr2 = (cg2[]) listO2.toArray(new cg2[0]);
        z43Var2.b((cg2[]) Arrays.copyOf(cg2VarArr2, cg2VarArr2.length));
        z43Var2.c(cehVar, cehVar2);
        z43Var2.d = true;
        e = z43Var2.a();
        z43 z43Var3 = new z43();
        cg2[] cg2VarArr3 = (cg2[]) listO2.toArray(new cg2[0]);
        z43Var3.b((cg2[]) Arrays.copyOf(cg2VarArr3, cg2VarArr3.length));
        z43Var3.c(cehVar, cehVar2, ceh.w, ceh.x);
        z43Var3.d = true;
        z43Var3.a();
        f = new a53(false, false, null, null);
    }

    public a53(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final void a(SSLSocket sSLSocket, boolean z) {
        String[] enabledProtocols;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        enabledCipherSuites.getClass();
        String[] strArr = this.c;
        if (strArr != null) {
            enabledCipherSuites = mhk.l(strArr, enabledCipherSuites, cg2.c);
        }
        String[] strArr2 = this.d;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            enabledProtocols = mhk.l(enabledProtocols2, strArr2, k5a.q);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        uoa uoaVar = cg2.c;
        byte[] bArr = mhk.a;
        int length = supportedCipherSuites.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (uoaVar.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i++;
            }
        }
        if (z && i != -1) {
            String str = supportedCipherSuites[i];
            str.getClass();
            enabledCipherSuites.getClass();
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        String[] strArr3 = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length);
        boolean z2 = this.a;
        if (!z2) {
            ds.i("no cipher suites for cleartext connections");
            return;
        }
        if (strArr3.length == 0) {
            ds.i("At least one cipher suite is required");
            return;
        }
        String[] strArr4 = (String[]) Arrays.copyOf(strArr3, strArr3.length);
        String[] strArr5 = (String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length);
        if (!z2) {
            ds.i("no TLS versions for cleartext connections");
            return;
        }
        if (strArr5.length == 0) {
            ds.i("At least one TLS version is required");
            return;
        }
        a53 a53Var = new a53(z2, this.b, strArr4, (String[]) Arrays.copyOf(strArr5, strArr5.length));
        if (a53Var.c() != null) {
            sSLSocket.setEnabledProtocols(a53Var.d);
        }
        if (a53Var.b() != null) {
            sSLSocket.setEnabledCipherSuites(a53Var.c);
        }
    }

    public final ArrayList b() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(cg2.b.k(str));
        }
        return arrayList;
    }

    public final ArrayList c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            ceh.t.getClass();
            arrayList.add(uug.c(str));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a53)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        a53 a53Var = (a53) obj;
        boolean z = a53Var.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, a53Var.c) && Arrays.equals(this.d, a53Var.d) && this.b == a53Var.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(Objects.toString(b(), "[all enabled]"));
        sb.append(", tlsVersions=");
        sb.append(Objects.toString(c(), "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        return bvc.l(sb, this.b, ')');
    }
}
