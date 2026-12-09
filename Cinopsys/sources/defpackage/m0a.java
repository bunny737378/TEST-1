package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class m0a extends Drawable implements Animatable {
    public Bitmap A;
    public float D;
    public float E;
    public boolean F;
    public long G;
    public long H;
    public Picture J;
    public boolean L;
    public final Movie q;
    public final Bitmap.Config t;
    public final vnd u;
    public Canvas z;
    public final Paint v = new Paint(3);
    public final ArrayList w = new ArrayList();
    public final Rect x = new Rect();
    public final Rect y = new Rect();
    public float B = 1.0f;
    public float C = 1.0f;
    public int I = -1;
    public iib K = iib.q;

    public m0a(Movie movie, Bitmap.Config config, vnd vndVar) {
        this.q = movie;
        this.t = config;
        this.u = vndVar;
        if (p37.i(config)) {
            ds.i("Bitmap config must not be hardware.");
            throw null;
        }
    }

    public final void a(Canvas canvas) {
        Paint paint = this.v;
        Canvas canvas2 = this.z;
        Bitmap bitmap = this.A;
        if (canvas2 == null || bitmap == null) {
            return;
        }
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        int iSave = canvas2.save();
        try {
            float f = this.B;
            canvas2.scale(f, f);
            this.q.draw(canvas2, 0.0f, 0.0f, paint);
            Picture picture = this.J;
            if (picture != null) {
                picture.draw(canvas2);
            }
            canvas2.restoreToCount(iSave);
            int iSave2 = canvas.save();
            try {
                canvas.translate(this.D, this.E);
                float f2 = this.C;
                canvas.scale(f2, f2);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            } finally {
                canvas.restoreToCount(iSave2);
            }
        } catch (Throwable th) {
            canvas2.restoreToCount(iSave);
            throw th;
        }
    }

    public final void b(Rect rect) {
        Rect rect2 = this.x;
        if (e77.i(rect2, rect)) {
            return;
        }
        rect2.set(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        Movie movie = this.q;
        int iWidth2 = movie.width();
        int iHeight2 = movie.height();
        if (iWidth2 <= 0 || iHeight2 <= 0) {
            return;
        }
        wsf wsfVar = wsf.c;
        double dJ = qt.j(iWidth2, iHeight2, iWidth, iHeight, this.u, wsfVar);
        if (!this.L && dJ > 1.0d) {
            dJ = 1.0d;
        }
        float f = (float) dJ;
        this.B = f;
        int i = (int) (iWidth2 * f);
        int i2 = (int) (f * iHeight2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, this.t);
        Bitmap bitmap = this.A;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.A = bitmapCreateBitmap;
        this.z = new Canvas(bitmapCreateBitmap);
        if (this.L) {
            this.C = 1.0f;
            this.D = 0.0f;
            this.E = 0.0f;
        } else {
            float fJ = (float) qt.j(i, i2, iWidth, iHeight, this.u, wsfVar);
            this.C = fJ;
            this.D = ((iWidth - (i * fJ)) / 2.0f) + rect.left;
            this.E = ((iHeight - (fJ * i2)) / 2.0f) + rect.top;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        Movie movie = this.q;
        int iDuration = movie.duration();
        if (iDuration == 0) {
            iDuration = 0;
            z = false;
        } else {
            if (this.F) {
                this.H = SystemClock.uptimeMillis();
            }
            int i = (int) (this.H - this.G);
            int i2 = i / iDuration;
            int i3 = this.I;
            z = i3 == -1 || i2 <= i3;
            if (z) {
                iDuration = i - (i2 * iDuration);
            }
        }
        movie.setTime(iDuration);
        if (this.L) {
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            Rect rect = this.y;
            rect.set(0, 0, width, height);
            b(rect);
            int iSave = canvas.save();
            try {
                float f = 1.0f / this.B;
                canvas.scale(f, f);
                a(canvas);
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        } else {
            b(getBounds());
            a(canvas);
        }
        if (this.F && z) {
            invalidateSelf();
        } else {
            stop();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.q.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.q.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.v.getAlpha() != 255) {
            return -3;
        }
        iib iibVar = this.K;
        if (iibVar != iib.t) {
            return (iibVar == iib.q && this.q.isOpaque()) ? -1 : -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.F;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i < 0 || i >= 256) {
            ds.g(bjb.C(i, "Invalid alpha: "));
        } else {
            this.v.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.v.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.F) {
            return;
        }
        this.F = true;
        this.G = SystemClock.uptimeMillis();
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            et5 et5Var = ((yvi) arrayList.get(i)).a;
            if (et5Var != null) {
                et5Var.b();
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.F) {
            this.F = false;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                et5 et5Var = ((yvi) arrayList.get(i)).b;
                if (et5Var != null) {
                    et5Var.b();
                }
            }
        }
    }
}
