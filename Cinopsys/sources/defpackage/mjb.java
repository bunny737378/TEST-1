package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: loaded from: classes2.dex */
public final class mjb implements ijb {
    public static final mjb a = new mjb();

    @Override // defpackage.ijb
    public final boolean a() {
        return true;
    }

    @Override // defpackage.ijb
    public final hjb b(View view, boolean z, long j, float f, float f2, boolean z2, w04 w04Var, float f3) {
        if (z) {
            return new ljb(new Magnifier(view));
        }
        long jT0 = w04Var.T0(j);
        float fY0 = w04Var.y0(f);
        float fY1 = w04Var.y0(f2);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jT0 != 9205357640488583168L) {
            builder.setSize(ul8.R(Float.intBitsToFloat((int) (jT0 >> 32))), ul8.R(Float.intBitsToFloat((int) (jT0 & 4294967295L))));
        }
        if (!Float.isNaN(fY0)) {
            builder.setCornerRadius(fY0);
        }
        if (!Float.isNaN(fY1)) {
            builder.setElevation(fY1);
        }
        if (!Float.isNaN(f3)) {
            builder.setInitialZoom(f3);
        }
        builder.setClippingEnabled(z2);
        return new ljb(builder.build());
    }
}
