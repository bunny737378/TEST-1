package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class cf0 implements Iterable, zc7 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ cf0(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return new g2((Object[]) obj);
            case 1:
                return new q04((r04) obj);
            default:
                return new ek4((ts4) obj);
        }
    }
}
