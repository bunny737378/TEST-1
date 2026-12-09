package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class bdb extends s2 implements sdb {
    public wcb q;
    public hi2 t = new hi2((byte) 19);
    public eii u;
    public Object v;
    public int w;
    public int x;
    public int y;

    public bdb(wcb wcbVar) {
        this.q = wcbVar;
        this.u = wcbVar.q;
        this.y = wcbVar.t;
    }

    @Override // defpackage.s2
    public final int c() {
        return this.y;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        eii eiiVar = eii.e;
        eiiVar.getClass();
        g(eiiVar);
        h(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.u.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        byte b = 1;
        if (obj == this) {
            return true;
        }
        byte b2 = 0;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.y == map.size()) {
                if (map instanceof wcb) {
                    return this.u.g(((wcb) obj).q, new dp7((byte) 28));
                }
                if (map instanceof bdb) {
                    return this.u.g(((bdb) obj).u, new dp7((byte) 29));
                }
                if (map instanceof vdb) {
                    return this.u.g(((vdb) obj).u.q, new adb(b2));
                }
                return map instanceof wdb ? this.u.g(((wdb) obj).v.u, new adb(b)) : super.equals(obj);
            }
        }
        return false;
    }

    @Override // defpackage.sdb
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final wcb build() {
        wcb wcbVar = this.q;
        if (wcbVar != null) {
            return wcbVar;
        }
        wcb wcbVar2 = new wcb(this.u, c());
        this.q = wcbVar2;
        this.t = new hi2((byte) 19);
        return wcbVar2;
    }

    public final void g(eii eiiVar) {
        if (eiiVar != this.u) {
            this.u = eiiVar;
            this.q = null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        return this.u.h(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final void h(int i) {
        this.y = i;
        this.w++;
        this.x++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.v = null;
        g(this.u.n(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this));
        return this.v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        if (map.isEmpty()) {
            return;
        }
        wcb wcbVarBuild = null;
        wcb wcbVar = map instanceof wcb ? (wcb) map : null;
        if (wcbVar == null) {
            bdb bdbVar = map instanceof bdb ? (bdb) map : null;
            if (bdbVar != null) {
                wcbVarBuild = bdbVar.build();
            }
        } else {
            wcbVarBuild = wcbVar;
        }
        if (wcbVarBuild == null) {
            super.putAll(map);
            return;
        }
        u04 u04Var = new u04();
        int i = this.y;
        eii eiiVar = this.u;
        eii eiiVar2 = wcbVarBuild.q;
        eiiVar2.getClass();
        g(eiiVar.o(eiiVar2, 0, u04Var, this));
        int iA = (wcbVarBuild.t + i) - u04Var.a();
        if (i != iA) {
            h(iA);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int iC = c();
        eii eiiVarQ = this.u.q(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (eiiVarQ == null) {
            eiiVarQ = eii.e;
            eiiVarQ.getClass();
        }
        g(eiiVarQ);
        return iC != c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        this.v = null;
        eii eiiVarP = this.u.p(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (eiiVarP == null) {
            eiiVarP = eii.e;
            eiiVarP.getClass();
        }
        g(eiiVarP);
        return this.v;
    }
}
