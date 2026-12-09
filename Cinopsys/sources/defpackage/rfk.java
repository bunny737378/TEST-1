package defpackage;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class rfk {
    public static final rfk a = new rfk();

    public final long a(Paint paint) {
        long colorLong = paint.getColorLong();
        long j = 63 & colorLong;
        return j >= 16 ? (colorLong & (-64)) | (j + 1) : colorLong;
    }

    public final void b(Paint paint, int i) {
        paint.setBlendMode(es.n(i));
    }

    public final void c(Paint paint, long j) {
        paint.setColor(s06.u0(j));
    }
}
