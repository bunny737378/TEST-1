package defpackage;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class y87 {
    public final WorkDatabase_Impl a;
    public final eji b;
    public final LinkedHashMap c;
    public final ReentrantLock d;
    public final my5 e;
    public final my5 f;
    public final Object g;

    public y87(WorkDatabase_Impl workDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.a = workDatabase_Impl;
        eji ejiVar = new eji(workDatabase_Impl, linkedHashMap, linkedHashMap2, strArr, workDatabase_Impl.k, new b0(1, this, y87.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, (byte) 7));
        this.b = ejiVar;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        this.e = new my5(this, (byte) 27);
        this.f = new my5(this, (byte) 28);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.g = new Object();
        ejiVar.k = new bf0(this, (byte) 26);
    }

    public final Object a(ojg ojgVar) {
        Object objJ;
        WorkDatabase_Impl workDatabase_Impl = this.a;
        return ((!workDatabase_Impl.j() || workDatabase_Impl.m()) && (objJ = this.b.j(ojgVar)) == jc3.q) ? objJ : woi.a;
    }
}
