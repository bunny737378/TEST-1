package defpackage;

import android.content.ClipData;
import android.view.ContentInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class k73 implements l73 {
    public final ContentInfo a;

    public k73(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // defpackage.l73
    public final ContentInfo a() {
        return this.a;
    }

    @Override // defpackage.l73
    public final int c() {
        return this.a.getSource();
    }

    @Override // defpackage.l73
    public final ClipData d() {
        return this.a.getClip();
    }

    @Override // defpackage.l73
    public final int f() {
        return this.a.getFlags();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
