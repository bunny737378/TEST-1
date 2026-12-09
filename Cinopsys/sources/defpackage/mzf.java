package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class mzf implements w5g, Map, dd7 {
    public lzf q;
    public final yyf t;
    public final yyf u;
    public final yyf v;

    public mzf() {
        xcb xcbVar = xcb.u;
        syf syfVarH = xyf.h();
        lzf lzfVar = new lzf(syfVarH.g(), xcbVar);
        if (!(syfVarH instanceof u26)) {
            lzfVar.b = new lzf(1L, xcbVar);
        }
        this.q = lzfVar;
        this.t = new yyf(this, (byte) 0);
        this.u = new yyf(this, (byte) 1);
        this.v = new yyf(this, (byte) 2);
    }

    public static boolean a(lzf lzfVar, int i, udb udbVar) {
        boolean z;
        synchronized (ul8.d) {
            int i2 = lzfVar.d;
            if (i2 == i) {
                lzfVar.c = udbVar;
                z = true;
                lzfVar.d = i2 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.w5g
    public final y5g b() {
        return this.q;
    }

    public final lzf c() {
        return (lzf) xyf.s(this.q, this);
    }

    @Override // java.util.Map
    public final void clear() {
        syf syfVarH;
        udb udbVar = ((lzf) xyf.g(this.q, this)).c;
        xcb xcbVar = xcb.u;
        if (xcbVar != udbVar) {
            lzf lzfVar = this.q;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                lzf lzfVar2 = (lzf) xyf.w(lzfVar, this, syfVarH);
                synchronized (ul8.d) {
                    lzfVar2.c = xcbVar;
                    lzfVar2.d++;
                }
            }
            xyf.l(syfVarH, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return c().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return c().c.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.t;
    }

    @Override // defpackage.w5g
    public final void f(y5g y5gVar) {
        this.q = (lzf) y5gVar;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return c().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((l2) c().c).isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.u;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        udb udbVar;
        int i;
        Object objPut;
        syf syfVarH;
        boolean zA;
        do {
            synchronized (ul8.d) {
                lzf lzfVar = (lzf) xyf.g(this.q, this);
                udbVar = lzfVar.c;
                i = lzfVar.d;
            }
            udbVar.getClass();
            cdb cdbVarF = udbVar.f();
            objPut = cdbVarF.put(obj, obj2);
            udb udbVarG = cdbVarF.g();
            if (e77.i(udbVarG, udbVar)) {
                break;
            }
            lzf lzfVar2 = this.q;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zA = a((lzf) xyf.w(lzfVar2, this, syfVarH), i, udbVarG);
            }
            xyf.l(syfVarH, this);
        } while (!zA);
        return objPut;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        udb udbVar;
        int i;
        syf syfVarH;
        boolean zA;
        do {
            synchronized (ul8.d) {
                lzf lzfVar = (lzf) xyf.g(this.q, this);
                udbVar = lzfVar.c;
                i = lzfVar.d;
            }
            udbVar.getClass();
            cdb cdbVarF = udbVar.f();
            cdbVarF.putAll(map);
            udb udbVarG = cdbVarF.g();
            if (e77.i(udbVarG, udbVar)) {
                return;
            }
            lzf lzfVar2 = this.q;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zA = a((lzf) xyf.w(lzfVar2, this, syfVarH), i, udbVarG);
            }
            xyf.l(syfVarH, this);
        } while (!zA);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        udb udbVar;
        int i;
        V vRemove;
        syf syfVarH;
        boolean zA;
        do {
            synchronized (ul8.d) {
                lzf lzfVar = (lzf) xyf.g(this.q, this);
                udbVar = lzfVar.c;
                i = lzfVar.d;
            }
            udbVar.getClass();
            cdb cdbVarF = udbVar.f();
            vRemove = cdbVarF.remove(obj);
            udb udbVarG = cdbVarF.g();
            if (e77.i(udbVarG, udbVar)) {
                break;
            }
            lzf lzfVar2 = this.q;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zA = a((lzf) xyf.w(lzfVar2, this, syfVarH), i, udbVarG);
            }
            xyf.l(syfVarH, this);
        } while (!zA);
        return vRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return ((l2) c().c).c();
    }

    public final String toString() {
        return "SnapshotStateMap(value=" + ((lzf) xyf.g(this.q, this)).c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.v;
    }
}
