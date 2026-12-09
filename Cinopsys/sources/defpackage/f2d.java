package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f2d extends rx6 {
    public final transient i2d v;
    public final transient Object[] w;
    public final transient int x;

    public f2d(i2d i2dVar, Object[] objArr, int i) {
        this.v = i2dVar;
        this.w = objArr;
        this.x = i;
    }

    @Override // defpackage.cx6, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.v.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.cx6
    public final int d(Object[] objArr) {
        return b().d(objArr);
    }

    @Override // defpackage.cx6
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: l */
    public final npi iterator() {
        return b().listIterator(0);
    }

    @Override // defpackage.rx6
    public final nx6 p() {
        return new e2d(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
