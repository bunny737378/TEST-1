package defpackage;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class xcb extends l2 implements udb {
    public static final xcb u = new xcb(fii.e, 0);
    public final fii q;
    public final int t;

    public xcb(fii fiiVar, int i) {
        this.q = fiiVar;
        this.t = i;
    }

    @Override // defpackage.l2
    public final Set a() {
        return new ldb(this);
    }

    @Override // defpackage.l2
    public final Set b() {
        return new odb(this);
    }

    @Override // defpackage.l2
    public final int c() {
        return this.t;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.q.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // defpackage.l2
    public final Collection d() {
        return new nl8(this, (byte) 1);
    }

    @Override // defpackage.udb
    public cdb f() {
        return new cdb(this);
    }

    public final xcb g(Object obj, dw7 dw7Var) {
        b13 b13VarU = this.q.u(obj != null ? obj.hashCode() : 0, 0, obj, dw7Var);
        return b13VarU == null ? this : new xcb((fii) b13VarU.b, this.t + (b13VarU.a ? 1 : 0));
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.q.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
