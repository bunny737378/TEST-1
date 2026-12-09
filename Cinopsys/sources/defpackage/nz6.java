package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class nz6 implements Iterable, zc7 {
    public final /* synthetic */ byte q;
    public final Object t;

    public /* synthetic */ nz6(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return new oz6((Iterator) ((et5) obj).b());
            default:
                return new fdg((CharSequence) obj);
        }
    }
}
