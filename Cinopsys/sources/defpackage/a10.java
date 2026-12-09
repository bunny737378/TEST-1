package defpackage;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Size;

/* JADX INFO: loaded from: classes2.dex */
public final class a10 implements ImageDecoder$OnHeaderDecodedListener {
    public final /* synthetic */ d10 a;
    public final /* synthetic */ j1d b;

    public a10(d10 d10Var, j1d j1dVar) {
        this.a = d10Var;
        this.b = j1dVar;
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        Size size = imageInfo.getSize();
        int width = size.getWidth();
        int height = size.getHeight();
        d10 d10Var = this.a;
        yra yraVar = d10Var.b;
        wsf wsfVar = yraVar.b;
        vnd vndVar = yraVar.c;
        w25 w25Var = mv6.b;
        long jI = qt.i(width, height, wsfVar, vndVar, (wsf) leg.q0(yraVar, w25Var));
        int i = (int) (jI >> 32);
        int i2 = (int) (jI & 4294967295L);
        if (width > 0 && height > 0 && (width != i || height != i2)) {
            yra yraVar2 = d10Var.b;
            double dJ = qt.j(width, height, i, i2, yraVar2.c, (wsf) leg.q0(yraVar2, w25Var));
            boolean z = dJ < 1.0d;
            this.b.q = z;
            if (z || d10Var.b.d == bpb.q) {
                imageDecoder.setTargetSize(ul8.Q(((double) width) * dJ), ul8.Q(dJ * ((double) height)));
            }
        }
        yra yraVar3 = d10Var.b;
        imageDecoder.setAllocator(p37.i(ov6.b(yraVar3)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!((Boolean) leg.q0(yraVar3, ov6.h)).booleanValue() ? 1 : 0);
        w25 w25Var2 = ov6.c;
        if (fn2.d(leg.q0(yraVar3, w25Var2)) != null) {
            imageDecoder.setTargetColorSpace(fn2.d(leg.q0(yraVar3, w25Var2)));
        }
        if (leg.q0(yraVar3, wpa.A0) == null) {
            imageDecoder.setPostProcessor(null);
        } else {
            w46.o();
        }
    }
}
