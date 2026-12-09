package defpackage;

import android.os.DeadObjectException;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class ox implements k1g {
    public final View a;

    public ox(View view) {
        this.a = view;
    }

    @Override // defpackage.k1g
    public final void a() {
        try {
            this.a.playSoundEffect(0);
        } catch (DeadObjectException unused) {
        }
    }
}
