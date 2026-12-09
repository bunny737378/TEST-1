package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class h73 implements i73 {
    public final ContentInfo.Builder a;

    public h73(ClipData clipData, int i) {
        this.a = xt.b(clipData, i);
    }

    @Override // defpackage.i73
    public final void b(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // defpackage.i73
    public final m73 build() {
        return new m73(new k73(this.a.build()));
    }

    @Override // defpackage.i73
    public final void e(int i) {
        this.a.setFlags(i);
    }

    @Override // defpackage.i73
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
