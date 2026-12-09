package defpackage;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class a4l extends AbstractMap {
    public static final /* synthetic */ int y = 0;
    public Object[] q;
    public int t;
    public Map u;
    public boolean v;
    public volatile oe0 w;
    public Map x;

    public a4l() {
        Map map = Collections.EMPTY_MAP;
        this.u = map;
        this.x = map;
    }

    public final Set a() {
        return this.u.isEmpty() ? Collections.EMPTY_SET : this.u.entrySet();
    }

    public final void b(Object obj) {
        g();
        d();
        g();
        Object[] objArr = this.q;
        if (objArr == null) {
            objArr = new Object[16];
            this.q = objArr;
        }
        if (this.t == 16) {
            b4l b4lVar = (b4l) objArr[15];
            this.t = 15;
            SortedMap sortedMapF = f();
            b4lVar.getClass();
            sortedMapF.put(null, b4lVar.q);
        }
        Object[] objArr2 = this.q;
        int length = objArr2.length;
        System.arraycopy(objArr2, 0, objArr2, 1, 15);
        this.q[0] = new b4l(this, obj);
        this.t++;
    }

    public final b4l c(int i) {
        if (i < this.t) {
            return (b4l) this.q[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        g();
        if (this.t != 0) {
            this.q = null;
            this.t = 0;
        }
        if (this.u.isEmpty()) {
            return;
        }
        this.u.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            d();
            return this.u.containsKey(null);
        }
        w46.o();
        return false;
    }

    public final void d() {
        int i = this.t - 1;
        if (i >= 0) {
            ((b4l) this.q[i]).getClass();
            throw null;
        }
        if (i < 0) {
            return;
        }
        ((b4l) this.q[i / 2]).getClass();
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.w == null) {
            this.w = new oe0(this, (byte) 7);
        }
        return this.w;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a4l)) {
            return super.equals(obj);
        }
        a4l a4lVar = (a4l) obj;
        int size = size();
        if (size == a4lVar.size()) {
            int i = this.t;
            if (i != a4lVar.t) {
                return entrySet().equals(a4lVar.entrySet());
            }
            for (int i2 = 0; i2 < i; i2++) {
                if (c(i2).equals(a4lVar.c(i2))) {
                }
            }
            if (i != size) {
                return this.u.equals(a4lVar.u);
            }
            return true;
        }
        return false;
    }

    public final SortedMap f() {
        g();
        if (this.u.isEmpty() && !(this.u instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.u = treeMap;
            this.x = treeMap.descendingMap();
        }
        return (SortedMap) this.u;
    }

    public final void g() {
        if (this.v) {
            vbd.i();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            d();
            return this.u.get(null);
        }
        w46.o();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.t;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.q[i2].hashCode();
        }
        return this.u.size() > 0 ? this.u.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Object put(Object obj, Object obj2) {
        if (obj == null) {
            b(obj2);
            return null;
        }
        w46.o();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        g();
        if (obj != null) {
            w46.o();
            return null;
        }
        d();
        if (this.u.isEmpty()) {
            return null;
        }
        return this.u.remove(null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.u.size() + this.t;
    }
}
