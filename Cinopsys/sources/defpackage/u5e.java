package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public abstract class u5e {
    public static final p5e a = new p5e(new byte[0], 0, 0, null);
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final AtomicReferenceArray f;
    public static final AtomicReferenceArray g;

    static {
        int iIntValue;
        int i = 0;
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() << 1) - 1);
        b = iHighestOneBit;
        int i2 = iHighestOneBit / 2;
        int i3 = i2 >= 1 ? i2 : 1;
        c = i3;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", e77.i(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304");
        property.getClass();
        Integer numG0 = edg.G0(10, property);
        if (numG0 != null && (iIntValue = numG0.intValue()) >= 0) {
            i = iIntValue;
        }
        d = i;
        int i4 = i / i3;
        if (i4 < 8192) {
            i4 = 8192;
        }
        e = i4;
        f = new AtomicReferenceArray(iHighestOneBit);
        g = new AtomicReferenceArray(i3);
    }

    public static final void a(p5e p5eVar) {
        p5eVar.getClass();
        if (p5eVar.f != null || p5eVar.g != null) {
            ds.i("Failed requirement.");
            return;
        }
        q1d q1dVar = p5eVar.d;
        if (q1dVar != null && q1dVar.c()) {
            return;
        }
        int id = (int) (Thread.currentThread().getId() & (((long) b) - 1));
        p5eVar.b = 0;
        p5eVar.e = true;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = f;
            p5e p5eVar2 = (p5e) atomicReferenceArray.get(id);
            p5e p5eVar3 = a;
            if (p5eVar2 != p5eVar3) {
                int i = p5eVar2 != null ? p5eVar2.c : 0;
                if (i < 65536) {
                    p5eVar.f = p5eVar2;
                    p5eVar.c = i + 8192;
                    while (!atomicReferenceArray.compareAndSet(id, p5eVar2, p5eVar)) {
                        if (atomicReferenceArray.get(id) != p5eVar2) {
                        }
                    }
                    return;
                }
                if (d <= 0) {
                    return;
                }
                p5eVar.b = 0;
                p5eVar.e = true;
                int i2 = c;
                int id2 = (int) (Thread.currentThread().getId() & (((long) i2) - 1));
                int i3 = 0;
                while (true) {
                    AtomicReferenceArray atomicReferenceArray2 = g;
                    p5e p5eVar4 = (p5e) atomicReferenceArray2.get(id2);
                    if (p5eVar4 != p5eVar3) {
                        int i4 = (p5eVar4 != null ? p5eVar4.c : 0) + 8192;
                        if (i4 <= e) {
                            p5eVar.f = p5eVar4;
                            p5eVar.c = i4;
                            while (!atomicReferenceArray2.compareAndSet(id2, p5eVar4, p5eVar)) {
                                if (atomicReferenceArray2.get(id2) != p5eVar4) {
                                }
                            }
                            return;
                        }
                        if (i3 >= i2) {
                            return;
                        }
                        i3++;
                        id2 = (id2 + 1) & (i2 - 1);
                    }
                }
            }
        }
    }

    public static final p5e b() {
        AtomicReferenceArray atomicReferenceArray;
        p5e p5eVar;
        p5e p5eVar2;
        int id = (int) (Thread.currentThread().getId() & (((long) b) - 1));
        do {
            atomicReferenceArray = f;
            p5eVar = a;
            p5eVar2 = (p5e) atomicReferenceArray.getAndSet(id, p5eVar);
        } while (e77.i(p5eVar2, p5eVar));
        if (p5eVar2 != null) {
            atomicReferenceArray.set(id, p5eVar2.f);
            p5eVar2.f = null;
            p5eVar2.c = 0;
            return p5eVar2;
        }
        atomicReferenceArray.set(id, null);
        if (d <= 0) {
            return new p5e();
        }
        int i = c;
        int id2 = (int) (Thread.currentThread().getId() & (((long) i) - 1));
        int i2 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = g;
            p5e p5eVar3 = (p5e) atomicReferenceArray2.getAndSet(id2, p5eVar);
            if (!e77.i(p5eVar3, p5eVar)) {
                if (p5eVar3 != null) {
                    atomicReferenceArray2.set(id2, p5eVar3.f);
                    p5eVar3.f = null;
                    p5eVar3.c = 0;
                    return p5eVar3;
                }
                atomicReferenceArray2.set(id2, null);
                if (i2 >= i) {
                    return new p5e();
                }
                id2 = (id2 + 1) & (i - 1);
                i2++;
            }
        }
    }
}
