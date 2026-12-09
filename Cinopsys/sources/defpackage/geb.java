package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class geb extends t2 implements Collection, ad7, j$.util.Collection {
    public eeb q;
    public Object t;
    public Object u;
    public final cdb v;

    public geb(eeb eebVar) {
        this.q = eebVar;
        this.t = eebVar.q;
        this.u = eebVar.t;
        this.v = eebVar.u.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        cdb cdbVar = this.v;
        if (cdbVar.containsKey(obj)) {
            return false;
        }
        if (isEmpty()) {
            this.t = obj;
            this.u = obj;
            cdbVar.put(obj, new dw7());
            return true;
        }
        V v = cdbVar.get(this.u);
        v.getClass();
        cdbVar.put(this.u, new dw7(((dw7) v).a, obj));
        cdbVar.put(obj, new dw7(this.u));
        this.u = obj;
        return true;
    }

    @Override // defpackage.t2
    public final int b() {
        return this.v.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.v.clear();
        ya6 ya6Var = ya6.y;
        this.t = ya6Var;
        this.u = ya6Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.v.containsKey(obj);
    }

    public final eeb d() {
        xcb xcbVarG = this.v.g();
        eeb eebVar = this.q;
        if (xcbVarG != eebVar.u) {
            eebVar = new eeb(this.t, this.u, xcbVarG);
        }
        this.q = eebVar;
        return eebVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ieb(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        cdb cdbVar = this.v;
        dw7 dw7Var = (dw7) cdbVar.remove(obj);
        if (dw7Var == null) {
            return false;
        }
        Object obj2 = dw7Var.b;
        Object obj3 = dw7Var.a;
        ya6 ya6Var = ya6.y;
        if (obj3 != ya6Var) {
            V v = cdbVar.get(obj3);
            v.getClass();
            cdbVar.put(obj3, new dw7(((dw7) v).a, obj2));
        } else {
            this.t = obj2;
        }
        if (obj2 == ya6Var) {
            this.u = obj3;
            return true;
        }
        V v2 = cdbVar.get(obj2);
        v2.getClass();
        cdbVar.put(obj2, new dw7(obj3, ((dw7) v2).b));
        return true;
    }
}
