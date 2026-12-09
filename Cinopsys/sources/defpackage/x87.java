package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class x87 {
    public final tgd a;
    public final dji b;
    public final AtomicInteger c;
    public final v87 d;
    public final v87 e;
    public final Object f;

    public x87(tgd tgdVar, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.a = tgdVar;
        dji djiVar = new dji(tgdVar, linkedHashMap, linkedHashMap2, strArr, tgdVar.i);
        this.b = djiVar;
        this.c = new AtomicInteger(0);
        this.d = new v87(this, (byte) 0);
        this.e = new v87(this, (byte) 1);
        this.f = new Object();
        djiVar.j = new v87(this, (byte) 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(bjd bjdVar, la3 la3Var) {
        w87 w87Var;
        if (la3Var instanceof w87) {
            w87Var = (w87) la3Var;
            int i = w87Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w87Var.x = i - Integer.MIN_VALUE;
            } else {
                w87Var = new w87(this, la3Var);
            }
        } else {
            w87Var = new w87(this, la3Var);
        }
        Object obj = w87Var.v;
        jc3 jc3Var = jc3.q;
        int i2 = w87Var.x;
        if (i2 == 0) {
            d26.N(obj);
            dji djiVar = this.b;
            w87Var.x = 1;
            if (djiVar.b(bjdVar, w87Var) == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        synchronized (this.f) {
        }
        return woi.a;
    }

    public final void b() {
        if (((AtomicBoolean) this.a.e.v).get()) {
            return;
        }
        dji djiVar = this.b;
        if (djiVar.i.compareAndSet(false, true)) {
            this.d.b();
            da3 da3Var = djiVar.a.a;
            ja3 ja3Var = null;
            if (da3Var != null) {
                i53.A(da3Var, new dc3("Room Invalidation Tracker Refresh"), null, new vt((byte) 26, ja3Var, (Object) djiVar, (Object) this.e), 2);
            } else {
                e77.X("coroutineScope");
                throw null;
            }
        }
    }

    public final Object c(ojg ojgVar) {
        ul8.W(this.a);
        Object objF = this.b.f(ojgVar);
        return objF == jc3.q ? objF : woi.a;
    }
}
