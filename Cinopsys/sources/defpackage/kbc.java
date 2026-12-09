package defpackage;

import android.renderscript.ScriptIntrinsicBlur;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public final class kbc extends ojg implements ut5 {
    public final /* synthetic */ byte w = 1;
    public /* synthetic */ float x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kbc(a6d a6dVar, float f, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = a6dVar;
        this.x = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((kbc) v((ja3) obj2, Float.valueOf(((Number) obj).floatValue()))).x(woiVar);
            default:
                ((kbc) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                kbc kbcVar = new kbc((l1d) obj2, ja3Var);
                kbcVar.x = ((Number) obj).floatValue();
                return kbcVar;
            default:
                return new kbc((a6d) obj2, this.x, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                float f = this.x;
                d26.N(obj);
                return Boolean.valueOf(!(f == ((l1d) this.y).q));
            default:
                d26.N(obj);
                a6d a6dVar = (a6d) this.y;
                float f2 = this.x;
                ReentrantLock reentrantLock = a6dVar.b;
                reentrantLock.lock();
                try {
                    if (Math.abs(f2) > Float.MAX_VALUE || f2 <= 0.0f || f2 > 25.0f) {
                        throw new IllegalArgumentException("blurRadius needs to be finite, > 0, and <= 25");
                    }
                    if (!a6dVar.h) {
                        ScriptIntrinsicBlur scriptIntrinsicBlur = a6dVar.c;
                        if (f2 > 25.0f) {
                            f2 = 25.0f;
                        }
                        scriptIntrinsicBlur.setRadius(f2);
                        a6dVar.c.forEach(a6dVar.e);
                        if (!a6dVar.h) {
                            a6dVar.e.copyTo(a6dVar.f);
                        }
                    }
                    reentrantLock.unlock();
                    return woi.a;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kbc(l1d l1dVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = l1dVar;
    }
}
