package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class ri1 implements kv3 {
    public final zv6 a;
    public final yra b;
    public final q8e c;
    public final v05 d;

    public ri1(zv6 zv6Var, yra yraVar, q8e q8eVar, v05 v05Var) {
        this.a = zv6Var;
        this.b = yraVar;
        this.c = q8eVar;
        this.d = v05Var;
    }

    public static final gv3 b(ri1 ri1Var) throws Exception {
        m05 m05Var;
        boolean z;
        Bitmap bitmapCreateBitmap;
        int i;
        int iMin;
        double dMax;
        int iE;
        int iE2;
        int i2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        yra yraVar = ri1Var.b;
        oi1 oi1Var = new oi1(ri1Var.a.Y());
        qyc qycVar = new qyc(oi1Var);
        byte b = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(new bp1(qycVar.g(), b), null, options);
        Exception exc = (Exception) oi1Var.u;
        if (exc != null) {
            throw exc;
        }
        options.inJustDecodeBounds = false;
        Paint paint = w05.a;
        String str = options.outMimeType;
        ri1Var.d.getClass();
        if (str != null && (str.equals("image/jpeg") || str.equals("image/webp") || str.equals("image/heic") || str.equals("image/heif"))) {
            t05 t05Var = new t05(new u05(new bp1(qycVar.g(), b)));
            p05 p05VarC = t05Var.c("Orientation");
            if (p05VarC != null) {
                try {
                    iE = p05VarC.e(t05Var.f);
                } catch (NumberFormatException unused) {
                    iE = 1;
                }
            } else {
                iE = 1;
            }
            boolean z2 = iE == 2 || iE == 7 || iE == 4 || iE == 5;
            p05 p05VarC2 = t05Var.c("Orientation");
            if (p05VarC2 != null) {
                try {
                    iE2 = p05VarC2.e(t05Var.f);
                } catch (NumberFormatException unused2) {
                    iE2 = 1;
                }
            } else {
                iE2 = 1;
            }
            switch (iE2) {
                case 3:
                case 4:
                    i2 = 180;
                    break;
                case 5:
                case 8:
                    i2 = 270;
                    break;
                case 6:
                case 7:
                    i2 = 90;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            m05Var = new m05(i2, z2);
        } else {
            m05Var = m05.c;
        }
        short s = m05Var.b;
        boolean z3 = m05Var.a;
        Exception exc2 = (Exception) oi1Var.u;
        if (exc2 != null) {
            throw exc2;
        }
        options.inMutable = false;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26 && ov6.c(yraVar) != null) {
            options.inPreferredColorSpace = fn2.d(leg.q0(yraVar, ov6.c));
        }
        boolean zBooleanValue = ((Boolean) leg.q0(yraVar, ov6.d)).booleanValue();
        Context context = yraVar.a;
        options.inPremultiplied = zBooleanValue;
        Bitmap.Config config = (Bitmap.Config) leg.q0(yraVar, ov6.b);
        if ((z3 || s > 0) && (config == null || p37.i(config))) {
            config = Bitmap.Config.ARGB_8888;
        }
        if (((Boolean) leg.q0(yraVar, ov6.h)).booleanValue() && config == Bitmap.Config.ARGB_8888 && e77.i(options.outMimeType, "image/jpeg")) {
            config = Bitmap.Config.RGB_565;
        }
        if (i3 >= 26) {
            Bitmap.Config config2 = options.outConfig;
            Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
            if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
                config = config3;
            }
        }
        options.inPreferredConfig = config;
        int i4 = options.outWidth;
        if (i4 <= 0 || (i = options.outHeight) <= 0) {
            options.inSampleSize = b;
            z = false;
            options.inScaled = false;
        } else {
            int i5 = (s == 90 || s == 270) ? i : i4;
            if (s != 90 && s != 270) {
                i4 = i;
            }
            wsf wsfVar = yraVar.b;
            vnd vndVar = yraVar.c;
            w25 w25Var = mv6.b;
            long jI = qt.i(i5, i4, wsfVar, vndVar, (wsf) leg.q0(yraVar, w25Var));
            z3 = z3;
            int i6 = (int) (jI >> 32);
            int i7 = (int) (jI & 4294967295L);
            int iHighestOneBit = Integer.highestOneBit(i5 / i6);
            int iHighestOneBit2 = Integer.highestOneBit(i4 / i7);
            int iOrdinal = vndVar.ordinal();
            if (iOrdinal == 0) {
                iMin = Math.min(iHighestOneBit, iHighestOneBit2);
            } else {
                if (iOrdinal != 1) {
                    qp3.c();
                    return null;
                }
                iMin = Math.max(iHighestOneBit, iHighestOneBit2);
            }
            if (iMin < 1) {
                iMin = 1;
            }
            options.inSampleSize = iMin;
            double d = iMin;
            double d2 = ((double) i5) / d;
            double d3 = ((double) i4) / d;
            wsf wsfVar2 = (wsf) leg.q0(yraVar, w25Var);
            double d4 = ((double) i6) / d2;
            double d5 = ((double) i7) / d3;
            int iOrdinal2 = vndVar.ordinal();
            if (iOrdinal2 == 0) {
                dMax = Math.max(d4, d5);
            } else {
                if (iOrdinal2 != 1) {
                    qp3.c();
                    return null;
                }
                dMax = Math.min(d4, d5);
            }
            s74 s74Var = wsfVar2.a;
            if (s74Var instanceof j74) {
                double d6 = ((double) ((j74) s74Var).a) / d2;
                if (dMax > d6) {
                    dMax = d6;
                }
            }
            s74 s74Var2 = wsfVar2.b;
            if (s74Var2 instanceof j74) {
                double d7 = ((double) ((j74) s74Var2).a) / d3;
                if (dMax > d7) {
                    dMax = d7;
                }
            }
            if (yraVar.d == bpb.t && dMax > 1.0d) {
                dMax = 1.0d;
            }
            boolean z4 = dMax == 1.0d;
            options.inScaled = !z4;
            if (!z4) {
                if (dMax > 1.0d) {
                    options.inDensity = ul8.Q(2.147483647E9d / dMax);
                    options.inTargetDensity = Integer.MAX_VALUE;
                } else {
                    options.inDensity = Integer.MAX_VALUE;
                    options.inTargetDensity = ul8.Q(2.147483647E9d * dMax);
                }
            }
            z = false;
            b = 1;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new bp1(qycVar, b), null, options);
            qycVar.close();
            Exception exc3 = (Exception) oi1Var.u;
            if (exc3 != null) {
                throw exc3;
            }
            if (bitmapDecodeStream == null) {
                ds.r("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                return null;
            }
            bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
            if (z3 || s > 0) {
                Matrix matrix = new Matrix();
                float width = bitmapDecodeStream.getWidth() / 2.0f;
                float height = bitmapDecodeStream.getHeight() / 2.0f;
                if (z3) {
                    matrix.postScale(-1.0f, 1.0f, width, height);
                }
                if (s > 0) {
                    matrix.postRotate(s, width, height);
                }
                RectF rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                matrix.mapRect(rectF);
                float f = rectF.left;
                if (f != 0.0f || rectF.top != 0.0f) {
                    matrix.postTranslate(-f, -rectF.top);
                }
                if (s == 90 || s == 270) {
                    int height2 = bitmapDecodeStream.getHeight();
                    int width2 = bitmapDecodeStream.getWidth();
                    Bitmap.Config config4 = bitmapDecodeStream.getConfig();
                    if (config4 == null) {
                        config4 = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config4);
                } else {
                    int width3 = bitmapDecodeStream.getWidth();
                    int height3 = bitmapDecodeStream.getHeight();
                    Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                    if (config5 == null) {
                        config5 = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                }
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, w05.a);
                bitmapDecodeStream.recycle();
                bitmapDecodeStream = bitmapCreateBitmap;
            }
            return new gv3(qgl.j(new BitmapDrawable(context.getResources(), bitmapDecodeStream)), (options.inSampleSize > 1 || options.inScaled) ? true : z);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nal.g(qycVar, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.kv3
    public final Object a(ja3 ja3Var) throws Throwable {
        qi1 qi1Var;
        q8e q8eVar;
        Throwable th;
        q8e q8eVar2;
        if (ja3Var instanceof qi1) {
            qi1Var = (qi1) ja3Var;
            int i = qi1Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                qi1Var.y = i - Integer.MIN_VALUE;
            } else {
                qi1Var = new qi1(this, (la3) ja3Var);
            }
        } else {
            qi1Var = new qi1(this, (la3) ja3Var);
        }
        Object obj = qi1Var.w;
        int i2 = qi1Var.y;
        byte b = 1;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                q8eVar = this.c;
                qi1Var.v = q8eVar;
                qi1Var.y = 1;
                if (q8eVar.a(qi1Var) != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8eVar2 = qi1Var.v;
                try {
                    d26.N(obj);
                    gv3 gv3Var = (gv3) obj;
                    q8eVar2.d();
                    return gv3Var;
                } catch (Throwable th2) {
                    th = th2;
                    q8eVar2.d();
                    throw th;
                }
            }
            q8e q8eVar3 = qi1Var.v;
            d26.N(obj);
            q8eVar = q8eVar3;
            bf0 bf0Var = new bf0(this, b);
            qi1Var.v = q8eVar;
            qi1Var.y = 2;
            Object objO = tl8.O(bf0Var, qi1Var);
            if (objO != jc3Var) {
                q8e q8eVar4 = q8eVar;
                obj = objO;
                q8eVar2 = q8eVar4;
                gv3 gv3Var2 = (gv3) obj;
                q8eVar2.d();
                return gv3Var2;
            }
            return jc3Var;
        } catch (Throwable th3) {
            q8e q8eVar5 = q8eVar;
            th = th3;
            q8eVar2 = q8eVar5;
            q8eVar2.d();
            throw th;
        }
    }
}
