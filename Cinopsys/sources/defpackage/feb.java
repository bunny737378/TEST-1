package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class feb extends t2 implements Collection, ad7, j$.util.Collection {
    public deb q;
    public Object t;
    public Object u;
    public final bdb v;

    public feb(deb debVar) {
        this.q = debVar;
        this.t = debVar.q;
        this.u = debVar.t;
        this.v = new bdb(debVar.u);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        bdb bdbVar = this.v;
        if (bdbVar.containsKey(obj)) {
            return false;
        }
        this.q = null;
        if (isEmpty()) {
            this.t = obj;
            this.u = obj;
            bdbVar.put(obj, new cw7());
            return true;
        }
        Object obj2 = bdbVar.get(this.u);
        obj2.getClass();
        bdbVar.put(this.u, new cw7(((cw7) obj2).a, obj));
        bdbVar.put(obj, new cw7(this.u));
        this.u = obj;
        return true;
    }

    @Override // defpackage.t2
    public final int b() {
        return this.v.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        bdb bdbVar = this.v;
        if (!bdbVar.isEmpty()) {
            this.q = null;
        }
        bdbVar.clear();
        akd akdVar = akd.D;
        this.t = akdVar;
        this.u = akdVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.v.containsKey(obj);
    }

    public final deb d() {
        deb debVar = this.q;
        if (debVar != null) {
            return debVar;
        }
        deb debVar2 = new deb(this.t, this.u, this.v.build());
        this.q = debVar2;
        return debVar2;
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        bdb bdbVar = this.v;
        Set set = (Set) obj;
        if (bdbVar.c() != set.size()) {
            return false;
        }
        if (set instanceof deb) {
            return bdbVar.u.g(((deb) obj).u.q, new adb((byte) 6));
        }
        return set instanceof feb ? bdbVar.u.g(((feb) obj).v.u, new adb((byte) 7)) : super.equals(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new heb(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        bdb bdbVar = this.v;
        cw7 cw7Var = (cw7) bdbVar.remove(obj);
        if (cw7Var == null) {
            return false;
        }
        Object obj2 = cw7Var.b;
        Object obj3 = cw7Var.a;
        this.q = null;
        akd akdVar = akd.D;
        if (obj3 != akdVar) {
            Object obj4 = bdbVar.get(obj3);
            obj4.getClass();
            bdbVar.put(obj3, new cw7(((cw7) obj4).a, obj2));
        } else {
            this.t = obj2;
        }
        if (obj2 == akdVar) {
            this.u = obj3;
            return true;
        }
        Object obj5 = bdbVar.get(obj2);
        obj5.getClass();
        bdbVar.put(obj2, new cw7(obj3, ((cw7) obj5).b));
        return true;
    }
}
