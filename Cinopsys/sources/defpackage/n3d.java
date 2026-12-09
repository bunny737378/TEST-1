package defpackage;

import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n3d implements x11 {
    public static final AtomicReference a = new AtomicReference();

    @Override // defpackage.x11
    public final void a(boolean z) {
        Random random = o3d.j;
        synchronized (o3d.class) {
            Iterator it = o3d.k.values().iterator();
            while (it.hasNext()) {
                ((oe5) it.next()).h(z);
            }
        }
    }
}
