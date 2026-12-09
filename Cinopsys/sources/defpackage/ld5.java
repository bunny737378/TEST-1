package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ld5 implements x11 {
    public static final AtomicReference a = new AtomicReference();

    @Override // defpackage.x11
    public final void a(boolean z) {
        synchronized (nd5.k) {
            ArrayList arrayList = new ArrayList(nd5.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                nd5 nd5Var = (nd5) obj;
                if (nd5Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = nd5Var.i.iterator();
                    while (it.hasNext()) {
                        nd5 nd5Var2 = ((kd5) it.next()).a;
                        if (!z) {
                            ((ax3) nd5Var2.h.get()).b();
                        }
                    }
                }
            }
        }
    }
}
