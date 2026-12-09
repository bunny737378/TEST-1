package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class v80 implements Runnable {
    public final /* synthetic */ TextView q;
    public final /* synthetic */ Typeface t;
    public final /* synthetic */ int u;

    public v80(TextView textView, Typeface typeface, int i) {
        this.q = textView;
        this.t = typeface;
        this.u = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z80.d(this.q, this.t, this.u);
    }
}
