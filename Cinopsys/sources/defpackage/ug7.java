package defpackage;

import android.media.ImageReader;

/* JADX INFO: loaded from: classes3.dex */
public final class ug7 implements ImageReader.OnImageAvailableListener {
    public final /* synthetic */ fy1 a;

    public ug7(fy1 fy1Var) {
        this.a = fy1Var;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        this.a.f(imageReader.acquireLatestImage());
    }
}
