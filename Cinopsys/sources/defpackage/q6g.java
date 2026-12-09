package defpackage;

import android.graphics.ImageDecoder;

/* JADX INFO: loaded from: classes.dex */
public final class q6g implements kv3 {
    public final ImageDecoder.Source a;
    public final AutoCloseable b;
    public final yra c;
    public final q8e d;

    public q6g(ImageDecoder.Source source, AutoCloseable autoCloseable, yra yraVar, q8e q8eVar) {
        this.a = source;
        this.b = autoCloseable;
        this.c = yraVar;
        this.d = q8eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.kv3
    public final Object a(ja3 ja3Var) {
        o6g o6gVar;
        q8e q8eVar;
        if (ja3Var instanceof o6g) {
            o6gVar = (o6g) ja3Var;
            int i = o6gVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                o6gVar.y = i - Integer.MIN_VALUE;
            } else {
                o6gVar = new o6g(this, (la3) ja3Var);
            }
        } else {
            o6gVar = new o6g(this, (la3) ja3Var);
        }
        Object obj = o6gVar.w;
        int i2 = o6gVar.y;
        if (i2 == 0) {
            d26.N(obj);
            q8e q8eVar2 = this.d;
            o6gVar.v = q8eVar2;
            o6gVar.y = 1;
            Object objA = q8eVar2.a(o6gVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
            q8eVar = q8eVar2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q8eVar = o6gVar.v;
            d26.N(obj);
        }
        try {
            AutoCloseable autoCloseable = this.b;
            try {
                j1d j1dVar = new j1d();
                gv3 gv3Var = new gv3(new ti1(ImageDecoder.decodeBitmap(this.a, new p6g(this, j1dVar))), j1dVar.q);
                bv3.l(autoCloseable, null);
                q8eVar.d();
                return gv3Var;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    bv3.l(autoCloseable, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            q8eVar.d();
            throw th3;
        }
    }
}
