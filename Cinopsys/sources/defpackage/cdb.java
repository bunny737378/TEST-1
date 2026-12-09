package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class cdb extends s2 implements Map, dd7 {
    public xcb q;
    public xw2 t = new xw2((byte) 19);
    public fii u;
    public Object v;
    public int w;
    public int x;

    public cdb(xcb xcbVar) {
        this.q = xcbVar;
        this.u = xcbVar.q;
        this.x = xcbVar.t;
    }

    @Override // defpackage.s2
    public final Set a() {
        return new gdb(this, (byte) 0);
    }

    @Override // defpackage.s2
    public final Set b() {
        return new gdb(this, (byte) 1);
    }

    @Override // defpackage.s2
    public final int c() {
        return this.x;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.u = fii.e;
        h(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.u.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.s2
    public final Collection d() {
        return new u02(this, (byte) 2);
    }

    /* JADX INFO: renamed from: f */
    public xcb g() {
        fii fiiVar = this.u;
        xcb xcbVar = this.q;
        if (fiiVar != xcbVar.q) {
            this.t = new xw2((byte) 19);
            xcbVar = new xcb(this.u, c());
        }
        this.q = xcbVar;
        return xcbVar;
    }

    public /* bridge */ udb g() {
        return g();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.u.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final void h(int i) {
        this.x = i;
        this.w++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.v = null;
        this.u = this.u.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        xcb xcbVarF = null;
        xcb xcbVar = map instanceof xcb ? (xcb) map : null;
        if (xcbVar == null) {
            cdb cdbVar = map instanceof cdb ? (cdb) map : null;
            if (cdbVar != null) {
                xcbVarF = cdbVar.g();
            }
        } else {
            xcbVarF = xcbVar;
        }
        if (xcbVarF == null) {
            super.putAll(map);
            return;
        }
        v04 v04Var = new v04();
        v04Var.a = 0;
        int i = this.x;
        fii fiiVar = this.u;
        fii fiiVar2 = xcbVarF.q;
        fiiVar2.getClass();
        this.u = fiiVar.m(fiiVar2, 0, v04Var, this);
        int i2 = (xcbVarF.t + i) - v04Var.a;
        if (i != i2) {
            h(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int iC = c();
        fii fiiVarO = this.u.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (fiiVarO == null) {
            fiiVarO = fii.e;
        }
        this.u = fiiVarO;
        return iC != c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.v = null;
        fii fiiVarN = this.u.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (fiiVarN == null) {
            fiiVarN = fii.e;
        }
        this.u = fiiVarN;
        return this.v;
    }
}
