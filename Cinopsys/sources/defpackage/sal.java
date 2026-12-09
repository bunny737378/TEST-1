package defpackage;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sal {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static void a() {
        Iterator it = a.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            w46.o();
        }
    }
}
