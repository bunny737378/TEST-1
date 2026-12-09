package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class ze5 {
    public final CountDownLatch a;
    public ge3 b = null;

    public ze5(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ze5)) {
            return false;
        }
        ze5 ze5Var = (ze5) obj;
        return this.a.equals(ze5Var.a) && e77.i(this.b, ze5Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ge3 ge3Var = this.b;
        return iHashCode + (ge3Var == null ? 0 : ge3Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
