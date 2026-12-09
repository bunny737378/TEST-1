package defpackage;

import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class bh8 extends hyg {
    public final zd4 e;
    public final yd4 f;
    public final AtomicReference g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh8(oyg oygVar, zd4 zd4Var, yd4 yd4Var) {
        super(yd4Var.a.concat(" dns"), false);
        oygVar.getClass();
        this.e = zd4Var;
        this.f = yd4Var;
        this.g = new AtomicReference(yg8.a);
    }

    @Override // defpackage.hyg
    public final long a() {
        Object obj;
        Object obj2;
        xg8 xg8Var = xg8.a;
        AtomicReference atomicReference = this.g;
        try {
            this.e.a(this.f.a);
            do {
                obj2 = atomicReference.get();
                ah8 ah8Var = (ah8) obj2;
                ah8Var.getClass();
                if (!(ah8Var instanceof zg8)) {
                    break;
                }
            } while (!vck.f(atomicReference, obj2, xg8Var));
            return -1L;
        } catch (UnknownHostException unused) {
            do {
                obj = atomicReference.get();
                ah8 ah8Var2 = (ah8) obj;
                ah8Var2.getClass();
                if (!(ah8Var2 instanceof zg8)) {
                    return -1L;
                }
            } while (!vck.f(atomicReference, obj, xg8Var));
            return -1L;
        }
    }
}
