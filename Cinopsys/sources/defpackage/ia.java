package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class ia extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ float B;
    public final /* synthetic */ byte w;
    public final /* synthetic */ w81 x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ b35 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ia(w81 w81Var, boolean z, b35 b35Var, int i, float f, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = w81Var;
        this.y = z;
        this.z = b35Var;
        this.A = i;
        this.B = f;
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
        }
        return ((ia) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new ia(this.x, this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            default:
                return new ia(this.x, this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        b35 b35Var = this.z;
        switch (b) {
            case 0:
                d26.N(obj);
                ac3 ac3Var = pa.a;
                float[] fArr = w71.a;
                float f = b35Var.a;
                boolean z = b35Var.b;
                w81 w81Var = this.x;
                int i = this.A;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(w71.d(w81Var, i, this.y, f, z, this.B), i, i, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                return new hv(bitmapCreateBitmap);
            default:
                d26.N(obj);
                ac3 ac3Var2 = pa.a;
                float[] fArr2 = w71.a;
                float f2 = b35Var.a;
                boolean z2 = b35Var.b;
                w81 w81Var2 = this.x;
                int i2 = this.A;
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(w71.d(w81Var2, i2, this.y, f2, z2, this.B), i2, i2, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap2.getClass();
                return new hv(bitmapCreateBitmap2);
        }
    }
}
