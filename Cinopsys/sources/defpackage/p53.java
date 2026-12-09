package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes.dex */
public final class p53 implements b1g {
    public static final n53 a = new n53();
    public static final boolean b;

    static {
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, o53.class.getClassLoader());
            if (Conscrypt.isAvailable() && o53.a()) {
                z = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        b = z;
    }

    @Override // defpackage.b1g
    public final boolean a() {
        return b;
    }

    @Override // defpackage.b1g
    public final boolean b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.b1g
    public final String c(SSLSocket sSLSocket) {
        if (b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.b1g
    public final void d(SSLSocket sSLSocket, String str, List list, xt1 xt1Var) {
        if (b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            yib yibVar = yib.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) jy1.f(list).toArray(new String[0]));
        }
    }
}
