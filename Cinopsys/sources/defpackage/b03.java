package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class b03 extends ClickableSpan {
    public final pv7 q;

    public b03(pv7 pv7Var) {
        this.q = pv7Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        x23 x23VarA = this.q.a();
        if (x23VarA != null) {
            ((ixa) x23VarA.q).j((String) x23VarA.t);
        }
    }
}
