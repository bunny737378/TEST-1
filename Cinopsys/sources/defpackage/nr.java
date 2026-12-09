package defpackage;

import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.net.ssl.EchConfigList;
import android.net.ssl.EchConfigMismatchException;
import android.os.Build;
import android.os.StrictMode;
import android.util.CloseGuard;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class nr extends yib implements v93 {
    public static final boolean e;
    public Context c;
    public final ArrayList d;

    static {
        e = Build.VERSION.SDK_INT >= 29;
    }

    public nr() {
        int i = Build.VERSION.SDK_INT;
        int i2 = 0;
        List listM0 = ze0.M0(new b1g[]{i >= 37 ? new pr() : null, i >= 29 ? new or() : null, new ez3(nx.e), new ez3(p53.a), new ez3(cn1.a)});
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listM0;
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            if (((b1g) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.d = arrayList;
    }

    @Override // defpackage.v93
    public final void a(Context context) {
        this.c = context;
    }

    @Override // defpackage.v93
    public final Context b() {
        return this.c;
    }

    @Override // defpackage.yib
    public final bf3 c(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        js jsVar = x509TrustManagerExtensions != null ? new js(x509TrustManager, x509TrustManagerExtensions) : null;
        if (jsVar != null) {
            return jsVar;
        }
        StrictMode.noteSlowCall("buildTrustRootIndex");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new ie1(new ag1((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length)));
    }

    @Override // defpackage.yib
    public final void d(SSLSocket sSLSocket, String str, List list, xt1 xt1Var) {
        Object obj;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i);
                i++;
            }
        } while (!((b1g) obj).b(sSLSocket));
        b1g b1gVar = (b1g) obj;
        if (b1gVar != null) {
            b1gVar.d(sSLSocket, str, list, xt1Var);
        }
    }

    @Override // defpackage.yib
    public final pl4 f(SSLException sSLException) {
        EchConfigMismatchException echConfigMismatchExceptionE;
        String publicHostname;
        byte[] bytes;
        xt1 xt1VarV = null;
        if (Build.VERSION.SDK_INT < 37 || !z4.n(sSLException) || (publicHostname = (echConfigMismatchExceptionE = z4.e(sSLException)).getPublicHostname()) == null) {
            return null;
        }
        z1d z1dVar = pl4.c;
        EchConfigList retryConfigList = echConfigMismatchExceptionE.getRetryConfigList();
        if (retryConfigList != null && (bytes = retryConfigList.toBytes()) != null) {
            xt1 xt1Var = xt1.v;
            xt1VarV = pp6.v(bytes);
        }
        return cz1.k0(xt1VarV, publicHostname);
    }

    @Override // defpackage.yib
    public final String g(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!((b1g) obj).b(sSLSocket));
        b1g b1gVar = (b1g) obj;
        if (b1gVar != null) {
            return b1gVar.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.yib
    public final Object h() {
        if (Build.VERSION.SDK_INT < 30) {
            return super.h();
        }
        CloseGuard closeGuard = new CloseGuard();
        closeGuard.open("response.body().close()");
        return closeGuard;
    }

    @Override // defpackage.yib
    public final void k(String str, Object obj) {
        if (Build.VERSION.SDK_INT < 30) {
            super.k(str, obj);
        } else {
            obj.getClass();
            z4.h(obj).warnIfOpen();
        }
    }
}
