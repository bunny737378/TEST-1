package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class n5g extends r3 implements rg5, gu5, l5g, c4a {
    public static final /* synthetic */ long x = gf0.a.objectFieldOffset(n5g.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int w;

    public n5g(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d2 A[Catch: all -> 0x00e5, TryCatch #0 {all -> 0x00e5, blocks: (B:14:0x0032, B:26:0x006a, B:28:0x0074, B:30:0x007a, B:31:0x007e, B:33:0x0081, B:42:0x00a1, B:44:0x00b0, B:45:0x00cc, B:47:0x00d2, B:49:0x00d8, B:50:0x00db, B:35:0x0087, B:39:0x008e, B:19:0x0044, B:22:0x004c, B:25:0x005a), top: B:58:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[LOOP:0: B:45:0x00cc->B:63:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00ae -> B:26:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rg5
    public final java.lang.Object a(defpackage.sg5 r14, defpackage.ja3 r15) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n5g.a(sg5, ja3):java.lang.Object");
    }

    @Override // defpackage.gu5
    public final rg5 b(yb3 yb3Var, int i, hp1 hp1Var) {
        return (((i < 0 || i >= 2) && i != -2) || hp1Var != hp1.t) ? soe.b(this, yb3Var, i, hp1Var) : this;
    }

    @Override // defpackage.r3
    public final s3 e() {
        return new p5g();
    }

    @Override // defpackage.r3
    public final s3[] f() {
        return new p5g[2];
    }

    @Override // defpackage.l5g
    public final Object getValue() {
        Object objectVolatile = gf0.a.getObjectVolatile(this, x);
        if (objectVolatile == aka.a) {
            return null;
        }
        return objectVolatile;
    }

    public final boolean i(Object obj, Object obj2) {
        mu5 mu5Var = aka.a;
        if (obj == null) {
            obj = mu5Var;
        }
        if (obj2 == null) {
            obj2 = mu5Var;
        }
        return n(obj, obj2);
    }

    public final void j(Object obj) {
        if (obj == null) {
            obj = aka.a;
        }
        n(null, obj);
    }

    @Override // defpackage.c4a
    public final void k() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.c4a
    public final boolean l(Object obj) {
        j(obj);
        return true;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        j(obj);
        return woi.a;
    }

    public final boolean n(Object obj, Object obj2) {
        int i;
        s3[] s3VarArr;
        mu5 mu5Var;
        synchronized (this) {
            Unsafe unsafe = gf0.a;
            long j = x;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !e77.i(objectVolatile, obj)) {
                return false;
            }
            if (!e77.i(objectVolatile, obj2)) {
                unsafe.putObjectVolatile(this, j, obj2);
                int i2 = this.w;
                if ((i2 & 1) == 0) {
                    int i3 = i2 + 1;
                    this.w = i3;
                    s3[] s3VarArr2 = this.q;
                    while (true) {
                        p5g[] p5gVarArr = (p5g[]) s3VarArr2;
                        if (p5gVarArr != null) {
                            for (p5g p5gVar : p5gVarArr) {
                                if (p5gVar != null) {
                                    AtomicReference atomicReference = p5gVar.a;
                                    while (true) {
                                        Object obj3 = atomicReference.get();
                                        if (obj3 == null || obj3 == (mu5Var = o5g.b)) {
                                            break;
                                        }
                                        mu5 mu5Var2 = o5g.a;
                                        if (obj3 != mu5Var2) {
                                            do {
                                                if (atomicReference.compareAndSet(obj3, mu5Var2)) {
                                                    ((fy1) obj3).f(woi.a);
                                                    break;
                                                }
                                            } while (atomicReference.get() == obj3);
                                        } else {
                                            do {
                                                if (atomicReference.compareAndSet(obj3, mu5Var)) {
                                                    break;
                                                }
                                            } while (atomicReference.get() == obj3);
                                        }
                                    }
                                }
                            }
                        }
                        synchronized (this) {
                            i = this.w;
                            if (i == i3) {
                                this.w = i3 + 1;
                                return true;
                            }
                            s3VarArr = this.q;
                        }
                        s3VarArr2 = s3VarArr;
                        i3 = i;
                    }
                } else {
                    this.w = i2 + 2;
                }
            }
            return true;
        }
    }
}
