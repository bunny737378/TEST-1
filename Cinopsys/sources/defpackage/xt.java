package defpackage;

import android.content.ClipData;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.fonts.Font;
import android.view.ContentInfo;
import android.view.ScrollCaptureTarget;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class xt {
    public static /* synthetic */ Font.Builder a(Font font) {
        return new Font.Builder(font);
    }

    public static /* synthetic */ ContentInfo.Builder b(ClipData clipData, int i) {
        return new ContentInfo.Builder(clipData, i);
    }

    public static /* synthetic */ ScrollCaptureTarget c(gt gtVar, Rect rect, Point point, p03 p03Var) {
        return new ScrollCaptureTarget(gtVar, rect, point, p03Var);
    }
}
