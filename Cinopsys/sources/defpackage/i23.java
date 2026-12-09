package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class i23 {
    public final AtomicReference a;

    public i23() {
        wcb wcbVar = wcb.u;
        wcbVar.getClass();
        this.a = new AtomicReference(wcbVar);
    }

    public final void a() {
        wcb wcbVar = wcb.u;
        wcbVar.getClass();
        this.a.set(wcbVar);
    }

    public final boolean b(Object obj) {
        obj.getClass();
        return ((tdb) this.a.get()).containsKey(obj);
    }

    public final Object c(Object obj) {
        obj.getClass();
        return ((tdb) this.a.get()).get(obj);
    }

    public final Object d(Object obj) {
        AtomicReference atomicReference;
        tdb tdbVar;
        Object obj2;
        tdb tdbVarE;
        obj.getClass();
        do {
            atomicReference = this.a;
            tdbVar = (tdb) atomicReference.get();
            obj2 = tdbVar.get(obj);
            tdbVarE = tdbVar.e(obj);
            if (tdbVarE == tdbVar) {
                break;
            }
        } while (!ee6.w(atomicReference, tdbVar, tdbVarE));
        return obj2;
    }

    public final void e(Object obj, t4a t4aVar) {
        AtomicReference atomicReference;
        tdb tdbVar;
        tdb tdbVarE;
        obj.getClass();
        t4aVar.getClass();
        do {
            atomicReference = this.a;
            tdbVar = (tdb) atomicReference.get();
            tdbVarE = e77.i(tdbVar.get(obj), t4aVar) ? tdbVar.e(obj) : tdbVar;
            if (tdbVarE == tdbVar) {
                return;
            }
        } while (!ee6.w(atomicReference, tdbVar, tdbVarE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(ut5 ut5Var) {
        AtomicReference atomicReference;
        tdb tdbVar;
        tdb tdbVarBuild;
        do {
            atomicReference = this.a;
            tdbVar = (tdb) atomicReference.get();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((l2) tdbVar).a()) {
                if (((Boolean) ut5Var.p(entry.getKey(), entry.getValue())).booleanValue()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Set setKeySet = linkedHashMap.keySet();
            if (setKeySet.isEmpty()) {
                tdbVarBuild = tdbVar;
            } else {
                sdb sdbVarBuilder = tdbVar.builder();
                ((s2) sdbVarBuilder).b().removeAll(setKeySet);
                tdbVarBuild = sdbVarBuilder.build();
            }
            if (tdbVarBuild == tdbVar) {
                return;
            }
        } while (!fk2.B(atomicReference, tdbVar, tdbVarBuild));
    }

    public final void g(Object obj, Object obj2) {
        AtomicReference atomicReference;
        tdb tdbVar;
        tdb tdbVarI;
        obj.getClass();
        obj2.getClass();
        do {
            atomicReference = this.a;
            tdbVar = (tdb) atomicReference.get();
            tdbVarI = tdbVar.i(obj, obj2);
            if (tdbVarI == tdbVar) {
                return;
            }
        } while (!ee6.w(atomicReference, tdbVar, tdbVarI));
    }
}
