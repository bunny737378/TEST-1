package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class xqe {
    public final Set a;
    public final et5 b;
    public final gt5 c;
    public final boolean d;
    public final jr e;
    public id5 f;
    public id5 g;

    public xqe(Set set, et5 et5Var, yqe yqeVar, gt5 gt5Var, boolean z) {
        this.a = set;
        this.b = et5Var;
        this.c = gt5Var;
        this.d = z;
        if (!set.contains(yqe.t)) {
            ds.i("Expanded must be one of the enabled values.");
            throw null;
        }
        if (!set.contains(yqeVar)) {
            ds.i("The initial value must be one of the enabled values.");
            throw null;
        }
        int i = uqe.a;
        this.e = new jr(yqeVar, gt5Var);
        this.f = ayc.d0();
        this.g = ayc.d0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(qm1 qm1Var, float f, la3 la3Var) {
        vqe vqeVar;
        l1d l1dVar;
        if (la3Var instanceof vqe) {
            vqeVar = (vqe) la3Var;
            int i = vqeVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                vqeVar.y = i - Integer.MIN_VALUE;
            } else {
                vqeVar = new vqe(this, la3Var);
            }
        } else {
            vqeVar = new vqe(this, la3Var);
        }
        Object obj = vqeVar.w;
        int i2 = vqeVar.y;
        if (i2 == 0) {
            d26.N(obj);
            l1d l1dVar2 = new l1d();
            wqe wqeVar = new wqe(l1dVar2, qm1Var, this, f, null);
            vqeVar.v = l1dVar2;
            vqeVar.y = 1;
            Object objB = jr.b(this.e, wqeVar, vqeVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
            l1dVar = l1dVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l1dVar = vqeVar.v;
            d26.N(obj);
        }
        return new Float(l1dVar.q);
    }

    public final Object b(yqe yqeVar, id5 id5Var, ojg ojgVar) {
        jr jrVar = this.e;
        Object objA = jrVar.a(yqeVar, k4a.q, new rq((byte) 0, null, jrVar, id5Var), ojgVar);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objA != jc3Var) {
            objA = woiVar;
        }
        return objA == jc3Var ? objA : woiVar;
    }

    public final Object c(ojg ojgVar) {
        Object objB;
        gt5 gt5Var = this.c;
        yqe yqeVar = yqe.t;
        return (((Boolean) gt5Var.j(yqeVar)).booleanValue() && (objB = b(yqeVar, this.f, ojgVar)) == jc3.q) ? objB : woi.a;
    }

    public final yqe d() {
        return (yqe) this.e.h.getValue();
    }

    public final boolean e() {
        return this.e.c().c(yqe.u);
    }

    public final Object f(ojg ojgVar) {
        Object objB;
        Set set = this.a;
        yqe yqeVar = yqe.q;
        if (set.contains(yqeVar)) {
            return (((Boolean) this.c.j(yqeVar)).booleanValue() && (objB = b(yqeVar, this.g, ojgVar)) == jc3.q) ? objB : woi.a;
        }
        ds.r("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        return null;
    }

    public final boolean g() {
        return this.e.g.getValue() != yqe.q;
    }

    public final Object h(ojg ojgVar) {
        Object objB;
        Set set = this.a;
        yqe yqeVar = yqe.u;
        if (set.contains(yqeVar)) {
            return (((Boolean) this.c.j(yqeVar)).booleanValue() && (objB = b(yqeVar, this.g, ojgVar)) == jc3.q) ? objB : woi.a;
        }
        ds.r("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        return null;
    }

    public final Object i(ojg ojgVar) {
        Object objB;
        yqe yqeVar = e() ? yqe.u : yqe.t;
        return (((Boolean) this.c.j(yqeVar)).booleanValue() && (objB = b(yqeVar, this.f, ojgVar)) == jc3.q) ? objB : woi.a;
    }
}
