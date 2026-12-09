package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class l4 extends ClickableSpan {
    public final int q;
    public final b5 t;
    public final int u;

    public l4(int i, b5 b5Var, int i2) {
        this.q = i;
        this.t = b5Var;
        this.u = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.q);
        this.t.a.performAction(this.u, bundle);
    }
}
