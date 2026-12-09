package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class q6b {
    public final ArrayList a;

    public q6b() {
        this.a = new ArrayList(32);
    }

    public final void a(Object obj) {
        this.a.add(obj);
    }

    public final void b(Object obj) {
        if (obj != null) {
            boolean z = obj instanceof Object[];
            ArrayList arrayList = this.a;
            if (z) {
                Object[] objArr = (Object[]) obj;
                if (objArr.length > 0) {
                    arrayList.ensureCapacity(arrayList.size() + objArr.length);
                    Collections.addAll(arrayList, objArr);
                    return;
                }
                return;
            }
            if (obj instanceof Collection) {
                arrayList.addAll((Collection) obj);
                return;
            }
            if (obj instanceof Iterable) {
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            } else if (obj instanceof Iterator) {
                Iterator it2 = (Iterator) obj;
                while (it2.hasNext()) {
                    arrayList.add(it2.next());
                }
            } else {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
        }
    }

    public final void c() {
        this.a.add(t6b.c);
    }

    public final void d(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new u6b(f, f2, f3, f4, f5, f6));
    }

    public final void e(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new c7b(f, f2, f3, f4, f5, f6));
    }

    public final void f(float f) {
        this.a.add(new v6b(f));
    }

    public final void g(float f) {
        this.a.add(new d7b(f));
    }

    public final void h(float f, float f2) {
        this.a.add(new w6b(f, f2));
    }

    public final void i(float f, float f2) {
        this.a.add(new e7b(f, f2));
    }

    public final void j(float f, float f2) {
        this.a.add(new x6b(f, f2));
    }

    public final void k(float f, float f2) {
        this.a.add(new f7b(f, f2));
    }

    public final void l(float f, float f2, float f3, float f4) {
        this.a.add(new z6b(f, f2, f3, f4));
    }

    public final void m(float f, float f2, float f3, float f4) {
        this.a.add(new h7b(f, f2, f3, f4));
    }

    public final void n(float f) {
        this.a.add(new k7b(f));
    }

    public final void o(float f) {
        this.a.add(new j7b(f));
    }

    public q6b(int i) {
        this.a = new ArrayList(i);
    }
}
