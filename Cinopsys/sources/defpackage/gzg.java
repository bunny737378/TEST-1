package defpackage;

import android.view.inputmethod.TextAttribute;

/* JADX INFO: loaded from: classes2.dex */
public final class gzg implements hzg {
    public final TextAttribute a;

    public gzg(Object obj) {
        this.a = (TextAttribute) obj;
    }

    @Override // defpackage.hzg
    public final boolean a() {
        return this.a.isTextSuggestionSelected();
    }
}
