package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class cn1 implements b1g {
    public static final an1 a = new an1();
    public static final boolean b;

    static {
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, bn1.class.getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        b = z;
    }

    @Override // defpackage.b1g
    public final boolean a() {
        return b;
    }

    @Override // defpackage.b1g
    public final boolean b(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.b1g
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.b1g
    public final void d(SSLSocket sSLSocket, String str, List list, xt1 xt1Var) {
        if (b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            yib yibVar = yib.a;
            parameters.setApplicationProtocols((String[]) jy1.f(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
