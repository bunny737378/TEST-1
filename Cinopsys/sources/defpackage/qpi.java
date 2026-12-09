package defpackage;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes2.dex */
public final class qpi implements Spannable {
    public boolean q = false;
    public Spannable t;

    public qpi(CharSequence charSequence) {
        this.t = new SpannableString(charSequence);
    }

    public final void a() {
        Spannable spannable = this.t;
        if (!this.q) {
            byte b = 25;
            if ((Build.VERSION.SDK_INT < 28 ? new okb(b) : new ppi(b)).p(spannable)) {
                this.t = new SpannableString(spannable);
            }
        }
        this.q = true;
    }

    public final Spannable b() {
        return this.t;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.t.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.t.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.t.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.t.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.t.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.t.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.t.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.t.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.t.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.t.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        a();
        this.t.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.t.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.t.toString();
    }

    public qpi(Spannable spannable) {
        this.t = spannable;
    }
}
