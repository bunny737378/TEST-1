package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public final class kre {
    public Context a;
    public String b;
    public Intent[] c;
    public String d;
    public IconCompat e;
    public int f;
    public PersistableBundle g;

    public final ShortcutInfo a() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.a, this.b).setShortLabel(this.d).setIntents(this.c);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            intents.setIcon(e9e.H(iconCompat, this.a));
        }
        intents.setRank(this.f);
        PersistableBundle persistableBundle = this.g;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            intents.setLongLived(false);
        } else {
            PersistableBundle persistableBundle2 = this.g;
            if (persistableBundle2 == null) {
                persistableBundle2 = new PersistableBundle();
                this.g = persistableBundle2;
            }
            persistableBundle2.putBoolean("extraLongLived", false);
            intents.setExtras(this.g);
        }
        if (i >= 33) {
            i70.m(intents);
        }
        return intents.build();
    }
}
