package defpackage;

import android.text.InputFilter;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class xo4 extends hz1 {
    public final wo4 e;

    public xo4(TextView textView) {
        this.e = new wo4(textView);
    }

    @Override // defpackage.hz1
    public final InputFilter[] f0(InputFilter[] inputFilterArr) {
        return !io4.d() ? inputFilterArr : this.e.f0(inputFilterArr);
    }

    @Override // defpackage.hz1
    public final void v0(boolean z) {
        if (io4.d()) {
            this.e.v0(z);
        }
    }

    @Override // defpackage.hz1
    public final void w0(boolean z) {
        boolean zD = io4.d();
        wo4 wo4Var = this.e;
        if (zD) {
            wo4Var.w0(z);
        } else {
            wo4Var.g = z;
        }
    }
}
