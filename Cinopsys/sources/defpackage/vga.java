package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class vga {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public final boolean d;
    public final Bundle e;
    public final ArrayList f;
    public final boolean g;

    public vga(String str, PendingIntent pendingIntent) {
        IconCompat iconCompatB = IconCompat.b(null, "", R.drawable.ic_close);
        Bundle bundle = new Bundle();
        this.d = true;
        this.g = true;
        this.a = iconCompatB;
        this.b = aha.b(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = true;
    }

    public final wga a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                w46.o();
                return null;
            }
        }
        if (!arrayList.isEmpty()) {
        }
        return new wga(this.a, this.b, this.c, this.e, arrayList2.isEmpty() ? null : (t4d[]) arrayList2.toArray(new t4d[arrayList2.size()]), this.d, this.g);
    }
}
