package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class t5e {
    public static final q5e a = new q5e(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() << 1) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(q5e q5eVar) {
        q5eVar.getClass();
        if (q5eVar.f != null || q5eVar.g != null) {
            ds.i("Failed requirement.");
            return;
        }
        if (q5eVar.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        q5e q5eVar2 = a;
        q5e q5eVar3 = (q5e) atomicReference.getAndSet(q5eVar2);
        if (q5eVar3 == q5eVar2) {
            return;
        }
        int i = q5eVar3 != null ? q5eVar3.c : 0;
        if (i >= 65536) {
            atomicReference.set(q5eVar3);
            return;
        }
        q5eVar.f = q5eVar3;
        q5eVar.b = 0;
        q5eVar.c = i + 8192;
        atomicReference.set(q5eVar);
    }

    public static final q5e b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        q5e q5eVar = a;
        q5e q5eVar2 = (q5e) atomicReference.getAndSet(q5eVar);
        if (q5eVar2 == q5eVar) {
            return new q5e();
        }
        if (q5eVar2 == null) {
            atomicReference.set(null);
            return new q5e();
        }
        atomicReference.set(q5eVar2.f);
        q5eVar2.f = null;
        q5eVar2.c = 0;
        return q5eVar2;
    }
}
