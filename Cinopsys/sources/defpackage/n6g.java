package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;

/* JADX INFO: loaded from: classes.dex */
public final class n6g implements iv3 {
    public final q8e a;

    public n6g(q8e q8eVar) {
        this.a = q8eVar;
    }

    @Override // defpackage.iv3
    public final kv3 a(o1g o1gVar, yra yraVar) {
        ImageDecoder.Source sourceP;
        Bitmap.Config configB = ov6.b(yraVar);
        if ((configB == Bitmap.Config.ARGB_8888 || configB == Bitmap.Config.HARDWARE) && (sourceP = es.p(o1gVar.a, yraVar, false)) != null) {
            return new q6g(sourceP, o1gVar.a, yraVar, this.a);
        }
        return null;
    }
}
