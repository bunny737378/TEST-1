package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class g27 implements h27 {
    public final InputContentInfo q;

    public g27(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.q = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // defpackage.h27
    public final Uri j() {
        return this.q.getContentUri();
    }

    @Override // defpackage.h27
    public final void l() {
        this.q.requestPermission();
    }

    @Override // defpackage.h27
    public final Uri n() {
        return this.q.getLinkUri();
    }

    @Override // defpackage.h27
    public final ClipDescription t() {
        return this.q.getDescription();
    }

    @Override // defpackage.h27
    public final Object z() {
        return this.q;
    }

    public g27(Object obj) {
        this.q = (InputContentInfo) obj;
    }
}
