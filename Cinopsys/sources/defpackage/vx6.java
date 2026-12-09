package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class vx6 extends rx6 implements NavigableSet, Iterable {
    public static final /* synthetic */ int x = 0;
    public final transient Comparator v;
    public transient vx6 w;

    public vx6(Comparator comparator) {
        this.v = comparator;
    }

    public static k2d r(Comparator comparator) {
        if (l5a.q == comparator) {
            return k2d.z;
        }
        fx6 fx6Var = nx6.t;
        return new k2d(d2d.w, comparator);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.v;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        vx6 vx6VarR = this.w;
        if (vx6VarR == null) {
            k2d k2dVar = (k2d) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(k2dVar.v);
            vx6VarR = k2dVar.isEmpty() ? r(comparatorReverseOrder) : new k2d(k2dVar.y.q(), comparatorReverseOrder);
            this.w = vx6VarR;
            vx6VarR.w = this;
        }
        return vx6VarR;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        k2d k2dVar = (k2d) this;
        return k2dVar.t(0, k2dVar.u(obj, z));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final k2d subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        qgl.q(this.v.compare(obj, obj2) <= 0);
        k2d k2dVar = (k2d) this;
        k2d k2dVarT = k2dVar.t(k2dVar.v(obj, z), k2dVar.y.size());
        return k2dVarT.t(0, k2dVarT.u(obj2, z2));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        k2d k2dVar = (k2d) this;
        return k2dVar.t(k2dVar.v(obj, true), k2dVar.y.size());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        k2d k2dVar = (k2d) this;
        return k2dVar.t(0, k2dVar.u(obj, false));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        k2d k2dVar = (k2d) this;
        return k2dVar.t(k2dVar.v(obj, z), k2dVar.y.size());
    }
}
