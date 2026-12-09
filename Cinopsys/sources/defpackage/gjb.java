package defpackage;

import android.os.RemoteException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class gjb {
    public static final gjb a = new gjb();
    public static final cvg b = new cvg(new n9a((byte) 12));

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Throwable th) {
        int iA;
        th.getClass();
        boolean z = false;
        if (!(th instanceof lbh) && ((th instanceof CancellationException) || (((th instanceof rq6) && ((iA = ((rq6) th).a()) == 401 || iA == 403 || iA == 429 || (500 <= iA && iA < 600))) || (th instanceof UnknownHostException) || (th instanceof SocketTimeoutException) || (th instanceof SocketException) || (th instanceof RemoteException) || th.getClass().getName().equals("android.system.GaiException")))) {
            z = true;
        }
        if (z) {
            return;
        }
        qe3 qe3Var = ((od5) b.getValue()).a;
        Map map = Collections.EMPTY_MAP;
        ((eg3) qe3Var.o.t).a(new xh1(qe3Var, th));
    }
}
