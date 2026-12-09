package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class g23 {
    public static final mu5 a = new mu5("CLOSED", (byte) 2);

    public static final Object a(r5e r5eVar, long j, ut5 ut5Var) {
        Unsafe unsafe;
        long j2;
        while (true) {
            r5e r5eVar2 = r5eVar;
            while (true) {
                if (r5eVar2.v >= j && !r5eVar2.d()) {
                    return r5eVar2;
                }
                Object objectVolatile = gf0.a.getObjectVolatile(r5eVar2, h23.t);
                mu5 mu5Var = a;
                if (objectVolatile == mu5Var) {
                    return mu5Var;
                }
                r5eVar = (r5e) ((h23) objectVolatile);
                if (r5eVar == null) {
                    r5e r5eVar3 = (r5e) ut5Var.p(Long.valueOf(r5eVar2.v + 1), r5eVar2);
                    do {
                        unsafe = gf0.a;
                        j2 = h23.t;
                        if (unsafe.compareAndSwapObject(r5eVar2, j2, (Object) null, r5eVar3)) {
                            if (r5eVar2.d()) {
                                r5eVar2.e();
                            }
                            r5eVar2 = r5eVar3;
                            break;
                        }
                    } while (unsafe.getObjectVolatile(r5eVar2, j2) == null);
                }
            }
        }
    }
}
