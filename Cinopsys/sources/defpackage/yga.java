package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class yga extends eo4 {
    public IconCompat d;
    public IconCompat e;
    public boolean f;

    @Override // defpackage.eo4
    public final void a(vx vxVar) {
        Bitmap bitmapA;
        Notification.Builder builder = (Notification.Builder) vxVar.b;
        Context context = (Context) vxVar.e;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(null);
        IconCompat iconCompat = this.d;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                xga.a(bigContentTitle, e9e.H(iconCompat, context));
            } else if (iconCompat.d() == 1) {
                IconCompat iconCompat2 = this.d;
                int i = iconCompat2.a;
                if (i == -1) {
                    Object obj = iconCompat2.b;
                    bitmapA = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i == 1) {
                    bitmapA = (Bitmap) iconCompat2.b;
                } else {
                    if (i != 5) {
                        w46.u("called getBitmap() on ", iconCompat2);
                        return;
                    }
                    bitmapA = IconCompat.a((Bitmap) iconCompat2.b, true);
                }
                bigContentTitle = bigContentTitle.bigPicture(bitmapA);
            }
        }
        if (this.f) {
            IconCompat iconCompat3 = this.e;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                bigContentTitle.bigLargeIcon(e9e.H(iconCompat3, context));
            }
        }
        if (this.a) {
            bigContentTitle.setSummaryText((CharSequence) this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            xga.c(bigContentTitle, false);
            xga.b(bigContentTitle, null);
        }
    }

    public final void c(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.b = bitmap;
            iconCompat = iconCompat2;
        }
        this.e = iconCompat;
        this.f = true;
    }

    public final void d(Bitmap bitmap) {
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.b = bitmap;
        this.d = iconCompat;
    }
}
