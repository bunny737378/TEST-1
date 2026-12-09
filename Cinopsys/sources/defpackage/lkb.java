package defpackage;

import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: classes.dex */
public final class lkb extends x2 {
    @Override // defpackage.eqc
    public final int d(int i) {
        return ThreadLocalRandom.current().nextInt(0, i);
    }

    @Override // defpackage.eqc
    public final long f(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }

    @Override // defpackage.eqc
    public final long g() {
        return ThreadLocalRandom.current().nextLong(1000L);
    }
}
