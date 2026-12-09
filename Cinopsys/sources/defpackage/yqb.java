package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class yqb extends al2 {
    public final xqb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yqb(id7 id7Var) {
        super(id7Var);
        id7Var.getClass();
        this.b = new xqb(id7Var.e());
    }

    @Override // defpackage.l0, defpackage.id7
    public final Object c(jv3 jv3Var) {
        jv3Var.getClass();
        return j(jv3Var);
    }

    @Override // defpackage.al2, defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        int i = i(obj);
        xqb xqbVar = this.b;
        i13 i13VarC = yp4Var.c(xqbVar);
        o(i13VarC, obj, i);
        i13VarC.a(xqbVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return this.b;
    }

    @Override // defpackage.l0
    public final Object f() {
        return n();
    }

    @Override // defpackage.l0
    public final int g(Object obj) {
        wqb wqbVar = (wqb) obj;
        wqbVar.getClass();
        return wqbVar.d();
    }

    @Override // defpackage.l0
    public final Iterator h(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // defpackage.l0
    public final Object l(Object obj) {
        wqb wqbVar = (wqb) obj;
        wqbVar.getClass();
        return wqbVar.a();
    }

    @Override // defpackage.al2
    public final void m(int i, Object obj, Object obj2) {
        ((wqb) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public wqb n() {
        return new xk1();
    }

    public void o(i13 i13Var, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        i13Var.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            i13Var.n(this.b, i2, zArr[i2]);
        }
    }
}
