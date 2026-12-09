package defpackage;

import android.graphics.RenderNode;

/* JADX INFO: loaded from: classes3.dex */
public final class gv implements u76 {
    public RenderNode a;

    public final void a() {
        RenderNode renderNode = this.a;
        if (renderNode != null) {
            renderNode.discardDisplayList();
        }
        this.a = null;
    }
}
