package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class s0i extends ojg implements ut5 {
    public final /* synthetic */ wci A;
    public AtomicInteger w;
    public int x;
    public byte y;
    public final /* synthetic */ f1i z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0i(f1i f1iVar, wci wciVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = f1iVar;
        this.A = wciVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((s0i) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new s0i(this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0093  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objM0;
        int size;
        AtomicInteger atomicInteger;
        ya8 ya8Var;
        AtomicInteger atomicInteger2;
        byte b = this.y;
        f1i f1iVar = this.z;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            ob8 ob8Var = f1iVar.g;
            this.y = (byte) 1;
            objM0 = leg.M0(this, new vi(ob8Var, ja3Var, (byte) 12), ob8Var.a, true, false);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
            objM0 = obj;
        } else {
            if (b == 2) {
                int i = this.x;
                AtomicInteger atomicInteger3 = this.w;
                d26.N(obj);
                size = i;
                atomicInteger = atomicInteger3;
                if (atomicInteger.get() > 0) {
                    ya8Var = f1iVar.f;
                    this.w = atomicInteger;
                    this.x = size;
                    this.y = (byte) 3;
                    if (ya8Var.g(this) != jc3Var) {
                        atomicInteger2 = atomicInteger;
                    }
                    return jc3Var;
                }
                ef8 ef8Var = f1iVar.p;
                atomicInteger.get();
                return new Integer(atomicInteger.get());
            }
            if (b != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            atomicInteger2 = this.w;
            d26.N(obj);
        }
        atomicInteger = atomicInteger2;
        ef8 ef8Var2 = f1iVar.p;
        atomicInteger.get();
        return new Integer(atomicInteger.get());
        List list = (List) objM0;
        if (list.isEmpty()) {
            ef8 ef8Var3 = f1iVar.p;
            return new Integer(0);
        }
        ef8 ef8Var4 = f1iVar.p;
        list.size();
        size = list.size();
        AtomicInteger atomicInteger4 = new AtomicInteger(0);
        atomicInteger = new AtomicInteger(0);
        int i2 = r8e.a;
        q8e q8eVar = new q8e(4);
        j45 j45Var = new j45(list, this.A, atomicInteger4, size, this.z, q8eVar, atomicInteger, (ja3) null);
        this.w = atomicInteger;
        this.x = size;
        this.y = (byte) 2;
        if (bv3.q(this, j45Var) != jc3Var) {
            if (atomicInteger.get() > 0) {
                ya8Var = f1iVar.f;
                this.w = atomicInteger;
                this.x = size;
                this.y = (byte) 3;
                if (ya8Var.g(this) != jc3Var) {
                    atomicInteger2 = atomicInteger;
                    atomicInteger = atomicInteger2;
                }
            }
            ef8 ef8Var5 = f1iVar.p;
            atomicInteger.get();
            return new Integer(atomicInteger.get());
        }
        return jc3Var;
    }
}
