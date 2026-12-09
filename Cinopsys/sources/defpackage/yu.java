package defpackage;

import android.view.autofill.AutofillValue;

/* JADX INFO: loaded from: classes2.dex */
public final class yu implements dc5 {
    public final AutofillValue a;

    public yu(AutofillValue autofillValue) {
        this.a = autofillValue;
    }

    public final AutofillValue a() {
        return this.a;
    }

    public final Boolean b() {
        if (this.a.isToggle()) {
            return Boolean.valueOf(this.a.getToggleValue());
        }
        return null;
    }

    public final CharSequence c() {
        if (this.a.isText()) {
            return this.a.getTextValue();
        }
        return null;
    }
}
