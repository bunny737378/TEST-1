package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class d4l implements Iterator {
    public int q;
    public boolean t;
    public Iterator u;
    public final /* synthetic */ a4l v;

    public /* synthetic */ d4l(a4l a4lVar) {
        Objects.requireNonNull(a4lVar);
        this.v = a4lVar;
        this.q = -1;
    }

    public final Iterator a() {
        Iterator it = this.u;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.v.u.entrySet().iterator();
        this.u = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.q + 1;
        a4l a4lVar = this.v;
        if (i >= a4lVar.t) {
            return !a4lVar.u.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.t = true;
        int i = this.q + 1;
        this.q = i;
        a4l a4lVar = this.v;
        return i < a4lVar.t ? (b4l) a4lVar.q[i] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.t) {
            ds.r("remove() was called before next()");
            return;
        }
        this.t = false;
        int i = a4l.y;
        a4l a4lVar = this.v;
        a4lVar.g();
        int i2 = this.q;
        if (i2 >= a4lVar.t) {
            a().remove();
            return;
        }
        this.q = i2 - 1;
        a4lVar.g();
        Object[] objArr = a4lVar.q;
        Object obj = ((b4l) objArr[i2]).q;
        System.arraycopy(objArr, i2 + 1, objArr, i2, (a4lVar.t - i2) - 1);
        a4lVar.t--;
        if (a4lVar.u.isEmpty()) {
            return;
        }
        Iterator it = a4lVar.f().entrySet().iterator();
        Object[] objArr2 = a4lVar.q;
        int i3 = a4lVar.t;
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            w46.o();
            return;
        }
        objArr2[i3] = new b4l(a4lVar, entry.getValue());
        a4lVar.t++;
        it.remove();
    }
}
