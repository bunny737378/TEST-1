package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class tv2 {
    public final Object a;
    public final ay1 b;
    public final vt5 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ tv2(Object obj, ay1 ay1Var, vt5 vt5Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : ay1Var, (i & 4) != 0 ? null : vt5Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    public static tv2 a(tv2 tv2Var, ay1 ay1Var, CancellationException cancellationException, int i) {
        Object obj = tv2Var.a;
        if ((i & 2) != 0) {
            ay1Var = tv2Var.b;
        }
        ay1 ay1Var2 = ay1Var;
        vt5 vt5Var = tv2Var.c;
        Object obj2 = tv2Var.d;
        Throwable th = cancellationException;
        if ((i & 16) != 0) {
            th = tv2Var.e;
        }
        return new tv2(obj, ay1Var2, vt5Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tv2)) {
            return false;
        }
        tv2 tv2Var = (tv2) obj;
        return e77.i(this.a, tv2Var.a) && e77.i(this.b, tv2Var.b) && e77.i(this.c, tv2Var.c) && e77.i(this.d, tv2Var.d) && e77.i(this.e, tv2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ay1 ay1Var = this.b;
        int iHashCode2 = (iHashCode + (ay1Var == null ? 0 : ay1Var.hashCode())) * 31;
        vt5 vt5Var = this.c;
        int iHashCode3 = (iHashCode2 + (vt5Var == null ? 0 : vt5Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public tv2(Object obj, ay1 ay1Var, vt5 vt5Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = ay1Var;
        this.c = vt5Var;
        this.d = obj2;
        this.e = th;
    }
}
