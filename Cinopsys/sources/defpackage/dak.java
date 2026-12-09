package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dak extends cak {
    public dak(hak hakVar, WindowInsets windowInsets) {
        super(hakVar, windowInsets);
    }

    @Override // defpackage.w9k, defpackage.eak
    public List<Rect> f(int i) {
        return this.c.getBoundingRects(gak.a(i));
    }

    @Override // defpackage.w9k, defpackage.eak
    public List<Rect> g(int i) {
        return this.c.getBoundingRectsIgnoringVisibility(gak.a(i));
    }

    public dak(hak hakVar, dak dakVar) {
        super(hakVar, dakVar);
    }

    @Override // defpackage.w9k, defpackage.eak
    public void q() {
    }
}
