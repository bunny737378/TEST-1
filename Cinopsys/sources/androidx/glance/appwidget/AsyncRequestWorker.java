package androidx.glance.appwidget;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.ac3;
import defpackage.ay3;
import defpackage.bv3;
import defpackage.cr;
import defpackage.e76;
import defpackage.ej7;
import defpackage.ja3;
import defpackage.ji8;
import defpackage.ln3;
import defpackage.xc4;

/* JADX INFO: loaded from: classes2.dex */
public final class AsyncRequestWorker extends CoroutineWorker {
    public final e76 g;
    public final ej7 h;

    public AsyncRequestWorker(Context context, WorkerParameters workerParameters) {
        byte[] bArr;
        super(context, workerParameters);
        ay3 ay3Var = xc4.a;
        this.g = ji8.a;
        ln3 ln3Var = workerParameters.b;
        ln3Var.getClass();
        Object obj = ln3Var.a.get("request");
        if (obj instanceof Object[]) {
            try {
                int length = ((Object[]) obj).length;
                bArr = new byte[length];
                for (int i = 0; i < length; i++) {
                    Object obj2 = ((Object[]) obj)[i];
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");
                    }
                    bArr[i] = ((Byte) obj2).byteValue();
                }
            } catch (ClassCastException unused) {
                bArr = null;
            }
        } else {
            bArr = null;
        }
        this.h = ej7.y(bArr);
    }

    @Override // androidx.work.CoroutineWorker
    public final Object c(ja3 ja3Var) {
        return bv3.q(ja3Var, new cr(this, null, (byte) 3));
    }

    @Override // androidx.work.CoroutineWorker
    public final ac3 d() {
        return this.g;
    }
}
