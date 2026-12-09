package defpackage;

import android.app.Notification;
import android.app.job.JobParameters;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.fonts.Font;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SizeF;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.View;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import android.widget.EdgeEffect;
import android.widget.RemoteViews;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zt {
    public static void A(View view, k5d k5dVar) {
        view.setRenderEffect(k5dVar != null ? k5dVar.a() : null);
    }

    public static final String B(ko5 ko5Var, Context context) {
        List list = ko5Var.a;
        a14 a14VarH = rn3.h(context);
        int i = (Build.VERSION.SDK_INT < 31 || context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE) ? 0 : context.getResources().getConfiguration().fontWeightAdjustment;
        if (i == 0) {
            return a78.a(list, null, new wva(a14VarH), 31);
        }
        if (list.size() > 0) {
            list.get(0).getClass();
            w46.o();
            return null;
        }
        return ((Object) (!list.isEmpty() ? "," : "")) + "'wght' " + zsk.t(i + 400.0f, 1.0f, 1000.0f);
    }

    public static final Shader C(xo1 xo1Var, long j, float f) {
        if (xo1Var instanceof pie) {
            return nk1.b((pie) xo1Var, j, f);
        }
        if (!(xo1Var instanceof h1g)) {
            return null;
        }
        long j2 = ((h1g) xo1Var).a;
        return C(new fv7(bn1.O(new wl2(j2), new wl2(j2)), null, 0L, 9187343241974906880L), j, f);
    }

    public static int[] D(NetworkRequest networkRequest) {
        networkRequest.getClass();
        int[] transportTypes = networkRequest.getTransportTypes();
        transportTypes.getClass();
        return transportTypes;
    }

    public static final RenderEffect E(RenderEffect renderEffect, wbh wbhVar, long j, float f, Shader shader) {
        wl2 wl2VarX = x(wbhVar, f);
        if (wl2VarX == null) {
            return renderEffect;
        }
        int iY = rn3.Y(wl2VarX.a);
        if (shader != null) {
            zi1.e();
            return n7b.R(renderEffect, ad4.d(zi1.a(iY, es.o(5)), ad4.f(shader)), 3, j);
        }
        zi1.e();
        return ad4.d(zi1.a(iY, es.o(3)), renderEffect);
    }

    public static void a(RemoteViews remoteViews, int i, RemoteViews remoteViews2, int i2) {
        remoteViews.addStableView(i, remoteViews2, i2);
    }

    public static int[] b(NetworkRequest networkRequest) {
        networkRequest.getClass();
        int[] capabilities = networkRequest.getCapabilities();
        capabilities.getClass();
        return capabilities;
    }

    public static final void c(sk1 sk1Var) {
        sk1Var.g.f(-1);
        sk1Var.h++;
        lk1 lk1Var = sk1Var.i;
        lk1Var.c = null;
        lk1Var.d = null;
        lk1Var.e = null;
        lk1Var.f = null;
        lk1Var.g = null;
        lk1Var.h = null;
    }

    public static EdgeEffect d(Context context) {
        try {
            return new EdgeEffect(context, null);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    public static RenderEffect e(float f, float f2, int i) {
        return (f == 0.0f && f2 == 0.0f) ? RenderEffect.createOffsetEffect(0.0f, 0.0f) : RenderEffect.createBlurEffect(f, f2, e77.Y(i));
    }

    public static RemoteViews f(Map map) {
        return new RemoteViews((Map<SizeF, RemoteViews>) map);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x010b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0111  */
    /* JADX WARN: Code duplicated, block: B:23:0x018f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0196 A[PHI: r1 r18 r28
      0x0196: PHI (r1v14 android.graphics.RenderEffect) = (r1v2 android.graphics.RenderEffect), (r1v15 android.graphics.RenderEffect), (r1v16 android.graphics.RenderEffect) binds: [B:28:0x01a8, B:25:0x0198, B:23:0x018f] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r18v6 long) = (r18v1 long), (r18v7 long), (r18v7 long) binds: [B:28:0x01a8, B:25:0x0198, B:23:0x018f] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r28v2 java.lang.String) = (r28v0 java.lang.String), (r28v3 java.lang.String), (r28v3 java.lang.String) binds: [B:28:0x01a8, B:25:0x0198, B:23:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0198  */
    /* JADX WARN: Code duplicated, block: B:26:0x019a  */
    /* JADX WARN: Code duplicated, block: B:28:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:30:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:42:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:44:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:54:0x0221  */
    /* JADX WARN: Code duplicated, block: B:57:0x0227  */
    /* JADX WARN: Code duplicated, block: B:59:0x022a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0244  */
    /* JADX WARN: Code duplicated, block: B:63:0x0257  */
    /* JADX WARN: Code duplicated, block: B:65:0x0264  */
    /* JADX WARN: Code duplicated, block: B:66:0x0267  */
    /* JADX WARN: Code duplicated, block: B:70:0x0279  */
    /* JADX WARN: Code duplicated, block: B:72:0x0283  */
    /* JADX WARN: Code duplicated, block: B:74:0x028d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0294  */
    /* JADX WARN: Code duplicated, block: B:77:0x029a  */
    /* JADX WARN: Code duplicated, block: B:78:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:80:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:82:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x02e2  */
    public static final RenderEffect g(final Context context, w04 w04Var, r5d r5dVar) {
        xo1 xo1Var;
        long j;
        RenderEffect renderEffectE;
        String str;
        long j2;
        RenderEffect renderEffectC;
        float f;
        wl2 wl2VarX;
        int i;
        RenderEffect renderEffectR;
        long j3;
        Shader shaderC;
        Shader shaderC2;
        float f2;
        int size;
        int i2;
        b86 b86Var;
        long j4;
        float f3;
        Shader shader;
        long j5;
        Shader shaderC3;
        RenderEffect renderEffectD;
        float fT;
        RenderEffect renderEffectCreateShaderEffect;
        long j6;
        final long j7;
        final float f4;
        final float f5;
        RenderEffect renderEffectCreateChainEffect;
        RenderEffect renderEffectC2;
        xo1 xo1Var2 = r5dVar.i;
        context.getClass();
        List list = r5dVar.f;
        xo1 xo1Var3 = r5dVar.j;
        long j8 = r5dVar.h;
        s96 s96Var = r5dVar.l;
        float f6 = r5dVar.b;
        long j9 = r5dVar.d;
        float f7 = r5dVar.a;
        float f8 = r5dVar.c;
        if (cf4.b(f7 * f8, 0.0f) < 0) {
            ds.i("blurRadius needs to be equal or greater than 0.dp");
            return null;
        }
        long jD = ysf.d(f8, j9);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((float) Math.ceil(Float.intBitsToFloat((int) (jD >> 32))))) << 32) | (((long) Float.floatToRawIntBits((float) Math.ceil(Float.intBitsToFloat((int) (jD & 4294967295L))))) & 4294967295L);
        long j10 = rma.j(f8, r5dVar.e);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(ul8.R(Float.intBitsToFloat((int) (j10 >> 32))))) << 32) | (((long) Float.floatToRawIntBits(ul8.R(Float.intBitsToFloat((int) (j10 & 4294967295L))))) & 4294967295L);
        final float fY0 = w04Var.y0(f7 * f8);
        final Shader shaderC4 = s96Var != null ? C(dr4.r(s96Var), j9, f8) : null;
        if (j8 != 16 && wl2.d(j8) > 0.0f) {
            xo1Var = xo1Var3;
            Shader shaderC5 = C(new fv7(bn1.O(new wl2(j8), new wl2(j8)), null, 0L, 9187343241974906880L), jFloatToRawIntBits, 1.0f);
            if (shaderC5 != null) {
                RenderEffect renderEffectCreateShaderEffect2 = RenderEffect.createShaderEffect(shaderC5);
                renderEffectCreateShaderEffect2.getClass();
                j = jFloatToRawIntBits;
                renderEffectE = ad4.b(3, renderEffectCreateShaderEffect2, ad4.e(0.0f, 0.0f, null, 12));
            }
            if (shaderC4 != null) {
                cvg cvgVar = zid.a;
                if (Build.VERSION.SDK_INT >= 33) {
                    zj7 zj7Var = gfc.a;
                    str = "content";
                    int i3 = (int) (jFloatToRawIntBits2 >> 32);
                    final byte b = 0;
                    int i4 = (int) (jFloatToRawIntBits2 & 4294967295L);
                    final float[] fArr = {Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat((int) (j >> 32)) + Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j & 4294967295L)) + Float.intBitsToFloat(i4)};
                    j2 = jFloatToRawIntBits2;
                    final byte b2 = 1;
                    renderEffectC2 = zid.c((sjb) gfc.a.getValue(), new String[]{str}, new RenderEffect[]{zid.c((sjb) gfc.b.getValue(), new String[]{str}, new RenderEffect[]{null}, new gt5() { // from class: ffc
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            byte b3 = b;
                            woi woiVar = woi.a;
                            Shader shader2 = shaderC4;
                            float[] fArr2 = fArr;
                            float f9 = fY0;
                            switch (b3) {
                                case 0:
                                    yid yidVar = (yid) obj;
                                    yidVar.getClass();
                                    yidVar.d(f9, "blurRadius");
                                    yidVar.a("crop", fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
                                    yidVar.b("mask", shader2);
                                    break;
                                default:
                                    yid yidVar2 = (yid) obj;
                                    yidVar2.getClass();
                                    yidVar2.d(f9, "blurRadius");
                                    yidVar2.a("crop", fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
                                    yidVar2.b("mask", shader2);
                                    break;
                            }
                            return woiVar;
                        }
                    })}, new gt5() { // from class: ffc
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            byte b3 = b2;
                            woi woiVar = woi.a;
                            Shader shader2 = shaderC4;
                            float[] fArr2 = fArr;
                            float f9 = fY0;
                            switch (b3) {
                                case 0:
                                    yid yidVar = (yid) obj;
                                    yidVar.getClass();
                                    yidVar.d(f9, "blurRadius");
                                    yidVar.a("crop", fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
                                    yidVar.b("mask", shader2);
                                    break;
                                default:
                                    yid yidVar2 = (yid) obj;
                                    yidVar2.getClass();
                                    yidVar2.d(f9, "blurRadius");
                                    yidVar2.a("crop", fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
                                    yidVar2.b("mask", shader2);
                                    break;
                            }
                            return woiVar;
                        }
                    });
                    if (renderEffectE != null) {
                        renderEffectE = RenderEffect.createChainEffect(renderEffectC2, renderEffectE);
                        renderEffectE.getClass();
                    } else {
                        renderEffectE = renderEffectC2;
                    }
                } else {
                    str = "content";
                    j2 = jFloatToRawIntBits2;
                    renderEffectC = ad4.c(fY0, fY0, r5dVar.m, renderEffectE, 16);
                    if (renderEffectC == null) {
                        f = 0.0f;
                        renderEffectE = renderEffectC;
                    } else if (renderEffectE == null) {
                        f = 0.0f;
                        renderEffectE = ad4.e(0.0f, 0.0f, null, 12);
                    }
                }
                f = 0.0f;
            } else {
                str = "content";
                j2 = jFloatToRawIntBits2;
                renderEffectC = ad4.c(fY0, fY0, r5dVar.m, renderEffectE, 16);
                if (renderEffectC == null) {
                    f = 0.0f;
                    renderEffectE = renderEffectC;
                } else if (renderEffectE == null) {
                    f = 0.0f;
                    renderEffectE = ad4.e(0.0f, 0.0f, null, 12);
                } else {
                    f = 0.0f;
                }
            }
            if (f6 <= f && s96Var == null && xo1Var2 == null && xo1Var == null) {
                Object objL1 = ql2.l1(list);
                wbh wbhVar = objL1 instanceof wbh ? (wbh) objL1 : null;
                if (wbhVar != null) {
                    wl2VarX = x(wbhVar, r5dVar.g);
                } else {
                    wl2VarX = null;
                }
            } else {
                wl2VarX = null;
            }
            if (wl2VarX != null) {
                j7 = wl2VarX.a;
                f4 = r5dVar.b;
                f5 = r5dVar.c;
                Bitmap bitmap = nk1.a;
                if (Build.VERSION.SDK_INT < 33) {
                    renderEffectCreateChainEffect = null;
                    i = 0;
                } else {
                    Trace.beginSection("HazeBlur.combinedNoiseTint");
                    try {
                        i = 0;
                        renderEffectCreateChainEffect = RenderEffect.createChainEffect(zid.c(nk1.b, new String[]{str}, new RenderEffect[]{null}, new gt5() { // from class: mk1
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                yid yidVar = (yid) obj;
                                yidVar.getClass();
                                yidVar.b("noise", nk1.a(context, f5));
                                yidVar.d(zsk.t(f4, 0.0f, 1.0f), "noiseAlpha");
                                yidVar.e("tintColor", ((long) rn3.Y(j7)) << 32);
                                return woi.a;
                            }
                        }), renderEffectE);
                        renderEffectCreateChainEffect.getClass();
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                renderEffectR = renderEffectCreateChainEffect;
            } else {
                i = 0;
                renderEffectR = null;
            }
            if (renderEffectR == null) {
                if (f6 > f) {
                    Bitmap bitmap2 = nk1.a;
                    fT = zsk.t(f6, 0.0f, 1.0f);
                    renderEffectCreateShaderEffect = RenderEffect.createShaderEffect(nk1.a(context, f8));
                    renderEffectCreateShaderEffect.getClass();
                    if (fT < 1.0f) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setScale(1.0f, 1.0f, 1.0f, fT);
                        renderEffectCreateShaderEffect = ad4.d(new ColorMatrixColorFilter(colorMatrix), renderEffectCreateShaderEffect);
                    }
                    if (shaderC4 != null) {
                        RenderEffect renderEffectCreateShaderEffect3 = RenderEffect.createShaderEffect(shaderC4);
                        renderEffectCreateShaderEffect3.getClass();
                        renderEffectCreateShaderEffect = ad4.b(5, renderEffectCreateShaderEffect3, renderEffectCreateShaderEffect);
                    }
                    if (shaderC4 != null) {
                        j6 = j2;
                    } else {
                        j6 = 0;
                    }
                    renderEffectE = n7b.R(renderEffectE, renderEffectCreateShaderEffect, 21, j6);
                }
                f2 = r5dVar.g;
                size = list.size();
                i2 = i;
                while (i2 < size) {
                    b86Var = (b86) list.get(i2);
                    if (b86Var instanceof ubh) {
                        shaderC3 = C(((ubh) b86Var).a, j9, f8);
                        if (shaderC3 == null) {
                            f3 = f2;
                            shader = shaderC4;
                            j5 = j2;
                        } else {
                            if (f2 >= 1.0f) {
                                renderEffectD = RenderEffect.createShaderEffect(shaderC3);
                                renderEffectD.getClass();
                            } else {
                                int iY = rn3.Y(wl2.c(f2, -72057594037927936L));
                                zi1.e();
                                BlendModeColorFilter blendModeColorFilterA = zi1.a(iY, es.o(6));
                                RenderEffect renderEffectCreateShaderEffect4 = RenderEffect.createShaderEffect(shaderC3);
                                renderEffectCreateShaderEffect4.getClass();
                                renderEffectD = ad4.d(blendModeColorFilterA, renderEffectCreateShaderEffect4);
                            }
                            if (shaderC4 != null) {
                                RenderEffect renderEffectCreateShaderEffect5 = RenderEffect.createShaderEffect(shaderC4);
                                renderEffectCreateShaderEffect5.getClass();
                                renderEffectD = ad4.b(5, renderEffectCreateShaderEffect5, renderEffectD);
                            }
                            long j11 = j2;
                            renderEffectE = n7b.R(renderEffectE, renderEffectD, 3, j11);
                            f3 = f2;
                            shader = shaderC4;
                            j5 = j11;
                        }
                    } else {
                        j4 = j2;
                        if (b86Var instanceof wbh) {
                            qp3.c();
                            return null;
                        }
                        f3 = f2;
                        shader = shaderC4;
                        renderEffectE = E(renderEffectE, (wbh) b86Var, j4, f3, shader);
                        j5 = j4;
                    }
                    i2++;
                    j2 = j5;
                    f2 = f3;
                    shaderC4 = shader;
                }
                renderEffectR = renderEffectE;
            }
            j3 = j2;
            xo1 xo1Var4 = xo1Var;
            if (xo1Var != null && (shaderC2 = C(xo1Var4, j9, f8)) != null) {
                renderEffectR = n7b.R(renderEffectR, ad4.f(shaderC2), 6, j3);
            }
            if (r5dVar.k && xo1Var4 != null) {
                renderEffectR = n7b.R(ad4.e(0.0f, 0.0f, null, 12), renderEffectR, 3, 9205357640488583168L);
            }
            return (xo1Var2 != null || (shaderC = C(xo1Var2, j9, f8)) == null) ? renderEffectR : n7b.R(renderEffectR, ad4.f(shaderC), 6, j3);
        }
        xo1Var = xo1Var3;
        j = jFloatToRawIntBits;
        renderEffectE = null;
        if (shaderC4 != null) {
            cvg cvgVar2 = zid.a;
            if (Build.VERSION.SDK_INT >= 33) {
                zj7 zj7Var2 = gfc.a;
                str = "content";
                int i5 = (int) (jFloatToRawIntBits2 >> 32);
                final byte b3 = 0;
                int i6 = (int) (jFloatToRawIntBits2 & 4294967295L);
                final float[] fArr2 = {Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat((int) (j >> 32)) + Float.intBitsToFloat(i5), Float.intBitsToFloat((int) (j & 4294967295L)) + Float.intBitsToFloat(i6)};
                j2 = jFloatToRawIntBits2;
                final byte b4 = 1;
                renderEffectC2 = zid.c((sjb) gfc.a.getValue(), new String[]{str}, new RenderEffect[]{zid.c((sjb) gfc.b.getValue(), new String[]{str}, new RenderEffect[]{null}, new gt5() { // from class: ffc
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        byte b5 = b3;
                        woi woiVar = woi.a;
                        Shader shader2 = shaderC4;
                        float[] fArr3 = fArr2;
                        float f9 = fY0;
                        switch (b5) {
                            case 0:
                                yid yidVar = (yid) obj;
                                yidVar.getClass();
                                yidVar.d(f9, "blurRadius");
                                yidVar.a("crop", fArr3[0], fArr3[1], fArr3[2], fArr3[3]);
                                yidVar.b("mask", shader2);
                                break;
                            default:
                                yid yidVar2 = (yid) obj;
                                yidVar2.getClass();
                                yidVar2.d(f9, "blurRadius");
                                yidVar2.a("crop", fArr3[0], fArr3[1], fArr3[2], fArr3[3]);
                                yidVar2.b("mask", shader2);
                                break;
                        }
                        return woiVar;
                    }
                })}, new gt5() { // from class: ffc
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        byte b5 = b4;
                        woi woiVar = woi.a;
                        Shader shader2 = shaderC4;
                        float[] fArr3 = fArr2;
                        float f9 = fY0;
                        switch (b5) {
                            case 0:
                                yid yidVar = (yid) obj;
                                yidVar.getClass();
                                yidVar.d(f9, "blurRadius");
                                yidVar.a("crop", fArr3[0], fArr3[1], fArr3[2], fArr3[3]);
                                yidVar.b("mask", shader2);
                                break;
                            default:
                                yid yidVar2 = (yid) obj;
                                yidVar2.getClass();
                                yidVar2.d(f9, "blurRadius");
                                yidVar2.a("crop", fArr3[0], fArr3[1], fArr3[2], fArr3[3]);
                                yidVar2.b("mask", shader2);
                                break;
                        }
                        return woiVar;
                    }
                });
                if (renderEffectE != null) {
                    renderEffectE = RenderEffect.createChainEffect(renderEffectC2, renderEffectE);
                    renderEffectE.getClass();
                } else {
                    renderEffectE = renderEffectC2;
                }
            } else {
                str = "content";
                j2 = jFloatToRawIntBits2;
                renderEffectC = ad4.c(fY0, fY0, r5dVar.m, renderEffectE, 16);
                if (renderEffectC == null) {
                    f = 0.0f;
                    renderEffectE = renderEffectC;
                } else if (renderEffectE == null) {
                    f = 0.0f;
                    renderEffectE = ad4.e(0.0f, 0.0f, null, 12);
                }
            }
            f = 0.0f;
        } else {
            str = "content";
            j2 = jFloatToRawIntBits2;
            renderEffectC = ad4.c(fY0, fY0, r5dVar.m, renderEffectE, 16);
            if (renderEffectC == null) {
                f = 0.0f;
                renderEffectE = renderEffectC;
            } else if (renderEffectE == null) {
                f = 0.0f;
                renderEffectE = ad4.e(0.0f, 0.0f, null, 12);
            } else {
                f = 0.0f;
            }
        }
        if (f6 <= f) {
            wl2VarX = null;
        } else {
            wl2VarX = null;
        }
        if (wl2VarX != null) {
            j7 = wl2VarX.a;
            f4 = r5dVar.b;
            f5 = r5dVar.c;
            Bitmap bitmap3 = nk1.a;
            if (Build.VERSION.SDK_INT < 33) {
                renderEffectCreateChainEffect = null;
                i = 0;
            } else {
                Trace.beginSection("HazeBlur.combinedNoiseTint");
                i = 0;
                renderEffectCreateChainEffect = RenderEffect.createChainEffect(zid.c(nk1.b, new String[]{str}, new RenderEffect[]{null}, new gt5() { // from class: mk1
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        yid yidVar = (yid) obj;
                        yidVar.getClass();
                        yidVar.b("noise", nk1.a(context, f5));
                        yidVar.d(zsk.t(f4, 0.0f, 1.0f), "noiseAlpha");
                        yidVar.e("tintColor", ((long) rn3.Y(j7)) << 32);
                        return woi.a;
                    }
                }), renderEffectE);
                renderEffectCreateChainEffect.getClass();
                Trace.endSection();
            }
            renderEffectR = renderEffectCreateChainEffect;
        } else {
            i = 0;
            renderEffectR = null;
        }
        if (renderEffectR == null) {
            if (f6 > f) {
                Bitmap bitmap4 = nk1.a;
                fT = zsk.t(f6, 0.0f, 1.0f);
                renderEffectCreateShaderEffect = RenderEffect.createShaderEffect(nk1.a(context, f8));
                renderEffectCreateShaderEffect.getClass();
                if (fT < 1.0f) {
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    colorMatrix2.setScale(1.0f, 1.0f, 1.0f, fT);
                    renderEffectCreateShaderEffect = ad4.d(new ColorMatrixColorFilter(colorMatrix2), renderEffectCreateShaderEffect);
                }
                if (shaderC4 != null) {
                    RenderEffect renderEffectCreateShaderEffect6 = RenderEffect.createShaderEffect(shaderC4);
                    renderEffectCreateShaderEffect6.getClass();
                    renderEffectCreateShaderEffect = ad4.b(5, renderEffectCreateShaderEffect6, renderEffectCreateShaderEffect);
                }
                if (shaderC4 != null) {
                    j6 = j2;
                } else {
                    j6 = 0;
                }
                renderEffectE = n7b.R(renderEffectE, renderEffectCreateShaderEffect, 21, j6);
            }
            f2 = r5dVar.g;
            size = list.size();
            i2 = i;
            while (i2 < size) {
                b86Var = (b86) list.get(i2);
                if (b86Var instanceof ubh) {
                    shaderC3 = C(((ubh) b86Var).a, j9, f8);
                    if (shaderC3 == null) {
                        f3 = f2;
                        shader = shaderC4;
                        j5 = j2;
                    } else {
                        if (f2 >= 1.0f) {
                            renderEffectD = RenderEffect.createShaderEffect(shaderC3);
                            renderEffectD.getClass();
                        } else {
                            int iY2 = rn3.Y(wl2.c(f2, -72057594037927936L));
                            zi1.e();
                            BlendModeColorFilter blendModeColorFilterA2 = zi1.a(iY2, es.o(6));
                            RenderEffect renderEffectCreateShaderEffect7 = RenderEffect.createShaderEffect(shaderC3);
                            renderEffectCreateShaderEffect7.getClass();
                            renderEffectD = ad4.d(blendModeColorFilterA2, renderEffectCreateShaderEffect7);
                        }
                        if (shaderC4 != null) {
                            RenderEffect renderEffectCreateShaderEffect8 = RenderEffect.createShaderEffect(shaderC4);
                            renderEffectCreateShaderEffect8.getClass();
                            renderEffectD = ad4.b(5, renderEffectCreateShaderEffect8, renderEffectD);
                        }
                        long j12 = j2;
                        renderEffectE = n7b.R(renderEffectE, renderEffectD, 3, j12);
                        f3 = f2;
                        shader = shaderC4;
                        j5 = j12;
                    }
                } else {
                    j4 = j2;
                    if (b86Var instanceof wbh) {
                        qp3.c();
                        return null;
                    }
                    f3 = f2;
                    shader = shaderC4;
                    renderEffectE = E(renderEffectE, (wbh) b86Var, j4, f3, shader);
                    j5 = j4;
                }
                i2++;
                j2 = j5;
                f2 = f3;
                shaderC4 = shader;
            }
            renderEffectR = renderEffectE;
        }
        j3 = j2;
        xo1 xo1Var5 = xo1Var;
        if (xo1Var != null) {
            renderEffectR = n7b.R(renderEffectR, ad4.f(shaderC2), 6, j3);
        }
        if (r5dVar.k) {
            renderEffectR = n7b.R(ad4.e(0.0f, 0.0f, null, 12), renderEffectR, 3, 9205357640488583168L);
        }
        if (xo1Var2 != null) {
        }
    }

    public static void h(bu buVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        ti tiVar;
        d8e d8eVar;
        gt5 gt5Var;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(jKeyAt);
            if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null && (tiVar = (ti) buVar.d().b((int) jKeyAt)) != null && (d8eVar = tiVar.a) != null) {
                Object objG = d8eVar.d.q.g(u7e.l);
                if (objG == null) {
                    objG = null;
                }
                k4 k4Var = (k4) objG;
                if (k4Var != null && (gt5Var = (gt5) k4Var.b) != null) {
                }
            }
        }
    }

    public static void i(Canvas canvas, int[] iArr, int i, float[] fArr, int i2, int i3, Font font, Paint paint) {
        canvas.drawGlyphs(iArr, i, fArr, i2, i3, font, paint);
    }

    public static void j(Canvas canvas, NinePatch ninePatch, Rect rect, Paint paint) {
        canvas.drawPatch(ninePatch, rect, paint);
    }

    public static void k(Canvas canvas, NinePatch ninePatch, RectF rectF, Paint paint) {
        canvas.drawPatch(ninePatch, rectF, paint);
    }

    public static float l(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static Shader.TileMode m() {
        return Shader.TileMode.DECAL;
    }

    public static final RenderEffect n(sk1 sk1Var, p86 p86Var, r5d r5dVar) {
        boolean z;
        boolean z2;
        w04 w04VarE = p86Var.e();
        float f = r5dVar.b;
        w04VarE.getClass();
        List list = r5dVar.f;
        boolean z3 = true;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((b86) it.next()) instanceof ubh) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
                if (((b86) it2.next()) instanceof ubh) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        boolean z4 = (r5dVar.l == null && r5dVar.i == null && r5dVar.j == null) ? false : true;
        boolean z5 = z4 || z;
        if (!z4 && !z2) {
            z3 = false;
        }
        boolean z6 = z5;
        float fY0 = w04VarE.y0(r5dVar.a * r5dVar.c);
        if (f <= 0.0f) {
            f = 0.0f;
        }
        q5d q5dVar = new q5d(fY0, f, r5dVar.c, z6 ? r5dVar.d : 0L, z3 ? r5dVar.e : 0L, list, r5dVar.g, r5dVar.h, r5dVar.i, r5dVar.j, r5dVar.k, r5dVar.l, r5dVar.m);
        RenderEffect renderEffect = (RenderEffect) sk1Var.g.c(q5dVar);
        if (renderEffect != null) {
            return renderEffect;
        }
        Trace.beginSection("HazeBlur-createRenderEffect");
        try {
            RenderEffect renderEffectG = g((Context) bki.p(p86Var.t, st.b), w04VarE, r5dVar);
            Trace.endSection();
            sk1Var.g.d(q5dVar, renderEffectG);
            return renderEffectG;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:92:0x0123 A[RETURN] */
    public static RenderEffect o(sk1 sk1Var, p86 p86Var, float f, float f2, float f3, List list, float f4, long j, xo1 xo1Var, xo1 xo1Var2, boolean z, s96 s96Var, lk1 lk1Var, int i) {
        float f5;
        s96 s96Var2;
        RenderEffect renderEffect;
        List list2;
        xo1 xo1Var3;
        xo1 xo1Var4;
        if ((i & 4) != 0) {
            float f6 = sk1Var.l.b;
            if (Float.isNaN(f6)) {
                f6 = 0.0f;
            }
            f5 = f6;
        } else {
            f5 = f2;
        }
        float f7 = (i & 8) != 0 ? sk1Var.l.c : f3;
        List list3 = (i & 16) != 0 ? sk1Var.l.e : list;
        float f8 = (i & 32) != 0 ? 1.0f : f4;
        long j2 = (i & 64) != 0 ? 0L : j;
        long jI = p86Var.q.q.i();
        long j3 = p86Var.t.v0;
        xo1 xo1Var5 = (i & 512) != 0 ? sk1Var.l.g : xo1Var;
        float f9 = f7;
        xo1 xo1Var6 = (i & 1024) != 0 ? null : xo1Var2;
        boolean z2 = (i & 2048) != 0 ? false : z;
        s96 s96Var3 = (i & 4096) != 0 ? null : s96Var;
        sk1Var.getClass();
        float f10 = f8;
        byte b = e77.i(sk1Var.l.i, null) ? (byte) 3 : (byte) 0;
        sk1Var.getClass();
        float fB = p86Var.e().b();
        if (lk1Var != null) {
            int i2 = sk1Var.h;
            r5d r5dVar = lk1Var.c;
            if (r5dVar == null) {
                s96Var2 = s96Var3;
            } else {
                s96 s96Var4 = s96Var3;
                RenderEffect renderEffect2 = lk1Var.d;
                if (renderEffect2 == null) {
                    s96Var2 = s96Var4;
                } else {
                    renderEffect = renderEffect2;
                    if (i2 == lk1Var.a && fB == lk1Var.b && cf4.c(f5, r5dVar.a) && f9 == r5dVar.b && f == r5dVar.c && ysf.a(jI, r5dVar.d) && rma.c(j3, r5dVar.e) && f10 == r5dVar.g && ili.a(j2, r5dVar.h) && z2 == r5dVar.k && b == r5dVar.m && ((list3 == (list2 = r5dVar.f) || list3.equals(list2)) && ((xo1Var5 == (xo1Var3 = r5dVar.i) || e77.i(xo1Var5, xo1Var3)) && (xo1Var6 == (xo1Var4 = r5dVar.j) || e77.i(xo1Var6, xo1Var4))))) {
                        s96 s96Var5 = r5dVar.l;
                        s96Var2 = s96Var4;
                        if (s96Var2 != s96Var5 && !e77.i(s96Var2, s96Var5)) {
                        }
                    } else {
                        s96Var2 = s96Var4;
                    }
                }
                if (renderEffect != null) {
                    return renderEffect;
                }
            }
            renderEffect = null;
            if (renderEffect != null) {
                return renderEffect;
            }
        } else {
            s96Var2 = s96Var3;
        }
        Trace.beginSection("HazeEffectNode-getOrCreateRenderEffect");
        try {
            r5d r5dVar2 = new r5d(f5, f9, f, jI, j3, list3, f10, j2, xo1Var5, xo1Var6, z2, s96Var2, b);
            RenderEffect renderEffectN = n(sk1Var, p86Var, r5dVar2);
            if (lk1Var != null) {
                lk1Var.a = sk1Var.h;
                lk1Var.b = fB;
                lk1Var.c = r5dVar2;
                lk1Var.d = renderEffectN;
            }
            return renderEffectN;
        } finally {
            Trace.endSection();
        }
    }

    public static ihd p(Display display, int i) {
        RoundedCorner roundedCorner;
        int i2;
        if (Build.VERSION.SDK_INT < 31 || (roundedCorner = display.getRoundedCorner(i)) == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i2 = 1;
            if (position != 1) {
                i2 = 2;
                if (position != 2) {
                    i2 = 3;
                    if (position != 3) {
                        ds.i(bjb.C(position, "Invalid position: "));
                        return null;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        return new ihd(i2, roundedCorner.getRadius(), roundedCorner.getCenter());
    }

    public static int q(JobParameters jobParameters) {
        int stopReason = jobParameters.getStopReason();
        String str = SystemJobService.w;
        switch (stopReason) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
            case 14:
            case 15:
                return stopReason;
            default:
                return -512;
        }
    }

    public static final boolean r(xo1 xo1Var) {
        xo1Var.getClass();
        return (!(xo1Var instanceof pie) || (xo1Var instanceof fv7) || (xo1Var instanceof xpc) || (xo1Var instanceof wjg)) ? false : true;
    }

    public static void s(bu buVar, long[] jArr, Consumer consumer) {
        d8e d8eVar;
        for (long j : jArr) {
            ti tiVar = (ti) buVar.d().b((int) j);
            if (tiVar != null && (d8eVar = tiVar.a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(buVar.q.getAutofillId(), d8eVar.f);
                Object objG = d8eVar.d.q.g(i8e.D);
                if (objG == null) {
                    objG = null;
                }
                List list = (List) objG;
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new b40(a78.a(list, "\n", null, 62))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public static float t(EdgeEffect edgeEffect, float f, float f2) {
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return 0.0f;
        }
    }

    public static void u(bu buVar, LongSparseArray longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (e77.i(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            h(buVar, longSparseArray);
        } else {
            buVar.q.post(new yt(buVar, longSparseArray, (byte) 0));
        }
    }

    public static StrictMode.VmPolicy.Builder v(StrictMode.VmPolicy.Builder builder) {
        return builder.permitUnsafeIntentLaunch();
    }

    public static RemoteViews w(int i, int i2, String str) {
        return new RemoteViews(str, i, i2);
    }

    public static final wl2 x(wbh wbhVar, float f) {
        long jC = wbhVar.a;
        if (f < 1.0f) {
            jC = wl2.c(wl2.d(jC) * f, jC);
        }
        wl2 wl2Var = new wl2(jC);
        if (wl2.d(jC) >= 0.005f) {
            return wl2Var;
        }
        return null;
    }

    public static void y(Notification.Action.Builder builder, boolean z) {
        builder.setAuthenticationRequired(z);
    }

    public static void z(RemoteViews remoteViews, int i, d3d d3dVar) {
        RemoteViews.RemoteCollectionItems.Builder viewTypeCount = new RemoteViews.RemoteCollectionItems.Builder().setHasStableIds(d3dVar.c).setViewTypeCount(d3dVar.d);
        long[] jArr = d3dVar.a;
        int length = jArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            viewTypeCount.addItem(jArr[i2], d3dVar.b[i2]);
        }
        remoteViews.setRemoteAdapter(i, viewTypeCount.build());
    }
}
