package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class u5g extends b2 implements Iterator, zc7 {
    public final /* synthetic */ byte y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u5g(mzf mzfVar, Iterator it, byte b) {
        super(mzfVar, it);
        this.y = b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.y) {
            case 0:
                a();
                if (((Map.Entry) this.w) != null) {
                    return new s02(this);
                }
                w46.q();
                return null;
            default:
                Map.Entry entry = (Map.Entry) this.x;
                if (entry != null) {
                    a();
                    return entry.getKey();
                }
                w46.q();
                return null;
        }
    }
}
