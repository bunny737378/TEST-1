package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class d27 extends InputConnectionWrapper {
    public final /* synthetic */ f27 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d27(InputConnection inputConnection, f27 f27Var) {
        super(inputConnection, false);
        this.a = f27Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        vjk vjkVar = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            vjkVar = new vjk(new g27(inputContentInfo));
        }
        if (this.a.g(vjkVar, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
