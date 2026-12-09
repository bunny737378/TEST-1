package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.util.Half;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class o81 {
    public static final cvg c = new cvg(new q10((byte) 21));
    public final RuntimeShader a;
    public final yo1 b;

    public o81(w81 w81Var, int i, boolean z, float f) {
        w81Var.getClass();
        n81.c();
        RuntimeShader runtimeShader = new RuntimeShader(dbg.A("shader field", "float4 texel(float2 ij) { return float4(field.eval(ij + 0.5)); }", ha1.b, ha1.a));
        runtimeShader.setInputBuffer("field", (BitmapShader) c.getValue());
        runtimeShader.setFloatUniform("uExtent", 1.04f);
        runtimeShader.setFloatUniform("uTexels", 191.82693f);
        runtimeShader.setFloatUniform("uLast", 398.0f);
        float f2 = i;
        float f3 = f2 / 2.0f;
        float f4 = 0.97f * f3;
        runtimeShader.setFloatUniform("uHalf", f3);
        runtimeShader.setFloatUniform("uR", f4);
        runtimeShader.setFloatUniform("uW", 0.24f);
        float[] fArr = ga1.a;
        runtimeShader.setFloatUniform("uHairlines", Math.min(7, (int) Math.floor((((double) f4) * 0.06719999849796296d) / 4.0d)));
        runtimeShader.setFloatUniform("uKs", f2 >= 120.0f * f ? 0.9f : 0.6f);
        runtimeShader.setFloatUniform("uLight", z ? 1.0f : 0.0f);
        runtimeShader.setFloatUniform("uHairline", f * 0.9f);
        float[] fArr2 = ga1.a;
        runtimeShader.setFloatUniform("uK1", fArr2[0], fArr2[1], fArr2[2]);
        runtimeShader.setFloatUniform("uK2", fArr2[3], fArr2[4], fArr2[5]);
        float[] fArr3 = ga1.b;
        runtimeShader.setFloatUniform("uStrip", fArr3[0], fArr3[1], fArr3[2]);
        ea1 ea1VarB = ga1.b(w81Var);
        fa1 fa1Var = ea1VarB.a;
        fa1 fa1Var2 = ea1VarB.d;
        fa1 fa1Var3 = ea1VarB.c;
        fa1 fa1Var4 = ea1VarB.b;
        runtimeShader.setFloatUniform("uKinds", fa1Var.a, 0.0f, fa1Var3.a, 0.0f);
        c(runtimeShader, "uFace", ea1VarB.a);
        c(runtimeShader, "uPale", fa1Var4);
        c(runtimeShader, "uDeep", fa1Var3);
        c(runtimeShader, "uHd", fa1Var2);
        runtimeShader.setFloatUniform("uExposure", ea1VarB.e, ea1VarB.f);
        this.a = runtimeShader;
        this.b = new yo1(runtimeShader);
    }

    public static final BitmapShader b() {
        float[] fArr = ga1.a;
        float[] fArr2 = (float[]) w71.h.getValue();
        float[] fArr3 = new float[640000];
        int i = 0;
        for (int i2 = 0; i2 < 400; i2++) {
            int i3 = 0;
            while (i3 < 400) {
                int i4 = i2 * 400;
                int i5 = i4 + i3;
                int iMax = Math.max(i3 - 1, 0);
                int i6 = i3 + 1;
                int iMin = Math.min(i6, 399);
                int iMax2 = Math.max(i2 - 1, 0);
                int iMin2 = Math.min(i2 + 1, 399);
                int i7 = i5 << 2;
                fArr3[i7] = fArr2[i5];
                fArr3[i7 + 1] = (fArr2[i4 + iMin] - fArr2[i4 + iMax]) / ((iMin - iMax) * 0.0052130325f);
                fArr3[i7 + 2] = (fArr2[(iMin2 * 400) + i3] - fArr2[(iMax2 * 400) + i3]) / ((iMin2 - iMax2) * 0.0052130325f);
                i3 = i6;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(400, 400, Bitmap.Config.RGBA_F16);
        bitmapCreateBitmap.getClass();
        if (bitmapCreateBitmap.getRowBytes() != 3200) {
            ds.r("padded F16 rows");
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(bitmapCreateBitmap.getByteCount()).order(ByteOrder.nativeOrder());
        int iD = ul8.D(0, 639999, 4);
        if (iD >= 0) {
            while (true) {
                short half = Half.toHalf(fArr3[i]);
                byteBufferOrder.putShort(half);
                byteBufferOrder.putShort(Half.toHalf(fArr3[i + 1]));
                byteBufferOrder.putShort(Half.toHalf(fArr3[i + 2]));
                byteBufferOrder.putShort(Half.toHalf(fArr3[i] - Half.toFloat(half)));
                if (i == iD) {
                    break;
                }
                i += 4;
            }
        }
        byteBufferOrder.rewind();
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferOrder);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
        bitmapShader.setFilterMode(1);
        return bitmapShader;
    }

    public static void c(RuntimeShader runtimeShader, String str, fa1 fa1Var) {
        float[] fArr = fa1Var.b;
        runtimeShader.setFloatUniform(str, fArr[0], fArr[1], fArr[2], fa1Var.c);
    }

    public final yo1 a(float f, boolean z) {
        float fS = c2i.s(f) * 0.017453292f;
        this.a.setFloatUniform("uYaw", fS);
        double d = fS;
        this.a.setFloatUniform("uTurn", (float) Math.cos(d), (float) Math.sin(d));
        this.a.setFloatUniform("uKd", z ? -0.3249197f : 0.72654253f);
        return this.b;
    }
}
