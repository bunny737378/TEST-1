package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class y9 extends ojg implements ut5 {
    public final /* synthetic */ float A;
    public final /* synthetic */ byte w;
    public final /* synthetic */ w81 x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(float f, int i, w81 w81Var, ja3 ja3Var, boolean z) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.x = w81Var;
        this.y = z;
        this.z = i;
        this.A = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((y9) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new y9(this.x, this.z, this.y, this.A, ja3Var, (byte) 0);
            case 1:
                return new y9(this.A, this.z, this.x, ja3Var, this.y);
            case 2:
                return new y9(this.x, this.z, this.y, this.A, ja3Var, (byte) 2);
            default:
                return new y9(this.x, this.z, this.y, this.A, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        switch (this.w) {
            case 0:
                d26.N(obj);
                w81 w81Var = this.x;
                int i = this.z;
                boolean z = this.y;
                float f = this.A;
                w81Var.getClass();
                if (Build.VERSION.SDK_INT < 33) {
                    return null;
                }
                try {
                    acdVar = new o81(w81Var, i, z, f);
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null) {
                    k2g.h = false;
                    Log.w("BadgeFaceShader", "no face shader, the CPU lights the badge", thA);
                }
                return (o81) (acdVar instanceof acd ? null : acdVar);
            case 1:
                d26.N(obj);
                w81 w81Var2 = this.x;
                boolean z2 = this.y;
                int i2 = this.z;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(w71.d(w81Var2, i2, z2, 0.0f, true, this.A), i2, i2, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                return new hv(bitmapCreateBitmap);
            case 2:
                d26.N(obj);
                s81 s81Var = t81.a;
                return t81.c(this.x, this.z, this.y, this.A, true);
            default:
                d26.N(obj);
                s81 s81Var2 = t81.a;
                return t81.c(this.x, this.z, this.y, this.A, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y9(w81 w81Var, int i, boolean z, float f, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = w81Var;
        this.z = i;
        this.y = z;
        this.A = f;
    }
}
