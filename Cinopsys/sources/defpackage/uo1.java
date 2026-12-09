package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class uo1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ uo1(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        long j;
        switch (this.q) {
            case 0:
                ((hy1) this.t).cancel();
                return woi.a;
            case 1:
                i30 i30Var = (i30) obj;
                float f = i30Var.b;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = i30Var.c;
                if (f2 < -0.5f) {
                    f2 = -0.5f;
                }
                if (f2 > 0.5f) {
                    f2 = 0.5f;
                }
                float f3 = i30Var.d;
                float f4 = f3 >= -0.5f ? f3 : -0.5f;
                float f5 = f4 <= 0.5f ? f4 : 0.5f;
                float f6 = i30Var.a;
                float f7 = f6 >= 0.0f ? f6 : 0.0f;
                return new wl2(wl2.b(rn3.e(f, f2, f5, f7 <= 1.0f ? f7 : 1.0f, in2.x), (en2) this.t));
            case 2:
                wyf wyfVar = (wyf) obj;
                synchronized (xyf.d) {
                    j = xyf.f;
                    xyf.f = 1 + j;
                }
                return new nyc(j, wyfVar, (gt5) this.t);
            case 3:
                ((uyc) this.t).c();
                return woi.a;
            case 4:
                rp1 rp1Var = ((mrb) this.t).e;
                woi woiVar = woi.a;
                rp1Var.j(woiVar);
                return woiVar;
            case 5:
                fy1 fy1Var = (fy1) this.t;
                woi woiVar2 = woi.a;
                fy1Var.f(woiVar2);
                return woiVar2;
            case 6:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                qt.t(ph4Var, (j56) this.t);
                return woi.a;
            case 7:
                pb7 pb7Var = (pb7) obj;
                pb7Var.getClass();
                try {
                    hb7 hb7Var = hc7.a;
                    hb7Var.getClass();
                    return hb7Var.a(tmi.Companion.serializer(), pb7Var);
                } catch (o9e e) {
                    Log.e("[Purchases] - ERROR", "Failed to decode merged remote config blobs from topic '" + ((l4d) this.t).a() + "' as JSON.", e);
                    return null;
                }
            case 8:
                ((md4) this.t).a();
                return woi.a;
            default:
                Throwable th = (Throwable) obj;
                if (th != null) {
                    CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException(th.getMessage());
                    }
                    ((w97) this.t).H(cancellationException);
                }
                return woi.a;
        }
    }
}
