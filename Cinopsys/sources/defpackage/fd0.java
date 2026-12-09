package defpackage;

import android.os.Build;
import android.widget.RemoteViews;

/* JADX INFO: loaded from: classes2.dex */
public final class fd0 {
    public static void a(RemoteViews remoteViews, int i, u74 u74Var) {
        remoteViews.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            ds.g("setClipToOutline is only available on SDK 31 and higher");
            return;
        }
        remoteViews.setBoolean(i, "setClipToOutline", true);
        if (u74Var instanceof d74) {
            remoteViews.setViewOutlinePreferredRadius(i, ((d74) u74Var).a, 1);
        } else {
            vbd.n("Rounded corners should not be ", u74Var.getClass().getCanonicalName());
        }
    }

    public static void b(RemoteViews remoteViews, int i, u74 u74Var) {
        if (u74Var instanceof o74) {
            remoteViews.setViewLayoutHeight(i, -2.0f, 0);
            return;
        }
        if (u74Var instanceof e74) {
            remoteViews.setViewLayoutHeight(i, 0.0f, 0);
            return;
        }
        if (u74Var instanceof d74) {
            remoteViews.setViewLayoutHeight(i, ((d74) u74Var).a, 1);
        } else if (u74Var.equals(f74.a)) {
            remoteViews.setViewLayoutHeight(i, -1.0f, 0);
        } else {
            qp3.c();
        }
    }

    public static void c(RemoteViews remoteViews, int i, u74 u74Var) {
        if (u74Var instanceof o74) {
            remoteViews.setViewLayoutWidth(i, -2.0f, 0);
            return;
        }
        if (u74Var instanceof e74) {
            remoteViews.setViewLayoutWidth(i, 0.0f, 0);
            return;
        }
        if (u74Var instanceof d74) {
            remoteViews.setViewLayoutWidth(i, ((d74) u74Var).a, 1);
        } else if (u74Var.equals(f74.a)) {
            remoteViews.setViewLayoutWidth(i, -1.0f, 0);
        } else {
            qp3.c();
        }
    }
}
