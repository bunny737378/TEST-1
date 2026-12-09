package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ipi implements jd4 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ mpi b;
    public final /* synthetic */ kpi c;

    public ipi(boolean z, mpi mpiVar, kpi kpiVar) {
        this.a = z;
        this.b = mpiVar;
        this.c = kpiVar;
    }

    @Override // defpackage.jd4
    public final void a() {
        kpi kpiVar;
        Object value;
        m9 m9Var;
        if (this.a) {
            mpi mpiVar = this.b;
            AtomicReference atomicReference = mpiVar.e;
            loop0: while (true) {
                Object obj = atomicReference.get();
                kpiVar = this.c;
                ArrayList arrayListD1 = ql2.d1((List) obj, kpiVar);
                do {
                    if (atomicReference.compareAndSet(obj, arrayListD1)) {
                        break loop0;
                    }
                } while (atomicReference.get() == obj);
            }
            n5g n5gVar = mpiVar.c;
            do {
                value = n5gVar.getValue();
                m9Var = (m9) value;
                if (e77.i(m9Var != null ? m9Var.i : null, kpiVar)) {
                    m9Var = null;
                }
            } while (!n5gVar.i(value, m9Var));
        }
    }
}
