package defpackage;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class ck8 extends sj8 {
    public final ReferenceQueue y;

    public ck8(dk8 dk8Var, int i) {
        super(dk8Var, i);
        this.y = new ReferenceQueue();
    }

    @Override // defpackage.sj8
    public final void c() {
        while (this.y.poll() != null) {
        }
    }

    @Override // defpackage.sj8
    public final void d() {
        ReferenceQueue referenceQueue = this.y;
        int i = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            rj8 rj8Var = (rj8) objPoll;
            dk8 dk8Var = this.q;
            dk8Var.getClass();
            int iB = rj8Var.b();
            sj8 sj8VarB = dk8Var.b(iB);
            sj8VarB.lock();
            try {
                AtomicReferenceArray atomicReferenceArray = sj8VarB.w;
                int length = iB & (atomicReferenceArray.length() - 1);
                rj8 rj8Var2 = (rj8) atomicReferenceArray.get(length);
                for (rj8 rj8VarA = rj8Var2; rj8VarA != null; rj8VarA = rj8VarA.a()) {
                    if (rj8VarA == rj8Var) {
                        sj8VarB.u++;
                        rj8 rj8VarG = sj8VarB.g(rj8Var2, rj8VarA);
                        int i2 = sj8VarB.t - 1;
                        atomicReferenceArray.set(length, rj8VarG);
                        sj8VarB.t = i2;
                        break;
                    }
                }
                sj8VarB.unlock();
                i++;
            } catch (Throwable th) {
                sj8VarB.unlock();
                throw th;
            }
        } while (i != 16);
    }

    @Override // defpackage.sj8
    public final sj8 i() {
        return this;
    }
}
