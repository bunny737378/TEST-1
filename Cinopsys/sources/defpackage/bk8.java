package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class bk8 extends WeakReference implements rj8 {
    public final int a;

    public bk8(ReferenceQueue referenceQueue, Object obj, int i) {
        super(obj, referenceQueue);
        this.a = i;
    }

    public rj8 a() {
        return null;
    }

    @Override // defpackage.rj8
    public final int b() {
        return this.a;
    }

    @Override // defpackage.rj8
    public final Object getKey() {
        return get();
    }
}
