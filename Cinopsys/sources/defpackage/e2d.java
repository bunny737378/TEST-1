package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e2d extends nx6 {
    public final /* synthetic */ f2d u;

    public e2d(f2d f2dVar) {
        this.u = f2dVar;
    }

    @Override // java.util.List
    public final Object get(int i) {
        f2d f2dVar = this.u;
        qgl.u(i, f2dVar.x);
        Object[] objArr = f2dVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // defpackage.cx6
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.u.x;
    }
}
