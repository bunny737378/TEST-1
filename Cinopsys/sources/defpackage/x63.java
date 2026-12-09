package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class x63 implements y63 {
    public final Object a;
    public final View b;

    public x63(ContentCaptureSession contentCaptureSession, View view) {
        this.a = contentCaptureSession;
        this.b = view;
    }

    public static x63 g(ContentCaptureSession contentCaptureSession, View view) {
        return new x63(contentCaptureSession, view);
    }

    public final void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentCaptureSession contentCaptureSessionJ = z4.j(this.a);
            tr0 tr0VarW = bv3.w(this.b);
            Objects.requireNonNull(tr0VarW);
            contentCaptureSessionJ.notifyViewsDisappeared(ds.e(tr0VarW.a), new long[]{Long.MIN_VALUE});
        }
    }

    public final AutofillId b(long j) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionJ = z4.j(this.a);
        tr0 tr0VarW = bv3.w(this.b);
        Objects.requireNonNull(tr0VarW);
        return contentCaptureSessionJ.newAutofillId(ds.e(tr0VarW.a), j);
    }

    public final z8a c(AutofillId autofillId, long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return new z8a(z4.j(this.a).newVirtualViewStructure(autofillId, j), (byte) 14);
        }
        return null;
    }

    public final void d(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT >= 29) {
            z4.j(this.a).notifyViewAppeared(viewStructure);
        }
    }

    public final void e(AutofillId autofillId) {
        if (Build.VERSION.SDK_INT >= 29) {
            z4.j(this.a).notifyViewDisappeared(autofillId);
        }
    }

    public final void f(AutofillId autofillId, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            ((ContentCaptureSession) this.a).notifyViewTextChanged(autofillId, str);
        }
    }
}
