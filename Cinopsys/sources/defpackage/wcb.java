package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class wcb extends l2 implements tdb {
    public static final wcb u = new wcb(eii.e, 0);
    public final eii q;
    public final int t;

    public wcb(eii eiiVar, int i) {
        eiiVar.getClass();
        this.q = eiiVar;
        this.t = i;
    }

    @Override // defpackage.tdb
    public final sdb builder() {
        return new bdb(this);
    }

    @Override // defpackage.l2
    public final int c() {
        return this.t;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.q.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.tdb
    public final tdb e(Object obj) {
        return g(obj);
    }

    @Override // defpackage.l2, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this.t != map.size()) {
            return false;
        }
        boolean z = map instanceof vdb;
        eii eiiVar = this.q;
        if (z) {
            return eiiVar.g(((vdb) obj).u.q, new dp7((byte) 24));
        }
        if (map instanceof wdb) {
            return eiiVar.g(((wdb) obj).v.u, new dp7((byte) 25));
        }
        if (map instanceof wcb) {
            return eiiVar.g(((wcb) obj).q, new dp7((byte) 26));
        }
        return map instanceof bdb ? eiiVar.g(((bdb) obj).u, new dp7((byte) 27)) : super.equals(obj);
    }

    public final wcb f(Object obj, Object obj2) {
        b13 b13VarV = this.q.v(obj != null ? obj.hashCode() : 0, 0, obj, obj2);
        return b13VarV == null ? this : new wcb((eii) b13VarV.b, this.t + (b13VarV.a ? 1 : 0));
    }

    public final wcb g(Object obj) {
        int iHashCode = obj != null ? obj.hashCode() : 0;
        eii eiiVar = this.q;
        eii eiiVarW = eiiVar.w(iHashCode, 0, obj);
        if (eiiVar == eiiVarW) {
            return this;
        }
        if (eiiVarW != null) {
            return new wcb(eiiVarW, c() - 1);
        }
        wcb wcbVar = u;
        wcbVar.getClass();
        return wcbVar;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.q.h(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.tdb
    public final tdb i(Object obj, Object obj2) {
        return f(obj, obj2);
    }

    @Override // defpackage.tdb
    public final tdb k(tdb tdbVar) {
        tdbVar.getClass();
        tdbVar.getClass();
        if (tdbVar.isEmpty()) {
            return this;
        }
        bdb bdbVar = new bdb(this);
        bdbVar.putAll(tdbVar);
        return bdbVar.build();
    }
}
