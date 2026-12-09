package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class ra3 {
    private volatile /* synthetic */ Object current = np4.q;

    static {
        AtomicReferenceFieldUpdater.newUpdater(ra3.class, Object.class, "current");
    }

    public final Object a(Object obj) {
        return ((Map) this.current).get(obj);
    }
}
