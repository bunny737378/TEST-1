package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ch8 {
    public int a;
    public final kn3 b;
    public final jy1 c;
    public int d;
    public int e;
    public int f;

    public ch8(int i) {
        this.a = i;
        if (i <= 0) {
            p7b.n0("maxSize <= 0");
            throw null;
        }
        this.b = new kn3((byte) 2);
        this.c = new jy1((byte) 17);
    }

    public Object a(Object obj) {
        obj.getClass();
        return null;
    }

    public void b(Object obj, Object obj2, Object obj3) {
        obj.getClass();
    }

    public final Object c(Object obj) {
        Object objPut;
        obj.getClass();
        synchronized (this.c) {
            Object obj2 = this.b.a.get(obj);
            if (obj2 != null) {
                this.e++;
                return obj2;
            }
            this.f++;
            Object objA = a(obj);
            if (objA == null) {
                return null;
            }
            synchronized (this.c) {
                objPut = this.b.a.put(obj, objA);
                if (objPut != null) {
                    this.b.a.put(obj, objPut);
                } else {
                    this.d++;
                }
            }
            if (objPut != null) {
                b(obj, objA, objPut);
                return objPut;
            }
            f(this.a);
            return objA;
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object objPut;
        obj.getClass();
        obj2.getClass();
        synchronized (this.c) {
            this.d++;
            objPut = this.b.a.put(obj, obj2);
            if (objPut != null) {
                this.d--;
            }
        }
        if (objPut != null) {
            b(obj, objPut, obj2);
        }
        f(this.a);
        return objPut;
    }

    public final Object e(Object obj) {
        Object objRemove;
        obj.getClass();
        synchronized (this.c) {
            objRemove = this.b.a.remove(obj);
            if (objRemove != null) {
                this.d--;
            }
        }
        if (objRemove != null) {
            b(obj, objRemove, null);
        }
        return objRemove;
    }

    public final void f(int i) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.c) {
                if (this.d < 0 || (this.b.a.isEmpty() && this.d != 0)) {
                    break;
                }
                if (this.d > i && !this.b.a.isEmpty()) {
                    Set setEntrySet = this.b.a.entrySet();
                    setEntrySet.getClass();
                    Map.Entry entry = (Map.Entry) ql2.L0(setEntrySet);
                    if (entry != null) {
                        key = entry.getKey();
                        value = entry.getValue();
                        kn3 kn3Var = this.b;
                        key.getClass();
                        kn3Var.a.remove(key);
                        int i2 = this.d;
                        value.getClass();
                        this.d = i2 - 1;
                    }
                }
                return;
            }
            b(key, value, null);
        }
        p7b.o0("LruCache.sizeOf() is reporting inconsistent results!");
        throw null;
    }

    public final String toString() {
        String str;
        synchronized (this.c) {
            int i = this.e;
            int i2 = this.f;
            int i3 = i + i2;
            int i4 = i3 != 0 ? (i * 100) / i3 : 0;
            str = "LruCache[maxSize=" + this.a + ",hits=" + i + ",misses=" + i2 + ",hitRate=" + i4 + "%]";
        }
        return str;
    }
}
