package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class zfe {
    public final sah a;
    public final eo3 b;
    public final AtomicReference c;

    public zfe(yb3 yb3Var, sah sahVar, eo3 eo3Var) {
        yb3Var.getClass();
        sahVar.getClass();
        eo3Var.getClass();
        this.a = sahVar;
        this.b = eo3Var;
        this.c = new AtomicReference();
        i53.A(bv3.a(yb3Var), null, null, new xfe(this, null, (byte) 0), 3);
    }

    public final eae a() throws Throwable {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object objB0 = bf3.b0(ip4.q, new xfe(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, objB0) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (eae) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l == null || num == null) {
            return true;
        }
        this.a.getClass();
        return sah.a().c - l.longValue() >= ((long) num.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(eae eaeVar, la3 la3Var) {
        yfe yfeVar;
        if (la3Var instanceof yfe) {
            yfeVar = (yfe) la3Var;
            int i = yfeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                yfeVar.x = i - Integer.MIN_VALUE;
            } else {
                yfeVar = new yfe(this, la3Var);
            }
        } else {
            yfeVar = new yfe(this, la3Var);
        }
        Object obj = yfeVar.v;
        int i2 = yfeVar.x;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(obj);
                eo3 eo3Var = this.b;
                tf1 tf1Var = new tf1(eaeVar, ja3Var, (byte) 15);
                yfeVar.x = 1;
                Object objC = eo3Var.c(yfeVar, tf1Var);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        } catch (IOException e) {
            Log.w("FirebaseSessions", "Failed to update config values: " + e);
        }
        return woi.a;
    }
}
