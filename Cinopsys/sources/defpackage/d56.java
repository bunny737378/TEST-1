package defpackage;

import android.text.TextPaint;

/* JADX INFO: loaded from: classes2.dex */
public final class d56 extends cs4 {
    public final CharSequence D;
    public final TextPaint E;

    public d56(CharSequence charSequence, TextPaint textPaint) {
        this.D = charSequence;
        this.E = textPaint;
    }

    @Override // defpackage.cs4
    public final int Z(int i) {
        CharSequence charSequence = this.D;
        return this.E.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }

    @Override // defpackage.cs4
    public final int a0(int i) {
        CharSequence charSequence = this.D;
        return this.E.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }
}
