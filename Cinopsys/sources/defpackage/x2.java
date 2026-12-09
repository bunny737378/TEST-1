package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: classes.dex */
public abstract class x2 extends eqc {
    @Override // defpackage.eqc
    public final int a(int i) {
        return fcb.S(h().nextInt(), i);
    }

    @Override // defpackage.eqc
    public final int b() {
        return h().nextInt();
    }

    @Override // defpackage.eqc
    public final int c(int i) {
        return h().nextInt(i);
    }

    @Override // defpackage.eqc
    public final long e() {
        return h().nextLong();
    }

    public Random h() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        threadLocalRandomCurrent.getClass();
        return threadLocalRandomCurrent;
    }
}
