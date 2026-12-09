package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes3.dex */
public final class nca implements vb3 {
    public float q;
    public Object t;
    public Object u;

    public nca(vb3 vb3Var, vb3 vb3Var2, float f) {
        this.t = vb3Var;
        this.u = vb3Var2;
        this.q = f;
    }

    public final BitmapShader a(Context context, float f) {
        context.getClass();
        Bitmap bitmapDecodeResource = nk1.a;
        if (bitmapDecodeResource == null || bitmapDecodeResource.isRecycled()) {
            bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.haze_noise);
            nk1.a = bitmapDecodeResource;
            bitmapDecodeResource.getClass();
        }
        if (f <= 0.0f) {
            f = 1.0f;
        }
        BitmapShader bitmapShader = (BitmapShader) this.u;
        if (bitmapShader != null) {
            if (((Bitmap) this.t) != bitmapDecodeResource || this.q != f) {
                bitmapShader = null;
            }
            if (bitmapShader != null) {
                return bitmapShader;
            }
        }
        BitmapShader bitmapShaderA = nk1.a(context, f);
        this.t = bitmapDecodeResource;
        this.q = f;
        this.u = bitmapShaderA;
        return bitmapShaderA;
    }

    @Override // defpackage.vb3
    public final float h(long j, w04 w04Var) {
        return tl8.w(((vb3) this.t).h(j, w04Var), ((vb3) this.u).h(j, w04Var), this.q);
    }
}
