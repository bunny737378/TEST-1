package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ceb implements Iterator, zc7 {
    public final /* synthetic */ byte q;
    public Object t;
    public final Map u;
    public int v;

    public ceb(Object obj, Map map) {
        this.q = (byte) 1;
        map.getClass();
        this.t = obj;
        this.u = map;
    }

    public final bw7 a() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        Object obj = this.u.get(this.t);
        if (obj != null) {
            bw7 bw7Var = (bw7) obj;
            this.v++;
            this.t = bw7Var.c;
            return bw7Var;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.t + ") has changed after it was added to the persistent map.");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        Map map = this.u;
        switch (b) {
            case 0:
                return this.v < map.size();
            case 1:
                return this.v < map.size();
            default:
                return this.v < map.size();
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        byte b = this.q;
        Object obj = null;
        Map map = this.u;
        switch (b) {
            case 0:
                return a();
            case 1:
                if (hasNext()) {
                    obj = this.t;
                    this.v++;
                    Object obj2 = map.get(obj);
                    if (obj2 == null) {
                        throw new ConcurrentModificationException(bjb.m(obj, "Hash code of an element (", ") has changed after it was added to the persistent set."));
                    }
                    this.t = ((cw7) obj2).b;
                } else {
                    w46.b();
                }
                return obj;
            default:
                if (hasNext()) {
                    obj = this.t;
                    this.v++;
                    Object obj3 = map.get(obj);
                    if (obj3 == null) {
                        throw new ConcurrentModificationException(bjb.m(obj, "Hash code of an element (", ") has changed after it was added to the persistent set."));
                    }
                    this.t = ((dw7) obj3).b;
                } else {
                    w46.b();
                }
                return obj;
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ ceb(Object obj, Map map, byte b) {
        this.q = b;
        this.t = obj;
        this.u = map;
    }
}
