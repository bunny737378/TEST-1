package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class g60 {
    public static final o83 a;
    public static final ai2 b;

    static {
        o83 o83Var = o83.e;
        a = qt.N("application/json; charset=UTF8");
        b = d26.p("NoDefaultAccept", new n3((byte) 13));
    }

    public static final Throwable a(IOException iOException) {
        Throwable cause = iOException.getCause();
        if ((!(iOException instanceof p43) || cause == null) && !((iOException instanceof SocketTimeoutException) && (cause instanceof SocketTimeoutException))) {
            return ((iOException instanceof si2) && (cause instanceof IOException)) ? a((IOException) cause) : iOException;
        }
        return cause;
    }
}
