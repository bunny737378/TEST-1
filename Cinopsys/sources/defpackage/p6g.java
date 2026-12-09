package defpackage;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final class p6g implements ImageDecoder$OnHeaderDecodedListener {
    public final /* synthetic */ q6g a;
    public final /* synthetic */ j1d b;

    public p6g(q6g q6gVar, j1d j1dVar) {
        this.a = q6gVar;
        this.b = j1dVar;
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        Size size = imageInfo.getSize();
        int width = size.getWidth();
        int height = size.getHeight();
        final q6g q6gVar = this.a;
        yra yraVar = q6gVar.c;
        wsf wsfVar = yraVar.b;
        vnd vndVar = yraVar.c;
        w25 w25Var = mv6.b;
        long jI = qt.i(width, height, wsfVar, vndVar, (wsf) leg.q0(yraVar, w25Var));
        int i = (int) (jI >> 32);
        int i2 = (int) (jI & 4294967295L);
        if (width > 0 && height > 0 && (width != i || height != i2)) {
            yra yraVar2 = q6gVar.c;
            double dJ = qt.j(width, height, i, i2, yraVar2.c, (wsf) leg.q0(yraVar2, w25Var));
            boolean z = dJ < 1.0d;
            this.b.q = z;
            if (z || q6gVar.c.d == bpb.q) {
                imageDecoder.setTargetSize(ul8.Q(((double) width) * dJ), ul8.Q(dJ * ((double) height)));
            }
        }
        imageDecoder.setOnPartialImageListener(new ImageDecoder.OnPartialImageListener() { // from class: m6g
            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return ((Boolean) leg.q0(q6gVar.c, ov6.f)).booleanValue();
            }
        });
        yra yraVar3 = q6gVar.c;
        imageDecoder.setAllocator(p37.i(ov6.b(yraVar3)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!((Boolean) leg.q0(yraVar3, ov6.h)).booleanValue() ? 1 : 0);
        w25 w25Var2 = ov6.c;
        if (fn2.d(leg.q0(yraVar3, w25Var2)) != null) {
            imageDecoder.setTargetColorSpace(fn2.d(leg.q0(yraVar3, w25Var2)));
        }
        imageDecoder.setUnpremultipliedRequired(!((Boolean) leg.q0(yraVar3, ov6.d)).booleanValue());
    }
}
