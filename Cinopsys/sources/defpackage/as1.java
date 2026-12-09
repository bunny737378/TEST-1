package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class as1 implements ma5 {
    public final /* synthetic */ byte a;
    public final yra b;
    public final Object c;

    public /* synthetic */ as1(Object obj, yra yraVar, byte b) {
        this.a = b;
        this.c = obj;
        this.b = yraVar;
    }

    @Override // defpackage.ma5
    public final Object a(zq4 zq4Var) {
        byte b = this.a;
        bo3 bo3Var = bo3.t;
        Object obj = this.c;
        yra yraVar = this.b;
        switch (b) {
            case 0:
                dp1 dp1Var = new dp1();
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                dp1Var.write(bArr, 0, bArr.length);
                return new o1g(ual.b(dp1Var, yraVar.e), null, bo3Var);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                return new o1g(new s1g(new qyc(new es1(byteBuffer)), yraVar.e, new fs1(byteBuffer)), null, bo3Var);
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr = ewi.a;
                boolean z = bitmapDrawable instanceof VectorDrawable;
                if (z) {
                    bitmapDrawable = new BitmapDrawable(yraVar.a.getResources(), ry1.p(bitmapDrawable, ov6.b(yraVar), yraVar.b, yraVar.c, (wsf) leg.q0(yraVar, mv6.b), yraVar.d == bpb.t));
                }
                return new wu6(qgl.j(bitmapDrawable), z, bo3Var);
        }
    }
}
