package defpackage;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bzi {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static m73 b(View view, m73 m73Var) {
        ContentInfo contentInfoA = m73Var.a.a();
        Objects.requireNonNull(contentInfoA);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoA);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoA ? m73Var : new m73(new k73(contentInfoPerformReceiveContent));
    }
}
