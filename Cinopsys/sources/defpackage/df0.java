package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class df0 implements b9e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ df0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return nal.y((Object[]) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return e9e.v((ut5) obj);
            default:
                return (Iterator) obj;
        }
    }
}
