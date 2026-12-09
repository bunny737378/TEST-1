package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class wga {
    public final Bundle a;
    public IconCompat b;
    public final t4d[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final CharSequence g;
    public final PendingIntent h;

    public wga(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, t4d[] t4dVarArr, boolean z, boolean z2) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null && iconCompat.d() == 2) {
            this.f = iconCompat.c();
        }
        this.g = aha.b(charSequence);
        this.h = pendingIntent;
        this.a = bundle;
        this.c = t4dVarArr;
        this.d = z;
        this.e = z2;
    }

    public final PendingIntent a() {
        return this.h;
    }

    public final boolean b() {
        return this.d;
    }

    public final Bundle c() {
        return this.a;
    }

    public final IconCompat d() {
        int i;
        IconCompat iconCompat = this.b;
        if (iconCompat != null || (i = this.f) == 0) {
            return iconCompat;
        }
        IconCompat iconCompatB = IconCompat.b(null, "", i);
        this.b = iconCompatB;
        return iconCompatB;
    }

    public final t4d[] e() {
        return this.c;
    }

    public final boolean f() {
        return this.e;
    }

    public final CharSequence g() {
        return this.g;
    }

    public wga(String str, PendingIntent pendingIntent) {
        this(IconCompat.b(null, "", R.drawable.common_full_open_on_phone), str, pendingIntent, new Bundle(), null, true, true);
    }
}
