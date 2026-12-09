package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class vdb extends l2 implements tdb {
    public static final vdb v;
    public final Object q;
    public final Object t;
    public final wcb u;

    static {
        akd akdVar = akd.D;
        wcb wcbVar = wcb.u;
        wcbVar.getClass();
        v = new vdb(akdVar, akdVar, wcbVar);
    }

    public vdb(Object obj, Object obj2, wcb wcbVar) {
        this.q = obj;
        this.t = obj2;
        this.u = wcbVar;
    }

    @Override // defpackage.l2
    public final Set a() {
        return new zdb(this);
    }

    @Override // defpackage.l2
    public final Set b() {
        return new kdb(this, (byte) 2);
    }

    @Override // defpackage.tdb
    public final sdb builder() {
        return new wdb(this);
    }

    @Override // defpackage.l2
    public final int c() {
        return this.u.c();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.u.containsKey(obj);
    }

    @Override // defpackage.l2
    public final Collection d() {
        return new qdb(this, (byte) 1);
    }

    @Override // defpackage.tdb
    public final tdb e(Object obj) {
        wcb wcbVar = this.u;
        bw7 bw7Var = (bw7) wcbVar.get(obj);
        if (bw7Var == null) {
            return this;
        }
        Object obj2 = bw7Var.b;
        Object obj3 = bw7Var.c;
        wcb wcbVarG = wcbVar.g(obj);
        akd akdVar = akd.D;
        if (obj2 != akdVar) {
            Object obj4 = wcbVarG.get(obj2);
            obj4.getClass();
            bw7 bw7Var2 = (bw7) obj4;
            wcbVarG = wcbVarG.f(obj2, new bw7(bw7Var2.a, bw7Var2.b, obj3));
        }
        if (obj3 != akdVar) {
            Object obj5 = wcbVarG.get(obj3);
            obj5.getClass();
            bw7 bw7Var3 = (bw7) obj5;
            wcbVarG = wcbVarG.f(obj3, new bw7(bw7Var3.a, obj2, bw7Var3.c));
        }
        Object obj6 = obj2 != akdVar ? this.q : obj3;
        if (obj3 != akdVar) {
            obj2 = this.t;
        }
        return new vdb(obj6, obj2, wcbVarG);
    }

    @Override // defpackage.l2, java.util.Map
    public final boolean equals(Object obj) {
        wcb wcbVar = this.u;
        eii eiiVar = wcbVar.q;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (wcbVar.c() != map.size()) {
            return false;
        }
        if (map instanceof vdb) {
            return eiiVar.g(((vdb) obj).u.q, new hl7((byte) 3));
        }
        if (map instanceof wdb) {
            return eiiVar.g(((wdb) obj).v.u, new hl7((byte) 4));
        }
        if (map instanceof wcb) {
            return eiiVar.g(((wcb) obj).q, new hl7((byte) 5));
        }
        return map instanceof bdb ? eiiVar.g(((bdb) obj).u, new hl7((byte) 6)) : super.equals(obj);
    }

    public final tdb f(Map map) {
        map.getClass();
        if (map.isEmpty()) {
            return this;
        }
        wdb wdbVar = new wdb(this);
        wdbVar.putAll(map);
        return wdbVar.build();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        bw7 bw7Var = (bw7) this.u.get(obj);
        if (bw7Var != null) {
            return bw7Var.a;
        }
        return null;
    }

    @Override // defpackage.tdb
    public final tdb i(Object obj, Object obj2) {
        boolean zIsEmpty = isEmpty();
        wcb wcbVar = this.u;
        if (zIsEmpty) {
            return new vdb(obj, obj, wcbVar.f(obj, new bw7(obj2)));
        }
        bw7 bw7Var = (bw7) wcbVar.get(obj);
        Object obj3 = this.t;
        Object obj4 = this.q;
        if (bw7Var != null) {
            return bw7Var.a == obj2 ? this : new vdb(obj4, obj3, wcbVar.f(obj, new bw7(obj2, bw7Var.b, bw7Var.c)));
        }
        Object obj5 = wcbVar.get(obj3);
        obj5.getClass();
        bw7 bw7Var2 = (bw7) obj5;
        return new vdb(obj4, obj, wcbVar.f(obj3, new bw7(bw7Var2.a, bw7Var2.b, obj)).f(obj, new bw7(obj2, obj3)));
    }

    @Override // defpackage.tdb
    public final tdb k(tdb tdbVar) {
        tdbVar.getClass();
        return f(tdbVar);
    }
}
