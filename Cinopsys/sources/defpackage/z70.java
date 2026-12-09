package defpackage;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class z70 {
    public final TextView a;
    public final vjk b;

    public z70(TextView textView) {
        this.a = textView;
        vjk vjkVar = new vjk();
        vjkVar.q = new xo4(textView);
        this.b = vjkVar;
    }

    public final void a(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, ppc.i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            c(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(boolean z) {
        ((hz1) this.b.q).v0(z);
    }

    public final void c(boolean z) {
        ((hz1) this.b.q).w0(z);
    }
}
