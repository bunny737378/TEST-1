package defpackage;

import android.graphics.Bitmap;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class ft0 implements PointerInputEventHandler {
    public final /* synthetic */ float q;
    public final /* synthetic */ b4b t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ Bitmap v;
    public final /* synthetic */ float w;

    public ft0(float f, b4b b4bVar, e4a e4aVar, Bitmap bitmap, float f2) {
        this.q = f;
        this.t = b4bVar;
        this.u = e4aVar;
        this.v = bitmap;
        this.w = f2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        final float f = this.q;
        final b4b b4bVar = this.t;
        final e4a e4aVar = this.u;
        final Bitmap bitmap = this.v;
        final float f2 = this.w;
        Object objV = zr4.v(ombVar, new tu(new ut5() { // from class: et0
            @Override // defpackage.ut5
            public final Object p(Object obj, Object obj2) {
                float fFloatValue = ((Float) obj2).floatValue();
                b4b b4bVar2 = b4bVar;
                float fH = b4bVar2.h() * fFloatValue;
                float f3 = f;
                b4bVar2.i(zsk.t(fH, f3, 8.0f * f3));
                e4a e4aVar2 = e4aVar;
                long jI = rma.i(((rma) e4aVar2.getValue()).a, ((rma) obj).a);
                float fH2 = b4bVar2.h();
                Bitmap bitmap2 = bitmap;
                float width = (bitmap2.getWidth() * fH2) / 2.0f;
                float f4 = f2;
                float fMax = Math.max(0.0f, width - f4);
                float fMax2 = Math.max(0.0f, ((bitmap2.getHeight() * fH2) / 2.0f) - f4);
                e4aVar2.setValue(new rma((((long) Float.floatToRawIntBits(zsk.t(Float.intBitsToFloat((int) (jI >> 32)), -fMax, fMax))) << 32) | (((long) Float.floatToRawIntBits(zsk.t(Float.intBitsToFloat((int) (jI & 4294967295L)), -fMax2, fMax2))) & 4294967295L)));
                return woi.a;
            }
        }, null, (byte) 1), ja3Var);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objV != jc3Var) {
            objV = woiVar;
        }
        return objV == jc3Var ? objV : woiVar;
    }
}
