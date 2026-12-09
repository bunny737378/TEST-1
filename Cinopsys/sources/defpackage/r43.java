package defpackage;

import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes3.dex */
public final class r43 {
    public static s43 a(IOException iOException) {
        iOException.getClass();
        if (iOException instanceof SocketTimeoutException) {
            return s43.TIMEOUT;
        }
        return ((iOException instanceof ConnectException) || (iOException instanceof UnknownHostException)) ? s43.NO_NETWORK : s43.OTHER;
    }
}
