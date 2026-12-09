package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes.dex */
public final class n53 implements dz3 {
    @Override // defpackage.dz3
    public final boolean b(SSLSocket sSLSocket) {
        return p53.b && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.dz3
    public final b1g i(SSLSocket sSLSocket) {
        return new p53();
    }
}
