package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class eeb extends q3 implements tx6, Collection, zc7, j$.util.Collection {
    public static final eeb v;
    public final Object q;
    public final Object t;
    public final xcb u;

    static {
        ya6 ya6Var = ya6.y;
        v = new eeb(ya6Var, ya6Var, xcb.u);
    }

    public eeb(Object obj, Object obj2, xcb xcbVar) {
        this.q = obj;
        this.t = obj2;
        this.u = xcbVar;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.u.c();
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.u.containsKey(obj);
    }

    public final eeb d(Object obj) {
        xcb xcbVar = this.u;
        if (xcbVar.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new eeb(obj, obj, xcbVar.g(obj, new dw7()));
        }
        Object obj2 = this.t;
        Object obj3 = xcbVar.get(obj2);
        obj3.getClass();
        return new eeb(this.q, obj, xcbVar.g(obj2, new dw7(((dw7) obj3).a, obj)).g(obj, new dw7(obj2)));
    }

    public final eeb f(Object obj) {
        xcb xcbVarG = this.u;
        dw7 dw7Var = (dw7) xcbVarG.get(obj);
        if (dw7Var == null) {
            return this;
        }
        Object obj2 = dw7Var.a;
        Object obj3 = dw7Var.b;
        fii fiiVar = xcbVarG.q;
        fii fiiVarV = fiiVar.v(obj != null ? obj.hashCode() : 0, 0, obj);
        if (fiiVar != fiiVarV) {
            xcbVarG = fiiVarV == null ? xcb.u : new xcb(fiiVarV, xcbVarG.t - 1);
        }
        ya6 ya6Var = ya6.y;
        if (obj2 != ya6Var) {
            Object obj4 = xcbVarG.get(obj2);
            obj4.getClass();
            xcbVarG = xcbVarG.g(obj2, new dw7(((dw7) obj4).a, obj3));
        }
        if (obj3 != ya6Var) {
            Object obj5 = xcbVarG.get(obj3);
            obj5.getClass();
            xcbVarG = xcbVarG.g(obj3, new dw7(obj2, ((dw7) obj5).b));
        }
        Object obj6 = obj2 != ya6Var ? this.q : obj3;
        if (obj3 != ya6Var) {
            obj2 = this.t;
        }
        return new eeb(obj6, obj2, xcbVarG);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ceb(this.q, this.u, (byte) 2);
    }
}
