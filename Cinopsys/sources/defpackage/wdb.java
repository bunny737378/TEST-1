package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class wdb extends s2 implements sdb {
    public vdb q;
    public Object t;
    public Object u;
    public final bdb v;

    public wdb(vdb vdbVar) {
        this.q = vdbVar;
        this.t = vdbVar.q;
        this.u = vdbVar.t;
        this.v = new bdb(vdbVar.u);
    }

    @Override // defpackage.s2
    public final Set a() {
        return new fdb(this, (byte) 1);
    }

    @Override // defpackage.s2
    public final Set b() {
        return new aj8(this, (byte) 2);
    }

    @Override // defpackage.sdb
    public final tdb build() {
        vdb vdbVar = this.q;
        if (vdbVar != null) {
            return vdbVar;
        }
        vdb vdbVar2 = new vdb(this.t, this.u, this.v.build());
        this.q = vdbVar2;
        return vdbVar2;
    }

    @Override // defpackage.s2
    public final int c() {
        return this.v.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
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

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.v.containsKey(obj);
    }

    @Override // defpackage.s2
    public final Collection d() {
        return new u02(this, (byte) 3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        bdb bdbVar = this.v;
        Map map = (Map) obj;
        if (bdbVar.size() != map.size()) {
            return false;
        }
        if (map instanceof vdb) {
            return bdbVar.u.g(((vdb) obj).u.q, new adb((byte) 2));
        }
        if (map instanceof wdb) {
            return bdbVar.u.g(((wdb) obj).v.u, new adb((byte) 3));
        }
        if (map instanceof wcb) {
            return bdbVar.u.g(((wcb) obj).q, new adb((byte) 4));
        }
        return map instanceof bdb ? bdbVar.u.g(((bdb) obj).u, new adb((byte) 5)) : super.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        bw7 bw7Var = (bw7) this.v.get(obj);
        if (bw7Var != null) {
            return bw7Var.a;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        bdb bdbVar = this.v;
        bw7 bw7Var = (bw7) bdbVar.get(obj);
        if (bw7Var != null) {
            Object obj3 = bw7Var.a;
            if (obj3 == obj2) {
                return obj2;
            }
            this.q = null;
            bdbVar.put(obj, new bw7(obj2, bw7Var.b, bw7Var.c));
            return obj3;
        }
        this.q = null;
        if (isEmpty()) {
            this.t = obj;
            this.u = obj;
            bdbVar.put(obj, new bw7(obj2));
            return null;
        }
        Object obj4 = this.u;
        Object obj5 = bdbVar.get(obj4);
        obj5.getClass();
        bw7 bw7Var2 = (bw7) obj5;
        bdbVar.put(obj4, new bw7(bw7Var2.a, bw7Var2.b, obj));
        bdbVar.put(obj, new bw7(obj2, obj4));
        this.u = obj;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        bdb bdbVar = this.v;
        bw7 bw7Var = (bw7) bdbVar.remove(obj);
        if (bw7Var == null) {
            return null;
        }
        Object obj2 = bw7Var.c;
        Object obj3 = bw7Var.b;
        this.q = null;
        akd akdVar = akd.D;
        if (obj3 != akdVar) {
            Object obj4 = bdbVar.get(obj3);
            obj4.getClass();
            bw7 bw7Var2 = (bw7) obj4;
            bdbVar.put(obj3, new bw7(bw7Var2.a, bw7Var2.b, obj2));
        } else {
            this.t = obj2;
        }
        if (obj2 != akdVar) {
            Object obj5 = bdbVar.get(obj2);
            obj5.getClass();
            bw7 bw7Var3 = (bw7) obj5;
            bdbVar.put(obj2, new bw7(bw7Var3.a, obj3, bw7Var3.c));
        } else {
            this.u = obj3;
        }
        return bw7Var.a;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        bw7 bw7Var = (bw7) this.v.get(obj);
        if (bw7Var == null || !e77.i(bw7Var.a, obj2)) {
            return false;
        }
        remove(obj);
        return true;
    }
}
