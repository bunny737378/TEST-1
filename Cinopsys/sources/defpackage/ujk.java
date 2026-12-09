package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ujk {
    public static final zp6 a = new zp6("GoogleSignInCommon", new String[0]);

    public static void a(Context context) {
        vjk.D(context).E();
        Set set = zhk.b;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((zhk) it.next()).getClass();
            vbd.i();
            return;
        }
        synchronized (h36.I) {
            h36 h36Var = h36.J;
            if (h36Var != null) {
                h36Var.A.incrementAndGet();
                cjk cjkVar = h36Var.E;
                cjkVar.sendMessageAtFrontOfQueue(cjkVar.obtainMessage(10));
            }
        }
    }
}
