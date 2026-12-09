package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class v5g extends b2 implements Iterator, zc7 {
    public v5g(mzf mzfVar, Iterator it) {
        super(mzfVar, it);
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.x;
        if (entry != null) {
            a();
            return entry.getValue();
        }
        w46.q();
        return null;
    }
}
