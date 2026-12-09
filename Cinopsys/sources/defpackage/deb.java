package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class deb extends q3 implements sx6, Collection, zc7, j$.util.Collection {
    public static final deb v;
    public final Object q;
    public final Object t;
    public final wcb u;

    static {
        akd akdVar = akd.D;
        wcb wcbVar = wcb.u;
        wcbVar.getClass();
        v = new deb(akdVar, akdVar, wcbVar);
    }

    public deb(Object obj, Object obj2, wcb wcbVar) {
        this.q = obj;
        this.t = obj2;
        this.u = wcbVar;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.u.t;
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.u.containsKey(obj);
    }

    public final deb d(Object obj) {
        wcb wcbVar = this.u;
        if (wcbVar.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new deb(obj, obj, wcbVar.f(obj, new cw7()));
        }
        Object obj2 = this.t;
        Object obj3 = wcbVar.get(obj2);
        obj3.getClass();
        return new deb(this.q, obj, wcbVar.f(obj2, new cw7(((cw7) obj3).a, obj)).f(obj, new cw7(obj2)));
    }

    @Override // defpackage.q3, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        wcb wcbVar = this.u;
        eii eiiVar = wcbVar.q;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (wcbVar.t != set.size()) {
            return false;
        }
        if (set instanceof deb) {
            return eiiVar.g(((deb) obj).u.q, new hl7((byte) 7));
        }
        return set instanceof feb ? eiiVar.g(((feb) obj).v.u, new hl7((byte) 8)) : super.equals(obj);
    }

    public final deb f(Collection collection) {
        if (collection.isEmpty()) {
            return this;
        }
        feb febVar = new feb(this);
        febVar.addAll(collection);
        return febVar.d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ceb(this.q, this.u);
    }

    public final deb l(Object obj) {
        wcb wcbVar = this.u;
        cw7 cw7Var = (cw7) wcbVar.get(obj);
        if (cw7Var == null) {
            return this;
        }
        Object obj2 = cw7Var.a;
        Object obj3 = cw7Var.b;
        wcb wcbVarG = wcbVar.g(obj);
        akd akdVar = akd.D;
        if (obj2 != akdVar) {
            Object obj4 = wcbVarG.get(obj2);
            obj4.getClass();
            wcbVarG = wcbVarG.f(obj2, new cw7(((cw7) obj4).a, obj3));
        }
        if (obj3 != akdVar) {
            Object obj5 = wcbVarG.get(obj3);
            obj5.getClass();
            wcbVarG = wcbVarG.f(obj3, new cw7(obj2, ((cw7) obj5).b));
        }
        Object obj6 = obj2 != akdVar ? this.q : obj3;
        if (obj3 != akdVar) {
            obj2 = this.t;
        }
        return new deb(obj6, obj2, wcbVarG);
    }
}
