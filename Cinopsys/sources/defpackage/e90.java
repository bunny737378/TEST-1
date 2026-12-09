package defpackage;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class e90 extends f90 {
    @Override // defpackage.f90
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // defpackage.f90
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
