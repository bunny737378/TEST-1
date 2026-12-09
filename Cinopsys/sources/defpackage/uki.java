package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class uki implements Iterable {
    public final /* synthetic */ Object q;

    public uki(Object obj) {
        this.q = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new mt1(this);
    }
}
